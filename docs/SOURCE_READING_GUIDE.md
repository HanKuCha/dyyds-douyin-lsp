# 抖音 LSP 模块源码阅读指南（`source_decoded` 高效使用手册）

本指南回答两个问题：
1. 在字符串已解密的源码树 `source_decoded/sources/` 里，**怎么搜才不会被如尼混淆字符搞晕**；
2. 想看懂某一个具体功能（比如首页去红点、防撤回、插眼备份、TTS、反截屏、承诺门禁）时，**读哪几个文件、按什么顺序读**。

文中所有类与文件路径均已按当前工作区真实磁盘文件核对（路径相对于根目录 `D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp`）。配套语义映射表见同目录 `DEOBF_MAPPING.md` 与 `deobf_mapping.json`（把混淆名替换成易读英文名后阅读体验会大幅提升）。

---

## 1. 先认清四个数据源各自能看什么（不要只盯着 `.java`）

| 数据源（相对工作区根目录） | 包含什么 | 缺什么 / 使用时机 |
|---|---|---|
| `source_decoded/sources/`（主读，约 4,519 个 `.java`） | 字符串种子 `ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(J)` 已替换为明文 `const-string` 后重新反编译的 Java 源码；标识符（包名、类名、方法名、字段名）仍是原始如尼混淆名 | **看不到** `native`（Dex2C）方法的方法体；部分类的 `<clinit>` 被 JADX 省略或合并进其他类；大量 lambda/Runnable 被 R8 合进一个大类 |
| `apktool_out/smali/`（查精确调用、`<clinit>`、资源 ID） | 完整 Dalvik 指令：`invoke-*` 精确目标（含参数 descriptor）、`const vX, 0x660c005f` 资源整数 ID、`new-instance`、完整 `<clinit>`、`native` 修饰符、`Lcom/android/NativeUtil;->classesInit0(I)V` Dex2C 标记 | 大段方法是 `native` 没有 smali 指令体；字符串以 `const-string` 或 `ᲁᛱᛶᛷ` 种子常量形式出现（未替换种子的文件搜不到中文） |
| `decoded_calls.txt`（工作区根目录，查 `<clinit>` 与种子调用解密明文） | 共 11,842 行，格式：`Lyyds/类名;->方法名@字节码偏移 arg=种子十进制 :: '解密后的明文'`。覆盖了大量 Java 文件里没显示出来的 `<clinit>` 字符串 | 同一类里**同名重载方法**的行合并在一起（只有 `->方法名` 没有参数签名），看字符串时要注意区分属于哪个重载 |
| `sa_dy_method_ordered_strings.json`（工作区根目录，查 native/Dex2C 方法里的字符串） | 以 native 函数地址为 key，每项含 `meta`（`cls` 内部名、`name` 方法名、`sig` 精确参数返回值签名、`fn` 函数地址）和 `strings` 列表 `[字节码偏移, 明文字符串, 种子]` | 只含字符串，不含完整控制流；看控制流需配合 native 反汇编（地址即 `meta.fn`） |
| 辅助资料：`subnotes/08_apk_surface.md`、`github_repo/REPORT.md`、`release/README.md` | APK 清单/证书/资源表层总结；门禁、反截屏、native 补丁偏移的实证说明与补丁字节位置 | 属于分析笔记，引用具体结论时以源码/smali/二进制复核为准（本目录 `ARCHITECTURE.md` 已做交叉核对） |

**重要心法：区分三类字符串来源**
- **模块自己的中文提示/日志**（如 `'保存TTS历史记录失败'`、`'请先登录抖音'`、`'弹幕随机颜色已应用到正文样式'`）——最能直接定位功能类。
- **抖音宿主的类名/方法名字符串**（如 `'com.ss.android.ugc.aweme.poi.model.PoiStruct'`、`'getCommentDiggCountFormatter'`、`'getMainActivityClass'`）——说明这个类在 Hook 哪个宿主组件。注意：`com.ss.android.ugc.aweme.*` 只是字符串，模块自己的包是 `com.ss.android.ugc.awemes`（多个 `s`）。
- **配置 Key / SP 键 / JSON 字段名**（如 `'homeTopKeyWord'`、`'tts_history_list'`、`'category_preferences'`、`'agreement_time'`）——ASCII 字符，最适合写进命令行搜索，不会有编码问题。

---

## 2. 如何高效检索 `source_decoded`（避坑指南）

### 2.1 绝对不要做的事

1. **不要搜单个如尼字符**（例如只搜 `ᛶ` 或 `ᛴ`）：如尼字符高度相似（`ᛲ` U+16B2 与 `Ჲ` U+1CB2、`ᛵ` 与 `ᛴ` 肉眼难辨）、部分终端字体缺字形显示成豆腐块，而且 `ᛶᛴᛵᲁ` 这种名字在 4,000 多个类里作为方法名/字段名出现了几千次（模块统一把入口/构造器/`invoke`/`<init>` 重命名成了固定几个如尼词）。
2. **不要在 Windows PowerShell 的 `python -c "..."` 命令行里直接粘贴如尼文或中文**：PowerShell 会把脚本编码转成 GBK/CP936，轻则报 `SyntaxError` 乱码，重则找错字符导致假阴性（明明有却搜不到）。
3. **不要把 `native` 方法当成“空实现、没逻辑”**：本模块 340 个类有 1,127 个 `native` 方法，核心 Hook 安装、配置读写、DexKit 搜索恰恰都放在 native（Dex2C）里。看到 `public final native void ᛴᛱᛲᛵ();` 应该立刻想到：它的函数体在 `libnative.so` 里，字符串在 `sa_dy_method_ordered_strings.json` 里。

### 2.2 推荐的 5 种检索姿势（按命中率排序）

1. **搜中文功能词 / 中文日志**（最直观，用 VS Code / Cursor / Notepad++ 等编辑器全局搜索，编码自动按 UTF-8 处理）：
   - 想找人声朗读/语音替换 -> 搜 `'音色'`、`'tts_history_list'`、`'语音条'`；
   - 想找评论点赞真实数 -> 搜 `'评论点赞真实数量'`；
   - 想找隐藏极速版金币挂件 -> 搜 `'极速版左上角金币挂件'`、`'极速版右上角赚钱入口'`；
   - 想找青少年模式弹窗拦截 -> 搜 `'TeenModeFlavorServiceDefaultImpl'`、`'TeenBlockUsageTrigger'`。
2. **搜抖音宿主类名或特征方法名（纯 ASCII）**：
   - 例：搜 `com.ss.android.ugc.aweme.detail.ui.DetailActivity` 或 `BatchDetailModel` -> 直接命中 `WardFeedHook`；
   - 例：搜 `com.bytedance.ies.abmock.ABManager` -> 直接命中 AB 实验开关 Hook；
   - 例：搜 `CellComposeAdapter` 或 `dy_xposed_chat_message_time` -> 直接命中聊天消息时间 Hook。
3. **搜偏好 key、表名、JSON 字段名或 magic 字符串（纯 ASCII）**：
   - 搜 `'agreement_time'` 或 `'bb50b81ef7091ca50b8a3983fb76a903'` -> 命中承诺门禁与签名校验；
   - 搜 `dy-jni-loader/v2` 或 `DYL2` -> 命中安全加载协议编解码器；
   - 搜 `tts_voice_list_cache_` 或 `category_preferences` -> 命中对应存储类；
   - 搜 `ward_items` 或 `RoomDatabase` -> 命中 Room 插眼数据库与 DAO 实现。
