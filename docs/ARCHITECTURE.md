# 抖音 LSP 模块（`com.ss.android.ugc.aweme.yyds`）架构与运行链路

> 适用代码树：`source_decoded/sources/`（字符串已部分解密回 `const-string` 的 Java 反编译源码）与 `apktool_out/smali/`（完整 Dalvik 字节码，含全部 `<clinit>` 与 `native` 声明）。
> 配套映射文件：同目录 `deobf_mapping.json` 与 `DEOBF_MAPPING.md`（下文优先写英文别名，括号内给出混淆类名）。
> 重要前提：本模块大量核心方法已被 **Dex2C** 转成 native 方法（`yyds` 包下共 340 个类包含 1,127 个 `native` 方法），Java 源码里只剩空壳声明和 `<clinit>` 中的 `Lcom/android/NativeUtil;->classesInit0(I)V` 初始化调用。因此“读 Java 源码 + 查 smali + 查 native 字符串/地址”三者缺一不可。

---

## 1. APK 结构：两个身份共存

模块 APK 自身包名为 `com.ss.android.ugc.aweme.yyds`（注意模块自己的类包名是 `com.ss.android.ugc.awemes`，**比抖音宿主 `com.ss.android.ugc.aweme` 多一个 `s`**）。基础信息：应用名 `Dyyds`，versionName `261223130608`，versionCode `127`，minSdk 30 / targetSdk 37，描述 `免费模块，请勿在国内平台传播`。框架接口为 **LibXposed API 102**（`META-INF/xposed/module.prop`：`minApiVersion=102`、`targetApiVersion=102`、`staticScope=true`、`autoHotReload=false`）。

### 1.1 身份 A：独立安装的模块管理 App

在 `AndroidManifest.xml` 中声明了完整的 Application、Activity 与 Provider：

- **Application**：`com.ss.android.ugc.awemes.MainApp`（source_decoded/sources/com/ss/android/ugc/awemes/MainApp.java）。
  - `<init>` 加载 `System.loadLibrary("native")`。
  - `onCreate` 调用 `yyds.ᛷᛳᛲᛴ`（`ᛷᛳᛲᛴ`，日志 tag `XposedServiceHelper`）的 `ᛶᛴᛵᲁ(this)` 绑定 LibXposed `XposedService`。
- **主 Activity**：`com.ss.android.ugc.awemes.MainActivity`（`source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java`）。
  - `intent-filter`：`android.intent.action.MAIN` + `de.robv.android.xposed.category.MODULE_SETTINGS`（供 LSPosed 等框架的“模块设置”按钮拉起，本身不带 LAUNCHER）。
- **桌面图标别名 `activity-alias`**：`com.ss.android.ugc.awemes.Home`，含 `MAIN` + `LAUNCHER` 指向 `MainActivity`。设置页里的“隐藏桌面图标”开关正是通过启停这个 alias 实现的。
- **Provider**：`io.github.libxposed.service.XposedProvider`，`exported=true`，`authorities = com.ss.android.ugc.aweme.yyds.XposedService`。它是 LibXposed 服务发现/跨进程调用桥梁（门禁重置、任务投递也会经它的 `call()` 中转）。
- **本地数据库**：Room 数据库 `WardDatabase` / `WardDatabase_Impl`（`com.ss.android.ugc.awemes` 包下，含 `androidx.room.MultiInstanceInvalidationService` 多进程失效广播），核心表为 `ward_items`，存储“插眼”（书签标记）数据（`awemeId`、`cid`、`category` 等字段）。
- **作用域与适配声明**：
  - `META-INF/xposed/java_init.list`：`com.ss.android.ugc.awemes.ModuleMain`。
  - `META-INF/xposed/scope.list`：8 个目标包（`com.ss.android.ugc.aweme`、`com.ss.android.ugc.aweme.mobile`、`com.ss.android.ugc.aweme.lite`、`com.ss.android.spark`、`com.ss.android.yumme.video`、`com.ss.android.ugc.live`、`com.ss.android.ugc.aweme.hubble`、`my.maya.android`）。
  - `assets/versions.json`：适配宿主的 `updateVersionCode` 列表（`41409900`、`41700300`、`41709900`、`41800006`）。
  - 原始签名为 v3-only，证书 DN `CN=八阿哥, OU=免费模块, O=请勿倒卖, C=CN`，SHA-256 `f70954f4f440e7451e7317921cd066ef6de9d8774b5c545f073edbe174b66c9f`。

### 1.2 身份 B：注入抖音进程的 Xposed 模块

- 框架按 `java_init.list` 反射实例化 `com.ss.android.ugc.awemes.ModuleMain`（`source_decoded/sources/com/ss/android/ugc/awemes/ModuleMain.java`）。
- 继承关系：`ModuleMain` -> `com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper`（`source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java`）-> `io.github.libxposed.api.XposedModule`。
- 注入到抖音后，模块不再以独立 App 窗口为主，而是：
  1. 在抖音各目标进程里安装数十个功能 Hook（首页、底栏、评论区、私信、直播、弹幕、下载、插眼等）；
  2. 在抖音内弹出“模块设置”对话框（`yyds.ᛴᛳᛳᛵ`，标题原逻辑为 `"模块设置-" + getCurUserId()`）作为全量开关面板；
  3. 通过 `XposedService` / `XposedProvider` 与独立 App 通信、共享远程偏好配置。

---

## 2. 加载与初始化全链路（逐跳标注 Java / native / Dex2C / DYJ2）

下面是一条可以从源码逐行核对的主链路（以抖音宿主进程内启动为例）：

