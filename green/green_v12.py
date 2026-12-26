#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
抖音 LSP 模块 (com.ss.android.ugc.aweme.yyds, v1.2.7 / code 127) 通用绿化器 V10
在 V9 真机验证通过的补丁基础上，额外解决：
  - 设置弹窗顶部标题拼接抖音号（"模块设置-1326471336438729" -> "模块设置"）
  - 远程禁用标志触发卸载本模块的 Intent 动作

特点：
  - 纯二进制等宽修改 DEX 指令，不经过 apktool 重编译，不改动任何 method 偏移、try/catch 或跳转表。
  - libnative.so 做证书比对、Dex2C 完整性检查、以及 19 个反截屏/图层隐藏 JNI 桥方法的定点补丁（日志方法保留）。
  - 保留用户主动设置的“定时退出(分钟)”和“空闲退出(分钟)”定时杀进程功能，不误删正常功能。

用法：
  python green_v10.py "原始.apk" -o "绿化版.apk"
  python green_v10.py "原始.apk" -o "绿化版.apk" --keystore my.keystore --ks-pass 密码 --alias 别名 --key-pass 密码
"""

import argparse
import hashlib
import json
import os
import re
import shutil
import struct
import subprocess
import sys
import tempfile
import zipfile
import zlib

# libnative.so 文件偏移补丁
SO_MOV_W0_1_OFFSETS = (0x3ed108, 0x23158c)  # 原指令分别为 e0179f1a / 48030094 -> 20008052 (mov w0, #1)
SO_SHIELD_STUB_OFFSETS = (  # 19 个方法入口改为 mov w0, #0; ret（日志方法 0x2bc2d0 保留）
    0x2b3694, 0x2b5628, 0x2b5c48, 0x2b64cc, 0x2b6760, 0x2ba284,
    0x2bdaa8, 0x2bf024, 0x2c95e4, 0x2cba08, 0x2cc858, 0x2cf85c,
    0x2cfe00, 0x2d00fc, 0x2d09d0, 0x2d28dc, 0x2d3590, 0x2d44d8, 0x2d6754,
)

FMT = {}
def _setr(s, e, w):
    for o in range(s, e + 1):
        FMT[o] = w

_setr(0x00, 0x00, 1); _setr(0x01, 0x01, 1); _setr(0x02, 0x02, 2); _setr(0x03, 0x03, 3)
_setr(0x04, 0x04, 1); _setr(0x05, 0x05, 2); _setr(0x06, 0x06, 3); _setr(0x07, 0x07, 1)
_setr(0x08, 0x08, 2); _setr(0x09, 0x09, 3); _setr(0x0a, 0x0d, 1); _setr(0x0e, 0x11, 1)
_setr(0x12, 0x12, 1); _setr(0x13, 0x13, 2); _setr(0x14, 0x14, 3); _setr(0x15, 0x15, 2)
_setr(0x16, 0x16, 2); _setr(0x17, 0x17, 3); _setr(0x18, 0x18, 5); _setr(0x19, 0x19, 2)
_setr(0x1a, 0x1a, 2); _setr(0x1b, 0x1b, 3); _setr(0x1c, 0x1c, 2); _setr(0x1d, 0x1e, 1)
_setr(0x1f, 0x20, 2); _setr(0x21, 0x21, 1); _setr(0x22, 0x23, 2); _setr(0x24, 0x26, 3)
_setr(0x27, 0x28, 1); _setr(0x29, 0x29, 2); _setr(0x2a, 0x2c, 3); _setr(0x2d, 0x31, 2)
_setr(0x32, 0x3d, 2); _setr(0x3e, 0x43, 1); _setr(0x44, 0x51, 2); _setr(0x52, 0x5f, 2)
_setr(0x60, 0x6d, 2); _setr(0x6e, 0x72, 3); _setr(0x73, 0x73, 1); _setr(0x74, 0x78, 3)
_setr(0x79, 0x7a, 1); _setr(0x7b, 0x8f, 1); _setr(0x90, 0xaf, 2); _setr(0xb0, 0xcf, 1)
_setr(0xd0, 0xd7, 2); _setr(0xd8, 0xe2, 2); _setr(0xe3, 0xee, 1); _setr(0xfa, 0xfb, 4)
_setr(0xfc, 0xfc, 2); _setr(0xfd, 0xfd, 3); _setr(0xfe, 0xff, 2)


def _get_width(cu, pos):
    u0 = cu[pos]
    op = u0 & 0xff
    hi = (u0 >> 8) & 0xff
    if op == 0 and hi in (1, 2, 3):
        if hi == 1:
            return 4 + cu[pos + 1] * 2
        if hi == 2:
            return 2 + cu[pos + 1] * 4
        width = cu[pos + 1]
        size = cu[pos + 2] | (cu[pos + 3] << 16)
        return 4 + (width * size + 1) // 2
    w = FMT.get(op)
    if not w:
        raise ValueError(f'unknown opcode {op:#x} at cu {pos}')
    return w


def patch_dex(raw_dex):
    data = bytearray(raw_dex)
    string_ids_off = struct.unpack_from('<I', data, 60)[0]
    type_ids_off = struct.unpack_from('<I', data, 68)[0]
    proto_ids_off = struct.unpack_from('<I', data, 76)[0]
    method_ids_size, method_ids_off = struct.unpack_from('<II', data, 88)
    class_defs_size, class_defs_off = struct.unpack_from('<II', data, 96)

    def get_str(idx):
        off = struct.unpack_from('<I', data, string_ids_off + idx * 4)[0]
        p = off
        while data[p] & 0x80:
            p += 1
        p += 1
        e = data.index(b'\x00', p)
        return data[p:e].decode('utf-8', 'replace')

    def get_type(idx):
        return get_str(struct.unpack_from('<I', data, type_ids_off + idx * 4)[0])

    def get_proto_params(pidx):
        _, ret_idx, params_off = struct.unpack_from('<III', data, proto_ids_off + pidx * 12)
        params = []
        if params_off:
            cnt = struct.unpack_from('<I', data, params_off)[0]
            for i in range(cnt):
                tidx = struct.unpack_from('<H', data, params_off + 4 + i * 2)[0]
                params.append(get_type(tidx))
        return '(' + ''.join(params) + ')' + get_type(ret_idx)

    method_ref_map = {}
    for i in range(method_ids_size):
        cidx, pidx, nidx = struct.unpack_from('<HHI', data, method_ids_off + i * 8)
        method_ref_map[(get_type(cidx), get_str(nidx), get_proto_params(pidx))] = i

    def ref_idx(owner, name, sig):
        return method_ref_map[(owner, name, sig)]

    MID_W_ADDFLAGS = ref_idx('Landroid/view/Window;', 'addFlags', '(I)V')
    MID_W_SETFLAGS = ref_idx('Landroid/view/Window;', 'setFlags', '(II)V')
    MID_SV_SETSECURE = ref_idx('Landroid/view/SurfaceView;', 'setSecure', '(Z)V')
    MID_SETRECENTS = ref_idx('Landroid/app/Activity;', 'setRecentsScreenshotEnabled', '(Z)V')
    MID_GET_CUR_UID = ref_idx('Lyyds/ᛵᛸᛶᛳ;', 'ᲁᛱᲇᛳ', '()Ljava/lang/String;')
    MID_STR_CONCAT = ref_idx('Ljava/lang/String;', 'concat', '(Ljava/lang/String;)Ljava/lang/String;')

    code_items = []
    for ci in range(class_defs_size):
        _, _, _, _, _, _, cd_off, _ = struct.unpack_from('<8I', data, class_defs_off + ci * 32)
        if not cd_off:
            continue
        cls = get_type(struct.unpack_from('<I', data, class_defs_off + ci * 32)[0])
        pbox = [cd_off]
        def uleb():
            r = 0; s = 0
            while True:
                b = data[pbox[0]]; pbox[0] += 1
                r |= (b & 0x7f) << s
                if not (b & 0x80):
                    break
                s += 7
            return r
        sz_s, sz_i, sz_d, sz_v = uleb(), uleb(), uleb(), uleb()
        for _ in range(sz_s + sz_i):
            uleb(); uleb()
        for cnt in (sz_d, sz_v):
            mid = 0
            for _ in range(cnt):
                mid += uleb(); uleb()
                co = uleb()
                if co == 0:
                    continue
                _, pidx_m, nidx_m = struct.unpack_from('<HHI', data, method_ids_off + mid * 8)
                mname = get_str(nidx_m)
                msig = get_proto_params(pidx_m)
                insns_size = struct.unpack_from('<I', data, co + 12)[0]
                cu = list(struct.unpack_from('<' + 'H' * insns_size, data, co + 16))
                code_items.append((cls, mname, msig, co + 16, cu))

    counts = {k: 0 for k in (
        'win_addFlags_2000', 'recents_0_to_1', 'surfaceview_secure_nop',
        'java_gate_return', 'overlay_flag_secure_clear',
        'title_prefix_seed', 'title_uid_concat_nop', 'remote_uninstall_return',
    )}

    def write_cu(foff, cu):
        struct.pack_into('<' + 'H' * len(cu), data, foff, *cu)

    for cls, mname, msig, foff, cu in code_items:
        insts = []
        pos = 0
        while pos < len(cu):
            w = _get_width(cu, pos)
            insts.append((pos, cu[pos] & 0xff, w))
            pos += w
        changed = False

        for idx, (p0, op, w) in enumerate(insts):
            if op in (0x6e, 0x6f, 0x70, 0x71, 0x72, 0x74, 0x75, 0x76, 0x77, 0x78) and w == 3:
                mref = cu[p0 + 1]
                if mref == MID_W_ADDFLAGS:
                    for k in range(idx - 1, max(-1, idx - 9), -1):
                        q, qop, qw = insts[k]
                        if qop == 0x13 and cu[q + 1] == 0x2000:
                            cu[q + 1] = 0x0000
                            counts['win_addFlags_2000'] += 1; changed = True
                            break
                        if qop == 0x14 and (cu[q + 1] | (cu[q + 2] << 16)) == 0x2000:
                            cu[q + 1] = 0; cu[q + 2] = 0
                            counts['win_addFlags_2000'] += 1; changed = True
                            break
                        if qop in (0x6e, 0x6f, 0x70, 0x71) and mref == MID_W_SETFLAGS:
                            break
                if mref == MID_SV_SETSECURE:
                    cu[p0:p0 + 3] = [0, 0, 0]
                    counts['surfaceview_secure_nop'] += 1; changed = True
                if mref == MID_SETRECENTS:
                    for k in range(idx - 1, max(-1, idx - 6), -1):
                        q, qop, qw = insts[k]
                        if qop == 0x12:
                            u1 = cu[q]
                            hi_byte = (u1 >> 8) & 0xff
                            if (hi_byte & 0xf) == 0 and (hi_byte >> 4) == 0:
                                cu[q] = (u1 & 0x00ff) | (0x10 << 8)
                                counts['recents_0_to_1'] += 1; changed = True
                                break
                        if qop in (0x6e, 0x6f, 0x70):
                            break

        if mname == 'ᛶᲈᛸ' and msig == '(Lcom/ss/android/ugc/awemes/MainActivity;Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V' and cls == 'Lyyds/ᲈᛳᛷᛷ;':
            p = insts[0][0]; fw = insts[0][2]
            cu[p:p + fw] = [0x000e] + [0x0000] * (fw - 1)
            counts['java_gate_return'] += 1; changed = True

        if cls == 'Lyyds/ᛳᲈᛶᛱ;' and mname == 'ᛲᛲᛸᲈ' and msig == '(Lyyds/ᛷᛲᲁᛶ;Lyyds/ᛷᛸᛷᛶ;Lyyds/ᲀᲈᲈᲁ;)V':
            for (q, qop, qw) in insts:
                if qop == 0x13 and cu[q + 1] == 0x2000:
                    cu[q + 1] = 0x0000
                    counts['overlay_flag_secure_clear'] += 1; changed = True

        if cls == 'Lyyds/ᛴᛳᛳᛵ;' and mname == 'ᲇᛴᲈᲈ' and msig == '(Landroid/content/Context;)V':
            for (q, qop, qw) in insts:
                if qop == 0x18 and qw == 5:
                    val = struct.unpack('<q', struct.pack('<4H', *cu[q + 1:q + 5]))[0]
                    if val == -0x118a220781000:
                        cu[q + 1:q + 5] = list(struct.unpack('<4H', struct.pack('<Q', 0xfffe5205df87f000)))
                        counts['title_prefix_seed'] += 1; changed = True
            for idx in range(len(insts) - 3):
                p0, op0, w0 = insts[idx]
                p1, op1, w1 = insts[idx + 1]
                p2, op2, w2 = insts[idx + 2]
                p3, op3, w3 = insts[idx + 3]
                if (op0 == 0x71 and w0 == 3 and cu[p0 + 1] == MID_GET_CUR_UID
                        and op1 == 0x0c and w1 == 1
                        and op2 == 0x6e and w2 == 3 and cu[p2 + 1] == MID_STR_CONCAT
                        and op3 == 0x0c and w3 == 1):
                    cu[p2:p2 + 4] = [0x0000, 0x0000, 0x0000, 0x0000]
                    counts['title_uid_concat_nop'] += 1; changed = True

        if cls == 'Lyyds/ᲈᛳᛷᛷ;' and mname == 'ᛲᲀᛳᛶ' and msig == '(Landroid/content/Context;)V':
            p = insts[0][0]; fw = insts[0][2]
            cu[p:p + fw] = [0x000e] + [0x0000] * (fw - 1)
            counts['remote_uninstall_return'] += 1; changed = True

        if changed:
            write_cu(foff, cu)

    data[12:32] = hashlib.sha1(bytes(data[32:])).digest()
    data[8:12] = struct.pack('<I', zlib.adler32(bytes(data[12:])) & 0xffffffff)
    return bytes(data), counts


def patch_so(so_bytes):
    so = bytearray(so_bytes)
    # V10 基础补丁：证书比对/完整性检查置 true、19 个反截屏/隐藏 JNI 桥置空返回
    for off in SO_MOV_W0_1_OFFSETS:
        so[off:off + 4] = bytes.fromhex('20008052')
    stub = bytes.fromhex('00008052c0035fd6')
    for off in SO_SHIELD_STUB_OFFSETS:
        so[off:off + 8] = stub

    # V12 免激活补丁 1：强制 privacy_agreement 读取结果为 true
    if bytes(so[NO_ACT_AGREE_BOOL_FILE_OFF:NO_ACT_AGREE_BOOL_FILE_OFF + 4]) != bytes.fromhex('f803002a'):
        raise RuntimeError('libnative.so @0x2b2b54 字节不符，非匹配的原始包')
    so[NO_ACT_AGREE_BOOL_FILE_OFF:NO_ACT_AGREE_BOOL_FILE_OFF + 4] = bytes.fromhex('38008052')

    # V12 免激活补丁 2：劫持 privacy_agreement_sec 读取，返回内置的 64 字符协议凭据 jstring
    if bytes(so[NO_ACT_GETCRED_HOOK_FILE_OFF:NO_ACT_GETCRED_HOOK_FILE_OFF + 4]) != bytes.fromhex('e80240f9'):
        raise RuntimeError('libnative.so @0x2b014c 字节不符，非匹配的原始包')
    stub_b = bytes.fromhex(NO_ACT_STUB_HEX)
    assert len(stub_b) == 32
    so[NO_ACT_GETCRED_HOOK_FILE_OFF:NO_ACT_GETCRED_HOOK_FILE_OFF + 4] = bytes.fromhex(NO_ACT_HOOK_BRANCH_HEX)
    so[NO_ACT_STUB_FILE_OFF:NO_ACT_STUB_FILE_OFF + 32] = stub_b
    cred_z = NO_ACT_CRED_UTF8 + b'\x00'
    so[NO_ACT_STR_FILE_OFF:NO_ACT_STR_FILE_OFF + len(cred_z)] = cred_z
    return bytes(so)




# ---- V12 免激活 native 补丁参数（仅针对原始 1223130608 包的 lib/arm64-v8a/libnative.so）----
NO_ACT_AGREE_BOOL_FILE_OFF = 0x2b2b54        # VA 0x2b6b54: mov w24, w0 (f803002a) -> mov w24, #1 (38008052)
NO_ACT_GETCRED_HOOK_FILE_OFF = 0x2ac54c      # VA 0x2b054c: ldr x8, [x23] (e80240f9) -> b 0x2b76a4
NO_ACT_STUB_FILE_OFF = 0x2b36a4              # VA 0x2b76a4 (cave 起始 = 已屏蔽 JNI 桥 0x2b7694 + 16)
NO_ACT_STR_FILE_OFF = 0x2b36e4               # VA 0x2b76e4 (stub_va + 0x40)
NO_ACT_CRED_UTF8 = bytes.fromhex('325071304b45655478763131643076654472717762746636394c48752b324d59384859305850734d39506e382b387a6b4469516e3965644d3477716f45424954')
NO_ACT_STUB_HEX = 'e00200910100009021901b91e80240f9089d42f900013fd6e80240f9a4e3ff17'
NO_ACT_HOOK_BRANCH_HEX = '561c0014'


def find_build_tools(explicit=None):
    if explicit:
        return explicit
    candidates = []
    sdk = os.environ.get('ANDROID_HOME') or os.environ.get('ANDROID_SDK_ROOT') or os.path.join(os.environ.get('LOCALAPPDATA', ''), 'Android', 'Sdk')
    if sdk:
        bt_root = os.path.join(sdk, 'build-tools')
        if os.path.isdir(bt_root):
            for d in sorted(os.listdir(bt_root), reverse=True):
                candidates.append(os.path.join(bt_root, d))
    for bt in candidates:
        if os.path.isfile(os.path.join(bt, 'zipalign.exe')) and os.path.isfile(os.path.join(bt, 'lib', 'apksigner.jar')):
            return bt
    raise RuntimeError('找不到 Android build-tools (需包含 zipalign.exe 与 lib/apksigner.jar)，请通过 --bt 指定')


def ensure_keystore(ks_path, ks_pass, alias, key_pass):
    if os.path.isfile(ks_path):
        return ks_path
    os.makedirs(os.path.dirname(os.path.abspath(ks_path)), exist_ok=True)
    kt = shutil.which('keytool') or 'keytool'
    subprocess.run([
        kt, '-genkeypair', '-v', '-keystore', ks_path, '-alias', alias,
        '-keyalg', 'RSA', '-keysize', '2048', '-validity', '10000',
        '-storepass', ks_pass, '-keypass', key_pass,
        '-dname', 'CN=green, OU=lab, O=lab, L=City, ST=State, C=CN',
    ], check=True, timeout=60, capture_output=True)
    return ks_path


def main():
    ap = argparse.ArgumentParser(description='Dyyds Douyin LSP 免激活绿化器 V12')
    ap.add_argument('input', help='原始模块 APK 路径')
    ap.add_argument('-o', '--output', default='1223130608-release-green-v12.apk', help='输出 APK 路径')
    ap.add_argument('--keystore', default='', help='签名 keystore 路径（默认使用本地 green.keystore 或自动生成）')
    ap.add_argument('--ks-pass', default='douyin-green-2026', help='keystore 密码')
    ap.add_argument('--alias', default='green', help='key alias')
    ap.add_argument('--key-pass', default='douyin-green-2026', help='key 密码')
    ap.add_argument('--bt', default='', help='Android build-tools 目录')
    args = ap.parse_args()

    here = os.path.dirname(os.path.abspath(__file__))
    ks = args.keystore or os.path.abspath(os.path.join(here, 'green.keystore'))
    ks = ensure_keystore(ks, args.ks_pass, args.alias, args.key_pass)
    bt = find_build_tools(args.bt or None)

    print('输入 APK:', args.input, flush=True)
    with zipfile.ZipFile(args.input, 'r') as zin:
        dex_bytes, counts = patch_dex(zin.read('classes.dex'))
        so_bytes = patch_so(zin.read('lib/arm64-v8a/libnative.so'))
        print('DEX 补丁命中:', counts, flush=True)
        expected = {
            'win_addFlags_2000': 2, 'recents_0_to_1': 1, 'surfaceview_secure_nop': 1,
            'java_gate_return': 1, 'overlay_flag_secure_clear': 1,
            'title_prefix_seed': 1, 'title_uid_concat_nop': 1, 'remote_uninstall_return': 1,
        }
        if counts != expected:
            raise RuntimeError(f'补丁命中数与预期不符（非匹配的原版包？）: {counts}')

        with tempfile.TemporaryDirectory(prefix='green_v12_') as tmp:
            raw_apk = os.path.join(tmp, 'raw.apk')
            aligned_apk = os.path.join(tmp, 'aligned.apk')
            signed_apk = os.path.join(tmp, 'signed.apk')

            with zipfile.ZipFile(args.input, 'r') as zin2, zipfile.ZipFile(raw_apk, 'w') as zout:
                for info in zin2.infolist():
                    fn = info.filename
                    up = fn.upper()
                    if up.startswith('META-INF/') and up.endswith(('.RSA', '.SF', '.MF', '.EC', '.DSA', 'MANIFEST.MF')):
                        continue
                    d = zin2.read(fn)
                    if fn == 'classes.dex':
                        d = dex_bytes
                    elif fn == 'lib/arm64-v8a/libnative.so':
                        d = so_bytes
                    zout.writestr(info, d)

            subprocess.run([os.path.join(bt, 'zipalign.exe'), '-f', '-p', '4', raw_apk, aligned_apk], check=True, timeout=60)
            subprocess.run([
                'java', '-jar', os.path.join(bt, 'lib', 'apksigner.jar'), 'sign',
                '--ks', ks, '--ks-key-alias', args.alias, '--ks-pass', 'pass:' + args.ks_pass, '--key-pass', 'pass:' + args.key_pass,
                '--v1-signing-enabled', 'false', '--v2-signing-enabled', 'true', '--v3-signing-enabled', 'true',
                '--out', signed_apk, aligned_apk,
            ], check=True, timeout=60)
            subprocess.run([
                'java', '-jar', os.path.join(bt, 'lib', 'apksigner.jar'), 'verify', '--verbose', signed_apk,
            ], check=True, timeout=60, capture_output=True)
            out_abs = os.path.abspath(args.output)
            os.makedirs(os.path.dirname(out_abs), exist_ok=True)
            shutil.copyfile(signed_apk, out_abs)

    sha = hashlib.sha256(open(out_abs, 'rb').read()).hexdigest()
    print(f'构建成功: {out_abs}\n大小: {os.path.getsize(out_abs)} bytes\nSHA256: {sha}', flush=True)
    return 0


if __name__ == '__main__':
    sys.exit(main())