4. **用方法签名后缀 + 父类/接口缩小范围**（适合搜同名方法如 `invoke` / `ᛶᛴᛵᲁ` / `ᛴᛱᛲᛵ`）：
   - 找所有 Dialog 显示监听：搜 `Landroid/content/DialogInterface;->getWindow` 或 `onShow(Landroid/content/DialogInterface;)`；
   - 找继承了 Hook 基类的类：在 smali 目录搜 `.super Lyyds/ᛳᛲᛴᲀ;`（共 71 个子类，可用脚本一次性筛出，不要肉眼看如尼类名）；
   - 找 Hook 安装方法：搜 `.method.*native.*ᛴᛱᛲᛵ\(\)V`（在编辑器正则搜索中）或搜 `hookBefore` / `hookAfter`（`ᛳᛲᛴᲀ` 基类的英文方法名**没有被混淆**！）。
5. **用 `DexKitFeatureTargetEnum` 的中文功能标签反查**：
   - `yyds.ᛴᲈᛵᛷ` 是目标方法枚举表，每个枚举常量在 `<clinit>` 里对应 `[英文常量名, 目标方法名提示, 中文功能分类]`（例如 `'GET_HOME_TOP_RED_POINT' / '隐藏首页顶部红点'`、`'GET_HOME_BOTTOM_MESSAGE_BADGE_RENDER' / '隐藏底栏消息角标'`、`'GET_ENCODE_LIVE_PHOTO' / '实况'`、`'GET_MARK_CONVERSATION_READ_DO_REQUEST' / '已读状态'`）。
   - 先在这个枚举文件里用中文功能名找到对应枚举字段名，再到 smali 里搜 `Lyyds/ᛴᲈᛵᛷ;->字段名` 的 `sget-object` 引用，就能找到**所有使用该目标方法的功能类**（对没有直接中文日志的 Dex2C Hook 子类尤其有效）。

### 2.3 看懂 R8 合并类与混淆名的三个诀窍

- **诀窍 1：同名如尼方法靠 descriptor（括号里的参数类型 + 返回值）区分**。本模块几乎每个类的方法都叫 `ᛶᛴᛵᲁ`、`ᲈᛵᲇᛶ`、`ᲇᛲᛲᛳ`、`ᛴᛱᛲᛵ` 这几个固定词。读代码或映射时永远看 `方法名(参数类型)返回值`，例如 `ᛶᛴᛵᲁ(Ljava/lang/String;)V` 和 `ᛶᛴᛵᲁ(Landroid/content/Context;)V` 是完全不相干的两个方法。
- **诀窍 2：一个类里混杂多件事，是 R8 横向合并（horizontal merging）的结果**。例如 `ᲈᛳᛷᛷ` 里既有签名校验/承诺门禁/自卸载，又有 Compose 布局和 dp 换算；`ᲈᲀᛳᛷ` 里既有配置委托工厂，又有 HSV 颜色转换和底部弹窗样式。遇到这种类：按方法块（或方法内的字符串特征）阅读，不要试图给整个类贴单一业务标签。本目录 `deobf_mapping.json` 对这些“合并工具类”采用**精确到方法签名**的映射，就是为了解决这个问题。
- **诀窍 3：Kotlin 字节码痕迹别当成业务逻辑**。`yyds.ᲇᛶᛲᛵ`（`PropertyReference1`）和 `yyds.ᲁᲇᛸᲁ`（`Reflection`）出现在所有 `by 委托` 属性的 `<clinit>` 里，是 Kotlin 标准属性委托模板代码（其中 `ᲁᲇᛸᲁ.ᲈᛵᲇᛶ` 方法体只有一句 `.getClass()` 空操作），可以直接跳过不看。同理 `ᲇᲀᛶᛲ` 是 Kotlin `Pair`（`first`/`second` 打包），`ᲇᲀᲀᲀ` 等含 `System.currentTimeMillis` 的小类是数值/时间工具。

### 2.4 查 Dex2C native 方法字符串的 Python 小模板

当你看到一个 `native` 方法想知道它内部用了哪些字符串时，写一个 `.py` 脚本（不要写进 `python -c`）用如下逻辑查询（保存为 UTF-8 运行 `python -X utf8 find_native.py`）：

``python
import json
sa = json.load(open(r"D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\sa_dy_method_ordered_strings.json", encoding="utf-8"))
for k, v in sa.items():
    m = v.get("meta", {})
    # 按中文功能字符串模糊反查（不知道如尼类名也能用！）：
    if any("弹幕" in s[1] for s in v.get("strings", []) if len(s) > 1 and isinstance(s[1], str)):
        print(hex(m.get("fn", 0)), m.get("cls"), m.get("name"), m.get("sig"))
        print("  strings:", [s[1] for s in v.get("strings", [])])
``

反过来，已知类和方法名想查它的 native 函数地址，就筛 `m.get("cls") == "yyds/xxx" and m.get("name") == "yyy" and m.get("sig") == "(...)..."`，拿到 `fn`（十进制函数地址）后即可去 `libnative.so` 对应虚拟地址看反汇编。

---

## 3. 按功能域的阅读导航清单（每域 3~8 个核心文件）

下面每个条目都给出了**核心文件路径**（`[Java]` 表示在 `source_decoded/sources/` 下直接读 Java；`[Smali]` 表示必须看 smali 或 `decoded_calls.txt`，因为 Java 文件不完整或没有）、**它在该功能里负责什么**以及**建议阅读顺序/重点方法**。

### 3.1 模块入口、全局上下文与 Hook 基座（建议最先读，共 5 个）

1. `source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java` —— Xposed 入口父类，加载 `native`/`mmkv` so 库，声明 `native byte[] e(byte[])`（DYJ2 信封入口），实现 `onModuleLoaded` 与 `onPackageLoaded` 两个回调并把参数包装成 `ᛶᛵᲇᛳ` / `ᛳᛳᲁᛲ` 交给 `ModuleMain`。
2. `source_decoded/sources/com/ss/android/ugc/awemes/ModuleMain.java` —— Xposed 入口实现类；负责过滤非首包、MIUI 内容捕捉进程和隔离进程，初始化全局上下文 `ᛴᲁᲀᛱ`，最后调 `ᛱᛲᲈᛵ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ()` 启动 Hook 编排。
3. `source_decoded/sources/yyds/ᛴᲁᲀᛱ.java`（即 `yyds.ᛴᲁᲀᛱ`）—— **全局运行时上下文单例**。存 moduleMain、PackageLoadedParam、ApplicationInfo、宿主 ClassLoader、processName、模块资源 `Resources`；提供 `getRemotePreferences` 访问入口（`ᛲᛴᲁᛷ()` 返回 `XposedModule`）、`ensureModuleResources` / `wrapModuleResourcesContext` 资源包装方法。
4. `source_decoded/sources/yyds/ᛳᛲᛴᲀ.java`（`BaseFeatureHook`）—— **所有业务 Hook 的抽象基类**。核心读三处：`ᲇᛵᲀᛷ()`（模板方法，捕获并记录 `"hook error"`）、`ᛴᛱᛲᛵ()`（默认空实现/部分子类覆写安装逻辑）、`hookBefore`/`hookAfter`/替换封装（内部调 LibXposed `XposedModule.hook(executable).intercept(...)`，回调转发给 `ᛸᛸᛷᛶ`）。
5. `source_decoded/sources/yyds/ᛱᛲᲈᛵ.java`（`EntryHookOrchestrator`）—— 主入口编排器。Java 里只有 `public final native void ᛴᛱᛲᛵ()` 声明；真正的安装顺序在 `libnative.so` 中。理解它只需知道它负责拉起 DexKit 解析和各 `BaseFeatureHook` 子类。