`
LibXposed 框架
  │ 读取 META-INF/xposed/java_init.list -> new ModuleMain()
  │ 构造器链：ModuleMain.<init> -> ModuleMainWrapper.<init>
  │   └─ Java: System.loadLibrary("native"); System.loadLibrary("mmkv")   [JNI so 加载，JNI_OnLoad 注册 native 方法]
  ▼
[第1跳] ModuleMainWrapper.onModuleLoaded(ModuleLoadedParam)              [Java，未混淆名]
  │   位置：source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java
  │   动作：把 ModuleLoadedParam 包装为 yyds.ᛶᛵᲇᛳ，调用虚方法 this.ᛶᛴᛵᲁ(wrapper)
  ▼
[第2跳] ModuleMain.ᛶᛴᛵᲁ(ᛶᛵᲇᛳ)                                           [Java]
  │   位置：source_decoded/sources/com/ss/android/ugc/awemes/ModuleMain.java
  │   动作：把 moduleMain / moduleAppInfo / moduleLoadedParam 写入全局上下文单例 yyds.ᛴᲁᲀᛱ
  │         （静态字段 ᲈᛵᲇᛶ = moduleMain、ᲇᛲᛲᛳ = moduleAppInfo、ᲇᛸᛵᛶ = moduleLoadedParam）
  │   旁支（Native RPC 信封入口）：ModuleMain 覆写 public native byte[] e(byte[] b)
  │         —— 这是 native 引擎暴露给外层/跨层调用的 DYJ2 加密信封接口（magic "DYJ2"，AES + HMAC + TLV），
  │         在 Java/smali 内没有任何 invoke 调用点，调用方在 libnative.so 内部（so 内明文存在
  │         "com/ss/android/ugc/awemes/ModuleMain" 与 JNI 签名 "()Lcom/ss/android/ugc/awemes/wrapper/ModuleMainWrapper;"）。
  ▼
[第3跳] ModuleMainWrapper.onPackageLoaded(PackageLoadedParam)            [Java，未混淆名]
  │   位置：同 ModuleMainWrapper.java
  │   动作：包装成 yyds.ᛳᛳᲁᛲ 后调用 ModuleMain.ᲈᛵᲇᛶ(ᛳᛳᲁᛲ)
  ▼
[第4跳] ModuleMain.ᲈᛵᲇᛶ(ᛳᛳᲁᛲ)                                           [Java]
  │   动作：
  │     1) 过滤：包名 == "com.miui.contentcatcher" 跳过；!isFirstPackage() 跳过（只处理首包）；Process.isIsolated() 跳过；
  │     2) 缓存到 yyds.ᛴᲁᲀᛱ（ModuleRuntimeContext）：processName、frameworkName、PackageLoadedParam、
  │        ApplicationInfo（param.getApplicationInfo()）、ClassLoader（param.getDefaultClassLoader()）；
  │     3) 末尾调用：yyds.ᛱᛲᲈᛵ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ()（单例 ᲈᛵᲇᛶ/ᲇᛵᲀᛷ 分派）。
  ▼
[第5跳] Hook 基类模板方法 yyds.ᛳᛲᛴᲀ.ᲇᛵᲀᛷ()                              [Java]
  │   位置：source_decoded/sources/yyds/ᛳᛲᛴᲀ.java（第 119–132 行）
  │   逻辑：try { this.ᛴᛱᛲᛵ(); } catch (Throwable t) { 日志打印 "run " + this + " hook error"; }
  ▼
[第6跳] yyds.ᛱᛲᲈᛵ.ᛴᛱᛲᛵ()                                              [native / Dex2C]
  │   位置：source_decoded/sources/yyds/ᛱᛲᲈᛵ.java（类继承 ᛳᛲᛴᲀ，仅覆写 public final native void ᛴᛱᛲᛵ()）
  │   说明：真正的“入口 Hook 编排器”已被 Dex2C 编译进 libnative.so。它会：
  │     a) 初始化/查询 DexKit（org.luckypray.dexkit.DexKitBridge，33 个 native 方法；Java 层无业务调用点，由 JNI 驱动）
  │        在宿主 ClassLoader 中定位混淆类与方法；
  │     b) 借助 yyds.ᛸᛳᛱ（DexKitMethodResolver，68 个 native 解析方法）和枚举表 yyds.ᛴᲈᛵᛷ
  │        （DexKitFeatureTargetEnum，每个枚举项带 (英文key, 方法标识, 中文功能分类)）解析出 yyds.ᲁᛷᲁᛳ 目标方法引用，
  │        再由 ᲁᛷᲁᛳ.ᲈᛵᲇᛶ(ClassLoader, Boolean) 反射得到真正的 java.lang.reflect.Method；
  │     c) 实例化并驱动约 70 个 yyds.ᛳᛲᛴᲀ 的具体功能子类（多数子类的 ᛴᛱᛲᛵ() 也是 native/Dex2C，少数如评论真实点赞数是 Java）。
  ▼
[第7跳] 具体 Hook 安装：基类 hookBefore / hookAfter / 替换封装             [Java 可见落点 -> LibXposed API]
  │   位置：source_decoded/sources/yyds/ᛳᛲᛴᲀ.java（约第 296–321 行）
  │   调用：yyds.ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook(Executable).intercept(XposedInterface.Hooker)   [LibXposed XposedModule.hook]
  │   细节：API >= 102 时传入带 "hot_reload:" 标识的 hook id（虽然 module.prop 关了 autoHotReload，但 hook id 仍带前缀）；
  │         Hooker 回调实现类为 yyds.ᛸᛸᛷᛶ，内部再分发给各功能注册的 before/after 回调对象。
`

**关于字符串与配置读取在链路上的位置**：`yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long)`（字符串解密器，41 段 x 8191 字符池）贯穿各跳 Java 方法；配置属性（`ᛷᛸᛵᛴ` 的静态 getter，大量也是 `native`）在 native Hook 回调中直接读取。

---

## 3. 两个关键类：`ᲇᛴᛲᛵ` 与 `ᛵᛲᛸᛴ` 在 Java 与 native 之间的角色

> **先纠正两处命名偏差**：
> 1. 第二个类的正确内部名是 `Lyyds/ᛵᛲᛸᛴ;`（第 2 个字符是如尼 `ᛲ`（U+16F2），不是形近的 `Ჲ`（U+1CB2）；对应文件 `source_decoded/sources/yyds/ᛵᛲᛸᛴ.java`，共 347 行）。
> 2. `ᛵᛲᛸᛴ` 实现的协议 magic 是 **`"DYL2"`**（不是 `"DYJ2"`）：`<clinit>` 里 `ᲈᛶᛱᛳ = "DYL2".getBytes(StandardCharsets.US_ASCII)`。它里面出现的 `"dy-jni-loader/v2/request"` 和 `"dy-jni-loader/v2/response"` 是 **HKDF 密钥派生的 info 标签**，属于 DYL2 安全加载协议，不是 DYJ2 报文字段。

### 3.1 `Lyyds/ᲇᛴᛲᛵ`（建议名 `NativeCommandDispatcher`）—— native 命令 RPC 派发器

- 文件：`source_decoded/sources/yyds/ᲇᛴᛲᛵ.java`（全文仅 12 行，smali 同名路径）。
- 内容只有三部分：
  1. `public static final ᲇᛴᛲᛵ ᛶᛴᛵᲁ = new ᲇᛴᛲᛵ()`（Kotlin object 单例）；
  2. `public static final Map ᲈᛵᲇᛶ`：`<clinit>` 中构造的命令名 -> hex 操作码映射表：
     | 命令字符串 | 操作码 | 推测/对应语义（结合 DYL2 与门禁证据） |
     |---|---|---|
     | `nativeInit` | `0x101` | 初始化 native 引擎/运行时 |
     | `loadConfig` | `0x102` | 加载配置到 native 层 |
     | `copyAuthInfo` | `0x103` | 导出/复制授权信息 |
     | `decodeAuthInfo` | `0x104` | 解密/解析授权信息 |
     | `bind` | `0x105` | 绑定（账号/设备/服务绑定操作） |
     | *(由 `ᛵᛲᛸᛴ` 构造)* | `0x106` | 加载 native 库（secure native loader 入口） |
     | `verifiedApkSigner` | `0x107` | 向 native 校验 APK 签名证书 |
  3. 唯一业务方法：`public final native ᛶᛲᛲᛶ ᛶᛴᛵᲁ(String str, Object... objArr)`。
     - 入参 `str` 即上面的命令名（或 `0x10x` 形式的十六进制命令码），`objArr` 为可变参数；返回值 `ᛶᛲᛲᛶ`（`NativeRpcResult`）是 native 执行结果的包装类（含错误构造方法，默认文案 `'unknown native error'`）。
- **架构位置**：它是 Java 侧向 `libnative.so` 下达“初始化、加载配置、签名验证、授权信息编解码、绑定、加载 native 组件”这组固定命令的统一门面。它的执行体是 native 方法；在 Java/smali 全局检索不到对 `ᛶᛴᛵᲁ(String, Object[])` 的 `invoke` 调用点，说明上层调用方同样位于 native/Dex2C 代码中，或者由 JNI 侧按名字反射调用。`verifiedApkSigner (0x107)` 与 native 校验失败返回的 `E33-01` 同属 native 自检链。

### 3.2 `Lyyds/ᛵᛲᛸᛴ`（建议名 `Dyl2SecureLoaderCodec`）—— Java 实现的 DYL2 安全加载传输编解码器

