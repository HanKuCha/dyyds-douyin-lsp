# green — Dyyds 抖音 LSP 模块绿化器

本目录提供两代构建脚本。新版本用户请直接用 **`green_v12.py`**（含抖音内免激活补丁，无需 apktool 重打包）。

## 推荐：green_v12.py（V12 免激活二进制绿化器）

对原始包 `1223130608-release.apk`（`com.ss.android.ugc.aweme.yyds`）做纯二进制等宽补丁（DEX 8 项 + `libnative.so` 免激活 3 处 + 反截屏/自检 21 处），然后 `zipalign` + `apksigner` v2/v3 签名。

### 依赖

- Python 3.10+
- JDK（`java`、`keytool` 在 PATH）
- Android SDK build-tools（含 `zipalign.exe` 与 `lib/apksigner.jar`），通过 `--bt` 指定或设置 `ANDROID_HOME` 自动探测最新版本。
- **无需 apktool**，不经过 smali 重汇编，保持原 DEX 所有方法偏移、try/catch 与 switch 表不变。

### 用法

```powershell
python -X utf8 green_v12.py "C:\path\to\1223130608-release.apk" `
  -o "1223130608-release-green-v12.apk" `
  --bt "$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
```

### 参数

- 第 1 个位置参数：原始模块 APK 路径
- `-o/--output`：输出 APK 路径（默认 `1223130608-release-green-v12.apk`）
- `--keystore`：签名 keystore 路径（默认脚本同目录 `green.keystore`，不存在则用 keytool 自动生成）
- `--ks-pass`：keystore 密码（默认 `douyin-green-2026`）
- `--alias`：key alias（默认 `green`）
- `--key-pass`：key 密码（默认 `douyin-green-2026`）
- `--bt`：build-tools 目录

### 签名一致性与覆盖安装

仓库 `dist/1223130608-release-green-v12.apk` 成品使用固定 keystore 签名，其证书 SHA-256 为：
`976c728b26699f4109f01403e588707e3b1fe004862bb01ba40db3ea729a00d2`（DN `CN=green, O=lab, C=CN`）。

- 本仓库默认不把私钥 `green.keystore` 提交进 git；自己本地首次运行 `green_v12.py` 会自动生成新 keystore，之后你本地重复运行产物签名保持一致。
- 如果你要与仓库成品同证书（以便互相覆盖安装），可使用相同密码/别名自行生成同名证书导入，或直接从 Releases 下载签名好的成品 APK。

### 安全断言

脚本内置精确命中检查：DEX 的 8 项补丁命中数必须精确等于 `2,1,1,1,1,1,1,1`；SO 的关键位置原字节必须等于 `f803002a` 和 `e80240f9`。如果输入不是精确的原版 `1223130608` 包，脚本直接报错退出，不会产出半坏包。

## 留档：green.py（早期 V1/V2 apktool 版）

旧版仅包含 Java 弹窗/ FLAG_SECURE 层面补丁，**不能**让全新安装的修改版在抖音里生效（缺少 native 协议凭据，见 `docs/V12_NO_ACTIVATION.md`），仅留作静态分析对照。如需运行它，参考原用法：

```powershell
python -X utf8 green.py "input.apk" -o "out.apk" --apktool "tools\apktool_3.0.3.jar" --build-tools "$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
```
