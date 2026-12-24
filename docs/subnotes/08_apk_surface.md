# 08 · APK surface（入口与元数据）

分析对象：`C:\Users\Lenovo\Downloads\AyuGram Desktop\1223130608-release.apk`

- 文件大小：10,874,411 字节（10.37 MiB）
- SHA-256：`65acda27f611b49779235f39abaeae5805d2ab9c0c1d887abc06367298a5496c`
- ZIP：701 个条目；`classes.dex` 6,692,300 字节（SHA-256 `e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`），`AndroidManifest.xml` 9,144 字节（SHA-256 `6cb8aec25c4bcaca3a4052f0d87605e080b32f6dd307b58cb89b136518d0e16b`）
- 工作区里的 `AndroidManifest.xml`、`classes.dex` 与 APK 内同名条目的字节一致。

## 1. 包名、应用名、SDK 与构建元数据

| 字段 | 值 |
|---|---:|
| package | `com.ss.android.ugc.aweme.yyds` |
| 应用名（android:label） | `Dyyds`（@string/app_name） |
| 应用描述（android:description） | `免费模块，请勿在国内平台传播`（@string/app_description） |
| versionCode | `127` |
| versionName | `261223130608` |
| minSdkVersion | `30` |
| targetSdkVersion | `37` |
| compileSdkVersion | `37`（compileSdkVersionCodename `17`） |
| platformBuildVersionCode / Name | `37` / `17` |

- `android:name` = `com.ss.android.ugc.awemes.MainApp`；theme `@style/Theme.Xp_demo`；icon/roundIcon `@drawable/logo`；fullBackupContent `@xml/backup_rules`；dataExtractionRules `@xml/data_extraction_rules`；appComponentFactory `androidx.core.app.CoreComponentFactory`。
- 其他 application 属性：`allowBackup=true`、`supportsRtl=true`、`extractNativeLibs=false`、`requestLegacyExternalStorage=true`；无 `android:debuggable`（默认 false）。
- application 下 `<meta-data android:name="allowUpload" android:value="false"/>`。
- 构建元数据：`META-INF/com/android/build/gradle/app-metadata.properties` → `appMetadataVersion=1.1`、`androidGradlePluginVersion=9.5.3`；`META-INF/version-control-info.textproto` → `system: GIT`, `local_root_path: "$PROJECT_DIR"`, `revision: "1b0361cf0b33502862e0e6f3b9499174d36fee14"`；`assets/jni-transport-release-id.bin` 20 字节，头 5 字节 `DYRI{`。
- `<queries>` 8 个包：`com.ss.android.ugc.aweme`、`com.ss.android.ugc.aweme.mobile`、`com.ss.android.ugc.aweme.lite`、`com.ss.android.spark`、`com.ss.android.yumme.video`、`com.ss.android.ugc.live`、`com.ss.android.ugc.aweme.hubble`、`my.maya.android`。

## 2. 权限全列

`<uses-permission>` 共 4 条（按 Manifest 顺序）：