### 3.2 字符串解密、native 命令派发与 DYL2 安全加载协议（共 7 个）

1. `source_decoded/sources/yyds/ᲁᛱᛶᛷ.java` —— 字符串解密器 `ᛸᛳᛶᲁ(long)`（41 段 x 8191 字符池）。在 `source_decoded` 里大部分调用已被替换成明文，所以只在 smali 里还能看见它的 `invoke-static` 指令。
2. `source_decoded/sources/yyds/ᲇᛴᛲᛵ.java`（`yyds.ᲇᛴᛲᛵ`）—— native 命令 RPC 门面。看 `<clinit>` 的 Map（`nativeInit`/`0x101`、`loadConfig`/`0x102`、`copyAuthInfo`/`0x103`、`decodeAuthInfo`/`0x104`、`bind`/`0x105`、`verifiedApkSigner`/`0x107`）和唯一 native 方法 `ᛶᛴᛵᲁ(String, Object...)`。
3. `source_decoded/sources/yyds/ᛶᛲᛲᛶ.java` —— `ᲇᛴᛲᛵ` 返回的结果包装类 `ᛶᛲᛲᛶ`；看它的构造器与 `'unknown native error'` 默认错误文本即可明白命令返回值结构。
4. `source_decoded/sources/yyds/ᛵᛲᛸᛴ.java`（`yyds.ᛵᛲᛸᛴ`）—— **DYL2 协议编解码核心**（347 行纯 Java，强烈推荐完整细读）。重点按顺序读：
   - 密钥派生方法 `ᲇᛲᛲᛳ`（两段 32 字节 XOR 出主密钥 + HMAC/HKDF 拼 `dy-jni-loader/v2/request|response` 标签）；
   - 构造请求方法 `ᲇᛸᛵᛶ(Ljava/lang/String;)`（`0x106` 命令的 TLV 载荷 + 68 字节头 + AES-GCM 以头作 AAD）；
   - 校验响应方法 `ᛸᛲᛵᲁ(Lyyds/ᛲᛲᲇᛸ;[B)V`（一次性消费 CAS、`DYL2`/版本 2/类型 2/头长 68 校验、requestId 比对、±120000ms 时间窗、GCM 解密、TLV tag 1/2 校验，错误抛 `'secure native loader rejected response'`）。
5. `source_decoded/sources/yyds/ᛲᛲᲇᛸ.java`（`yyds.ᛲᛲᲇᛸ`）—— DYL2 请求句柄，保存 requestId、envelope 字节与防重放 `AtomicBoolean`。
6. `source_decoded/sources/yyds/ᛵᛴᲈᛲ.java` —— DYL2 内部的 TLV 二进制读取与字段边界检查工具（配合主类里解析响应 TLV 的部分一起看）。
7. `source_decoded/sources/yyds/ᲀᛵᛴᛶ.java` —— HMAC-SHA256 / HKDF 与字节数组异或、资源关闭异常抑制工具类（`DYL2` 的密码学原语都在这调用）。

### 3.3 DexKit 目标定位与目标方法引用（共 5 个）

1. `source_decoded/sources/yyds/ᛴᲈᛵᛷ.java`（`DexKitFeatureTargetEnum`）—— **全模块功能目标的总目录枚举**。Java 的 `<clinit>` 可能看不全，强烈建议用 `decoded_calls.txt` 中 `Lyyds/ᛴᲈᛵᛷ;-><clinit>` 的三联组（如 `'GET_ENCODE_LIVE_PHOTO'`、`'getEncodeLivePhoto'`、`'实况'`）对照 smali 字段名阅读。想看“模块一共 Hook 了抖音哪些点”，读这一个文件就够了。
2. `source_decoded/sources/yyds/ᛸᛳᛱ.java`（`yyds.ᛸᛳᛱ`）—— DexKit 方法/类解析门面（68 个 native 方法）。看它的方法返回类型：`ᲁᛷᲁᛳ` 是方法引用包装、`ᛱᛳᛳᛵ` 是类名引用包装；Java 源码里主要用来查方法签名特征和 `strings_full`（已提取在 `sa_dy_method_ordered_strings.json`）。
3. `source_decoded/sources/yyds/ᲁᛷᲁᛳ.java`（`DexTargetMethodRef`）—— DexKit 找到目标后的**Java 反射解析器**：`ᲈᛵᲇᛶ(ClassLoader, Boolean)` 返回 `java.lang.reflect.Method`，`ᛶᛴᛵᲁ(ClassLoader)` 返回 `java.lang.reflect.Constructor`。它是 native DexKit 结果与 Java `MethodHook` 之间的桥梁。
4. `source_decoded/sources/org/luckypray/dexkit/DexKitBridge.java` —— DexKit 官方桥类（33 个 native 方法），用来了解 DexKit 支持哪些查询原语（按类名、方法名、参数类型、调用者 opcode 匹配等）。模块里它由 native 层通过 JNI 驱动。
5. 拿一个纯 Java 实现的 Hook 子类练手（最能看清从 DexKit 解析到挂 Hook 的全流程）：`source_decoded/sources/yyds/ᛲᛴᛷᛶ.java`（`yyds.ᛲᛴᛷᛶ`）。它的 `ᛴᛱᛲᛵ()` 是 Java 方法，明文字符串包含 `'getCommentDiggCountFormatter'`、`'评论点赞真实数量'`、`'加载评论点赞数量作用域失败: '`，可以直接看到怎么解析宿主格式化方法、怎么 hookBefore 替换返回值。

### 3.4 配置定义、属性委托与跨进程偏好存储（共 8 个）

按下面顺序读，彻底搞懂 228 个配置怎么定义、怎么存、怎么跨进程同步：

