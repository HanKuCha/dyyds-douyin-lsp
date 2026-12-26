# dyyds-douyin-lsp · 抖音 LSP 模块逆向与免激活绿化（V12）

针对 `1223130608-release.apk`（包名 `com.ss.android.ugc.aweme.yyds`，应用内名称 Dyyds，版本 `261223130608` / code `127`，适配抖音 `41.7.0` / `41709900`）的逆向分析与绿化补丁合集。

当前主推 **V12 免激活绿化版**：解决抖音内模块设置页截不到 / adb 投屏不可见、单独打开模块 APK 截图全黑、设置页顶部拼接抖音号等问题，并且**免激活——不需要先装原版手动打“我承诺”协议、不需要核心破解覆盖安装，全新安装后在 LSPosed 勾选启用即可直接生效**（已在真机纯净环境实测验证）。

## 直接下载与安装（V12 免激活版）

- 仓库内成品：[`dist/1223130608-release-green-v12.apk`](dist/1223130608-release-green-v12.apk)
  - 大小：`10,898,987` 字节
  - SHA-256：`f02864aed1074eba5d52321e86f0129273e91c37eeda86a7c9c6ad79b7b4bba6`
  - 签名证书 SHA-256：`976c728b26699f4109f01403e588707e3b1fe004862bb01ba40db3ea729a00d2`（DN `CN=green, O=lab, C=CN`，与此前发布的绿化版同证书）
- Release 附件（含同版本 APK 与字符串全解密源码压缩包 `source_decoded.zip`）：见仓库 [Releases](../../releases) 的 `v12-noactivation`。

### 安装步骤与注意事项

1. **签名冲突判断**：
   - 若手机上当前装的是**官方原版**（或签名不同的第三方修改版）：必须先卸载原版，再安装本 V12 包（签名不同不能直接覆盖）。
   - 若手机上已经装过本仓库早期绿化版 / V10 / V12（同一 `CN=green` 证书）：可直接覆盖安装，也可卸载重装。
2. **LSPosed 配置**：
   - 打开 LSPosed → 模块 → 找到 **Dyyds**（`com.ss.android.ugc.aweme.yyds`），打开启用开关。
   - 作用域**只勾选「抖音」（`com.ss.android.ugc.aweme`）**。
   - 注意：**卸载重装 App 后，LSPosed 会清除该包名原有的启用状态与作用域记录**，所以卸载重装后务必回 LSPosed 重新打开开关并勾选抖音。
3. **启动抖音**：在系统「最近任务」里划掉抖音（或设置里强制停止抖音），重新打开抖音即可。不需要打开模块 App 点承诺、不需要核心破解。
4. ColorOS / OPLUS 用户若用 `adb install` 遇到 `-99` 或长时间挂起（系统包安装器弹窗超时自动取消 `OPLUS_ADB_INSTALL_CANCEL`），可直接把 APK 放进手机 `Download` 目录，在「文件管理」里点击安装；或用 root 执行 `pm install -r -g /data/local/tmp/<apk>`。

## 真机实测证据（V12 纯净全新安装）

测试环境：ColorOS + LSPosed 2.2.3 (`7982`)，目标抖音 `41.7.0`（`41709900`）。测试前执行了卸载模块包、清空 LSPosed `module_configs` 中该模块全部配置（实测确认配置行数为 **0**），随后安装 V12、勾选启用与抖音作用域，**全程未安装官方原版、未打开模块 App 同意协议、未写入任何凭据**。

- 模块主页显示 `已激活 · LSPosed 2.2.3 [7982]`、抖音 `已适配 41.7.0 / 41709900`，**单独打开截图完整、不黑屏、无承诺弹窗**。
- 抖音主进程正常存活不崩溃，LSPosed 模块日志出现业务 Hook 装载记录（如 `视频原画预渲染读取入口已安装`），抖音视频文案下方实际渲染出模块注入的彩色 `发布时间 / 发布地` 文本，**无「未同意使用协议」「协议凭据为空」报错**。