1. `android.permission.POST_NOTIFICATIONS`
2. `com.android.permission.GET_INSTALLED_APPS`
3. `com.ss.android.ugc.aweme.yyds.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
4. `android.permission.INTERNET`

自声明 `<permission>` 1 条：`com.ss.android.ugc.aweme.yyds.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`，`android:protectionLevel="signature"`（原始值 `0x00000002`），并由上面第 3 条自行使用。

另有 `<uses-library>`：`androidx.window.extensions`、`androidx.window.sidecar`（均 `required=false`）。

## 3. META-INF/xposed 原文

`META-INF/xposed/module.prop`（76 字节，LF 结尾）：

```text
minApiVersion=102
targetApiVersion=102
staticScope=true
autoHotReload=false
```

`META-INF/xposed/java_init.list`（37 字节，LF 结尾）：

```text
com.ss.android.ugc.awemes.ModuleMain
```

`META-INF/xposed/scope.list`（206 字节，无结尾换行）：

```text
com.ss.android.ugc.aweme
com.ss.android.ugc.aweme.mobile
com.ss.android.ugc.aweme.lite
com.ss.android.spark
com.ss.android.yumme.video
com.ss.android.ugc.live
com.ss.android.ugc.aweme.hubble
my.maya.android
```

这是 LibXposed（`io.github.libxposed.api`）的模块描述：`minApiVersion` / `targetApiVersion` 都为 `102`；`staticScope=true` 表示作用域取 `scope.list`；`autoHotReload=false`。

`assets/versions.json`（658 字节，适配版本 `updateVersionCode` 列表）：

| 包名 | updateVersionCode |
|---|---:|
| com.ss.android.spark | 41409900 |
| com.ss.android.ugc.aweme | 41700300, 41709900, 41800006 |
| com.ss.android.ugc.aweme.hubble | 41709900 |
| com.ss.android.ugc.aweme.lite | 41709900 |
| com.ss.android.ugc.aweme.mobile | 41409900 |
| com.ss.android.ugc.live | 41709900 |
| com.ss.android.yumme.video | 41709900 |
| my.maya.android | 41709900 |

UI 里的模块版本文案是 `模块版本  261223130608`（即 versionName）。没有单独的 `1.0.x` 之类模块版本声明。

## 4. 全部组件与导出状态

| 类型 | 名称 | exported | 其他声明 / intent-filter |
|---|---|---:|---|
| Activity | `com.ss.android.ugc.awemes.MainActivity` | true | filter: `android.intent.action.MAIN` + category `de.robv.android.xposed.category.MODULE_SETTINGS`（无 LAUNCHER） |
| activity-alias | `com.ss.android.ugc.awemes.Home` | true | enabled=true；targetActivity=`com.ss.android.ugc.awemes.MainActivity`；label=@string/app_name；filter: MAIN + `android.intent.category.LAUNCHER` |
| Service | `androidx.room.MultiInstanceInvalidationService` | false | directBootAware=true |
| Receiver | `androidx.profileinstaller.ProfileInstallReceiver` | true | enabled=true；directBootAware=false；permission=`android.permission.DUMP`；4 个 filter action：`androidx.profileinstaller.action.INSTALL_PROFILE`、`SKIP_FILE`、`SAVE_PROFILE`、`BENCHMARK_OPERATION` |
| Provider | `androidx.startup.InitializationProvider` | false | authorities=`com.ss.android.ugc.aweme.yyds.androidx-startup`；4 个 meta-data initializer：`androidx.emoji2.text.EmojiCompatInitializer`、`androidx.lifecycle.ProcessLifecycleInitializer`、`okhttp3.internal.platform.PlatformInitializer`、`androidx.profileinstaller.ProfileInstallerInitializer`（value 均为 `androidx.startup`） |
| Provider | `io.github.libxposed.service.XposedProvider` | true | authorities=`com.ss.android.ugc.aweme.yyds.XposedService` |

以上即 application 下声明的全部 Activity/Service/Receiver/Provider（含 activity-alias）。`APK.get_main_activity()` 返回的是 `com.ss.android.ugc.awemes.Home`（alias）。

## 5. 主要入口类与调用关系

- `com.ss.android.ugc.awemes.MainApp`（Manifest 的 `android:name`，extends `Application`）：`<init>` → `System.loadLibrary("native")`；`onCreate` → `Lyyds/ᛷᛳᛲᛴ;->ᛶᛴᛵᲁ(Lcom/ss/android/ugc/awemes/MainApp;)V`。
- `com.ss.android.ugc.awemes.MainActivity`（public final，extends `android.app.Activity`，implements `Lyyds/ᛵᲈᲀᛷ`）：设置页，`onCreate` 927 条指令，文案有 `模块概览`、`模块版本  261223130608`。
- `com.ss.android.ugc.awemes.ModuleMain`（public final）→ `com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper` → `io.github.libxposed.api.XposedModule`，来自 `java_init.list`，是 LibXposed API 102 的模块入口：
  - `public final void onModuleLoaded(Lio/github/libxposed/api/XposedModuleInterface$ModuleLoadedParam;)V`（ModuleMainWrapper）：new `Lyyds/ᛶᛵᲇᛳ` 包装 param 后调用 `this.ᛶᛴᛵᲁ(Lyyds/ᛶᛵᲇᛳ;)V`（ModuleMain 的 public final override）。
  - `public void onPackageLoaded(Lio/github/libxposed/api/XposedModuleInterface$PackageLoadedParam;)V`：new `Lyyds/ᛳᛳᲁᛲ` 包装 param 后调用 `this.ᲈᛵᲇᛶ(Lyyds/ᛳᛳᲁᛲ;)V`（ModuleMain 的 public final override）。
  - `public native byte[] e(byte[])`（ModuleMain 与 ModuleMainWrapper 均声明）；ModuleMainWrapper 构造函数还 `System.loadLibrary("mmkv")`。
  - `ModuleMain.ᲈᛵᲇᛶ` 的过滤：`getPackageName()` 等于 `com.miui.contentcatcher` 直接 return；否则要求 `isFirstPackage()==true` 且 `Process.isIsolated()==false`，之后缓存 processName/frameworkName/ApplicationInfo/ClassLoader，最后 `Lyyds/ᛱᛲᲈᛵ.ᛲᛲᛸᲈ` → `Lyyds/ᛳᛲᛴᲀ->ᲇᛵᲀᛷ()V` 进入混淆的 hook 框架（`Lyyds/ᛱᛲᲈᛵ` extends `Lyyds/ᛳᛲᛴᲀ`）。
  - `io.github.libxposed.service.XposedProvider` 是 LibXposed service 侧的 exported ContentProvider（authority 见上）。

一句话链路：`java_init.list` → `ModuleMain` → `ModuleMainWrapper`（`io.github.libxposed.api.XposedModule`）→ `onModuleLoaded` 记上下文 → `onPackageLoaded` 过滤目标进程 → `Lyyds/ᛱᛲᲈᛵ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ()` 进入 hook 逻辑；另一条独立链是 `MainApp.onCreate` → `Lyyds/ᛷᛳᛲᛴ.ᛶᛴᛵᲁ(MainApp)`。

## 6. 签名信息

`apksigner` 36.0.0 `verify --verbose --print-certs`：**Verifies**。

- 方案：v1 `false`、v2 `false`、v3 `true`、v3.1 `false`、v4 `false`、SourceStamp `false`；签名者 1 个（无 META-INF 的 .SF/.RSA → 只有 v3 APK Signing Block）。
- 证书 DN：`CN=八阿哥, OU=免费模块, O=请勿倒卖, C=CN`（自签）
- 证书 SHA-256：`f70954f4f440e7451e7317921cd066ef6de9d8774b5c545f073edbe174b66c9f`
- 证书 SHA-1：`5e5e2daae1576cc5edb8579e602657540a45a877`；MD5：`3bae8dd1ff14a3053db8e454d48b377c`
- 公钥算法：RSA 2048（SHA256withRSA / rsassa_pkcs1v15）
- 公钥 SHA-256：`7615c63dfff66d18b0968b2781f5cb0de710a0c50347e640ad0173b7be1567e0`；SHA-1：`31a436fe5dc22159ab883b301448f8500d89c5e2`；MD5：`67c23af743e9c7df1845317f5da2053a`
- 有效期：notBefore `2025-09-23 12:48:37+00:00`，notAfter `2275-07-25 12:48:37+00:00`
- 证书序列号：`0x22237471`

## 7. 从文件名能推出什么

`1223130608` 正好是 versionName `261223130608` 的后 10 位（去掉前两位 `26`）。它可能是 `12-23 13:06:08` 的日期式编码，但包内没有可佐证的构建时间，不能确认；`release` 也只是文件名的一部分（Manifest 未设 `debuggable`，默认 false）。除此之外，从文件名推不出包名、签名或适配版本。