- 文件：`source_decoded/sources/yyds/ᛵᛲᛸᛴ.java`。
- 一句话定位：**这是一个纯 Java 实现的“安全 native 加载器（secure native loader）”加密信道编解码器**——在 Java 侧把加载参数（`dataDir`）封装成绑定当前进程身份、带时间戳防重放、AES-GCM 加密且以报文头作 AAD 的 `"DYL2"` 二进制信封（内部命令 opcode `0x106`），交给 native 侧执行加载；随后对返回的信封做严格校验与解密。
- 主要协作类：
  - `yyds.ᛲᛲᲇᛸ`（`Dyl2RequestHandle`，`source_decoded/sources/yyds/ᛲᛲᲇᛸ.java`）：请求句柄，保存 `requestId`、`envelope` 密文和 `AtomicBoolean` 一次性消费标志。
  - `yyds.ᛵᛴᲈᛲ`：私有 TLV 解码/字段校验器。
  - `yyds.ᲀᛵᛴᛶ`：HMAC/HKDF 与字节数组工具（含资源关闭异常抑制方法）。
  - `yyds.ᲇᲀᲀᲀ`：进程信息读取工具，`ᛶᛴᛵᲁ()` 解析 `/proc/self/stat`，取进程 PID 与第 22 列进程启动时间 `starttime`（封装为 `ᛷᲇᛱᛷ`），用于防止跨进程伪造与重放（PID 可能复用，加上内核启动 tick 数 `starttime` 唯一确定本次进程生命周期）。
  - `yyds.ᛱᛶᲁᛸ`：参数/状态断言工具（不满足条件直接抛 `IllegalArgumentException`/`IllegalStateException`）。
- **核心方法逻辑摘要**：

  1. **会话密钥派生（`ᲇᛲᛲᛳ` 方法，`Dyl2SessionKeyDeriver`）**
     - 主密钥 IKM（32 字节）：代码里硬编码两段 32 字节数组，逐字节 XOR 还原出 32 字节密钥（简单白盒藏钥，静态可直接算出）。
     - 派生算法：基于 HMAC-SHA256 的 HKDF（工具在 `ᲀᛵᛴᛶ`）。`info` 由三部分拼接：
       - 方向标签：请求用 `"dy-jni-loader/v2/request"`，响应用 `"dy-jni-loader/v2/response"`；
       - 进程绑定块（12 字节：`int pid` + `long starttime`）；
       - 本次请求的 16 字节 `requestId`（8 字节随机前缀 + 8 字节 `AtomicLong` 递增序号，`ᛸᛴᲈᛳ` 生成）。
     - 效果：请求与响应使用**不同的密钥**，且每次请求密钥都不同、并绑定当前进程实例。

  2. **构造加载请求：`ᲇᛸᛵᛶ(Ljava/lang/String;)Lyyds/ᛲᛲᲇᛸ;`（`buildLoadNativeRequest`）**
     - 入参校验：`dataDir` 字符串非空且长度在 `1..4096` 之间（失败抛参数异常，相关常量串 `'dataDir'`）。
     - **业务载荷 TLV 编码**：把 `dataDir` 写入私有 TLV 结构（字节序列逻辑为 `writeByte(1), writeByte(1)` + 写入字符串 `"0x106"` + `writeByte(8)` + `writeInt(1)` + 字符串原始字节）。这里的 `"0x106"` 就是传给 native 的命令操作码——正好补上 `ᲇᛴᛲᛵ` 命令表中未列出的 **`0x106`（加载 native 库）** 一环。
     - **68 字节固定报文头**（大端 `ByteBuffer` 顺序写入）：
       - `[0..4)`：`"DYL2"` magic（4 字节）；
       - `[4]`：协议版本 `byte 2`；
       - `[5]`：报文类型 `byte 1`（1=请求，2=响应）；
       - `[6..8)`：头长度 `short 68`；
       - `[8..16)`：8 字节会话/固定标识前缀（来自硬编码字节数组 `{123, 69, -102, -75, ...}` 的前 8 字节）；
       - `[16..28)`：12 字节 `processBinding`（`int pid` + `long starttime`）；
       - `[28..44)`：16 字节 `requestId`；
       - `[44..52)`：`long` 当前系统时间戳（毫秒）；
       - `[52..64)`：12 字节 `nonce`（4 字节前缀 + 8 字节递增序号）；
       - `[64..68)`：`int` 密文长度。
     - **AES-GCM 加密**：`Cipher.getInstance("AES/GCM/NoPadding")` + `GCMParameterSpec(128, nonce)`（128bit 认证 tag），用请求方向派生密钥初始化，并调用 `updateAAD(68字节报文头)` **把报文头作为附加认证数据（AAD）**——攻击者改动头里的 pid、时间戳或 requestId 都会导致 GCM tag 校验失败。
     - 把 TLV 密文连同头组装成 `byte[] envelope`，封装进 `ᛲᛲᲇᛸ` 请求句柄返回。相关错误文案：`'native library loading failed'`。

  3. **驱动 native 加载调用：`(Ljava/lang/String;Lyyds/ᲀᛸᲁᛱ;)V` 方法（`executeSecureNativeLoadRequest`）**
     - 入参为 `dataDir` 和 `invoker`（类型 `ᲀᛸᲁᛱ` 回调接口）：内部构造上述 `0x106` 请求，通过传入的 invoker 回调把加密请求字节发往 native 桥执行，拿到返回字节后再走下面的响应校验流程。

  4. **校验并解密响应：`ᛸᛲᛵᲁ(Lyyds/ᛲᛲᲇᛸ;[B)V`（`verifyAndDecryptResponse`，smali 块内特征串 `'pending'`、`'envelope'`）**
     校验链（任何一步失败都走私有 `()Ljava/lang/SecurityException;` 方法抛出 `'secure native loader rejected response'`）：
     - 原子性消费检查：把请求句柄 `ᛲᛲᲇᛸ` 里的 `AtomicBoolean` 从“未消费”置为“已消费”，失败说明该响应已被处理过（防重放）；
     - 结构检查：非空、长度合法（至少 68 字节头 + GCM tag）、magic 为 `"DYL2"`、版本为 `2`、类型字节为 `2`（响应）、头长字段为 `68`、头内密文长度与实际剩余字节数一致；
     - 会话绑定检查：回包中的 `requestId` 与本地句柄保存的 `requestId` 逐字节相等；
     - 时间窗检查：回包时间戳与本地当前时间差绝对值不超过 **120,000 ms（±120 秒）**；
     - GCM 解密验签：使用响应方向派生密钥 + 相同 12 字节 nonce + 68 字节头 AAD 解密，GCM tag 不匹配直接抛 `AEADBadTagException` 并转为拒绝异常；
     - TLV 业务检查：用 `ᛵᛴᲈᛲ` 解析明文 TLV，校验版本字段 `1` 与类型字段 `2` 等预期常量，取出 native 加载结果。

  5. **其他辅助方法**
     - `(I[B[BI[B)Ljavax/crypto/Cipher;`（`buildDyl2AeadCipher`）：根据模式 `I`（`Cipher.ENCRYPT_MODE`/`DECRYPT_MODE`）、密钥/IV/requestId/processBinding与 AAD 头字节数组构造并初始化 `AES/GCM/NoPadding` Cipher。
     - `([B[BJ[B)[B`（`deriveSessionKeyHkdf`）：HKDF/HMAC 密钥扩展原语封装。

### 3.3 DYJ2 与 DYL2 的关系（不要混淆）