1. `source_decoded/sources/yyds/ᛷᛸᛵᛴ.java`（`yyds.ᛷᛸᛵᛴ`）—— **228 个业务开关定义总表**。看 `<clinit>`（Java 中已解密出大量 `homeTopKeyWord`、`hideHomeTopRedDot` 等属性名）和 106 个 native getter。复杂映射配置（如底栏文字替换表）在 `<clinit>` 里用 `Pair`（`ᲇᲀᛶᛲ`）和 `LinkedHashSet` 构造默认值。
2. `source_decoded/sources/yyds/ᲈᲀᲈᲀ.java`（`yyds.ᲈᲀᲈᲀ`）—— 属性委托类（仅 37 行）。看懂 `getValue`/`setValue` 如何调 getter/setter lambda、如何更新全局修改时间戳 `ᛸᛲᛵᲁ`、如何把监听器塞进静态 `LinkedHashMap`。
3. `source_decoded/sources/yyds/ᲈᲀᛳᛷ.java` —— **R8 大合并类**，只看它的 `ᛴᛱᛲᛵ(Ljava/lang/Object;)Lyyds/ᲈᲀᲈᲀ;` 和静态初始化方法（配置委托工厂）：根据默认值是 Boolean/Int/Long/Float/String/Set 选择不同 byte 分支，返回配置委托。该类里其它 HSV 颜色转换、底部弹窗样式、`ab_test_observed_catalog` 等方法是无关代码，可忽略。
4. `source_decoded/sources/yyds/ᛴᛶᲈᛱ.java` —— 上面工厂产出的 getter/setter lambda 类。**打开它的 `.smali` 看**（Java 里只有空壳）：唯一执行方法 `ᛴᛱᛲᛵ(Object,Object)` 是 `native`（Dex2C），证明主开关实际读写持久化 KV 在 native 层。
5. `source_decoded/sources/yyds/ᛶᲇᲁᲇ.java`（`yyds.ᛶᲇᲁᲇ`）—— 字节码分支式依赖提供者 lambda。看 case 5（`getRemotePreferences("xy")`）、case 1（PackageLoadedParam 包装）、case 4（模块 APK `sourceDir`）、case 26/27/28（MMKV 实例）。
6. `source_decoded/sources/yyds/ᛸᛲᛱᛱ.java`（`yyds.ᛸᛲᛱᛱ`）—— **独立 App 用的跨进程 SharedPreferences 读端**。核心看静态工厂 `ᛶᛴᛵᲁ(ᛶᛵᲀᛱ, String)`：直接向 `IXposedService` Binder 发 `transact(21, ...)` 拉取 `Bundle` 里的 `"map"` 并缓存成不可变 Map，所有 `getXxx` 都查内存缓存。
7. `source_decoded/sources/yyds/ᛶᛴᛳᛶ.java`（`yyds.ᛶᛴᛳᛶ`）—— **RemotePreferences 写端（Editor）**。看 `putXxx`/`remove`/`clear` 怎么暂存改动、`ᛶᛴᛵᲁ()` 怎么打包 `Bundle`（`clear`/`delete`/`put`）、`commit()`（同步调 `ᛵᛶᛴᲁ.ᲇᛲᛲᛳ` 发 Binder）与 `apply()`（丢进线程池跑 `ᲈᲈᲁᲀ` 的 case 17）的区别。
8. `source_decoded/sources/yyds/ᲈᛶᛸᛱ.java`（`yyds.ᲈᛶᛸᛱ`）—— 普通本地 SharedPreferences 例子：文件 `'category_preferences'`，存视频分类标签的增删改和 `last_selected_category`，预置 `'❤️ 美女'`、`'😄 有趣'` 等 13 个标签。

### 3.5 独立 App 界面、桌面图标与 LibXposed Service 通信（共 6 个）

1. `source_decoded/sources/com/ss/android/ugc/awemes/MainApp.java` —— Application 入口：`<init>` `loadLibrary("native")`，`onCreate` 调 `ᛷᛳᛲᛴ.ᛶᛴᛵᲁ(this)` 连接框架的 `XposedService`；静态字段存当前服务连接和 `CopyOnWriteArraySet` 回调集合。
2. `source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java` —— 独立 App 主界面（1 万多行的大合并 Activity，**不要从头顺着读，按关键词定位**）：
   - 搜 `onCreate(` 看防截屏三步加固与初始布局；
   - 搜 `onStart(` 看承诺门禁触发（投递 case 13）；
   - 搜 `'模块版本'`、`launcherIconSwitch`、`moduleOverviewCard` 看版本显示、激活状态、桌面图标开关与长按重置门禁。
3. `source_decoded/sources/yyds/ᛷᛳᛲᛴ.java`（`yyds.ᛷᛳᛲᛴ`）—— 日志 tag 为 `'XposedServiceHelper'` 的服务连接器：负责绑定/重连 LibXposed `XposedService`、维护 `XposedService` 包装对象集合，并把服务上线事件分发到 `MainActivity.runOnUiThread`（通过 `ᲈᲈᲁᲀ` 的 case 13 等分支）。
4. `source_decoded/sources/yyds/ᛶᛵᲀᛱ.java` —— `XposedService` 的包装类：持有真实 `XposedService`（字段 `ᛶᛴᛵᲁ` 类型 `ᛵᛶᛴᲁ`）以及其底层 Binder（`linkToDeath` 死亡通知）、远程调用方法（如 `ᲇᛲᛲᛳ(Bundle, String)`）。
5. `apktool_out/smali/com/ss/android/ugc/awemes/ᛶᛴᛵᲁ.smali`（`InstalledHostScanner`）—— 扫描系统已安装应用、匹配 `assets/versions.json` 判断适配版本、处理“读取应用列表权限”说明弹窗的逻辑。
6. `source_decoded/sources/com/ss/android/ugc/awemes/ui/ProgressParticleView.java` —— 独立 App 里的自定义进度/粒子动画 View（纯 UI 装饰，可快速扫过）。

### 3.6 抖音内“模块设置”弹窗、搜索与二级配置菜单（共 6 个代码文件 + 2 个资源文件）

1. `source_decoded/sources/yyds/ᛴᛳᛳᛵ.java`（`yyds.ᛴᛳᛳᛵ`）—— **抖音内“模块设置”弹窗总控**。重点读入口方法 `public static void ᲇᛴᲈᲈ(Landroid/content/Context;)V`（Java 里同名方法；smali 在 `apktool_out/smali/yyds/ᛴᛳᛳᛵ.smali:15129` 起，`0x660c005f` 布局 inflate 在 smali 15352 行附近）。看登录检查（`'请先登录抖音'`）、`ensureModuleResources`/`wrapModuleResourcesContext` 资源包装、`'模块设置-' + getCurUserId()` 标题拼接、搜索框过滤和各个 Switch 的绑定。
2. `apktool_out/res/layout/dialog_setting_layout.xml` —— 全量设置面板布局（147 KB，纯系统控件）。建议直接按控件 id 搜（如 `hideHomeTopRedDotSwitch`、`autoPlaySwitch`、`bottomTabIconOverrideLayout`），拿这些 id 字符串去 `ᛴᛳᛳᛵ.java` 里搜绑定逻辑（注意模块用 `getResources().getIdentifier(...)` 或混淆 int 常量引用 id，搜不到 id 字符串时去 `apktool_out/res/values/public.xml` 查十六进制 id 再搜 `0x` 常量）。
3. `apktool_out/res/values/public.xml` —— 资源 ID 对照表。凡是 smali 里看到 `const vX, 0x66xxxxxx` 形式的布局/控件/字符串资源 ID，都在这里反查资源名。
4. `source_decoded/sources/yyds/ᛱᛷᲇᛸ.java`（`yyds.ᛱᛷᲇᛸ`）—— 自定义圆角/标题/按钮 Dialog 构建器（含窗口背景、宽高、阴影与按钮回调组装），很多二级弹窗由它构建。
5. `source_decoded/sources/yyds/ᲇᲁᲇᲁ.java`（`yyds.ᲇᲁᲇᲁ`）—— 设置分类导航与主题模式（`'跟随系统'`/`'跟随抖音'`）选择逻辑，负责设置页分类切换时的视图绑定。
6. `source_decoded/sources/yyds/ᲁᲁᛴᛶ.java`（`yyds.ᲁᲁᛴᛶ`）—— 大量 `(Landroid/view/View;)V` 的 `native` 方法构建各专项开关子菜单（如评论弹窗菜单项勾选、主页提示开关列表）。它的字符串列表在 `sa_dy_method_ordered_strings.json` 里按方法签名查得最清楚。
   - 补充弹窗小类（看具体弹窗时读）：`source_decoded/sources/yyds/ᛶᛸᛵᛶ.java`（输入抖音号查用户主页）、`source_decoded/sources/yyds/ᲈᛶᛱᛳ.java`（WebDAV 设置保存与编辑确认回调）、`source_decoded/sources/yyds/ᲈᛳᛷᛷ.java` 里的 `'重新隐藏首页底栏内容失败'` 等 UI 辅助方法。