| 模块单独打开（已激活、不黑屏、无承诺框） | 抖音内功能生效（注入发布时间/IP 属地） |
|---|---|
| ![模块主页实测](docs/screenshots/01_module_standalone_v12.png) | ![抖音生效实测](docs/screenshots/02_douyin_main_v12.png) |

## 为什么旧版修改版必须「先装原版打一遍承诺再核心破解覆盖」才生效？

详细逆向链路与补丁原理见 [`docs/V12_NO_ACTIVATION.md`](docs/V12_NO_ACTIVATION.md)。简述：

1. 旧绿化只跳过了 **Java 层**的承诺弹窗（`MainActivity` 里的 `ᛶᲈᛸ`），这只影响你打开模块 App 时看不看到弹窗。
2. 但**抖音进程内**的模块加载走的是 native 初始化入口：先 RPC 调用 native 方法（`nativeInit`）做初始化检查，返回 `success(...)` 才会 Hook `AwemeHostApplication.attachBaseContext` 去加载真正的业务 DEX。
3. 该 native 检查会读取远程配置组 `xy`（LSPosed `RemotePreferences`）里的两项数据：
   - 布尔值 `privacy_agreement`（是否同意协议，原版同意时写入，`0x9a7ec800` = 2,600,000,000 ms 约 30 天有效期）；
   - 字符串 `privacy_agreement_sec`（协议凭据，Base64 样式 64 字符字符串）。缺它时报「协议凭据为空，已停止本次初始化」；内容无效时报「协议凭据无效，已停止本次初始化」，随后中止本次初始化，业务 Hook 全部不加载。
4. 原版点「朕同意」时会在 native 里同时写入 `privacy_agreement=true` 和 `privacy_agreement_sec=<凭据>` 并持久化到 LSPosed 配置库。所以旧版绿化只要重新卸载、清掉配置或换签名环境，没有这份 native 凭据就会失效。
5. **V12 的处理**：在 `libnative.so` 内直接强制 `privacy_agreement` 读取结果恒为 `true`，并把 `privacy_agreement_sec` 的读取点改跳转到一段死代码 cave 里的 32 字节桩代码，现场调用 JNI `NewStringUTF` 返回原版内置的 64 字符协议凭据。因此全新安装、零配置即可通过 native 门禁。

## V12 包含的全部补丁

### DEX 二进制等宽补丁（8 项，不改任何偏移/try-catch/跳转表）

| 补丁项 | 命中数 | 作用 |
|---|---:|---|
| `win_addFlags_2000` | 2 | `Window.addFlags(0x2000)` 参数改为 `0`（去掉 `FLAG_SECURE`，解决截屏黑屏与投屏黑屏，含 `MainActivity` 与弹窗 `OnShow`） |
| `recents_0_to_1` | 1 | `setRecentsScreenshotEnabled(false)` 改为 `true`（最近任务缩略图不再禁止截图） |
| `surfaceview_secure_nop` | 1 | `SurfaceView.setSecure(true)` 调用 NOP 掉（解决 Android 12+ `SurfaceControlViewHost` 设置区域隐藏、投屏看不到） |
| `overlay_flag_secure_clear` | 1 | 悬浮窗/覆盖层路径 `0x2000` flag 清零 |
| `java_gate_return` | 1 | `yyds.ᲈᛳᛷᛷ.ᛶᲈᛸ(...)`（Java 承诺门禁弹窗）首条指令改为 `return-void` |
| `title_prefix_seed` / `title_uid_concat_nop` | 各 1 | 去掉模块设置标题拼接抖音号（`"模块设置-抖音号"` → `"模块设置"`） |
| `remote_uninstall_return` | 1 | `yyds.ᲈᛳᛷᛷ.ᛲᲀᛳᛶ`（远程禁用/卸载本模块动作）首条改为 `return-void` |

### lib/arm64-v8a/libnative.so 补丁

- **证书/完整性自检**：文件偏移 `0x23158c`（`bl` 自检函数）与 `0x3ed108`（`cset w0, eq`）均改为 `mov w0, #1`，使重签名包通过 native 自检。
- **19 个反截屏/隐藏/图层保护 JNI 桥入口**：改为 `mov w0, #0; ret`（日志方法保留不动）。
- **V12 免激活 3 处补丁**：见上节与 `docs/V12_NO_ACTIVATION.md`（精确文件偏移、机器码、死代码 cave 不可达性验证方法均在文档与脚本中给出）。