| 协议 | magic | 实现位置 | 承载内容 | 安全机制 |
|---|---|---|---|---|
| **DYJ2** | `"DYJ2"` | `libnative.so` 原生代码，Java 侧接口为 `ModuleMain.e(byte[])` | native RPC 请求/响应信封（含 `nativeInit` 初始化、`0x101` 等命令交互、错误码 `[E33-01]` / 成功 `"success"` 等 TLV 载荷） | AES + HMAC + TLV 二进制信封（字符串如 `DYJ2`、TLV tag 均在 native 内） |
| **DYL2** | `"DYL2"` | 纯 Java：`yyds.ᛵᛲᛸᛴ`（`Dyl2SecureLoaderCodec`） | 专门给 **secure native loader** 用的 `0x106` 加载请求/响应 | HKDF-SHA256 分方向会话密钥 + 68 字节头 AAD 的 AES-GCM + pid/starttime 进程绑定 + ±120s 时间窗 + 一次性句柄 |

---

## 4. 配置体系：谁管什么（含对原始提示中两处类角色的纠正）

> **纠正 1**：`yyds.ᲇᛶᛲᛵ` **不是“配置注册构造器”**。读 `source_decoded/sources/yyds/ᲇᛶᛲᛵ.java` 可见它是 Kotlin `PropertyReference1` 的子类（继承 `yyds.ᛴᛸᲇᛲ`），构造器 `super(i, cls, str, str2)` 保存属性名与签名，`get()` 直接抛 `Kotlin reflection is not yet supported...`。
> **纠正 2**：`yyds.ᲁᲇᛸᲁ` **不是“配置注册器”**。它是 Kotlin 标准库的 `Reflection` 类（`<clinit>` 中 `Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl")`）。它的静态方法 `ᲈᛵᲇᛶ(ᲇᛶᛲᛵ)` 方法体只有一句 `ᛶᛴᛵᲁ.getClass()`——**是空操作桩代码**。之所以在 `<clinit>` 里每个配置后面都跟一句 `new ᲇᛶᛲᛵ(...)` 和 `ᲁᲇᛸᲁ.ᲈᛵᲇᛶ(...)`，是因为 Kotlin 编译器为 `val xxx by 委托` 生成 `PropertyReference1` 对象来提供 `KProperty` 元数据（真正有用的是里面的属性名字符串）。

### 4.1 主开关定义层：`ᛷᛸᛵᛴ`（`ModuleConfigProperties`）

- 文件：`source_decoded/sources/yyds/ᛷᛸᛵᛴ.java`。
- `<clinit>` 中共构造 **228 个** `ᲇᛶᛲᛵ` 属性引用（调 `ᲇᛶᛲᛵ.<init>` 228 次），其中 220 个简单类型配置调用 `ᲈᲀᛳᛷ.ᛴᛱᛲᛵ(Object)`（委托工厂）生成 `ᲈᲀᲈᲀ` 委托对象赋给静态字段。
- 属性名字符串明文可见，例如：`homeTopKeyWord`（首页顶部关键词）、`hideHomeTopRedDot`（隐藏首页顶部红点）、`homeBottomKeyWord`、`homeBottomTextOverrides`（底栏文字替换映射，`<clinit>` 中用 `Pair` 与 `LinkedHashSet` 构造默认值）、`homeBottomIconOverrides`、`hideHomeBottomMessageBadge`（隐藏底栏消息角标）等。
- 类内还有 **106 个 `public static native` getter 方法**（如 `ᛱᛴᛸ()Ljava/lang/String;` 对应 `homeTopKeyWord`），供 Hook 代码（尤其是 Dex2C 后的 Hook 代码）直接读取当前配置值。
- 每个配置属性的底层读写由一个委托对象 `yyds.ᲈᲀᲈᲀ`（`ObservableConfigDelegate`，`source_decoded/sources/yyds/ᲈᲀᲈᲀ.java`，仅 37 行）完成：
  - 字段：`ᛶᛴᛵᲁ`（默认值 defaultObj）、`ᲈᛵᲇᛶ`（getter lambda，类型 `ᛶᲀᲇᲁ`）、`ᲇᛲᛲᛳ`（setter lambda）；
  - `getValue` 方法 `ᛶᛴᛵᲁ(ᛳᛲᲇᲇ)`：调用 `ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(属性名, 默认值)`；
  - `setValue` 方法 `ᲇᛲᛲᛳ(ᛳᛲᲇᲇ, Object)`：先把静态全局时间戳 `ᛸᛲᛵᲁ` 更新为 `System.currentTimeMillis()`，再调 setter lambda 写入；
  - 监听注册 `ᲈᛵᲇᛶ(ᛳᛲᲇᲇ)`：往静态 `LinkedHashMap ᲇᛸᛵᛶ` 中放入 `ᛵᲇᲈᛳ`（记录属性名、默认值、读写包装回调），实现“配置变了通知界面刷新”。

### 4.2 主开关底层存储落点（smali 铁证：native/Dex2C 读写 + RemotePreferences `"xy"`）

- `ᲈᲀᛳᛷ.ᛴᛱᛲᛵ(Object)`（类 `source_decoded/sources/yyds/ᛸᛳᛶᲁ.java`）按默认值类型（Boolean/Int/Long/Float/String/List/Set）分支，构造 `new ᛴᛶᲈᛱ((byte)k)` 作为 getter/setter lambda 传给 `ᲈᲀᲈᲀ.<init>`。
- 检查 `apktool_out/smali/yyds/ᛴᛶᲈᛱ.smali` 可得：该类只有一个执行方法 `public final native ᛴᛱᛲᛵ(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;`，`<clinit>` 只有 `invoke-static ..., Lcom/android/NativeUtil;->classesInit0(I)V`。
- **结论**：228 个主开关的类型分发 lambda 已经 **Dex2C 化**，真正读写持久化 KV 的指令在 `libnative.so` 里执行；Java 侧能直接看到的持久化入口是下面这套 LibXposed 远程偏好和 MMKV。

### 4.3 LibXposed RemotePreferences（主跨进程配置通道）

RemotePreferences 在两条场景下有两种不同客户端：

1. **抖音注入进程内（有 `XposedModule` 实例）**：
   - 通过框架原生 API `ModuleMainWrapper.getRemotePreferences(String)` 读取。
   - 代码中的典型调用点在 `yyds.ᛶᲇᲁᲇ`（`source_decoded/sources/yyds/ᛶᲇᲁᲇ.java`，一个带 `byte` 分支码的惰性依赖提供者 lambda 类）的 **`case 5`**：`return ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getRemotePreferences("xy")`——**模块主配置文件名就是 `"xy"`**。该类其他分支还负责提供 `PackageLoadedParam` 包装（case 1）、框架版本（case 2/3）、模块 APK `sourceDir`（case 4）、主线程 Handler（case 9）以及 MMKV 实例（case 26/27/28）。