### 3.7 承诺门禁、签名校验、自卸载与重签名保护（共 4 个 + 2 份参考）

1. `source_decoded/sources/yyds/ᲈᛳᛷᛷ.java`（`yyds.ᲈᛳᛷᛷ`）—— **只读两个方法，别被类里其它 Compose/UI 代码干扰**：
   - `ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity;Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V`：承诺门禁主逻辑（查 `'disabled'`、30 天 `'agreement'`/`'agreement_time'` 窗口、证书 MD5 比对 `'bb50b81ef7091ca50b8a3983fb76a903'`、45 秒倒计时与 `'朕同意 ('`、完整承诺文案输入校验）。配套看它的同意/取消点击回调方法（如 `ᲇᛴᲁᛸ`）。
   - `Ჲᲀᛳᛶ(Landroid/content/Context;)V`：自卸载（发 `'android.intent.action.DELETE'` `package:com.ss.android.ugc.aweme.yyds` 或跳 `'android.settings.APPLICATION_DETAILS_SETTINGS'`）。smali 里该方法名显示为 `Ჲᲀᛳᛶ`（`release/README.md` 记录为 `ᛲᲀᛳᛶ` 时以实际 smali 指令签名为准，用参数 `(Landroid/content/Context;)V` 在类里精确定位）。
2. `source_decoded/sources/yyds/ᲈᲈᲁᲀ.java`（`yyds.ᲈᲈᲁᲀ`）—— 全局通用 `Runnable` 分发类（R8 合并了大量 lambda）。只看 `run()` 方法的 **`case 13`**（调 `ᲈᛳᛷᛷ.ᛶᲈᛸ` 跑门禁）和 **`case 17`**（RemotePreferences `commit` Bundle 异步提交）即可；这个类里其余 case（`'根据抖音号打开用户主页'`、`'重新隐藏首页底栏内容失败'` 等）可作为按功能搜任务的索引。
3. `source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java` —— 门禁的三处 Java 触发入口（`onStart`、与 `XposedProvider.call` 相关的回调、`ᛷᛳᛲᛴ` 服务连接回调），以及长按模块概览卡片传 `Boolean.TRUE` 重置门禁的位置。
4. `source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java` 与同包 `ModuleMain.java` —— 看 `ModuleMain.e(byte[])` 的位置；它是 DYJ2 native 自检/初始化失败（`E33-01`）的对外出入口。
5. `release/README.md`（工作区 `release/README.md`）—— 绿化实测记录：列出承诺门禁两处 `return-void` 补丁位置、弹窗标题拼接位置、反截屏各层位置，以及 `libnative.so` 中 `0x3ed108`（`cset w0, eq` -> `mov w0, #1` 过证书比对）和 `0x23158c`（`bl #0x2362ac` -> `mov w0, #1` 过 Dex2C 完整性校验）的精确偏移与机器码。
6. `github_repo/REPORT.md` —— 前期的模块保护机制与调用链审计报告（含 `ᲈᲈᲁᲀ` case 13 触发链、`2592000000L` 30 天窗口、门禁字符串证据），与本目录 `ARCHITECTURE.md` 对照阅读。

### 3.8 反截屏与图层隐藏（四条防线，共 5 个代码文件 + 2 份辅助）

1. `source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java` —— 第 1、2、3 层的总入口：在 `onCreate` 中定位 `addFlags(0x2000)`（FLAG_SECURE）、SDK 33 时的 `setRecentsScreenshotEnabled(false)`、SDK 31 时实例化 `ᲀᲈᛸᛳ` 替换设置区域 `FrameLayout` 的代码块。
2. `source_decoded/sources/yyds/ᲀᲈᛸᛳ.java`（`yyds.ᲀᲈᛸᛳ`）—— **安全 `SurfaceView` 容器**（`extends SurfaceView`）。读它的构造器（`setSecure(true)`、`setZOrderOnTop(true)`）和挂载 ViewGroup 的方法（把原设置面板 ViewGroup 从旧父容器移除，通过 `SurfaceControlViewHost` 接管渲染，产出 `SurfacePackage`）。
3. `source_decoded/sources/yyds/ᛴᛸᛳᛵ.java`（`yyds.ᛴᛸᛳᛵ`）—— 模块 Dialog 共享的 `OnShowListener`，建议直接看它的 smali（`apktool_out/smali/yyds/ᛴᛸᛳᛵ.smali`）看 `onShow` 里的 switch 分派：case 3 给 Window `addFlags(0x2000)`；case 0 调 `ᛲᛲᛸᛴ.ᲁᲈᛳᛸ(View)`；case 2 调 `ᛲᛲᛸᛴ.ᛲᛴᲁᛷ(Window, Object)`。
4. `source_decoded/sources/yyds/ᛲᛲᛸᛴ.java`（`yyds.ᛲᛲᛸᛴ`）—— **20 个 native 方法的 JNI 反截屏桥**。Java 文件里看不到 `<clinit>`，请用文本搜索在 `decoded_calls.txt` 里搜 `Lyyds/ᛲᛲᛸᛴ;-><clinit>`，即可看到全部 7 个关键 JNI 字符串：`getViewRootImpl`、`getSurfaceControl`、`getRenderingSurfaceControl`、`setSkipScreenshot`、`addSurfaceChangedCallback`、`removeSurfaceChangedCallback`、`android.view.ViewRootImpl$SurfaceChangedCallback`。其 20 个 native 方法各自的方法签名在 `apktool_out/smali/yyds/ᛲᛲᛸᛴ.smali` 中查看（`(View)V`、`(Window,Object)V`、`(SurfacePackage)Z` 等），参数类型直接告诉你该方法接收什么对象去做图层隐藏。
5. `source_decoded/sources/yyds/ᛴᛴᛷᛸ.java`（`SdkCompatBridge`）—— Android 版本兼容封装，查 `setRecentsScreenshotEnabled` 等 API 31/33 分支辅助方法。
6. 辅助对照：`release/README.md`（19 个 JNI 桥方法在 so 中 stub 为 `return 0` 的说明）与 `apktool_out/AndroidManifest.xml`（确认没有 `FLAG_SECURE` 静态声明，全是代码动态加的）。