## 一键构建脚本

当前推荐使用纯二进制等宽补丁版 [`green/green_v12.py`](green/green_v12.py)（无需 apktool 重打包，速度快、不改变方法偏移；产物与真机实测通过的 APK 使用同一 `green.keystore` 时字节完全相同）：

```powershell
python -X utf8 green\green_v12.py "C:\path\to\1223130608-release.apk" `
  -o "dist\1223130608-release-green-v12.apk" `
  --bt "$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
```

参数与细节见 [`green/README.md`](green/README.md)。旧版基于 apktool 的 5 规则绿化器仍保留在 `green/green.py`（仅去弹窗与部分 FLAG_SECURE，**不含抖音内 native 免激活**，仅作对照留档）。

## 仓库目录导航

| 路径 | 内容 |
|---|---|
| `dist/1223130608-release-green-v12.apk` | **V12 免激活绿化成品**（推荐直接使用） |
| `green/green_v12.py` | V12 一键构建脚本（二进制等宽改 DEX + SO + zipalign + v2/v3 签名） |
| `docs/V12_NO_ACTIVATION.md` | **免激活根因与 native 补丁原理专篇** |
| `docs/FEATURE_CATALOG.md` | **完整功能清单**（14 个业务章节、571 项宿主符号目标键、228 个配置项说明） |
| `docs/config_registry.json` / `docs/hooks_catalog.json` | 228 项配置注册表 / 106 条 Hook 目录（结构化 JSON） |
| `docs/ARCHITECTURE.md` / `docs/SOURCE_READING_GUIDE.md` | 整体架构分析与源码阅读指南（类名语义、模块划分、Hook 链） |
| `docs/DEOBF_MAPPING.md` / `docs/deobf_mapping.json` | 混淆类/成员语义映射表与机器可读映射 JSON |
| `docs/native/JNI_ANTI_SCREENSHOT.md` / `docs/native/NATIVE_AND_DEX2C.md` | `libnative.so` 反截屏 JNI 桥逐一反汇编解析、1,255 个 Dex2C/native 方法映射与说明 |
| `docs/native/NATIVE_METHODS_MAP.json` / `docs/native/disasm/` | native 方法地址映射 JSON 与 20 个核心 JNI 桥完整反汇编 |
| `source_decoded/sources/` | **字符串全解密后的 JADX 反编译源码（仅供逆向阅读与补丁定位，不是可直接 Gradle 编译的工程）**（4,522 个 `.java`，约 26.5 MiB；无 `build.gradle` / `AndroidManifest.xml` / `res`，含约 43 处 `Method not decompiled` 及 1,205 个仅有声明的 `native` 方法，真正实现位于未开源的 `libnative.so` 机器码中。要在其基础上改功能请走 `green/green_v12.py` 二进制/smali 补丁路线，或参考 `docs/FEATURE_CATALOG.md` 的 571 个宿主定位键用 libxposed API 自行重写） |
| `source/sources/` | 早期未解字符串版 JADX 源码（4,522 个 `.java`，留档对照） |
| `REPORT.md` / `docs/subnotes/` | 早期静态逆向报告与 8 篇专项笔记（历史文档，部分结论已被真机实测与新报告更新） |
| `SHA256SUMS.txt` | 关键交付物 SHA-256 清单 |

## 已适配抖音版本与边界

- 脚本严格匹配原版包号 `1223130608`（`versionName=261223130608`、`versionCode=127`、模块自报 `code = 127 name = 261223130608`）；DEX 补丁与 SO 原字节断言任一不符即拒绝出包。
- 真机验证宿主为抖音 `41.7.0 (41709900)`。模块界面显示同时列出已适配版本 `41800006`、`41709900`、`41700300`；其他版本抖音未在本机逐一实测。
- 模块作者保留的「定时退出 / 空闲退出」等用户主动设置的定时功能未做误删。