2. **独立 App 进程内（没有 `XposedModule` 实例，通过 Binder 跨进程读写抖音侧的远程偏好）**：
   - 客户端类 `yyds.ᛸᛲᛱᛱ`（`RemotePreferencesClient`，`source_decoded/sources/yyds/ᛸᛲᛱᛱ.java`）`implements SharedPreferences`：
     - 静态工厂 `ᛶᛴᛵᲁ(ᛶᛵᲀᛱ service, String name)` 直接拼 Binder Parcel：`writeInterfaceToken("io.github.libxposed.service.IXposedService")`、`writeString(name)`，调用底层 Binder **`transact(21, parcelObtain, parcelObtain2, 0)`**；从返回 `Bundle` 里 `getSerializable("map")` 取出整个偏好 Map 并包装成 `Collections.unmodifiableMap` 缓存到字段 `ᛸᛲᛵᲁ`。
     - 所有 `getBoolean/getInt/getLong/getFloat/getString/getStringSet/getAll/contains` 全部直接读这份内存缓存 Map（不走网络/Binder，速度快且支持离线默认值）；`edit()` 返回 `ᛶᛴᛳᛶ`；`registerOnSharedPreferenceChangeListener` 存进本地 `ᲇᛲᛲᛳ` Map。
   - 编辑器类 `yyds.ᛶᛴᛳᛶ`（`RemotePreferencesEditor`，`source_decoded/sources/yyds/ᛶᛴᛳᛶ.java`）`implements SharedPreferences.Editor`：
     - 本地暂存：`put*` 放进 `HashMap ᲈᛵᲇᛶ` 并从 `HashSet ᛶᛴᛵᲁ` 移除同名删除标记；`remove(key)` 加入删除集；`clear()` 置 `ᲇᛲᛲᛳ = true`。
     - 打包（`ᛶᛴᛵᲁ()`）：生成含 `"clear"`(boolean)、`"delete"`(Serializable HashSet)、`"put"`(Serializable HashMap) 三个键的 `Bundle`。
     - 本地生效与回调（`ᲇᛲᛲᛳ()`）：在同步块内合并出新 Map 替换客户端缓存，并逐个触发 `OnSharedPreferenceChangeListener.onSharedPreferenceChanged`。
     - 远端提交：
       - `commit()`：同步调用 `ᲈᛵᲇᛶ(Bundle)` -> 取 Binder 对象调 `ᛵᛶᛴᲁ.ᲇᛲᛲᛳ(Bundle, String)` 发往框架；失败抛 `RuntimeException("RemotePreferences", "Failed to commit changes to framework")`。
       - `apply()`：把提交任务 `new ᲈᲈᲁᲀ(this, bundle, (byte) 17)` 投递到静态单线程 Executor `ᛸᛲᛱᛱ.ᛴᛱᛲᛵ` 异步执行（`ᲈᲈᲁᲀ` 是通用任务分发 Runnable，case 17 即执行 Bundle 提交）。

### 4.4 MMKV、普通 SharedPreferences、KEVA 的分工

- **MMKV（`com.tencent.mmkv.MMKV`，libmmkv.so，82 个 native 方法）**：管**特定业务的大块 JSON 数据/缓存**，不是主开关总线。已核实业务用途：
  - TTS 历史记录：`yyds.ᛳᛷᛶᛱ`（`TtsHistoryStore`，`source_decoded/sources/yyds/ᛳᛷᛶᛱ.java`）读写 MMKV 键 `"tts_history_list"`，内容是 JSON 数组（字段 `id`、`text`、`voiceId`、`voiceName`、`audioFilePath`、`duration`、`createTime`），失败日志 `'保存TTS历史记录失败'`。
  - TTS 音色列表缓存：键 `tts_voice_list_cache_1` / `tts_voice_list_cache_2`（见 `source_decoded/sources/yyds/ᲁᛸᛲᛶ.java` 中清除音色缓存方法的明文字符串）。
  - MMKV 实例获取/持有辅助：`yyds.ᲈᛶᲇᛷ`（`MmkvInstanceHolder`）及 `ᛶᲇᲁᲇ` 的分支 26/27/28。
- **普通 Android SharedPreferences**（本地 XML 文件，不跨进程）：
  - **门禁状态**：`yyds.ᲈᛳᛷᛷ` 使用独立 App 本地 SharedPreferences 存 `'disabled'`（禁用/拉黑标记）、`'agreement'`（承诺已同意布尔键）、`'agreement_time'`（承诺时间戳）。
  - **视频分类标签收藏**：`yyds.ᲈᛶᛸᛱ`（`CategoryTagPrefsStore`）用 SP 文件 `'category_preferences'`，键 `'last_selected_category'`、`'categories'`、`'initialized'`，预置 13 个默认分类标签（`'❤️ 美女'`、`'😄 有趣'`、`'⏰ 稍后再看'`、`'💡 重要内容'`、`'📚 学习'` 等）。
- **KEVA（抖音自家的 KV 存储组件）**：
  - 在模块自身的 Java/smali 代码里**没有任何使用 KEVA 存自己配置的直接调用**。
  - 全局解密字符串表（`decoded_strings.txt`）中与 KEVA 相关的字符串只有三条：`'INIT_KEVA'`、`'getInitKeva'`、`'initKeva'`——它们属于 `yyds.ᛴᲈᛵᛷ`（`DexKitFeatureTargetEnum`）的 **DexKit 搜索目标**：模块要 Hook 的是**抖音宿主的 KEVA 初始化方法（`initKeva`）**，用来干预宿主 KV 存储初始化行为。所以“KEVA”在本模块语境里是**被 Hook 的宿主存储组件**，不是模块自身的配置存储介质。

---

## 5. 设置界面体系：独立 App 与抖音内“模块设置”弹窗

### 5.1 独立 App 的 `MainActivity`（概览 / 激活状态 / 作用域管理）

- 源码：`source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java`；配套渲染与工具方法大量合并在这个类里（R8 合并），还有自定义进度动画 View `source_decoded/sources/com/ss/android/ugc/awemes/ui/ProgressParticleView.java`。
- 启动后做了什么（均有源码/字符串证据）：
  1. `onCreate` 做防截屏加固（见第 6.4 节）并构建概览与设置页面 UI；
  2. **模块概览卡片**（View id 如 `moduleOverviewCard`、`moduleVersionValueText`）：显示 `"模块版本  261223130608"`，根据 `XposedService` 是否连接成功显示 **“已激活”** 或 **“未激活”**（未激活提示文案为 `'请在 LSPosed 或兼容框架中启用模块，并配置作用域。'`）。注意这里的“已激活”只代表框架服务已连上模块进程，不代表承诺门禁已过。
  3. **扫描已安装适配应用**：`com.ss.android.ugc.awemes.ᛶᛴᛵᲁ`（`InstalledHostScanner`）扫描包管理器，对照 `assets/versions.json` 显示宿主是否适配；若未授予读取应用列表权限，弹 `'需要读取应用列表权限'`（`'用于识别当前设备已安装的适配应用，并判断版本是否可用。'` + 按钮 `'去授权'`）对话框。
  4. **隐藏/显示桌面图标**：开关 `launcherIconSwitch` 切换 `activity-alias com.ss.android.ugc.awemes.Home` 启用状态，更新 `launcherIconStatusText`（`'桌面图标已显示，可从桌面直接进入'` / `'桌面图标已隐藏，可从框架模块页进入'`）。
  5. **触发承诺门禁**：在 `onStart` 以及 `XposedProvider.call`、`ᛷᛳᛲᛴ` 服务回调中投递 `Boolean.FALSE` 给 `ᲈᛳᛷᛷ.ᛶᲈᛸ(...)`（经 `yyds.ᲈᲈᲁᲀ` 的 case 13 分发执行）；**长按模块概览卡片**会投递 `Boolean.TRUE` 重置已同意的承诺重新验证。

### 5.2 抖音内注入的“模块设置”弹窗（真正的全量功能开关面板）

- 总控类：`yyds.ᛴᛳᛳᛵ`（`ModuleSettingsDialogController`，`source_decoded/sources/yyds/ᛴᛳᛳᛵ.java`）。
- 入口方法：`public static void ᲇᛴᲈᲈ(Landroid/content/Context;)V`。
  - Java 位置：`source_decoded/sources/yyds/ᛴᛳᛳᛵ.java` 中的 `ᲇᛴᲈᲈ`；
  - smali 位置：`apktool_out/smali/yyds/ᛴᛳᛳᛵ.smali:15129`（对应源码 `.line 110` 附近）。
