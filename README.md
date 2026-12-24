# dyyds-douyin-lsp · 抖音 LSP 模块逆向与绿化

对 `1223130608-release.apk`（`com.ss.android.ugc.aweme.yyds`，Dyyds）的完整静态逆向：
截屏/投屏保护机制、使用前承诺门禁、全量反编译 Java 源码，以及可复现的绿化补丁和一键绿化器。

## 目录

| 路径 | 内容 |
|---|---|
| `REPORT.md` | 主报告：根因、方法/类/行号、5 处补丁、验证与限制 |
| `docs/subnotes/` | 各专项原始分析（01 截屏核心、02 隐藏区、03 水印、04 门禁、05 恶心扫描、06 反编译、07 补丁方案、08 APK 面） |
| `source/sources/` | JADX 1.5.7 全量反编译源码：4,522 个 .java，4,775/4,775 类可定位，489,373 行 |
| `green/green.py` | 一键绿化器（apktool 解包 → 5 条 smali 补丁 → 重建 → zipalign → v3 签名 → verify） |
| `dist/1223130608-release-green.apk` | 已构建的绿化成品（11,024,207 B） |
| `docs/verification/` | 构建后 dex 复验输出、apksigner verify、zipalign 输出 |

## 结论速览

- **截屏全黑 / 页面截不到**：`MainActivity.onCreate` 首部 `getWindow().addFlags(8192)`（`FLAG_SECURE`）；
  Android 13+ 还调 `setRecentsScreenshotEnabled(false)`；部分 Dialog 的 OnShow 监听器
  `yyds.ᛴᛸᛳᛵ.onShow` 也 `addFlags(8192)`。
- **设置区域那块隐藏、adb 投屏也看不到**：Android 12+ 的 `SurfaceControlViewHost` 路径把原
  `FrameLayout` 换成 `yyds.ᲀᲈᛸᛳ extends SurfaceView`，其构造器 `setSecure(true)`，把内容
  放进受保护 Surface 层。
- **单独打开模块 APK 截图全黑**：同一个 `MainActivity.onCreate` 的 `FLAG_SECURE`。
- **“我承诺不倒卖…”门禁**：`yyds.ᲈᛳᛷᛷ.ᛶᲈᛸ(MainActivity, SharedPreferences, Boolean)`。
  入口 `Lyyds/ᲈᲈᲁᲀ.run` case 13（onStart → i850→i872）；补丁在方法首条指令放 `return-void` 即可整段跳过。
- **抖音 ID 铺满设置页**：当前 classes.dex 未找到“铺满”绘制实现，**未坐实**（详见 `docs/subnotes/03_watermark.md`）。

## 绿化器用法

```powershell
# 需要 JDK 21、Android build-tools（zipalign.exe/apksigner.bat）、apktool_3.0.3.jar
python -X utf8 green\green.py "C:\Users\Lenovo\Downloads\AyuGram Desktop\1223130608-release.apk" `
  -o "dist\1223130608-release-green.apk" `
  --apktool "green\tools\apktool_3.0.3.jar" `
  --build-tools "$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
```

缺省会用 `green\tools\apktool_3.0.3.jar`；build-tools 默认从 ANDROID_HOME 或
`%LOCALAPPDATA%\Android\Sdk\build-tools\*` 找最新。首次运行若无 `green.keystore` 会自动
`keytool` 生成（PKCS12，alias green，口令 `douyin-green-2026`）。

### 直接用法（成品已在这）

`dist/1223130608-release-green.apk`

- SHA-256：`84F1F7533B03E0AECBD3B97741990A608A12253EEB3FD4F7CB88D9908EFBC3A5`
- 11,024,207 bytes；apksigner v3 已通过（证书 DN `CN=green, O=lab, C=CN`，证书 SHA-256 `976c728b26699f4109f01403e588707e3b1fe004862bb01ba40db3ea729a00d2`）
- 原包 SHA-256：`65acda27f611b49779235f39abaeae5805d2ab9c0c1d887abc06367298a5496c`（10,874,411 B）
- 原始 `classes.dex` SHA-256：`e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`

## 验证边界

全部分析为静态：本机 `adb devices` 为空，**没有 Android 设备可安装实测**。已完成的验证是
构建后的 classes.dex 反向复核（`verify.txt`：addFlags 23 → 原 2 处 0x2000 清零、
setSecure TOTAL 0、setRecentsScreenshotEnabled 1 处变 true、gate 首条 return-void）、
zipalign -c 通过、apksigner verify v3 true。