### 3.9 首页、底栏、视频播放与界面净化 Hook 群（精选 8 个）

> 这批类的安装方法 `ᛴᛱᛲᛵ()` 大多是 `native`（Dex2C），Java 文件可能只有字段声明；**阅读顺序建议：先看本目录映射表确认职责 -> 看该类 Java 中非 native 的方法 -> 去 `sa_dy_method_ordered_strings.json` 按 `cls` 过滤该类所有 native 方法对应的字符串**。

1. `source_decoded/sources/yyds/ᛵᲁᛴᛶ.java`（`yyds.ᛵᲁᛴᛶ`）—— 首页自动播放/返回刷新/非公开召回控制。特征串 `'DyydsAutoPlay'`、`'homepage_fresh'`、`'homepage_hot'`、`'点返回刷新视频'`、`'忽略首页推荐非公开内容召回'`、`'getHomeFeedSafetyRecallResult'`、`'backRefreshStrategy'`。
2. `source_decoded/sources/yyds/ᛵᛱᲁᛴ.java`（`yyds.ᛵᛱᲁᛴ`）—— 首页底部菜单图标替换与刷新（对应配置 `homeBottomIconOverrides`；相关字符串 `'刷新视频右侧自定义图标失败: '` 在 `ᲈᲈᲁᲀ` 分发器里也可互参）。
3. `source_decoded/sources/yyds/ᛲᲈᛶᛷ.java` —— 底栏中间“+”发布按钮隐藏/替换（对应枚举 `'GET_HOME_BOTTOM_PUBLISH_BUTTON' / '底栏加号图标'`）。
4. `source_decoded/sources/yyds/ᛳᛱᛸᛲ.java`（`yyds.ᛳᛱᛸᛲ`）—— 底栏/主页 Tab 标签解析与文字替换，用正则 `'tabTitle=([^,]+)'`、`'tabId=([^,]+)'`、`'tabType=([^,]+)'` 匹配 Tab 元数据（对应配置 `homeBottomTextOverrides`、`homeTopKeyWord`）。
5. `source_decoded/sources/yyds/ᛲᛷᲇᛸ.java`（`yyds.ᛲᛷᲇᛸ`）—— 首页底部消息角标/红点隐藏（`'homepage_notification'`、`'message_notice_number'`、`'hideHomeBottomMessageBadge'`）。
6. 视频与评论“真实数量”显示 Hook（去格式化缩略，直接显示具体点赞/收藏/评论点赞数字，读这两个文件）：
   - 视频右侧真实数量：`source_decoded/sources/yyds/ᲀᲀᲀᲇ.java`（`yyds.ᲀᲀᲀᲇ`），字符串 `'feed_button'`、`'com.ss.android.ugc.aweme.collection.FeedCollectView'`、`'getFeedRightCountFormatter'`、`'视频右侧真实数量'`；
   - 评论点赞真实数量：`source_decoded/sources/yyds/ᛲᛴᛷᛶ.java`（`CommentRealLikeCountHook`），字符串 `'getCommentDiggCountFormatter'`、`'评论点赞真实数量'`。
   - 视频右侧真实数量 Hook：`apktool_out/smali/yyds/ᲀᲀᲀᲇ.smali`（Java 同名路径 `source_decoded/sources/yyds/ᲀᲀᲀᲇ.java`），字符串 `'feed_button'`、`'com.ss.android.ugc.aweme.collection.FeedCollectView'`、`'getFeedRightCountFormatter'`、`'视频右侧真实数量'`；
   - 评论点赞真实数量 Hook：`source_decoded/sources/yyds/ᛲᛴᛷᛶ.java`（`yyds.ᛲᛴᛷᛶ`），字符串 `'getCommentDiggCountFormatter'`、`'评论点赞真实数量'`。
7. 极速版金币/赚钱入口隐藏：`source_decoded/sources/yyds/ᛵᛷᲈᲇ.java`（类 `yyds.ᛵᛷᲈᲇ`），特征串 `'com.ss.android.ugc.aweme.lite'`、`'极速版左上角金币挂件'`、`'极速版右上角赚钱入口'`。
8. 青少年模式与弹窗治理（两个独立小域，各读一个）：
   - 青少年/防沉迷弹窗拦截：搜 `'TeenBlockUsageTrigger'` 或 `'com.bytedance.ies.popviewmanager.PopViewManager'`（字符串定位最稳，无需记如尼类名）；
   - 直播间界面净化（隐藏礼物栏/榜单/公屏挂件）：读 `source_decoded/sources/yyds/ᛶᲁᛶᛴ.java`（`yyds.ᛶᲁᛶᛴ`，含 27 个 native 方法），字符串列出所有被屏蔽的宿主 Widget：`GiftTrayWidget`、`VSGiftTrayWidget`、`BaseVideoGiftWidget`、`PublicScreenBaseWidget`、`FansRankListAnimationWidget`、`LiveCommerceTipsWidget` 等。

### 3.10 评论区增强、防撤回与私信社交 Hook（共 7 个）

1. `source_decoded/sources/yyds/ᛳᛵᛵᛵ.java`（`yyds.ᛳᛵᛵᛵ`）—— 评论长按/更多弹窗菜单增强与评论语音替换入口。特征串 `'dyyds_comment_emoji_popup_content'`、`'comment_audio_replace'`、`'浏览记录'`、`'点赞用户'`、`'商品评价'`、`'广告评论'`；含 `(Landroid/widget/PopupWindow;)Lyyds/...` 的 native 方法（对弹窗内容做插入/过滤）。
2. `source_decoded/sources/yyds/ᛵᛷ.java`（`yyds.ᛵᛷ`）—— 历史评论/评论档案页增强，Hook 宿主 `'com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity'`、`'...CommentArchiveListViewModel'`、`'...CommentArchiveAdapter'`。
3. 私信/消息防撤回：读 `source_decoded/sources/yyds/ᛲᛱᛳᛴ.java`（Java 若不全看同路径 `.smali`），特征字符串 `'已撤回'`（拦截撤回消息提示并替换展示），辅助方法 `ᛶᲈᛸ(ViewGroup)Z`、`ᲀᲈᛳᲁ(ViewGroup)` 负责在消息气泡 ViewGroup 里定位并改写 TextView。
4. `source_decoded/sources/yyds/ᛴᛴᲀᛱ.java`（`yyds.ᛴᛴᲀᛱ`）—— 聊天消息时间戳显示增强，针对 `'com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeAdapter'` 和 `'dy_xposed_chat_message_time'`。
5. `source_decoded/sources/yyds/ᛵᲇᛱᛲ.java`（`yyds.ᛵᲇᛱᛲ`）—— 私信会话滑动/长按手势与消息对象拦截（23 个 native 方法，签名为 `(Object)Field`、`(Object, Object)Lcom/bytedance/im/core/model/Message;`，涉及 `RecyclerView$OnItemTouchListener` 与 `BaseContent`）。
6. 分享与关注提示过滤（两个小类）：
   - `source_decoded/sources/yyds/ᛴᲈᛶᛱ.java`（`yyds.ᛴᲈᛶᛱ`）：拦截分享后烦人的提示 Toast；
   - `source_decoded/sources/yyds/ᛸᛳᲈᛷ.java`（`yyds.ᛸᛳᲈᛷ`）与枚举 `'GET_FOLLOW_CLICK_METHOD' / '点击头像关注提示'`：控制点头像后的关注弹窗/提示。