- 方法逻辑步骤（对照 smali 与 Java）：
  1. **登录态检查**：反射宿主方法 `getCurUserId` 获取当前抖音 UID；若为 `'0'`（未登录），Toast/弹窗提示 `'请先登录抖音'` 并返回。
  2. **模块资源注入**：调用 `yyds.ᛴᲁᲀᛱ`（`ModuleRuntimeContext`）的 `ensureModuleResources(Context)` 与 `wrapModuleResourcesContext(Context, boolean)`，给宿主 `Context` 包装模块 APK 的 `AssetManager`/资源与主题（否则在抖音进程里直接 `inflate` 模块布局会找不到资源 id），失败时提示 `'模块资源加载失败，请重启抖音后重试'`。
  3. **加载布局 `dialog_setting_layout`**：在 `ᛴᛳᛳᛵ.smali:15352` 处执行 `const v4, 0x660c005f`，紧接着第 15357 行 `invoke-virtual {v1, v4, v6, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;`。
     - `0x660c005f` 在 `apktool_out/res/values/public.xml` 中的定义：`<public type="layout" name="dialog_setting_layout" id="0x660c005f" />`。
     - 布局文件：`apktool_out/res/layout/dialog_setting_layout.xml`（约 147 KB，纯系统控件 `LinearLayout`/`FrameLayout`/`ScrollView`/`Switch`/`EditText`/`TextView` 等，无自定义 View 标签）。
     - 布局主要内容（控件 id 与配置属性一一对应）：
       - 顶部搜索栏：`settingSearchInput`、`settingSearchClear`、`settingSearchResultCount`、`settingSearchEmpty`（文案 `'未找到相关设置'`、`'试试更短的关键词，比如“水印”“导航”'`）；
       - **“界面设置”分组**（`uiSettingsHeader`）：全局 DPI（`globalDpiLayout`/`globalDpiText`）、顶部菜单项（`topTab`/`topTabText`/`hideHomeTopRedDotSwitch`）、底部菜单项（`bottomTab`/`bottomTabTextOverrideLayout`/`bottomTabIconOverrideLayout`/`hideHomeBottomMessageBadgeSwitch`）、青少年模式提示开关（`hideTeenModePromptSwitch`）、导航栏透明/隐藏（`navigationTransparentSwitch`/`hideNavigationSwitch`/`hideStatusBarSwitch`）、主题模式（`theme_mode_tv`）等；
       - **“视频设置”分组**（`videoSettingsHeader`）：始终显示进度条（`alwaysShowProgressBarSwitch`）、自动连播（`autoPlaySwitch`/`autoPlayModeLayout`/`autoPlayDirectionLayout`）、随机弹幕颜色（`randomDanmakuColorSwitch`）、无限弹幕屏蔽词（`unlimitedDanmakuBlockingWordsLayout`）等。
  4. **弹窗标题**：把 `"模块设置-"` 与 `getCurUserId()` 用 `String.concat` 拼接（故标题显示为 `模块设置-<抖音UID>`，用来震慑截图外传的人）。
  5. **绑定控件事件与二级弹窗**：
     - 主开关直接读写 `ᛷᛸᛵᛴ` 的属性委托或远程偏好；
     - 点击二级条目（如“底栏图标替换”“评论弹窗菜单项”“粉丝数量伪装”）由总控类里其他重载方法及菜单构建器弹出二级对话框。相关类：
       - `yyds.ᛱᛷᲇᛸ`（`CustomDialogBuilder`）：通用自定义 Dialog 构建器；
       - `yyds.ᲇᲁᲇᲁ`（`SettingsCategoryCatalog`）：绑定设置分类页签与主题模式选择（`'跟随系统'`/`'跟随抖音'`）；
       - `yyds.ᲁᲁᛴᛶ`（`FeatureSwitchMenuBuilder`）：大量 `native` 的 `(View)V` 菜单项/多选列表面板构建方法（如 `'评论弹窗菜单项'`、`'主页头像加号关注提示'`）；
       - `yyds.ᛶᛸᛵᛶ`（`DouyinIdLookupDialog`）：输入抖音号精确查找并打开用户主页的弹窗；
       - `yyds.ᲈᛶᛱᛳ`（`WebDavAndEditDialogCallbacks`）：WebDAV 配置保存与编辑弹窗确认回调。
- **两套界面的关系**：
  - 独立 App `MainActivity` 面向“模块有没有装上、能不能激活、作用域勾了哪些 App、桌面图标显隐”，**不承担全量功能开关**；
  - 抖音内 `ᛴᛳᛳᛵ.ᲇᛴᲈᲈ` 弹出的 `dialog_setting_layout` 才是用户日常改开关的地方（前提是已登录抖音且注入生效）；
  - 二者通过 `XposedService` + RemotePreferences（配置名 `"xy"`）+ 属性委托共享配置数据，并都接入 `ᲈᛳᛷᛷ` 承诺门禁与防截屏体系。

---

## 6. 保护机制与反逆向体系

本模块的保护不是单点，而是**六层纵深防御**（外加 Dex2C 代码隐藏）。以下按攻击者逆向时遇到的顺序说明，并标注具体位置。

### 6.1 字符串加密（静态反编译混淆）

- 解密器：`yyds.ᲁᛱᛶᛷ`（`ObfuscatedStringDecryptor`），核心静态方法 `ᛸᛳᛶᲁ(J)Ljava/lang/String;`。
- 原理：所有业务字符串编译期加密并存入 **41 段、每段 8191 字符**的静态字符池，运行时传入一个 64 位 `long` 种子（编码了段偏移、长度、密钥索引），方法内做位移/异或后截取子串并缓存。
- 本工作区的 `source_decoded/sources/` 已在字节码层把这些种子调用替换为明文 `const-string`，但**以下两处 Java 反编译看不到明文**：
  1. 部分类的 `<clinit>`（JADX 跳过或合并），例如 `yyds.ᛲᛲᛸᛴ.<clinit>` 的 `getViewRootImpl`/`setSkipScreenshot` 等；
  2. Dex2C 后的 native 方法内部的字符串种子（字节码残留在 so 的自定义字节码里）。
  - 查这两处的工具数据：工作区根目录 `decoded_calls.txt`（格式 `Lyyds/...;->方法名@字节码偏移 arg=种子 :: '明文'`）和 `sa_dy_method_ordered_strings.json`（按 native `fn` 地址记录精确到 `(cls, name, sig)` 的字符串列表）。

### 6.2 Dex2C 与 Native 黑盒（核心逻辑不在 Java 树中）

- `yyds` 包内 **340 个类、1,127 个方法**被声明为 `native`；典型标志是类 `<clinit>` 调用 `Lcom/android/NativeUtil;->classesInit0(I)V` 从 `libnative.so` 绑定方法体。
- 被 Dex2C 的关键代码：
  - `ModuleMain.e(byte[])`（DYJ2 信封入口）；
  - 入口编排器 `ᛱᛲᲈᛵ.ᛴᛱᛲᛵ()` 以及约 70 个功能 Hook 子类里的大多数 `ᛴᛱᛲᛵ()` 安装方法；
  - DexKit 目标解析门面 `ᛸᛳᛱ` 的 68 个方法；
  - 配置属性 `ᛷᛸᛵᛴ` 的 106 个 getter 与底层读写 lambda `ᛴᛶᲈᛱ.ᛴᛱᛲᛵ(Object,Object)`；
  - 菜单构建器 `ᲁᲁᛴᛶ` 的大量 UI 构建方法。
