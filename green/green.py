#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Dyyds (抖音 LSP 模块) 绿化器 — 一键脱壳 / 去限制 / 重签.

用法:
    python green.py "C:\\path\\to\\1223130608-release.apk" -o "C:\\path\\to\\1223130608-release-green.apk"

流程:
  1. apktool 解包 APK 到 smali 树;
  2. 对 5 组限制性代码做等价的 smali 文本补丁 (带计数校验):
       - MainActivity.onCreate 的 Window.addFlags(FLAG_SECURE 0x2000) → addFlags(0)
       - Dialog OnShowListener.onShow 的 Window.addFlags(FLAG_SECURE) → addFlags(0)
       - setRecentsScreenshotEnabled(false) → true
       - SurfaceView 子类的 setSecure(true) 调用 → 3×nop
       - privacy_agreement 门禁方法首条 → return-void
  3. apktool b → zipalign -p 4 → apksigner v3 签名 → apksigner verify.

只依赖 JDK 21、Android build-tools (zipalign/apksigner) 和 apktool 3.0.3。
"""
from __future__ import annotations

import argparse
import hashlib
import os
import re
import shutil
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent

# ---------- helpers ----------

def sha256_file(p: Path) -> str:
    h = hashlib.sha256()
    with open(p, "rb") as f:
        for chunk in iter(lambda: f.read(1024 * 1024), b""):
            h.update(chunk)
    return h.hexdigest()

def short_path(p: Path) -> Path:
    """Windows 8.3 短路径：aapt2 在非 UTF-8 控制台下读不了中文 argv，用它绕开。"""
    if os.name == "nt":
        try:
            import ctypes
            buf = ctypes.create_unicode_buffer(32768)
            if ctypes.windll.kernel32.GetShortPathNameW(str(p), buf, 32768):
                return Path(buf.value)
        except Exception:
            pass
    return p

def run(cmd, **kwargs):
    if isinstance(cmd, (list, tuple)):
        cmd = [str(c) for c in cmd]
    print(">>", " ".join(str(x) for x in cmd)[:500])
    return subprocess.run(cmd, **kwargs)

def write_lines(p: Path, lines: list[str]):
    p.write_text("".join(lines), encoding="utf-8", newline="\n")

def all_smali_files(root: Path) -> list[Path]:
    out = []
    for d in root.iterdir():
        if d.is_dir() and d.name.startswith("smali"):
            out.extend(d.rglob("*.smali"))
    return out

def method_blocks(lines: list[str]):
    """yield (start,end) inclusive indexes of .method ... .end method."""
    start = None
    for i, s in enumerate(lines):
        st = s.strip()
        if st.startswith(".method "):
            start = i
        elif st == ".end method" and start is not None:
            yield start, i
            start = None

# ---------- the five patch rules ----------

def patch_window_addflags(files: list[Path]):
    """在 Window->addFlags(I)V 的调用前面找 const/16 vX, 0x2000 并把它改 0。

    实测 1223130608 共 2 处: MainActivity.onCreate 的整窗 FLAG_SECURE 和
    Lyyds/ᛴᛸᛳᛵ.onShow 的 Dialog 窗口 FLAG_SECURE。
    """
    n = 0
    detail = []
    for p in files:
        lines = p.read_text(encoding="utf-8").splitlines(True)
        touched = False
        for i, line in enumerate(lines):
            if "Landroid/view/Window;->addFlags(I)V" not in line:
                continue
            for j in range(i - 1, max(-1, i - 12), -1):
                if re.search(r"const/16\s+v\d+,\s*0x2000\b", lines[j]):
                    lines[j] = re.sub(r"0x2000", "0x0", lines[j], count=1)
                    n += 1
                    detail.append((p.name, i + 1, "Window.addFlags(0x2000) -> addFlags(0)"))
                    touched = True
                    break
        if touched:
            write_lines(p, lines)
    print(f"[patch] Window.addFlags(FLAG_SECURE) 归零 {n} 处")
    return n

def patch_recents_screenshot(files: list[Path]):
    """把 setRecentsScreenshotEnabled(false) 的唯一 helper 里的 const/4 0 -> 1。"""
    n = 0
    for p in files:
        text = p.read_text(encoding="utf-8")
        if "setRecentsScreenshotEnabled(Z)V" not in text:
            continue
        lines = text.splitlines(True)
        for start, end in list(method_blocks(lines)):
            block = "".join(lines[start:end + 1])
            if "setRecentsScreenshotEnabled(Z)V" not in block:
                continue
            for k in range(start, end):
                if "const/4" in lines[k] and "0x0" in lines[k]:
                    lines[k] = re.sub(r"0x0\b", "0x1", lines[k], count=1)
                    n += 1
                    break
        if n:
            write_lines(p, lines)
    print(f"[patch] setRecentsScreenshotEnabled(false) -> true  {n} 处")
    return n

def patch_surface_secure(files: list[Path]):
    """把 SurfaceView.setSecure(true) 的 invoke 行替换为 3 个 nop（保留共用 v3=1 的其余 flag）。"""
    n = 0
    for p in files:
        text = p.read_text(encoding="utf-8")
        if "Landroid/view/SurfaceView;->setSecure(Z)V" not in text:
            continue
        lines = text.splitlines(True)
        for i, line in enumerate(lines):
            if "Landroid/view/SurfaceView;->setSecure(Z)V" in line:
                indent = line[:len(line) - len(line.lstrip())]
                lines[i] = indent + "nop\n" + indent + "nop\n" + indent + "nop\n"
                n += 1
        write_lines(p, lines)
    print(f"[patch] SurfaceView.setSecure(true) -> 3×nop  {n} 处")
    return n

def patch_gate(files: list[Path]):
    """找到签名门禁 ᛶᲈᛸ(MainActivity, SharedPreferences, Boolean)V，首条指令改 return-void。"""
    n = 0
    for p in files:
        text = p.read_text(encoding="utf-8", errors="ignore")
        if ";Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V" not in text:
            continue
        lines = text.splitlines(True)
        for start, end in list(method_blocks(lines)):
            header = lines[start]
            if ";Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V" not in header:
                continue
            # first non-directive line after the method header is the first instruction
            for k in range(start + 1, end):
                st = lines[k].strip()
                if not st or st.startswith(".") or st.startswith("#") or st.startswith(":"):
                    continue
                lines[k] = "    return-void\n"
                n += 1
                print(f"[patch] gate method {header.strip()[:120]} ... -> first instruction return-void")
                break
        write_lines(p, lines)
    print(f"[patch] privacy_agreement 门禁 -> return-void  {n} 处")
    return n

# ---------- tool discovery ----------

def find_apktool(arg: str | None) -> Path:
    if arg:
        return Path(arg)
    w = ROOT / "tools" / "apktool_3.0.3.jar"
    if w.exists():
        return w
    raise SystemExit("找不到 apktool_3.0.3.jar，请用 --apktool 指定")

def find_build_tools(arg: str | None) -> Path:
    if arg:
        return Path(arg)
    cand = []
    for env in ("ANDROID_HOME", "ANDROID_SDK_ROOT"):
        v = os.environ.get(env)
        if v:
            cand += list((Path(v) / "build-tools").glob("*"))
    v = os.environ.get("LOCALAPPDATA")
    if v:
        cand += list((Path(v) / "Android" / "Sdk" / "build-tools").glob("*"))
    cand = [p for p in cand if (p / "apksigner.bat").exists() or (p / "apksigner").exists()]
    if cand:
        return sorted(cand)[-1]
    raise SystemExit("找不到 Android build-tools，请用 --build-tools 指定 (含 zipalign/apksigner)")


def main():
    ap = argparse.ArgumentParser(description="Dyyds 抖音 LSP 模块绿化器")
    ap.add_argument("input", type=str, help="原版 APK")
    ap.add_argument("-o", "--output", type=str, default=None, help="输出绿化 APK")
    ap.add_argument("--work", type=str, default=None, help="解包工作目录（默认 <output>.work）")
    ap.add_argument("--apktool", type=str, default=None)
    ap.add_argument("--build-tools", type=str, default=None)
    ap.add_argument("--keystore", type=str, default=None)
    ap.add_argument("--ks-pass", type=str, default="douyin-green-2026")
    ap.add_argument("--skip-build", action="store_true", help="只改 smali，不构建")
    args = ap.parse_args()

    inp = Path(args.input).resolve()
    if not inp.is_file():
        raise SystemExit(f"input not found: {inp}")
    out = Path(args.output).resolve() if args.output else inp.with_name(inp.stem + "-green.apk")
    work = Path(args.work).resolve() if args.work else out.with_suffix(out.suffix + ".work")
    apktool = find_apktool(args.apktool)

    print("input :", inp)
    print("sha256:", sha256_file(inp), "size:", inp.stat().st_size)
    if work.exists():
        shutil.rmtree(work)
    work.mkdir(parents=True, exist_ok=True)
    decoded = work / "decoded"
    shutil.copy2(inp, work / "input.apk")

    # 以 work 为 cwd 且全部用 ASCII 相对文件名：Windows 下 aapt2 的 argv 对中文路径会乱码。
    r = run(["java", "-Xmx2g", "-jar", str(apktool), "d", "-f", "input.apk", "-o", "decoded"],
            cwd=str(work))
    if r.returncode != 0:
        raise SystemExit("apktool d failed: %s" % r.returncode)

    files = all_smali_files(decoded)
    print("smali files:", len(files))

    counts = {
        "window_flags": patch_window_addflags(files),
        "recents": patch_recents_screenshot(files),
        "surface_secure": patch_surface_secure(files),
        "gate": patch_gate(files),
    }
    print("PATCH COUNTS:", counts)

    # 校验：这些规则必须命中；没命中说明版本变了，不能盲发
    for k, v in counts.items():
        if v < 1:
            raise SystemExit(f"补丁规则 {k} 未命中，目标版本可能变化，停止")
    if counts["window_flags"] != 2:
        print("WARN: window_flags hits=%d (expected 2 for 1223130608)" % counts["window_flags"])

    report = work / "PATCH_REPORT.txt"
    report.write_text("input\t%s\nsha256\t%s\nsize\t%d\n%s\n" % (
        inp, sha256_file(inp), inp.stat().st_size,
        "\n".join(f"{k}\t{v}" for k, v in counts.items())), encoding="utf-8")

    if args.skip_build:
        print("skip build. patched tree:", decoded)
        return

    r = run(["java", "-Xmx2g", "-jar", str(apktool), "b", "decoded", "-o", "unsigned.apk"],
            cwd=str(work))
    if r.returncode != 0:
        raise SystemExit("apktool b failed: %s" % r.returncode)

    bt = find_build_tools(args.build_tools)
    zipalign = bt / ("zipalign.exe" if os.name == "nt" else "zipalign")
    apksigner = bt / ("apksigner.bat" if os.name == "nt" else "apksigner")
    r = run([str(zipalign), "-p", "-f", "4", "unsigned.apk", "aligned.apk"], cwd=str(work))
    if r.returncode != 0:
        raise SystemExit("zipalign failed")

    ks = Path(args.keystore).resolve() if args.keystore else work / "green.keystore"
    if not ks.exists():
        keytool = shutil.which("keytool") or "keytool"
        run([keytool, "-genkeypair", "-keystore", str(ks), "-storetype", "PKCS12", "-alias", "green",
             "-keyalg", "RSA", "-keysize", "2048", "-validity", "3650",
             "-storepass", args.ks_pass, "-keypass", args.ks_pass,
             "-dname", "CN=green, O=lab, C=CN"])
    r = run([str(apksigner), "sign", "--ks", str(ks), "--ks-key-alias", "green",
             "--ks-pass", "pass:" + args.ks_pass, "--key-pass", "pass:" + args.ks_pass,
             "--v2-signing-enabled", "true", "--v3-signing-enabled", "true",
             "--out", "final_signed.apk", "aligned.apk"], cwd=str(work))
    if r.returncode != 0:
        raise SystemExit("apksigner sign failed")
    r = run([str(apksigner), "verify", "--verbose", "--print-certs", "final_signed.apk"], cwd=str(work))
    if r.returncode != 0:
        raise SystemExit("apksigner verify failed")
    shutil.copy2(work / "final_signed.apk", out)
    print("OUTPUT:", out)
    print("SHA256:", sha256_file(out), "SIZE:", out.stat().st_size)
    return 0

if __name__ == "__main__":
    sys.exit(main() or 0)