7. `source_decoded/sources/yyds/ᛱᛸᲀᲇ.java`（`yyds.ᛱᛸᲀᲇ`）与评论/剪贴板口令处理类（特征串 `'last_handled_comment_share_clip'`、`(Context, ClipboardManager)` 签名）：监听剪贴板中的抖音分享口令并做处理/提示（另有姊妹类特征串相同，可在 `DEOBF_MAPPING.md` 中查 `ShareMessageTipHook` 附近的类条目一起读）。

### 3.11 视频/图片下载、原画解析与软硬解控制（共 6 个）

1. `source_decoded/sources/yyds/ᛸᛳᛳ.java`（`yyds.ᛸᛳᛳ`）—— 下载文件落盘器（处理文件名、保存路径、MediaStore/文件写入与下载完成提示），下载链路的终点。
2. `source_decoded/sources/yyds/ᛴᲀᛷᲀ.java`（`yyds.ᛴᲀᛷᲀ`）—— 下载流程协调器：串起解析结果、清晰度选择、LivePhoto/视频/图片分支与写盘任务。
3. `source_decoded/sources/yyds/ᛳᛴᛱᛸ.java`（`yyds.ᛳᛴᛱᛸ`）—— 从抖音 `Aweme` 对象解析无水印播放地址/图集地址/音乐地址（涉及 `playApi`、URL 字段替换、去水印域名改写）。
4. `source_decoded/sources/yyds/ᲈᲀᛷᲁ.java`（`yyds.ᲈᲀᛷᲁ`）—— 把解析出的原画/高码率视频地址应用到播放器数据模型（修改 `Aweme` 的播放地址列表/比特率信息）。
5. 画质、比特率与软硬解 Hook：读 `apktool_out/smali/yyds/ᲈᛴᛸᛸ.smali` 及特征串 `'yydsoriginal'`、`'force_software_decode'`、`'force_hardware_decode'`、`'is_use_hardware_decode'`、`'hitBitrate'`、`'hitDashVideoBitrate'` 所在的类（注：`yyds/ᲈᛴᛸᛸ` 本身 `ᲀᲈᛳᲁ(Method, User, String)Long` 带 `'following'/'fans'/'digg'` 是**粉丝/关注数伪装 Hook**，画质 Hook 请用 `'force_hardware_decode'` 在 `decoded_calls.txt` 中反查归属类与方法，切勿把两个串混淆）。用 `User`/`'fans'` 区分粉丝数类，用 `'hitDashVideoBitrate'` 定位画质类。
6. `apktool_out/smali/yyds/ᲀᛲᛸᛱ.smali`（`yyds.ᲀᛲᛸᛱ`）—— 解码方式/播放开关持久化保存辅助，把用户选择的解码偏好写入配置。

### 3.12 TTS 语音、评论语音替换与收藏表情（共 7 个）

1. `source_decoded/sources/yyds/ᛳᛷᛶᛱ.java`（`yyds.ᛳᛷᛶᛱ`）—— **TTS 历史记录存储**：用 MMKV 读写键 `'tts_history_list'`，每条记录是含 `id`/`text`/`voiceId`/`voiceName`/`audioFilePath`/`duration`/`createTime` 的 JSON 对象，提供保存、查询、删除历史与日志（`'保存TTS历史记录失败'`、`'加载了 '`）。
2. `source_decoded/sources/yyds/ᲁᛸᛲᛶ.java` —— 评论语音的截取、清理与缓存维护（负责 `tts_voice_list_cache_1`/`tts_voice_list_cache_2` 音色列表缓存清理；读它的具体方法时用方法签名区分，避免看到重载方法串在一起的字符串）。
3. `source_decoded/sources/yyds/ᛶᲇᛸᲇ.java` —— 音频转码/格式封装工具（用 Android `MediaCodec`/`MediaMuxer` 处理 TTS 合成出的音频，转成可发送或可播放的格式）。
4. `source_decoded/sources/yyds/ᲈᛲᛴᛷ.java` —— TTS 合成音频文件的落盘与路径管理（保存合成结果文件、按 voiceId/文本组织缓存文件）。
5. `source_decoded/sources/yyds/ᛱᲇᲇᲀ.java` 与 `source_decoded/sources/yyds/ᛸᛳᛱᛸ.java` —— 把自定义语音/TTS 入口注入到抖音聊天/评论的语音面板（`'AudioBubbleView'`、`'InputChannelItemView'` 等宿主语音控件），并处理音色选择回调。
6. 收藏表情管理与同步（两个方向）：
   - 收藏表情删除/编辑 Hook：在 `DEOBF_MAPPING.md` 的 `sticker` / `emoji` 分类里找名字含 `FavoriteSticker` / `EmojiDelete` 的条目（例如方法内含收藏表情删除确认文案的类），看它如何拦截长按菜单加入“删除”项；
   - 表情相关辅助参考 `source_decoded/sources/yyds/ᛷᲀᲇᛳ.java`（含 `'收藏表情'` 相关字符串的类）；收藏表情删除/同步的具体 Hook 建议在 `DEOBF_MAPPING.md` 中检索 `emoji` / `sticker` 关键词，或直接全局搜 `'收藏表情'` 定位。

### 3.13 “插眼”（Ward 书签标记）存储、自动备份与 WebDAV 云同步（共 7 个）

> “插眼”是本模块的特色功能：给刷到的视频或评论打书签标记（记录 `awemeId`、评论 `cid`、分类、标记时间、备注等），方便稍后回看，并在 Feed 流/昵称旁显示标记标签（`'feed_nickname_ward_tag'`、`'{time} 发布地: {location}'` 等），支持本地 Room 持久化与 WebDAV 云备份。下面按“数据库 -> DAO/辅助 -> 备份/恢复 -> 网络配置”顺序读。

1. `source_decoded/sources/com/ss/android/ugc/awemes/WardDatabase.java` 与 `WardDatabase_Impl.java` —— Room 数据库定义与生成实现：版本号 1、含 `1->2`、`2->3` 等 Migration（`ᲈᲁᛲᛱ` 等类执行 `ALTER TABLE ward_items ...` SQL 升级表结构），声明 DAO 接口；Manifest 里的 `androidx.room.MultiInstanceInvalidationService` 用来在抖音进程和独立 App 进程之间同步插眼数据变更。
2. `source_decoded/sources/yyds/ᲀᲇᲀᛸ.java` —— 插眼数据 SQL/DAO 操作实现类（含 `'ward_items'` 表名字符串），看具体的查询、插入与删除语句如何拼参数并访问 `WardDatabase`。
3. `source_decoded/sources/yyds/ᛷᛱᛱ.java`（`yyds.ᛷᛱᛱ`）—— 插眼数据查询/统计辅助（同时合并了部分视频画质计算辅助方法，读时只看带 `ward` 字符串的方法）。
4. `apktool_out/smali/yyds/ᲀᲁᛷᛸ.smali` —— 插眼 Feed 展示与详情页 Hook（特征串 `'WardFeedHook'`、`'DetailActivity'`、`'BatchDetailModel'`），负责在 Feed/详情流里应用插眼标记；昵称旁标签绘制另看 `'feed_nickname_ward_tag'` 所在类。
5. `source_decoded/sources/yyds/ᲈᛴ.java`（`yyds.ᲈᛴ`）—— **插眼自动备份调度器**：决定何时触发自动备份、保留多少份历史备份、备份文件命名，并调用 WebDAV 客户端上传。
6. `source_decoded/sources/yyds/ᛶᛵᛱᛶ.java`（`yyds.ᛶᛵᛱᛶ`）—— 插眼数据的 JSON 序列化与反序列化（导出/导入备份文件格式转换，字段兼容处理）。
7. `source_decoded/sources/yyds/ᛶᛱᛴᛶ.java`（`yyds.ᛶᛱᛴᛶ`）—— **备份 ZIP 安全解压器**：防止 Zip Slip 路径穿越攻击（校验解压目标路径必须位于目标目录内），并限制解压大小/文件数；恢复备份时由它先解包再交给 JSON 解析与数据库导入。WebDAV 服务器地址/账号密码的设置界面与保存在 `source_decoded/sources/yyds/ᲈᛶᛱᛳ.java` 及 `sardineandroid` 库调用处查看。