- **反查这些 native 方法逻辑的办法**：它们的 `libnative.so` 函数地址可在根目录 `sa_dy_registered_natives.json` 和 `sa_dy_method_ordered_strings.json` 里按 `(cls, name, sig)` 查到（`meta.fn` 字段），且每个 native 方法里的明文字符串已提取在 `sa_dy_method_ordered_strings.json` 的 `strings` 中。

### 6.3 Java 层承诺门禁、签名校验与远程禁用/自卸载

- 核心类：`yyds.ᲈᛳᛷᛷ`（`PromiseGateAndSecurityHelper`，`source_decoded/sources/yyds/ᲈᛳᛷᛷ.java`。注意该类被 R8 合并了大量 Compose/UI 辅助方法，不要把整个类当成纯签名校验类，应精确定位下面两个方法）。
- **门禁主方法**：`ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity;Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V`（映射名 `checkPromiseGate`）。逻辑顺序：
  1. **禁用/拉黑检查**：若 `SharedPreferences.contains("disabled")`（框架侧/远程下发的禁用标记）为真 -> 弹出拒绝提示并调自卸载方法 `Ჲᲀᛳᛶ(Context)`，随后直接返回。
  2. **强制重置分支**：若第 3 个参数 `Boolean` 为 `Boolean.TRUE`（长按独立 App 概览卡片触发），清除 `agreement` 键。
  3. **30 天免验证窗口**：若 `SharedPreferences` 中存在 `'agreement'` 键，且 `abs(System.currentTimeMillis() - getLong("agreement_time", 0)) <= 2592000000L`（2,592,000,000 ms = 30 天），直接 `return` 放行。
  4. **模块 APK 证书 MD5 自检**：通过 `PackageManager` 取包名 `com.ss.android.ugc.aweme.yyds` 的签名信息（字符串含 `'SHA-256'`、`'MD5'`），计算 MD5 并与代码内硬编码的 `'bb50b81ef7091ca50b8a3983fb76a903'` 比较。
     - 注：工作区 `subnotes/08_apk_surface.md` 记录原包真实证书 MD5 为 `3bae8dd1ff14a3053db8e454d48b377c`（SHA-256 `f70954f4...`）。代码常量与证书摘要存在差异（字符串常量本身来自解密种子或经处理），客观记录两个值供对照，分析时以实际字节码比较目标为准。
     - 若比对不通过，提示 `'模块签名不匹配，已停止初始化'`，拒绝继续初始化。
  5. **手输承诺框**：证书通过后弹出带 **45 秒倒计时** 的承诺对话框：
     - 承诺全文：`'免费模块我承诺不倒卖我承诺不在国内传播我承诺不用于商业用途及非法用途我承诺不截图炫耀'`；
     - 确认按钮文字：`'朕同意 (' + 剩余秒数 + ')'`（倒计时结束才允许点击，且需手动输入匹配的承诺内容）；
     - 用户同意后（回调方法 `ᲇᛴᲁᛸ` 等）写入 `SharedPreferences`：`putBoolean("agreement", true)` 与 `putLong("agreement_time", now)`。拒绝/取消则触发卸载。
- **自卸载方法**：`Ჲᲀᛳᛶ(Landroid/content/Context;)V`（映射名 `uninstallSelf`），特征字符串 `'package'`、`'com.ss.android.ugc.aweme.yyds'`、`'android.intent.action.DELETE'`、`'android.settings.APPLICATION_DETAILS_SETTINGS'`——发 `ACTION_DELETE` Intent 卸载模块自己，失败则引导用户去系统应用详情页手动卸载。
- **触发点**：`yyds.ᲈᲈᲁᲀ`（通用主线程任务分发 Runnable）的 `run()` 方法 `case 13`；上游由 `MainActivity.onStart`（或经 `XposedProvider.call`、`ᛷᛳᛲᛴ` 回调）投递。参考 `release/README.md:29-30`，绿化补丁就是把 `ᛶᲈᛸ` 首行改为 `return-void`、把 `Ჲᲀᛳᛶ` 首行改为 `return-void`。

### 6.4 反截屏与图层隐藏（四条防线，覆盖截图、录屏、投屏与最近任务快照）

模块不仅防系统截图，还专门防“在抖音里弹设置页时被 ADB `screencap` 或投屏软件看到设置内容”（因为弹窗画在抖音窗口里，抖音窗口本身通常没有 FLAG_SECURE）：

1. **第 1 层：独立 App 主窗口 `FLAG_SECURE`**（`MainActivity.onCreate`）
   - 代码：`getWindow().addFlags(0x2000)`（`0x2000` = `WindowManager.LayoutParams.FLAG_SECURE`）。
   - 效果：单独打开模块 APK 时，系统截图、录屏、最近任务缩略图全黑。
2. **第 2 层：最近任务禁用截图 + 弹窗/悬浮层 Window `FLAG_SECURE`**
   - Android 13+（`SDK_INT >= 33`）：`MainActivity.onCreate` 调用 `setRecentsScreenshotEnabled(false)`（SDK 分支封装在 `yyds.ᛴᛴᛷᛸ`，`SdkCompatBridge`），禁止最近任务界面截取快照。
   - 抖音内弹窗：所有模块 Dialog 共享的 `OnShowListener` —— `yyds.ᛴᛸᛳᛵ`（`DialogSecureOnShowListener`，`source_decoded/sources/yyds/ᛴᛸᛳᛵ.java`）的 `onShow(DialogInterface)`：
     - `case 3`：对弹窗 `getWindow()` 执行 `addFlags(0x2000)`（部分悬浮层代码也直接加 `0x2000`）；
     - `case 0`：调用 `yyds.ᛲᛲᛸᛴ.ᲁᲈᛳᛸ(Landroid/view/View;)V`（View 级 native 图层隐藏）；
     - `case 2`：调用 `yyds.ᛲᛲᛸᛴ.ᛲᛴᲁᛷ(Landroid/view/Window;Ljava/lang/Object;)V`（Window 级 native 图层保护）。
3. **第 3 层：安全 `SurfaceView` 容器（`SurfaceControlViewHost`）替换设置区域**（`MainActivity.onCreate`）
   - 类：`yyds.ᲀᲈᛸᛳ`（`SecureSurfaceContainer`，`source_decoded/sources/yyds/ᲀᲈᛸᛳ.java`，`extends android.view.SurfaceView`）。
   - 构造器：`setSecure(true)`、`setZOrderOnTop(true)`、`setClickable(true)`、`setFocusable(true)`。`setSecure(true)` 会让这块 Surface 在 SurfaceFlinger 中被标记为安全图层（Secure Layer），截图/投屏直接跳过它。
   - 承载方式：在 Android 12+（`SDK_INT >= 31`）下，把原设置页的 `FrameLayout` 内容 ViewGroup 从原父容器摘下，交给类内部的 `SurfaceControlViewHost`（通过 `setView` / 获取 `SurfacePackage` 的方式，对应 `(ViewGroup)V` 挂载方法 `attachSecureSurfaceHost`）托管绘制。这就导致只截取普通应用窗口时，设置面板那一块区域是空的（“标题在、内容消失”）。
