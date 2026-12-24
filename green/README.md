# green.py — Dyyds 抖音 LSP 模块一键绿化器

对 `com.ss.android.ugc.aweme.yyds`（Dyyds）的 APK 做 5 条确定性 smali 补丁并重新签名。

## 用法

```powershell
python -X utf8 green.py "C:\Users\Lenovo\Downloads\AyuGram Desktop\1223130608-release.apk" `
  -o "1223130608-release-green.apk" `
  --apktool "tools\apktool_3.0.3.jar" `
  --build-tools "$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
```

参数：

- 第 1 个位置参数：原版 APK
- `-o/--output`：输出 APK（默认 `<input>-green.apk`）
- `--work`：解包工作目录（默认 `<output>.work`）
- `--apktool`：apktool_3.0.3.jar 路径（默认 `green/tools/apktool_3.0.3.jar`）
- `--build-tools`：build-tools 目录，需有 `zipalign.exe`、`apksigner.bat`（Windows；Linux 对应无后缀）
- `--keystore`：签名 keystore（默认 `<work>/green.keystore`，不存在就 keytool 生成；口令 `douyin-green-2026`）
- `--skip-build`：只解包 + 改 smali，不构建

## 规则（每版本必须命中才继续）

| key | 命中数（1223130608） | 位置 |
|---|---:|---|
| `window_flags` | 2 | `MainActivity.onCreate` 的 `Window.addFlags(0x2000)`；`yyds.ᛴᛸᛳᛵ.onShow` 的同款 |
| `recents` | 1 | `yyds.ᛴᛴᛷᛸ.ᛵᛷᛶ` 的 `const/4 v0, 0x0` → 0x1 |
| `surface_secure` | 1 | `yyds.ᲀᲈᛸᛳ.<init>` 的 `SurfaceView.setSecure(Z)V` → 3×nop |
| `gate` | 1 | `yyds.ᲈᛳᛷᛷ.ᛶᲈᛸ` 首条 `move-object/from16` → `return-void` |

任一规则 `counts[k] < 1` 立即 `SystemExit("补丁规则 ... 未命中")`，不会出包。目标新版本模块改了实现时，
先按 `REPORT.md` 的定位方法重新找点，再增/改规则。

## 它做了什么（实现细节）

1. `java -Xmx2g -jar apktool_3.0.3.jar d -f input.apk -o decoded`。**Windows 中文路径坑**：aapt2 的 argv 在非 UTF-8 页下把中文路径读成乱码 → `failed to open directory ... (2)`。所以脚本把 `input.apk` 复制到 work、所有子进程 `cwd=work` 且参数是 ASCII 相对文件名（`decoded`、`unsigned.apk`、`aligned.apk`、`final_signed.apk`）。不要改成绝对中文路径。
2. 对 `decoded/smali*` 下 4,775 个 smali 用 regex 逐条改，写 `PATCH_REPORT.txt`（计数）。
3. `apktool b decoded -o unsigned.apk` → `zipalign -p -f 4 unsigned.apk aligned.apk` → `apksigner sign --v2-signing-enabled true --v3-signing-enabled true --out final_signed.apk aligned.apk` → `apksigner verify --verbose --print-certs final_signed.apk` → 拷到 `--output`。
4. 退出码 0 = 全流程成功；打印成品的 SHA256/SIZE。

## 验证过的

- 在 work 为中文路径 `...\攻击\work\douyin_lsp\green_tool\test_work` 下跑通（exit 0），
  产出 `test_out.apk` 11,024,207 B，sha256 `0b162bd500fce22875728449f40e1d57e3def074400cdb7d4ec578a8ead8a8c5`。
- 对其 classes.dex 跑 `verify_patched.py`：`classes.dex bytes 6692280 sha256 56e8d50f...ee51`、`classes 4775`、`TOTAL addFlags 23`、`TOTAL setSecure 0`、`TOTAL setRecentsScreenshotEnabled 1`、gate 首条 return-void。
- 手工构建的 `dist/1223130608-release-green.apk` 是同一组补丁，SHA-256 `84F1F7...C3A5`。
- 限制：没有 Android 设备（adb devices 空），未做真机安装实测。