### 3.14 自动续火、群聊连续聊天天数与分享口令（共 4 个）

1. `source_decoded/sources/yyds/ᲇᛸᛲᲁ.java`（`yyds.ᲇᛸᛲᲁ`）—— **自动续火任务调度**：按设定时间/间隔自动给好友发消息以维持抖音聊天火花（`streak`）不断，处理定时任务与执行间隔。
2. `source_decoded/sources/yyds/ᛵᲇᛱᲀ.java`（`yyds.ᛵᲇᛱᲀ`）—— 火花/好友关系数据的 IM 查询桥：调用抖音 IM SDK 接口查询当前连续聊天天数、好友会话列表和可发送状态。
3. 群聊续火/天数 Hook：搜字符串或方法签名中带群会话 `Conversation` / 连续聊天天数字段的类（在 `DEOBF_MAPPING.md` 的 `streak` 分类下找 `GroupStreak` 或 `StreakDays` 条目），负责 Hook 抖音群聊/私聊界面显示的火花天数文本与图标。
4. `source_decoded/sources/yyds/ᲇᛱᲇᛴ.java`（`yyds.ᲇᛱᲇᛴ`）—— “悦享/分享面板”口令解析器：从分享文本或剪贴板里提取口令参数并跳转对应页面（区别于评论口令 `'last_handled_comment_share_clip'` 那组类，可用字符串 `分享口令` / `口令` 在源码树交叉对比）。

### 3.15 直播画质、弹幕样式/屏蔽与直播功能开关（共 7 个）

1. `source_decoded/sources/yyds/ᛳᛴᲁ.java`（`yyds.ᛳᛴᲁ`）—— 直播间清晰度切换适配器（处理不同版本抖音直播间清晰度列表数据结构差异）。
2. `source_decoded/sources/yyds/ᲁᛱᲀᲈ.java`（`yyds.ᲁᛱᲀᲈ`）—— 进直播间时的默认画质/清晰度自动选择逻辑（在直播初始化或播放器起播时应用用户设定的画质）。
3. `source_decoded/sources/yyds/ᛴᲇᛳᛳ.java`（`yyds.ᛴᲇᛳᛳ`）—— 直播间在线人数/观看人数真实数值显示（与视频右侧/评论真实数量是同一类“去格式化缩略”思路）。
4. `source_decoded/sources/yyds/ᛶᲇᲈᛴ.java`（`yyds.ᛶᲇᲈᛴ`）与 `source_decoded/sources/yyds/ᲀᛱᛱᛸ.java`（`yyds.ᲀᛱᛱᛸ`）—— 前者把弹幕文字染成随机颜色（21 个 native 方法，操作 `com.bytedance.kmp.danmaku.model.DDanmakuItem`；颜色样式辅助在 `DanmakuRandomColorStyleHelper` 类 `'弹幕随机颜色已应用到正文样式'` 处），后者做重复弹幕合并/去重显示。
5. `source_decoded/sources/yyds/ᛵᲇᛳᛷ.java`（`yyds.ᛵᲇᛳᛷ`）—— 解除弹幕屏蔽词/屏蔽条数上限（对应 `dialog_setting_layout.xml` 里的 `unlimitedDanmakuBlockingWordsLayout` 开关）。
6. `source_decoded/sources/yyds/ᲁᛵᛵᲈ.java`（`yyds.ᲁᛵᛵᲈ`）—— 直播功能开关 Hook：Hook `'com.bytedance.android.live.core.setting.SettingKey'` 与 `'SSettingKey'`（24 个 native 方法），按配置覆盖直播间的服务端/本地 AB 配置值。
7. `source_decoded/sources/yyds/ᛷᲈᛸᲀ.java` —— 全局 AB 实验开关 Hook（特征串 `'com.bytedance.ies.abmock.ABManager'`），看如何拦截 ABManager 的开关查询方法并按配置返回自定义布尔或数值结果。

---

## 4. 推荐的三天速读路线（按收益排序）

1. **第一天（骨架与保护）**：
   按 `ARCHITECTURE.md` 第 1–3 节，对照 `ModuleMainWrapper` -> `ModuleMain` -> `ᛳᛲᛴᲀ` 读通加载链；再读 `ᲇᛴᛲᛵ`（12 行）和 `ᛵᛲᛸᛴ`（347 行，DYL2 完整编解码）；然后读 `ᲈᛳᛷᛷ` 的门禁两方法和反截屏四个核心文件（`MainActivity` 相关段、`ᲀᲈᛸᛳ`、`ᛴᛸᛳᛵ`、`ᛲᛲᛸᛴ` + `decoded_calls.txt`）。这一天下来，模块怎么启动、怎么防别人分析、怎么挂 Hook 就全清楚了。
2. **第二天（配置与两个设置界面）**：
   读 `ᛷᛸᛵᛴ`（挑 10 个你关心的属性名看定义与默认值）-> `ᲈᲀᲈᲀ`（37 行委托）-> `ᲈᲀᛳᛷ` 的委托工厂方法 -> `ᛴᛶᲈᛱ.smali`（确认 Dex2C native）；接着读 `ᛸᛲᛱᛱ` + `ᛶᛴᛳᛶ`（跨进程 RemotePreferences 完整闭环）和 `ᛶᲇᲁᲇ` case 5（宿主内 `getRemotePreferences("xy")`）；最后对照 `dialog_setting_layout.xml` 读 `ᛴᛳᛳᛵ.ᲇᛴᲈᲈ` 的弹窗构建流程。
3. **第三天（按兴趣点深入具体 Hook 业务）**：
   先在 `DEOBF_MAPPING.md` 里按 category 找你感兴趣的功能域（首页/底栏、评论、下载、TTS、插眼、直播/弹幕、私信/火花），拿到英文 alias 和中文作用；再回 `deobf_mapping.json` 复制准确的如尼文件路径打开源码；遇到 `native` 方法就去 `sa_dy_method_ordered_strings.json` 按 `(cls, name, sig)` 查内部字符串，配合 `smali` 里的非 native 方法拼接完整逻辑。