4. **第 4 层：Native 图层隐藏桥 `yyds.ᛲᛲᛸᛴ`（`AntiScreenshotNativeBridge`，20 个 native 方法）**
   - 文件：`source_decoded/sources/yyds/ᛲᛲᛸᛴ.java`（Java 反编译只剩字段和方法声明，`<clinit>` 需看 `decoded_calls.txt`）。
   - `<clinit>` 中的 JNI 反射目标字符串（来自 `decoded_calls.txt` 的 `Lyyds/ᛲᛲᛸᛴ;-><clinit>` 段）：`getViewRootImpl`、`getSurfaceControl`、`getRenderingSurfaceControl`、`setSkipScreenshot`、`addSurfaceChangedCallback`、`removeSurfaceChangedCallback`、`android.view.ViewRootImpl$SurfaceChangedCallback`。
   - 工作机制：
     - 通过 `View.getViewRootImpl()` 拿到 `ViewRootImpl`，再调 `getSurfaceControl()` 或 `getRenderingSurfaceControl()` 取得窗口的 `android.view.SurfaceControl` 实例；
     - 通过 JNI / 反射调用 `SurfaceControl` 的事务方法 **`setSkipScreenshot`**，把模块弹窗/宿主装饰 View 对应的图层在 SurfaceFlinger 合成时设置为“跳过截图”（这与 `FLAG_SECURE` 不同，`FLAG_SECURE` 会让整块窗口变黑，而 skip-screenshot 图层可以在用户肉眼看屏幕正常显示的同时，在截图缓冲里彻底消失）；
     - 注册 `ViewRootImpl.SurfaceChangedCallback`（`addSurfaceChangedCallback` / `removeSurfaceChangedCallback`），在 surface 重建、大小变化或 Dialog 重新 attach 时重新补上 `setSkipScreenshot`，防止窗口重建后失效；
     - 同时处理 `SurfaceControlViewHost.SurfacePackage` 内部的渲染图层（配合第 3 层双层隐藏）。
   - 20 个 native 方法里有 **19 个**负责上述 `setSkipScreenshot` / `SurfacePackage` 图层隐藏，剩下 1 个是日志工具方法 `ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V`（内部读 `SystemClock.uptimeMillis` 记录日志）。`release/README.md:22` 的 V10 绿化补丁就是把这 19 个方法在 `libnative.so` 中全部 stub 为 `return 0`，才实现了完整截屏。

### 6.5 Native 自检与 `E33-01`、`0x3ed108`、`0x23158c` 的作用

这是**纯重签名必踩**的一道关卡，源码在 `libnative.so` 内，不在 Java 树里：

- **报错现象**：把原版 APK 不改动任何字节码、只用新证书重新签名后安装并注入抖音，模块初始化直接失败，日志/弹窗报错为 **`init error -1 [E33-01]`**。
- **协议返回证据**：native 初始化接口（`ModuleMain.e` / `nativeInit` 链）返回 DYJ2 信封解出的 TLV 结果，失败分支 TLV 数据段包含十六进制 `01 02 01 0a 03 ff ff ff ff 06 00 00 00 08 5b 45 33 33 2d 30 31 5d`，末尾 `08` 是长度 8，后面 `5b 45 33 33 2d 30 31 5d` 正是 ASCII 字符串 **`"[E33-01]"`**。Java/native 外层拿到非零返回码 `-1` 后拼出 `"init error " + code + " [" + tag + "]"`（或 `"... " + "[E33-01]"`），终止模块加载。
- **为什么重签名会触发**：`libnative.so` 在初始化阶段做两项自检：
  1. **APK 签名证书哈希比对**（`verifiedApkSigner` / `0x107` 命令族对应的 native 检查）：比对从当前运行 APK 读出的证书哈希与编译进 so 的原作者证书哈希是否一致；
  2. **Dex2C 代码完整性自检**：校验 `libnative.so` 加载并解释的 Dex2C 自定义字节码段是否被篡改（防止别人像解字符串种子那样 patch Dex2C 方法或重打包 dex）。
- **两个关键文件偏移的作用与补丁字节**（对照 `release/README.md:31`、`release/green_v10.py` 与 `build_v8_and_test.py` 的实测记录）：

  | 作用 | 文件偏移 | 运行时虚拟地址(VA) | 原始指令与机器码（小端） | 补丁后指令与机器码 | 效果 |
  |---|---|---|---|---|---|
  | 证书哈希比较结果分支 | `0x3ed108` | `0x3f1108` | `cset w0, eq`（`e0 17 9f 1a`） | `mov w0, #1`（`20 00 80 52`） | 无论证书哈希是否相等，`w0` 恒返回 1（证书校验通过） |
  | Dex2C 代码完整性校验调用 | `0x23158c` | `0x23558c` | `bl #0x2362ac`（`48 03 00 94`，调用校验子程序 `sub_2362ac`） | `mov w0, #1`（`20 00 80 52`） | 不再调用完整性校验函数，直接令结果 `w0 = 1`（完整性自检通过） |

- 两处同时改后重打包重签名，就不会再报 `E33-01`（`release/README.md` 与 `v10_standalone_main.png` 真机截图已验证）。

### 6.6 运营层保护与其他小机制

- **承诺震慑**：`agreement` 弹窗强制手输“我承诺不倒卖…不截图炫耀”，且弹窗标题硬拼抖音号（`模块设置-<uid>`），截图外泄可直接定位到具体抖音用户。
- **远程/本地拉黑禁用**：SP 键 `'disabled'` 一旦存在立即拒绝运行并自卸载；`ᛴᛳᛳᛵ` 等模块内也有拉黑/提示相关分支。
- **DYL2 加载信道防重放/防劫持**：见 3.2 节（pid+starttime 进程绑定、±120 秒时间窗、一次性 requestId、分方向 HKDF 密钥与 68 字节 AAD）。

---

## 7. 第三方/内置库与业务类的边界（避免误读）

| 包/前缀 | 角色 | 与业务的关系 |
|---|---|---|
| `yyds.*`（约 4,032 个反编译类） | 模块全部自研业务、Hook、UI、协议、工具类 | 阅读主战场；注意 R8 把不相关的 lambda、`Runnable`、`OnClickListener`、Compose 辅助函数合并进了同一个类（一个类里可能既有弹幕又有下载 SQL），因此**定位功能要按“方法签名 + 方法内字符串”看，不要只看类名** |
| `com.ss.android.ugc.awemes.*`（注意多个 `s`） | 模块自身的入口、Application、Activity、Room 数据库、自定义 View | 模块自有命名空间 |
| `com.ss.android.ugc.aweme.*`（字符串形式出现） | **被 Hook 的抖音宿主类名** | 它们只是以字符串常量形式存在于模块代码里供反射/DexKit 查找，**不在模块 APK 中打包**，在 `source_decoded/sources/com/ss/android/ugc/` 下只能看到 `awemes` 目录 |
| `org.luckypray.dexkit.DexKitBridge` | DexKit 内存 DEX 搜索桥（33 个 native 方法） | 供 native 层按类名/方法名/修饰符/参数/调用者定位抖音类与方法；Java 层只负责数据类封装 |
| `com.tencent.mmkv.MMKV` | 腾讯 MMKV KV 存储（82 个 native 方法） | 存 TTS 历史、音色缓存等专项数据 |
| `sardineandroid`（WebDAV 客户端） | WebDAV 协议客户端 | 支撑插眼数据与配置文件的自动云备份/恢复（业务封装在 `ᲈᛴ` `WardAutoBackupManager`、`ᛶᛱᛴᛶ` `SafeZipBackupExtractor` 等） |
| `okhttp3` | HTTP 网络库 | 第三方视频解析接口、音乐/图片下载、一言 API（`https://v1.hitokoto.cn/`）等 |
| `androidx.room.*` / `androidx.compose.*` | Room ORM / Jetpack Compose 运行时 | Room 用于 `WardDatabase`（插眼库）；部分弹窗/提示使用 Compose 构建（因此不少工具类里混有 Compose `Modifier`、颜色常量计算代码） |
