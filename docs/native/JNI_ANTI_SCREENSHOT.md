# 反截屏 JNI 桥 `Lyyds/ᛲᛲᛸᛴ` 全 20 个 native 方法逆向报告

样本：`libnative_orig.so`（ARM64 ELF，SHA-256 `91c3e2813dd961e6dc1d47fbad584de88efe9aef7f003c300a30ffb0128854c3`）
类描述符：`Lyyds/ᛲᛲᛸᛴ;`（`FindClass` 用的内部名是明文斜杠路径 **`yyds/ᛲᛲᛸᛴ`**）。
分析方式：纯本地 Python `struct` + `capstone` 静态分析 + 离线指令模拟字符串/种子解码 + smali 交叉核对。本文所有 VA 均相对于 `libnative_orig.so` 加载基址（`.text` 段 `file_off = VA - 0x4000`）。

> 注：任务提示中曾举例 `0x2b7694` 对应 `Ჲᛲᛸᲈ(Landroid/view/View;Ljava/lang/Object;)Z`；经 `JNINativeMethod` 表与 smali 核对，`0x2b7694` 在表中的方法名实为 **`ᛲᛲᛸᲈ`**（`Ჲᛲᛸᲈ` 未出现在该类 20 个方法名中），本文一律以表内精确字节指针解出的 `name` 为准。

---

## 1. 核心结论：模块内部称“屏幕保护”，通过 `SurfaceControl.setSkipScreenshot` 做图层截屏排除，而非 `FLAG_SECURE`

### 1.1 定名证据

桥内唯一的日志函数 **`#7 ᛷᲈᛸᲀ(String, Throwable)`（VA `0x2c02d0`）** 在 `0x2c0d6c` 与 `0x2c0eb8` 两处构造 64 位字符串种子并调用 `Lyyds/ᲁᛱᛶᛷ->ᛸᛳᛶᲁ(J)` 解密字符串，离线解码结果为 **`'屏幕保护应用失败: '`**。它将该前缀与失败上下文拼接后调用 `Lyyds/ᛴᲁᲀᛱ` 写入 `XposedModule.log(4, ...)`（`ERROR` 级）。因此该模块把这套反截屏保护功能称为 **“屏幕保护”**。

### 1.2 反截屏核心技术路线

它没有使用 `Window.setFlags(FLAG_SECURE)`，而是对 **SurfaceFlinger 图层（`android.view.SurfaceControl`）** 设置隐藏标志 `skipScreenshot`：
- Android 的隐藏静态接口 `android.view.SurfaceControl$Transaction#setSkipScreenshot(SurfaceControl sc, boolean skip)` 会在 SurfaceFlinger 合成属性中设置该图层的 `SKIP_SCREENSHOT` 位：
  - 传 `Boolean.TRUE`（`getStaticFieldID("TRUE", ...)` + `GetStaticObjectField`，slot `0x488`）→ **开启图层截屏排除**：屏幕正常显示该窗口内容，但系统截屏/部分录屏结果中该图层被剔除（黑块或不包含该图层）；
  - 传 `Boolean.FALSE`（`Boolean.FALSE`）→ **清除图层截屏排除**（恢复正常截屏）。桥内专门有一个函数 **#16 `ᲇᛲᛲᛳ(Object)V`** 干这件事（日志上下文串 `'surface exclusion clearing'`），以及桥函数外部紧邻代码在 `0x2df944` 也有一处 `setSkipScreenshot` 字符串解密调用点。
- 为什么用 `setSkipScreenshot` 而非 `FLAG_SECURE`：窗口不需要弹 “受 FLAG_SECURE 保护无法截屏” 的系统提示、不中断屏幕共享/投屏预览管线、只对目标图层生效，且可以叠加在 `Window`、`SurfacePackage`（跨进程 Surface 包）等不同载体上。

### 1.3 如何绕过 Android 隐藏 API 限制（`getViewRootImpl` / `getSurfaceControl` / `setSkipScreenshot` / `addSurfaceChangedCallback` 全是 `@hide`）

桥函数**不直接**用 `GetMethodID` 获取隐藏方法后调用，而是通过统一的 Java 静态反射辅助：

`Lyyds/ᲈᲁᛸᲇ;->ᛶᛴᛵᲁ(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;`

（在 JNI 中该方法的签名字符串 `(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;` 在 **#3 `0x2ba03c`、#6 `0x2bf200`、#11 `0x2d03c4`、#12 `0x2d1738`、#16 `0x2d584c`、#17 `0x2d7284`** 反复以 `RESOLVE_METHOD` + `CallStaticObjectMethodA`（JNI slot `0x3a0`）出现。）

其 smali（已完整核对）工作流程：
1. `clazz.isInstance(obj)` 类型检查（不符则抛 `IllegalArgumentException("this object is not an instance of the given class")`）；
2. 通过 Java 反射获取 `Method` 实现类中 `invoke(Object[])` 的 `java.lang.reflect.Method` 并 `setAccessible(true)`；
3. 使用 `Lyyds/ᲈᲁᛸᲇ` 的 `sun.misc.Unsafe` 实例与偏移字段 `ᛸᛲᛵᲁ:J`，通过 `Unsafe.getLong` / `Unsafe.getInt` **直接读取目标类的内存方法表（ArtMethod 数组）**，匹配指定方法名与签名，再借助 `Method.invoke` 执行。

`Unsafe` 直接取 `ArtMethod` 并调用 `Method.invoke` 可以绕过 Android 9+ 对 `@hide` API 的反射灰/黑名单检查（灰黑名单拦截发生在标准 `Class.getDeclaredMethod` 路径上），所以它能调到 `View.getViewRootImpl()`、`ViewRootImpl.getSurfaceControl()`、`SurfaceControl$Transaction.setSkipScreenshot()`、`ViewRootImpl.addSurfaceChangedCallback()`、`removeSurfaceChangedCallback()`、`SurfacePackage.getSurfaceControl()`。

### 1.4 为什么有 20 个方法——它解决的是“Surface 重建后 skipScreenshot 失效”的维持问题

`SurfaceControl` 与底层图层在 Surface 销毁重建（旋转、SurfaceView 重连、Dialog 重建、窗口焦点/尺寸切换）后会更换，原先设置的 `skipScreenshot=true` 随之失效。所以该类不仅有一对“设置/清除”，还构造了一整套**带引用计数式 `owner` 跟踪与多路系统回调的保活状态机**：

| 机制 | 用到的 Android 接口 / 类 | 对应桥方法 |
|---|---|---|
| 取 `ViewRootImpl`（隐藏 `getViewRootImpl`） | `View` → `ViewRootImpl`（作为 `Object`） | **#3**（被 **#6** 等调用） |
| 取 `SurfaceControl`（隐藏 `getSurfaceControl`） | `ViewRootImpl` 等对象 → `SurfaceControl` | **#17**（被 **#6** 等调用） |
| `SurfacePackage` 直接开启排除 | `SurfaceControlViewHost$SurfacePackage.getSurfaceControl()` → `Transaction.setSkipScreenshot(sc, true)` | **#12** |
| `View` 直接开启排除并返回成功/失败 | `View` → #3 → #17 → `Transaction.setSkipScreenshot(sc, true).apply()` | **#6**（返回 `boolean`） |
| 清除对象上的排除 | `Object`（`ViewRootImpl` / `SurfacePackage`）→ `SurfaceControl` → `setSkipScreenshot(sc, false)` | **#16** |
| 动态代理 `SurfaceChangedCallback` | `Class.forName("android.view.ViewRootImpl$SurfaceChangedCallback", true, classLoader)` + `Proxy.newProxyInstance` + 隐藏 `addSurfaceChangedCallback` / `removeSurfaceChangedCallback` | **#9**（添加并维护）、**#11**（移除） |
| 窗口焦点与重绘补偿 | `View.getViewTreeObserver()`、`ViewTreeObserver.isAlive()`、`add/removeOnWindowFocusChangeListener`、`add/removeOnDrawListener` | **#9**（注册）、**#19**（注销）、**#20**（快照记录中的监听器引用） |
| View 挂载/脱离回调 | `View.OnAttachStateChangeListener`（实现类 `Lyyds/ᛳᛷᲀᛸ`）的 `onViewAttachedToWindow` / `onViewDetachedFromWindow` | 触发 **#14/#4/#9/#19/#20** |
| Activity 生命周期与自动重评估 | `Context.getApplicationContext()` → `Application.registerActivityLifecycleCallbacks`；`View.postOnAnimation(Runnable)` 延迟到下一帧重评估 | **#5**（注册生命周期回调）、**#18**（`postOnAnimation` 调度重评估） |
| 多 `owner` 引用管理与弱引用防泄漏 | 3 个 `Object` 监视器锁（`MonitorEnter` slot `0x6c8` / `MonitorExit` slot `0x6d0`）+ 2 个静态 `WeakHashMap`（`ᛴᛱᛲᛵ`、`ᛲᛲᛸᲈ`）+ `WeakReference` + `ArrayList` | **#1、#5、#10、#15、#8** |
| 统一错误日志 | `SystemClock.uptimeMillis`、静态 `J` 字段 `ᲇᛸᛵᛶ` 节流、`String.substring` 截断、`XposedModule.log(4, ...)` | **#7** |

### 1.5 与隐藏设置区域 / 模块私密界面的关系

从 Java/smali 对这些 native 方法的直接调用点（以及 native 之间的 `CallStatic*/Call*MethodA` 内部调用）可还原其应用场景：

1. **模块自身隐藏/私密窗口与弹窗的防截屏**：`Dialog`/`Activity` 的 `onShow` / `onStart` 触发开启（#2、#14、#5），`onDismiss` / `onStop` / `onViewDetachedFromWindow` 触发关闭清理（#4、#13、#19）。直接调用方包括 `Lyyds/ᛴᛸᛳᛵ`、`Lyyds/ᛸᛴᲈᛳ`、`Lyyds/ᛴᛶᛱᲁ`、`Lyyds/ᲈᛱᛶᛳ`、`Lyyds/ᲈᛴᛱᲇ`、`Lyyds/ᲇᲀᲇᛶ` 等回调类，以及自定义 View 工厂 `Lyyds/ᲇᲁᛶᛷ`。
2. **注入抖音的评论/内容相关界面与窗口**：`Window` 开启入口 #2 的 smali 调用方中有 `Lyyds/ᛷᛱᛱ;->ᛷᲈᛸᲀ(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Z...)`（参数含抖音 `Aweme` 作品和 `Comment` 评论对象，属于模块注入抖音评论面板的功能）。
3. **跨窗口 / `SurfacePackage` 宿主保护**：#12 由 `Lyyds/ᲀᲈᛸᛳ` 调用，处理嵌入式的 `SurfaceControlViewHost.SurfacePackage`（例如内嵌的预览/悬浮画面容器）。
4. **多 owner 设计的目的**：同一个 `View`/`Window` 可能被多个功能（隐藏设置页、“屏幕保护”策略模块、评论面板等）同时要求防截屏。桥用 `owner` 对象作为引用持有者存入 `WeakHashMap` + `ArrayList<WeakReference>`，只有对应 `owner` 解除（#10 按 `owner` 移除，#4/#13 传默认 `owner`）且关联状态不再活跃时才拆除监听器；这样单一功能关闭不会误关其它功能仍在需要的保护。开启也支持隐藏开关（如“隐藏设置区域”打开时启用屏幕保护）——#5、#9 的 `onActivityResumed` 补偿（`Lyyds/ᲀᛶᲇᛱ->onActivityResumed` 调 #18/#5）保证 Activity 切回前台时保护自动恢复。

---

## 2. 注册机制与类静态结构

### 2.1 注册链（精确）

`libnative.so!JNI_OnLoad (0x235560)` → 内部注册函数 `sub_237074`（`0x237074`）→ 其中 37 处 `JNIEnv->RegisterNatives`（虚表槽 `0x6b8` = `215 * 8`）之一：
- 用 `FindClass(env, "yyds/ᛲᛲᛸᛴ")`（`0x30`）获得 `jclass`；
- 传入 `.data.rel.ro` 段连续的 20 项静态 `JNINativeMethod` 数组：VA **`0x545310` ~ `0x5454d8`**（每项 24 字节 `{name_ptr, sig_ptr, fn_ptr}`，`name` 与 `sig` 指向 `.rodata` 明文字符串），`nMethods = 20`；
- 在 `s1` 离线模拟 trace（`sa_str_dec_regnat_all.json`）中该批次的所有 `(name, sig, fn)` 与 smali 20 个 `native` 声明**一一对应、零冲突**；`jni_native_table_scan.json` 中的 216 个三元组也完整包含这 20 项（非歧义匹配）。

`Lyyds/ᛲᛲᛸᛴ.<clinit>` 不执行任何 `RegisterNatives` 或 `loadLibrary`。

### 2.2 `<clinit>` 的 7 个字符串键与静态字段（全部核实）

`<clinit>` 用 `const-wide` 依次传入 7 个种子给 `Lyyds/ᲁᛱᛶᛷ->ᛸᛳᛶᲁ(J)Ljava/lang/String;`，**返回值均被丢弃**（这是对该解密器的缓存预热，把常用方法名提前解码进其内部字符串缓存）：

| 顺序 | `<clinit>` 种子（long 十六进制） | 解密字符串（键名） | 在 20 个桥 native 函数中的使用情况 |
|---:|---|---|---|
| 1 | `-0x258f020781000` (`0xfffda70f...`) | `getViewRootImpl` | **直接解码于 #3**（`0x2b9f34` 装 seed，`0x2b9f50` 得到 `jstring`），并通过 #3 被 **#6**（#5/#9/#2 链路）间接使用 |
| 2 | `-0x2590020781000` | `getSurfaceControl` | **直接解码于 #12**（`0x2d1610`）与 **#17**（`0x2d7094`）；#6 通过调用 #17（sig `(Ljava/lang/Object;)Landroid/view/SurfaceControl;`）间接使用 |
| 3 | `-0x2591220781000` | `getRenderingSurfaceControl` | 仅见 `<clinit>` 预热种子（`0xfffda6eddf87f000`）解码，**全 `.text` 扫描 `0xdf87` 低段种子解码点未在 20 个桥函数体内发现该键的直接 `ᛸᛳᛶᲁ(J)` 调用**。它是 `ViewRootImpl` 上与 `getSurfaceControl` 对应的另一隐藏渲染 Surface 获取接口（用于特定 ROM/API 分支或共享辅助）；本报告如实标注此证据边界，不强行指定给某个函数 |
| 4 | `-0x2592d20781000` | `setSkipScreenshot` | **直接解码于 #6**（`0x2beff4`，配 `Boolean.TRUE`）、**#12**（`0x2d27e0`，配 `Boolean.TRUE`）、**#16**（`0x2d5610`，配 `Boolean.FALSE`）；另在 20 函数外的 `0x2df944` 有第 4 处解码 |
| 5 | `-0x2593f20781000` | `addSurfaceChangedCallback` | **直接解码于 #9**（`0x2cbe08`，日志上下文 `'surface callback registration'` / `'addSurfaceChangedCallback'`） |
| 6 | `-0x2595920781000` | `removeSurfaceChangedCallback` | **直接解码于 #11**（`0x2d00c8`） |
| 7 | `-0x2597620781000` | `android.view.ViewRootImpl$SurfaceChangedCallback` | **直接解码于 #9**（`0x2c6318`），传给 `Class.forName(String, boolean, ClassLoader)` 作为 `Proxy.newProxyInstance` 的接口类型 |

另外 native 内部通过 `mov xN, ...; movk xN, #0xdf87, lsl #16; ...` 构造 **PC 相关的不同高 32 位种子**（低 32 位固定 `0xdf87f000`，16–31 位固定 `0xdf87`，32–47 位按调用点变化，高 16 位 `0xfffd`），同样经 `CallStaticObjectMethodA`（JNI slot `0x3a0`）调用 `Lyyds/ᲁᛱᛶᛷ->ᛸᛳᛶᲁ(J)` 解密出其它字符串（如 `'view'`、`'window'`、`'owner'`、`'屏幕保护应用失败: '` 及下节列出的日志上下文串）。

**静态字段**（全部经 `<clinit>` / 指令类型串核实）：
- `ᛶᛴᛵᲁ: Lyyds/ᛲᛲᛸᛴ;` —— 单例实例（4 个实例 native 方法 **#2、#5、#9、#14** 通过 `this` 调用，内部互相调用 `this.#5(...)`、`this.#9(...)` 等）；
- `ᲈᛵᲇᛶ: Ljava/lang/Object;`、`ᲇᛲᛲᛳ: Ljava/lang/Object;`、`ᛸᛲᛵᲁ: Ljava/lang/Object;` —— 3 把 `Object` 锁（保护不同资源，同时部分静态 `Object` 字段也作为默认 `owner` 标记传给子调用）；
- `ᛴᛱᛲᛵ: Ljava/util/WeakHashMap;`、`ᛲᛲᛸᲈ: Ljava/util/WeakHashMap;` —— 2 个弱引用映射表，防止反截屏状态机本身造成 `View`/`Window`/`Activity` 内存泄漏；
- `ᲇᛸᛵᛶ: J` —— 静态 `long`，由 #7 在锁内读写，用作错误日志时间间隔节流（`lastLogTime`）。

---

## 3. 共享辅助函数与 JNI 偏移基准

本文伪 C 代码中反复使用的简写，均已在 `libnative_orig.so` 反汇编核实（原始指令见 `scripts/helpers_disasm.txt` 与 `disasm/*.txt`）：

| 简写 / 地址 | 原型与真实行为（已核实关键 JNI 槽偏移） |
|---|---|
| `RESOLVE_CLASS(env, &slot, cls_cstr)`（`0x23508c`） | 带全局缓存的类解析：`FindClass`（slot **6, `0x30`**）→ `NewGlobalRef` 缓存，返回状态（供跳转分支判断）。`cls_cstr` 为 `.rodata` 明文如 `"android/view/SurfaceControl$Transaction"` |
| `RESOLVE_METHOD(env, &clsSlot, &midSlot, isStatic, cls_cstr, name_cstr, sig_cstr)`（`0x2351f8`） | 带缓存的 `GetMethodID`（slot **33, `0x108`**）/ `GetStaticMethodID`（slot **113, `0x388`**）封装，调用方取返回低 1 位（`and w9, w0, #1`）决定成功/失败分支；伪 C 中写作 `mid = RM(cls, "name", "sig", isStatic)`（若字符串参数来自 `STR_DEC` 则写出解密后的字符串，若为 `(J)Ljava/lang/String;` 则表明该处是在先调 `ᛲᛶᛷ` 解出 `jstring` 名再组参） |
| `RESOLVE_FIELD(...)`（`0x23536c`） | 带缓存的 `GetFieldID`（slot **94, `0x2f0`**）/ `GetStaticFieldID`（slot **144, `0x480`**）封装；伪 C 中写作 `fid = RF(cls, "name", "sig", isStatic)` |
| `THROW_NPE(msg_cstr)`（`0x234db8`） | `FindClass`（`0x30`）→ `ThrowNew`（slot **14, `0x70`**）→ `DeleteLocalRef`（slot **23, `0xb8`**）。实参如 `("java/lang/NullPointerException", "NullPointerException")` 或带 `"view"`/`"window"` 的自定义信息 |
| `CHECK_INSTANCE(env, obj, cls, msg)`（`0x234ffc`） | `IsInstanceOf`（slot **32, `0x100`**）；不通过则 `FindClass("java/lang/ClassCastException")`（`.rodata` VA `0x93fa` 明文）+ `ThrowNew(msg)` |
| `IS_INSTANCE_QUIET(env, obj, cls_cstr)`（`0x234f84`） | `obj==NULL` 返回 0；否则 `FindClass(cls_cstr)` → `IsInstanceOf`（`0x100`）→ `DeleteLocalRef`（`0xb8`） |
| `PACK_ARGS(env, jarray, sig_cstr, count, ...)`（`0x234e1c`） | 按 `sig_cstr` 首字符（`'['` 或 `'L'` 为对象类型，其它按原始类型装箱）从可变参数列表取参，写入 `jobjectArray`，对象分支调用 `SetObjectArrayElement`（slot **174, `0x570`**） |
| `CALL_HIDE(clazz, obj, methodNameJStr, argsArray)`（Java 方法 `Lyyds/ᲈᲁᛸᲇ->ᛶᛴᛵᲁ`） | Unsafe 隐藏 API 反射调用器（详见 §1.3），返回 `Object`，失败抛 `Throwable`/`RuntimeException` |
| `LOG_FAIL(msg, throwable)`（桥内方法 **#7**） | `CallStaticVoidMethodA`（JNI slot **144 起算至 `CallStaticVoidMethodA`**：索引 **141, 偏移 `0x468`**）调用 `Lyyds/ᛲᛲᛸᛴ;->ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V` |

伪 C 中的 `SEED_AT_0xXXXXXXXX` 是记号，表示在 VA `0xXXXXXXXX` 处由 `mov`/`movk`/`eor` 指令序列计算出来并传给 `Lyyds/ᲁᛱᛶᛷ->ᛸᛳᛶᲁ(J)` 的具体 64 位种子值（其对应字符串已在本文写出）；`mid_XXX` 表示上文对应的已解析 `jmethodID`。

其它用到的标准 `JNINativeInterface` 偏移（按 `jni.h` 精确计算，非猜测）：`FindClass=0x30(6)`、`Throw=0x68(13)`、`ThrowNew=0x70(14)`、`ExceptionOccurred=0x78(15)`、`ExceptionClear=0x88(17)`、`DeleteLocalRef=0xb8(23)`、`IsSameObject=0xc0(24)`、`NewLocalRef=0xc8(25)`、`AllocObject=0xd8(27)`、`GetObjectClass=0xf8(31)`、`IsInstanceOf=0x100(32)`、`CallObjectMethodA=0x120(36)`、`CallBooleanMethodA=0x138(39)`、`CallIntMethodA=0x198(51)`、`CallLongMethodA=0x1b0(54)`、`CallVoidMethodA=0x1f8(63)`、`GetObjectField=0x2f8(95)`、`SetObjectField=0x340(104)`、`GetIntField=0x320(100)`、`SetIntField=0x368(109)`、`CallStaticObjectMethodA=0x3a0(116)`、`CallStaticBooleanMethodA=0x3b8(119)`、`CallStaticLongMethodA=0x428(133)`、`CallStaticVoidMethodA=0x468(141)`、`GetStaticObjectField=0x488(145)`、`GetStaticIntField=0x4a0(148)`、`GetStaticLongField=0x4b0(150)`、`SetStaticLongField=0x510(158)`、`NewStringUTF=0x538(167)`、`NewObjectArray=0x560(172)`、`MonitorEnter=0x6c8(217)`、`MonitorExit=0x6d0(218)`、`ExceptionCheck=0x720(228)`。

**关于 `disasm/01_*.txt` ~ `20_*.txt` 的阅读说明**：这些文本由 Capstone（`CS_ARCH_ARM64, CS_MODE_ARM`, `skipdata=True`）按相邻函数地址划界做**线性扫描**生成。混淆函数内嵌的跳转表与字面量池会被线性解码为看似 `ldr`/`br` 的伪指令，文本中 `; JNI?` 注释只表示“该 `ldr` 加载的偏移落在 JNI 槽表内且后续 8 条指令内出现对应寄存器的 `blr/br`”，**不等同于真实 JNI 调用**（例如对跳转表基址 `x25` 的加载也会命中）。下文伪 C 代码的判定依据是：**真实可解析的辅助函数调用（`bl #0x2351f8` 等及其回溯出的 `x4/x5/x6` 字符串指针，见 `scripts/bridge_backscan.out.txt`）+ 真实参数对象（`Window`/`View`/`WeakHashMap`）+ 解密字符串与 `jclass` 类型检查 + smali 回调签名**，伪 C 中的方法调用语义据此整理。

**辅助状态类结构**（字段类型来自 smali）：
- `Lyyds/ᛲᛳᲇᛶ`（#8 返回、#20 入参的 View 跟踪记录）：
  `WeakReference` × 4（字段 `ᛴᛱᛲᛵ`、`ᛶᛴᛵᲁ`、`ᛸᛳᛱᛷ` 等）、`Object ᲁᲈᲁᛶ`、 **`int ᲀᛵᛵᲁ`**（标志/位掩码）、回调/监听器对象字段 `ᛲᛲᛸᲈ: Lyyds/ᛷᛷᲇᲇ;`（绘制 `InvocationHandler`）、`ᛸᛲᛵᲁ: Lyyds/ᛴᲁᛳ;`（焦点 `InvocationHandler` 包装）、**`ᲇᛲᛲᛳ: Lyyds/ᛳᛷᲀᛸ;`（`View.OnAttachStateChangeListener`）**、**`ᲈᛵᲇᛶ: Lyyds/ᲇᛳᛵᛶ;`**（含 `ArrayList ᛶᛴᛵᲁ` 与 `ᛸᛲᛵᲁ()Z` 方法——该方法清理列表中失效元素后返回 `!list.isEmpty()`，即“是否仍有存活关联项”）。
- `Lyyds/ᲈᲈᛲᛱ`（#19 入参、#20 返回值的监听器/VTO 快照）字段：`Object ᛲᛲᛸᲈ`（焦点监听代理）、`Object ᛴᛱᛲᛵ`（绘制监听代理）、`Lyyds/ᛳᛷᲀᛸ ᛶᛴᛵᲁ`（Attach 监听）、`ViewTreeObserver ᛸᛲᛵᲁ`（VTO1）、`Lyyds/ᛴᲁᛳ ᲇᛲᛲᛳ`、`Lyyds/ᛷᛷᲇᲇ ᲇᛸᛵᛶ`、`ViewTreeObserver ᲈᛵᲇᛶ`（VTO2）。

---

## 4. 全部 20 个 native 方法总表（按 VA 升序）

> “V10 处理”列的文件偏移基于 `file_off = VA - 0x4000`；`green_v10.py` 保留 `0x2bc2d0` 不 patch，其余 19 个在函数入口写入立即返回桩。

| # | Java 声明（修饰符 + `name` + `sig`） | `fn_va` | 文件偏移 | 一句话功能 | `<clinit>` 键关联 | V10 处理 |
|---|---|---|---|---|---|---|
| 1 | `public static ᛲᛲᛸᲈ (Landroid/view/View;Ljava/lang/Object;)Z` | `0x2b7694` | `0x2b3694` | 在锁内遍历静态 `WeakHashMap` 查找该 `View`（键或值引用匹配）对应的跟踪记录，返回记录的有效/启用状态布尔值 | 间接：`getViewRootImpl` 状态查询辅助（无直接键解码） | stub |
| 2 | `public final ᛲᛴᲁᛷ (Landroid/view/Window;Ljava/lang/Object;)V` | `0x2b9628` | `0x2b5628` | 校验 `window`/`owner`，取 `window.getDecorView()` 后调用本实例的 `ᛶᛲᲁᲀ(decorView, owner)`（#5）为窗口开启屏幕保护 | 间接链路（无直接键解码） | stub |
| 3 | `public static ᛴᛱᛲᛵ (Landroid/view/View;)Ljava/lang/Object;` | `0x2b9c48` | `0x2b5c48` | 通过 Unsafe 隐藏反射调用 `view.getViewRootImpl()`，返回 `ViewRootImpl` 对象 | **`getViewRootImpl`**（直接解码） | stub |
| 4 | `public static ᛵᛷᛶ (Landroid/view/View;)V` | `0x2ba4cc` | `0x2b64cc` | 取默认 `owner` 标记，调用 #10 `ᛸᛳᛶᲁ(view, defaultOwner)` 按默认持有者释放该 View 的保护登记 | 间接（#10 清理链） | stub |
| 5 | `public final ᛶᛲᲁᲀ (Landroid/view/View;Ljava/lang/Object;)Z` | `0x2ba760` | `0x2b6760` | 按 `owner` 登记 View 保护：查重 `WeakHashMap`，首次登记时向 `Application` 注册 `ActivityLifecycleCallbacks`、向 `View` 注册 `OnAttachStateChangeListener` 并记录弱引用列表，触发本实例 `ᛸᛳᛱᛷ(view)`（#9）开启保护 | 间接（调用 #6/#9 链） | stub |
| 6 | `public static ᛶᛴᛵᲁ (Landroid/view/View;)Z` | `0x2be284` | `0x2ba284` | **核心开启函数**：`View` → `getViewRootImpl`（#3）→ `getSurfaceControl`（#17）→ 新建 `SurfaceControl.Transaction` → 反射 `setSkipScreenshot(sc, true)` → `apply()` + `close()`，失败时记录日志并返回 `false` | **`setSkipScreenshot`**（直接解码，`Boolean.TRUE`）；间接用 `getViewRootImpl`、`getSurfaceControl` | stub |
| 7 | `public static ᛷᲈᛸᲀ (Ljava/lang/String;Ljava/lang/Throwable;)V` | `0x2c02d0` | `0x2bc2d0` | **统一日志器**：加锁节流（读写字段 `ᲇᛸᛵᛶ`），拼接 `'屏幕保护应用失败: '` 前缀与 uptime 时间，截断后写 `XposedModule.log(ERROR, ...)` | 不依赖 `<clinit>` 键（自身解出 `'屏幕保护应用失败: '`） | **保留（未 stub）** |
| 8 | `public static ᛸᛲᛵᲁ (Landroid/view/View;)Lyyds/ᛲᛳᲇᛶ;` | `0x2c1aa8` | `0x2bdaa8` | 构建 View 跟踪状态对象 `ᛲᛳᲇᛶ`：创建 `WeakReference(view)` 及监听器辅助对象，沿 `ContextWrapper.getBaseContext()` 解包找到 `Activity` 并包成 `WeakReference` 存入 | 不直接用键（建跟踪记录） | stub |
| 9 | `public final ᛸᛳᛱᛷ (Landroid/view/View;)V` | `0x2c3024` | `0x2bf024` | **监听器安装器**：安装动态代理 `ViewRootImpl$SurfaceChangedCallback`（反射 `addSurfaceChangedCallback`）+ `ViewTreeObserver` 的 `OnWindowFocusChangeListener` 和 `OnDrawListener`，登记到记录/映射表并调度刷新 | **`addSurfaceChangedCallback`**、**`android.view.ViewRootImpl$SurfaceChangedCallback`**（均直接解码） | stub |
| 10 | `public static ᛸᛳᛶᲁ (Landroid/view/View;Ljava/lang/Object;)V` | `0x2cd5e4` | `0x2c95e4` | 在锁内按 `owner` 从该 View 对应的 `ArrayList` 跟踪项中移除匹配项（`Iterator.remove`）；当列表清空或状态非活跃时从 `WeakHashMap` 移除并清理保护 | 间接（#10 调清理链，释放排除） | stub |
| 11 | `public static ᲀᛵᛵᲁ (Ljava/lang/Object;Ljava/lang/Object;)V` | `0x2cfa08` | `0x2cba08` | 通过 Unsafe 隐藏反射调用 `arg1.getClass()` 上的隐藏方法 `removeSurfaceChangedCallback(arg2)`，失败记录日志 | **`removeSurfaceChangedCallback`**（直接解码） | stub |
| 12 | `public static ᲁᛱᲇᛳ (Landroid/view/SurfaceControlViewHost$SurfacePackage;)Z` | `0x2d0858` | `0x2cc858` | 针对 `SurfacePackage` 开启排除：检查 `SDK_INT` → 隐藏调用 `surfacePackage.getSurfaceControl()` → `Transaction.setSkipScreenshot(sc, true).apply()` → `close()`，返回布尔结果 | **`getSurfaceControl`**、**`setSkipScreenshot`**（均直接解码，`Boolean.TRUE`） | stub |
| 13 | `public static ᲁᛵᲀᛵ (Landroid/view/Window;Ljava/lang/Object;)V` | `0x2d385c` | `0x2cf85c` | 校验 `window`/`owner`，取 `window.getDecorView()` 后静态调用 #10 `ᛸᛳᛶᲁ(decorView, owner)`，解除窗口上该 `owner` 的保护 | 间接（#10 清理链） | stub |
| 14 | `public final ᲁᲈᛳᛸ (Landroid/view/View;)V` | `0x2d3e00` | `0x2cfe00` | 校验 `view`，用静态默认 `owner` 字段作为第二参数，调用本实例 `ᛶᛲᲁᲀ(view, defaultOwner)`（#5）开启保护 | 间接（#5/#6 链） | stub |
| 15 | `public static ᲁᲈᲁᛶ (Landroid/view/View;)Z` | `0x2d40fc` | `0x2d00fc` | 在锁内查 `WeakHashMap.get(view)`，读取状态记录内部字段并调用其 `()Z` 方法，判断该 View 的保护状态当前是否活跃 | 间接（状态查询辅助） | stub |
| 16 | `public static ᲇᛲᛲᛳ (Ljava/lang/Object;)V` | `0x2d49d0` | `0x2d09d0` | **清除/恢复函数**：对传入对象（`SurfacePackage`/`ViewRootImpl` 等）取 `SurfaceControl`（经 `(Object)SurfaceControl` 辅助）→ `Transaction.setSkipScreenshot(sc, false)` → `apply()` + `close()`，恢复可被截屏 | **`setSkipScreenshot`**（直接解码，配 **`Boolean.FALSE`**） | stub |
| 17 | `public static ᲇᛸᛵᛶ (Ljava/lang/Object;)Landroid/view/SurfaceControl;` | `0x2d68dc` | `0x2d28dc` | 通过 Unsafe 隐藏反射调用传入对象的 `getSurfaceControl()` 隐藏方法，校验返回值 `isInstanceOf SurfaceControl` 后返回 `SurfaceControl` | **`getSurfaceControl`**（直接解码） | stub |
| 18 | `public static ᲇᲈᛱᛵ (Landroid/view/View;I)V` | `0x2d7590` | `0x2d3590` | 查 View 的 `WeakHashMap` 状态，将原因码 `int` 装箱记录，构造带 `(View, int, int)` 参数的 `Runnable` 并调用 `view.postOnAnimation(...)` 在下一帧重新评估保护状态 | 间接（重评估触发器） | stub |
| 19 | `public static ᲈᛵᲇᛶ (Landroid/view/View;Lyyds/ᲈᲈᛲᛱ;)V` | `0x2d84d8` | `0x2d44d8` | **注销监听器与清理**：移除 `OnAttachStateChangeListener`，对存活的 `ViewTreeObserver` 分别 `removeOnWindowFocusChangeListener`、`removeOnDrawListener`，再清理 Surface 回调与关联跟踪项 | 间接（调 #11 `(Object,Object)V` 等移除链） | stub |
| 20 | `public static ᲈᛶᛱᛳ (Lyyds/ᛲᛳᲇᛶ;Z)Lyyds/ᲈᲈᛲᛱ;` | `0x2da754` | `0x2d6754` | 从跟踪记录 `ᛲᛳᲇᛶ` 中取出 4 个 `WeakReference` 指向的对象，校验其中 `ViewTreeObserver` 有效性，构造并填充 `ᲈᲈᛲᛱ` 监听器快照返回 | 不直接用键（构造注销快照） | stub |

---

## 5. 逐个函数详细逆向与伪 C 代码

### #1 `ᛲᛲᛸᲈ(Landroid/view/View;Ljava/lang/Object;)Z` — VA `0x2b7694`（static）

- **文件偏移 / 存档**：`0x2b3694` / [`disasm/01_0x2b7694.txt`](disasm/01_0x2b7694.txt)
- **`<clinit>` 键关系**：不直接解码 `<clinit>` 键；属于跟踪表状态查询辅助（在 #5/#9 的 `owner` 判定链中通过 `(Landroid/view/View;Ljava/lang/Object;)Z` 签名被 `CallStaticBooleanMethodA` 调用）。
- **关键证据**（`bridge_backscan.out.txt` 行 2–38，共回溯到 12 处 `RESOLVE_*`）：
  - 读取静态字段 `Ljava/lang/Object;`（锁）与 `Ljava/util/WeakHashMap;`，`MonitorEnter`（slot `0x6c8`）；
  - 调 `java/util/WeakHashMap.entrySet()Ljava/util/Set;`（`0x2b80b4`）、`Iterable.iterator()`、`Iterator.hasNext()Z`、`Iterator.next()Object`、`Map$Entry.getKey()`（`0x2b89e4`）、`Map$Entry.getValue()`（`0x2b8ba4`）；
  - 对 key 做 `IsInstanceOf`（`0x100`）并 `CHECK_IS_INSTANCE(..., "android/view/View")`（`0x2b8aa0`/`0x2b8ad0`）；对 value 强转为 `java/lang/ref/WeakReference` 并调 `java/lang/ref/Reference.get()Ljava/lang/Object;`（`0x2b908c`）；
  - `IsSameObject`（slot `0xc0`）比对引用是否与入参 `view`/`owner` 相同（`0x2b8d2c`）；找到后读取对象字段并调用 `()Z` 方法（`0x2b8ed4`），返回布尔值；`MonitorExit`（slot `0x6d0`）解锁，异常分支抛出并解锁。`STR_DEC` 字符串：`'<get-entries>(...)'`（`0x2b81b4`）。
- **伪 C 代码**：

```c
jboolean JNICALL Java_yyds_bridge_m1(JNIEnv* env, jclass cls, jobject view, jobject owner) {
    // owner 参数可为空，用于辅助过滤或日志上下文
    pthread_mutex_t / jobject lock = get_static_obj_field(env, "ᲇᛲᛲᛳ");   // Ljava/lang/Object;
    jobject map    = get_static_obj_field(env, "ᛴᛱᛲᛵ");                     // Ljava/util/WeakHashMap;
    if (!map) return JNI_FALSE;

    env->MonitorEnter(lock);                                     // slot 217 (0x6c8)
    jboolean found = JNI_FALSE;
    jobject set = env->CallObjectMethodA(map, mid_entrySet, NULL); // WeakHashMap.entrySet()
    jobject it  = env->CallObjectMethodA(set, mid_iterator, NULL); // Iterable.iterator()
    while (env->CallBooleanMethodA(it, mid_hasNext, NULL)) {      // slot 39 (0x138)
        jobject entry = env->CallObjectMethodA(it, mid_next, NULL);
        if (!CHECK_INSTANCE(env, entry, "java/util/Map$Entry", "Map.Entry expected")) break;
        jobject k = env->CallObjectMethodA(entry, mid_getKey, NULL);
        jobject v = env->CallObjectMethodA(entry, mid_getValue, NULL);
        if (!env->IsInstanceOf(k, ViewClass) || !CHECK_INSTANCE(env, v, RefClass, ...)) {
            env->DeleteLocalRef(entry); continue;
        }
        // 遍历值引用或键引用，检查是否与目标 View 同一对象
        jobject refObj = env->CallObjectMethodA(v, mid_Ref_get, NULL);
        if (env->IsSameObject(k, view) || env->IsSameObject(refObj, view) || env->IsSameObject(refObj, owner)) {
            jobject stateObj = env->GetObjectField(k_or_val, fid_state); // Ljava/lang/Object;
            found = env->CallBooleanMethodA(stateObj, mid_isActive /* ()Z */, NULL);
            env->DeleteLocalRef(refObj);
            break;
        }
        env->DeleteLocalRef(refObj); env->DeleteLocalRef(entry);
    }
    env->MonitorExit(lock);                                      // slot 218 (0x6d0)
    return found; // 异常路径走统一 Throwable 捕获，确保 MonitorExit 后重抛/记录
}
```

---

### #2 `ᛲᛴᲁᛷ(Landroid/view/Window;Ljava/lang/Object;)V` — VA `0x2b9628`（实例方法）

- **文件偏移 / 存档**：`0x2b5628` / [`disasm/02_0x2b9628.txt`](disasm/02_0x2b9628.txt)
- **`<clinit>` 键关系**：间接调用链入口（自身不直接解码 `<clinit>` 键，最终经 #5 → #9/#6 使用 `getViewRootImpl`、`setSkipScreenshot` 等）。
- **关键证据**：
  - 直接解密字符串：`'window'`（`0x2b9830`）、`'owner'`（`0x2b9938`）、`'getDecorView(...)'`（`0x2b9af4`）。
  - 精确方法解析（`bridge_backscan`）：`android/view/Window` `getDecorView` `()Landroid/view/View;`（`0x2b99f4`），`CallObjectMethodA`（slot `0x120`）于 `0x2b9a24`；`THROW_NEW`（`0x234db8`）NPE 分支于 `0x2b9b84`；末尾解析签名 `(Landroid/view/View;Ljava/lang/Object;)Z`（`0x2b9bf4`）并以 `CallBooleanMethodA`（slot `0x138`）于 `0x2b9c28` 调用。
  - 本类中只有 1 个实例方法签名为 `(Landroid/view/View;Ljava/lang/Object;)Z`，即 **#5 `ᛶᛲᲁᲀ`**，因此 `CallBooleanMethodA` 是在 `this` 上调本实例的 **#5**（返回值被 `void` 包装丢弃）。
  - smali 调用方：Dialog `onShow`（`Lyyds/ᛴᛸᛳᛵ`、`Lyyds/ᛸᛴᲈᛳ`）、`onStart`（`Lyyds/ᲇᲀᲇᛶ`）、评论相关方法 `Lyyds/ᛷᛱᛱ->ᛷᲈᛸᲀ(Context, Aweme, Comment, ...)` 及多个 Activity 内 `onShow` 包装。它是 **Window 级开启屏幕保护入口**。
- **伪 C 代码**：

```c
void JNICALL Bridge_winEnable(JNIEnv* env, jobject thiz, jobject window, jobject owner) {
    if (window == NULL) THROW_NPE(env, "java/lang/NullPointerException", "window");
    if (owner  == NULL) THROW_NPE(env, "java/lang/NullPointerException", "owner");

    // window.getDecorView()
    jmethodID midGetDecor = RESOLVE_METHOD(env, ..., "android/view/Window", "getDecorView", "()Landroid/view/View;", 0);
    jobject decor = env->CallObjectMethodA(window, midGetDecor, NULL);   // slot 36 (0x120)
    if (env->ExceptionCheck()) { /* 记录/清理本地引用 */ }
    if (decor == NULL) THROW_NPE(env, "java/lang/NullPointerException", "getDecorView(...) returned null");

    // 调用 this.ᛶᛲᲁᲀ(decor, owner) —— 本实例 native 方法 #5
    jmethodID midEnableView = RESOLVE_METHOD(env, ..., "yyds/ᛲᛲᛸᛴ", "ᛶᛲᲁᲀ", "(Landroid/view/View;Ljava/lang/Object;)Z", 0);
    jboolean ok = env->CallBooleanMethodA(thiz, midEnableView, decor, owner); // slot 39 (0x138)
    (void)ok;
    env->DeleteLocalRef(decor);
}
```

---

### #3 `ᛴᛱᛲᛵ(Landroid/view/View;)Ljava/lang/Object;` — VA `0x2b9c48`（static）

- **文件偏移 / 存档**：`0x2b5c48` / [`disasm/03_0x2b9c48.txt`](disasm/03_0x2b9c48.txt)
- **对应 `<clinit>` 字符串键**：**`getViewRootImpl`**（`<clinit>` 第 1 个种子 `-0x258f020781000`；本函数在 `0x2b9f34` 构造 seed `0xfffda835df87f000` 调 `ᛲᛶᛷ` 于 `0x2b9f50` 得到 `jstring "getViewRootImpl"`）。
- **关键证据**：
  - `RESOLVE_CLASS` 解析 `"android/view/View"`（`0x2b9cb4`）作为目标 Class；
  - `0x2ba03c` 解析签名 `(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;`，随后 `CallStaticObjectMethodA`（slot `0x3a0`）于 `0x2ba070` 调用 `Lyyds/ᲈᲁᛸᲇ->ᛶᛴᛵᲁ`；此前 `NewObjectArray`（slot `0x560`）在 `0x2b9fe0` 分配了空参数数组 `Object[]`；
  - 异常处理：捕获 `Throwable`（`ExceptionOccurred` slot `0x78` + `ExceptionClear` slot `0x88`，`IS_INSTANCE_QUIET(..., "java/lang/Throwable")` 于 `0x2ba0e4`），非忽略类型时构造 `RuntimeException(Throwable)`（`AllocObject` slot `0xd8` + `<init>(Ljava/lang/Throwable;)V` 经 `CallVoidMethodA` slot `0x1f8` 于 `0x2ba300`）再 `Throw`（slot `0x68`）；空参数/空结果分支 `THROW_NEW` `NullPointerException` 于 `0x2ba3e0`。
- **伪 C 代码**：

```c
jobject JNICALL Bridge_getViewRootImpl(JNIEnv* env, jclass cls, jobject view) {
    jclass viewCls = RESOLVE_CLASS(env, ..., "android/view/View");
    jclass objCls  = RESOLVE_CLASS(env, ..., "java/lang/Object");
    jstring methodName = decode_str_via_yyy(env, 0xfffda835df87f000ULL); // -> "getViewRootImpl" (0x2b9f50)
    jobjectArray emptyArgs = env->NewObjectArray(0, objCls, NULL);       // slot 172 (0x560), @0x2b9fe0

    jmethodID midInvokeHide = RESOLVE_METHOD(env, ..., "yyds/ᲈᲁᛸᲇ", "ᛶᛴᛵᲁ",
        "(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", 1);
    jvalue args[4] = { { (jobject)viewCls }, { view }, { (jobject)methodName }, { (jobject)emptyArgs } };
    jobject rootImpl = env->CallStaticObjectMethodA(invokerCls, midInvokeHide, args); // slot 116 (0x3a0), @0x2ba070

    if (env->ExceptionCheck()) {
        jthrowable t = env->ExceptionOccurred(); env->ExceptionClear();   // 0x78, 0x88
        // 包装为 RuntimeException 抛出（或特定可忽略异常时返回 null）
        jobject re = alloc_and_init_RuntimeException(env, t);            // AllocObject + <init>(Throwable)V + Throw
        env->Throw((jthrowable)re);                                       // slot 13 (0x68)
        return NULL;
    }
    if (view == NULL) THROW_NPE(env, "java/lang/NullPointerException", "view");
    return rootImpl;   // 类型为 android.view.ViewRootImpl（以 Object 返回）
}
```

---

### #4 `ᛵᛷᛶ(Landroid/view/View;)V` — VA `0x2ba4cc`（static）

- **文件偏移 / 存档**：`0x2b64cc` / [`disasm/04_0x2ba4cc.txt`](disasm/04_0x2ba4cc.txt)
- **`<clinit>` 键关系**：不直接解码键；内部经静态调用 `(Landroid/view/View;Ljava/lang/Object;)V` 转到 **#10 `ᛸᛳᛶᲁ`** 走清理/释放排除流程。
- **关键证据**：
  - `STR_DEC` 字符串：`'view'`（`0x2ba5dc`）；`GetStaticObjectField`（slot `0x488`）在 `0x2ba690` 读取一个静态 `Ljava/lang/Object;` 字段作为默认 `owner`；
  - `0x2ba6ec` 解析签名 `(Landroid/view/View;Ljava/lang/Object;)V`，`CallStaticVoidMethodA`（slot `0x468`）于 `0x2ba720` 调用；异常检查 `ExceptionCheck`（slot `0x720`）在 `0x2ba730`。
  - 本类签名为 `(Landroid/view/View;Ljava/lang/Object;)V` 的 **static** 方法只有 **#10 `ᛸᛳᛶᲁ`**。
  - smali 调用方：`Lyyds/ᛳᛷᲀᛸ->onViewDetachedFromWindow(Landroid/view/View;)V`（View 脱离窗口）以及 4 处 Dialog `onDismiss`（`Lyyds/ᛴᛶᛱᲁ` 等）和 ViewHolder 清理方法。
- **伪 C 代码**：

```c
void JNICALL Bridge_detachDefault(JNIEnv* env, jclass cls, jobject view) {
    if (view == NULL) THROW_NPE(env, "java/lang/NullPointerException", "view");
    jobject defaultOwner = env->GetStaticObjectField(bridgeCls, fid_defaultOwner); // GetStaticObjectField (0x488) @0x2ba690
    jmethodID midRelease = RESOLVE_METHOD(env, ..., "yyds/ᛲᛲᛸᛴ", "ᛸᛳᛶᲁ", "(Landroid/view/View;Ljava/lang/Object;)V", 1);
    jvalue args[2] = { { (jobject)view }, { defaultOwner } };
    env->CallStaticVoidMethodA(bridgeCls, midRelease, args); // CallStaticVoidMethodA (0x468) @0x2ba720 -> 调用 #10
    if (env->ExceptionCheck()) { /* 异常分支处理 */ }
    env->DeleteLocalRef(defaultOwner);
}
```

---

### #5 `ᛶᛲᲁᲀ(Landroid/view/View;Ljava/lang/Object;)Z` — VA `0x2ba760`（实例方法）

- **文件偏移 / 存档**：`0x2b6760` / [`disasm/05_0x2ba760.txt`](disasm/05_0x2ba760.txt)
- **`<clinit>` 键关系**：作为核心“登记并开启”入口，内部通过 `this` 调 **#9**（装 `addSurfaceChangedCallback` 等监听器）并间接关联 #6/#17 链。
- **关键证据**（`bridge_backscan` 行 64–119，方法体 3,786 行反汇编，含大量内嵌异常分支）：
  - 字符串 `'view'`（`0x2bb52c`）、`'owner'`（`0x2bb658`）、`'getContext(...)'`（`0x2bb940`）；字段 `android/os/Build$VERSION.SDK_INT`（`GetStaticIntField` slot `0x4a0` 于 `0x2bb764`）；
  - `android/view/View.getContext()Landroid/content/Context;`（`0x2bb82c`）→ `android/content/Context.getApplicationContext()Landroid/content/Context;`（`0x2bba60`）→ `IsInstanceOf` / `CHECK_IS_INSTANCE(..., "android/app/Application")`（`0x2bbb1c`–`0x2bbcd8`）；
  - `WeakHashMap.get(Object)`（`0x2bc104`）、`WeakHashMap.containsKey(Object)Z`（`0x2bc250`），由 `MonitorEnter`（`0x2bbdfc`、`0x2bc06c`）/`MonitorExit`（`0x2bc2f8`）保护；
  - 未登记时：`new` 一个对象并调 `<init>()V`（`0x2bc77c`）→ `WeakHashMap.put(Object, Object)`（`0x2bca4c`）→ **`android/app/Application.registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V`**（`0x2bcb44`）；
  - **`android/view/View.addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V`**（`0x2bd2c8`）；
  - 创建 `WeakReference(view)`（`<init>(Object)V` 于 `0x2bd7e4`），放入 `ArrayList`（`ArrayList.add(Object)Z` 于 `0x2bd8ac`），检查 `ArrayList.isEmpty()`（`0x2bd464`），调用 `android/view/View.isAttachedToWindow()Z`（`0x2bdc54`），遍历 `WeakReference` 列表调用 `Reference.get()`（`0x2be11c`）做存活清理；
  - 通过 `CallVoidMethodA`（slot `0x1f8`）于 `0x2bc7b0` 调用签名 `(Landroid/view/View;)V` 的实例方法 —— 本类 4 个实例方法（#2、#5、#9、#14）中唯一的 `(View)V` 是 **#9 `ᛸᛳᛱᛷ`**。
  - 成功返回 `true`（布尔值），异常/参数为空时抛 NPE 并返回 `false` 路径。smali 调用方：`Lyyds/ᲇᲁᲇᲁ->ᛸᛳᛱᛷ(Lyyds/ᛱᛴᲀᲁ;Landroid/view/View;Lyyds/ᛷᛵᲇᛴ;)V`（由 `Lyyds/ᛴᛳᛳᛵ->ᲇᛴᲈᲈ(Context)` 及 `Lyyds/ᲁᛸᛶ->ᲈᛵᲇᛶ` 等模块配置/UI 入口触发）。
- **伪 C 代码**：

```c
jboolean JNICALL Bridge_registerAndEnable(JNIEnv* env, jobject thiz, jobject view, jobject owner) {
    if (!view)  THROW_NPE(env, "java/lang/NullPointerException", "view");
    if (!owner) THROW_NPE(env, "java/lang/NullPointerException", "owner");

    jint sdk = env->GetStaticIntField(BuildVersionCls, fid_SDK_INT);      // GetStaticIntField (0x4a0) @0x2bb764
    jobject app = env->CallObjectMethodA(view, mid_View_getContext, NULL);
    app = env->CallObjectMethodA(app, mid_Context_getAppCtx, NULL);       // getApplicationContext
    if (!env->IsInstanceOf(app, AppCls)) return JNI_FALSE;

    jobject lock = get_lock_obj(env);
    env->MonitorEnter(lock);
    jobject map = get_map_a(env);
    jobject existing = env->CallObjectMethodA(map, mid_WHM_get, box(view_or_owner));
    bool already = env->CallBooleanMethodA(map, mid_WHM_containsKey, box(view_or_owner));

    if (!already) {
        jobject rec = alloc_default_ctor(env, stateRecordCls);            // 状态记录对象 <init>()V
        env->CallObjectMethodA(map, mid_WHM_put, key, rec);                // WeakHashMap.put
        // 首次/必要时注册 Application 级 Activity 生命周期回调
        env->CallVoidMethodA(app, mid_App_registerALC, activityLifecycleCallbacks); // registerActivityLifecycleCallbacks
        env->CallVoidMethodA(view, mid_View_addAttachListener, attachListener);     // addOnAttachStateChangeListener (Lyyds/ᛳᛷᲀᛸ)
        // 维护 owner/WeakReference 列表（ArrayList）
        jobject wref = new_WeakReference(env, view_or_owner);             // new WeakReference(...) (0x2bd7e4)
        env->CallBooleanMethodA(rec_list, mid_AL_add, wref);              // ArrayList.add
    } else {
        // 已存在：将新的 owner 追加进该 View 的 WeakReference 列表，实现多 owner 叠加
        append_weakref_to_list(existing_list, owner);
    }
    env->MonitorExit(lock);

    // 若当前已 attach 或需要立即生效，触发 #9 安装监听器并开启 skipScreenshot
    jboolean attached = env->CallBooleanMethodA(view, mid_View_isAttachedToWindow, NULL);
    jmethodID mid9 = RESOLVE_METHOD(env, ..., "yyds/ᛲᛲᛸᛴ", "ᛸᛳᛱᛷ", "(Landroid/view/View;)V", 0);
    jvalue a1[1] = { { (jobject)view } };
    env->CallVoidMethodA(thiz, mid9, a1);                                  // CallVoidMethodA (0x1f8) -> this.#9(view)
    (void)attached; (void)sdk;
    return JNI_TRUE;
}
```

---

### #6 `ᛶᛴᛵᲁ(Landroid/view/View;)Z` — VA `0x2be284`（static）

- **文件偏移 / 存档**：`0x2ba284` / [`disasm/06_0x2be284.txt`](disasm/06_0x2be284.txt)
- **对应 `<clinit>` 字符串键**：**`setSkipScreenshot`**（直接解码：seed 构造于 `0x2beff4`，`jstring` 于 `0x2bf010`），并调用 #3（键 `getViewRootImpl`）和 #17（键 `getSurfaceControl`）。
- **关键证据**：
  - `0x2be36c` 解析签名 `(Landroid/view/View;)Ljava/lang/Object;` → 调 `CallStaticObjectMethodA` 于 `0x2bea88`（**#3** `getViewRootImpl`）；随后 `0x2bebf8` 解析 `(Ljava/lang/Object;)Landroid/view/SurfaceControl;` → 调 #17 得到 `SurfaceControl`；
  - `android/view/SurfaceControl.isValid()Z`（`0x2becec`，`CallBooleanMethodA` 于 `0x2bed20`）；
  - `RESOLVE_CLASS` `"android/view/SurfaceControl$Transaction"`（`0x2beda4`）→ `AllocObject`（slot `0xd8`）于 `0x2bedd0` + `<init>()V`（`0x2bee84` 解析）调 `CallVoidMethodA` 于 `0x2beeb4` 构造新事务；
  - `GetStaticObjectField` `"java/lang/Boolean"` `"TRUE"` `"Ljava/lang/Boolean;"`（`0x2bf08c` 解析，`0x2bf0bc` 调用）→ `NewObjectArray`（`0x2bf150`）→ `PACK_VARARGS`（`0x234e1c` 于 `0x2bf178`）打包 `[sc, Boolean.TRUE]` → 调 `Lyyds/ᲈᲁᛸᲇ->ᛶᛴᛵᲁ`（签名于 `0x2bf200` 解析，`CallStaticObjectMethodA` 于 `0x2bf238`）；
  - **`android/view/SurfaceControl$Transaction.apply()V`**（`0x2bf2ec` 解析，`CallVoidMethodA` 于 `0x2bf340`）；
  - try/finally 关闭事务：**`Transaction.close()V`**（`0x2bf718` 解析，`0x2bf748` 调用）以及 Closeable 异常合并辅助签名 `(Ljava/io/Closeable;Ljava/lang/Throwable;)V`（`0x2bf584`）；
  - 失败路径记录日志（`'view surface transaction'` 字符串于 `0x2bfbe8`，调 `(Ljava/lang/String;Ljava/lang/Throwable;)V` 于 `0x2bfeb0` = **#7**），并读取 `Boolean.FALSE`（`0x2bffa0`）→ `Boolean.booleanValue()Z`（`0x2c0260`）返回 `false`；成功路径返回 `true`。
  - **smali 直接调用方仅 1 处**：`Lyyds/ᛴᲈᲈᛸ->ᛸᛲᛵᲁ(Ljava/lang/Object;)Z`（Kotlin lambda/Function1 包装，把参数转给 `View` 调 `ᛶᛴᛵᲁ(View)Z`）。这就是 `Lyyds/ᲇᛳᛵᛶ` 列表清理谓词（`ᲁᛱᛶᛶ->ᛸᛲᲁᲀ(List, Lambda)`）使用的 lambda —— 它尝试对 `View` 重新设置 `skipScreenshot`，并对成功/失效项做清理判断！这一交叉证据把 #6 确认为“对 View 应用/重试 skipScreenshot 保护”的核心执行体。
- **伪 C 代码**：

```c
jboolean JNICALL Bridge_setViewSkipScreenshot(JNIEnv* env, jclass cls, jobject view) {
    if (view == NULL) return JNI_FALSE;
    bool ok = false;
    try {
        // 1) View -> ViewRootImpl (#3)
        jobject vri = env->CallStaticObjectMethodA(bridgeCls, mid3_getViewRootImpl_v /* (View)Object */, view);
        // 2) ViewRootImpl -> SurfaceControl (#17)
        jobject sc = env->CallStaticObjectMethodA(bridgeCls, mid17_getSurfaceControl /* (Object)SurfaceControl */, vri);
        if (env->ExceptionCheck()) { clear_or_rethrow(env); }
        if (!sc || !env->CallBooleanMethodA(sc, mid_SC_isValid /* SurfaceControl.isValid()Z */, NULL)) {
            LOG_FAIL(env, make_str("view surface transaction: surface invalid"), NULL);
            return JNI_FALSE;
        }

        // 3) 构造 SurfaceControl.Transaction
        jclass txCls = RESOLVE_CLASS(env, ..., "android/view/SurfaceControl$Transaction");
        jobject tx = env->AllocObject(txCls);                                // AllocObject (0xd8)
        env->CallVoidMethodA(tx, mid_tx_init /* <init>()V */, NULL);         // CallVoidMethodA (0x1f8)
        (void)txCls;

        // 4) Object[] args = { sc, Boolean.TRUE }
        jclass objCls = RESOLVE_CLASS(env, ..., "java/lang/Object");
        jobjectArray arr = env->NewObjectArray(2, objCls, NULL);             // slot 172 (0x560)
        jobject bTrue = env->GetStaticObjectField(BooleanCls, fid_TRUE);     // Boolean.TRUE (0x488) @0x2bf0bc
        jvalue elems[2] = { { sc }, { bTrue } };                              // PACK_VARARGS @0x2bf178 打包
        fill_obj_array(env, arr, elems, 2);                                  // SetObjectArrayElement (0x570)

        jstring mName = decode_str_via_yyy(env, SEED_AT_0x2beff4);           // -> "setSkipScreenshot" @0x2bf010
        // 5) Unsafe 隐藏反射调用 setSkipScreenshot(tx, sc, true)
        env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, txCls, tx, mName, arr); // @0x2bf238

        // 6) apply() 提交到 SurfaceFlinger
        env->CallVoidMethodA(tx, mid_tx_apply /* Transaction.apply()V */, NULL);        // @0x2bf340
        ok = !env->ExceptionCheck();
        // 7) finally: close()（带 Throwable suppression 处理）@0x2bf718 / 0x2bf748
        env->CallVoidMethodA(tx, mid_tx_close, NULL);                         // Transaction.close()
        if (env->ExceptionCheck()) { handle_tx_close_exception(env); }
    } catch (...) {
        log_and_suppress(env, "view surface transaction");                   // #7 @0x2bfeb0 调用链
        ok = false;
    }
    // 末尾通过 Boolean.TRUE/FALSE 转 boolean 返回 @0x2bffa0 / 0x2c0260
    return ok ? JNI_TRUE : JNI_FALSE;
}
```

---

### #7 `ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V` — VA `0x2c02d0`（static）【V10 唯一保留】

- **文件偏移 / 存档**：`0x2bc2d0` / [`disasm/07_0x2c02d0.txt`](disasm/07_0x2c02d0.txt)
- **`<clinit>` 键关系**：无（不解码 `<clinit>` 7 个方法名，而是解码日志前缀 **`'屏幕保护应用失败: '`**，解码点 `0x2c0d6c`、`0x2c0eb8`）。
- **关键证据**：
  - `android/os/SystemClock.uptimeMillis()J`（`0x2c03ac` 解析，`CallStaticLongMethodA` slot `0x428` 于 `0x2c08f8` 调用）；
  - 读取静态 `Object` 锁 → `MonitorEnter`（`0x2c09f8`）；`GetStaticLongField`（slot `0x4b0`）`0x2c0ae4` 读 `J` 字段 `ᲇᛸᛵᛶ`，`SetStaticLongField`（slot `0x510`）`0x2c0bec` 写回更新时间 → `MonitorExit`（`0x2c0b40`/`0x2c0c7c`）；
  - 解析签名 `(JLjava/lang/String;J)Ljava/lang/String;`（`0x2c0d40`、`0x2c0e8c`）做时间+前缀+消息格式化；
  - 读取静态 `Object` 字段（`GetStaticObjectField`）与 `String.length()I`（`0x2c1264`、`0x2c143c` 的 `CallIntMethodA` slot `0x198`）、`String.substring(II)Ljava/lang/String;`（`0x2c1514` 解析，`CallObjectMethodA` 于 `0x2c1548`）做最大长度裁剪；
  - `0x2c13d0` 解析 `(Ljava/lang/String;Ljava/lang/Throwable;)V`、`0x2c18a4` 解析 `(Ljava/lang/String;)V`，经 `CallStaticVoidMethodA`（slot `0x468`）分别于 `0x2c18f8` 等处调用 **`Lyyds/ᛴᲁᲀᛱ->ᲈᛴᛱᲇ(String, Throwable)` 与 `ᛸᛴᲈᛳ(String)`**（两者内部均调 `ModuleMainWrapper.log(4, tag, ...)`）。
- **伪 C 代码**：

```c
void JNICALL Bridge_logFailure(JNIEnv* env, jclass cls, jstring message, jthrowable throwable) {
    jlong now = env->CallStaticLongMethodA(SystemClockCls, mid_uptimeMillis, NULL); // (0x428) uptimeMillis()
    jlong last;
    env->MonitorEnter(logLock);                                            // MonitorEnter (0x6c8)
    last = env->GetStaticLongField(bridgeCls, fid_lastLogJ);               // (0x4b0) 字段 ᲇᛸᛵᛶ
    // 计算时间差并做节流（限流间隔内丢弃重复刷屏）
    jlong delta = now - last;
    if (delta >= MIN_INTERVAL_MS) {
        env->SetStaticLongField(bridgeCls, fid_lastLogJ, now);             // (0x510) 更新时间
    }
    env->MonitorExit(logLock);                                             // MonitorExit (0x6d0)

    jstring prefix = decode_str_via_yyy(env, SEED_AT_0x2c0d6c);            // "屏幕保护应用失败: " (0x2c0d6c/0x2c0eb8)
    jstring full = format_J_String_J(env, mid_fmt /* (JStringJ)String */, now, concat(prefix, message), now);

    // 长度限制与 substring 截断
    jint len = env->CallIntMethodA(full, mid_Str_len, NULL);               // length()I @0x2c1264/0x2c143c
    if (len > MAX_LOG_LEN) {
        full = (jstring)env->CallObjectMethodA(full, mid_Str_sub, make_jint_args(0, MAX_LOG_LEN)); // substring(II) @0x2c1514
    }
    if (throwable != NULL) {
        env->CallStaticVoidMethodA(LogUtilCls, mid_logErr2, full, throwable);   // Lyyds/ᛴᲁᲀᛱ->ᲈᛴᛱᲇ(String,Throwable)V
    } else {
        env->CallStaticVoidMethodA(LogUtilCls, mid_log1, full);                 // Lyyds/ᛴᲁᲀᛱ->ᛸᛴᲈᛳ(String)V
    }
}
```

- **为什么 V10 保留它**：① 纯日志副作用，不修改任何 `Window`/`SurfaceControl`/监听器状态，不影响解除截屏保护；② 保持其它 Java/native 调用方按混淆名 `ᛷᲈᛸᲀ` 调用时有正常实现，不会引发 `NoSuchMethodError`/未绑定 JNI 异常，还能继续输出 `'屏幕保护应用失败: ...'` 供诊断（详见 `NATIVE_AND_DEX2C.md` §6）。

---

### #8 `ᛸᛲᛵᲁ(Landroid/view/View;)Lyyds/ᛲᛳᲇᛶ;` — VA `0x2c1aa8`（static）

- **文件偏移 / 存档**：`0x2bdaa8` / [`disasm/08_0x2c1aa8.txt`](disasm/08_0x2c1aa8.txt)
- **`<clinit>` 键关系**：不直接解码 `<clinit>` 键（构建状态记录的基础设施）。
- **关键证据**（`bridge_backscan` 行 180–201）：
  - 创建 `WeakReference(view)`：`RESOLVE_CLASS` `"java/lang/ref/WeakReference"`（`0x2c1b44`）→ `AllocObject`（`0x2c2054`）→ `WeakReference.<init>(Object)V`（`0x2c2110` 解析，`CallVoidMethodA` 于 `0x2c214c`）；
  - 构造 3 个自定义辅助对象：`<init>(B)V`（`0x2c22b4` 解析，`0x2c22f4` `CallVoidMethodA`）与 `<init>(Ljava/lang/ref/WeakReference;)V`（`0x2c242c` 解析，`0x2c2468` 调用）——对应 `ᛳᛷᲀᛸ`（`OnAttachStateChangeListener`，构造含 byte 标记字段 `ᛴᛱᛲᛵ:B`）和 `ᛴᲁᛳ`（构造参数为 `WeakReference` 的包装器）；
  - `View.getContext()`（`0x2c2500`）→ 循环解包 `android/content/ContextWrapper.getBaseContext()Landroid/content/Context;`（`0x2c28f0` 解析，`0x2c2928` 调用），用 `IsInstanceOf`（`0x100`）检查是否已是 `android/app/Activity`（`0x2c25ec`、`0x2c2620`、`0x2c26a4`–`0x2c26ec`）→ 对找到的 `Activity` 创建 `WeakReference`（`0x2c2c68`）→ 实例化 `Lyyds/ᛲᛳᲇᛶ`（`0x2c2fb0` `<init>`）并填充字段返回。
- **伪 C 代码**：

```c
jobject JNICALL Bridge_createStateRecord(JNIEnv* env, jclass cls, jobject view) {
    jobject weakView = new_WeakReference(env, view);                       // new WeakReference(view)
    // 构造 Attach 监听器、焦点/绘制回调包装对象等
    jobject attachListener = alloc_init_byte(env, AttachListenerCls);      // <init>(B)V
    jobject focusHandler   = alloc_init_weakref(env, FocusHandlerCls, weakView); // <init>(WeakReference)V
    jobject drawHandler    = alloc_init_obj_byte(env, DrawHandlerCls, weakView);

    jobject ctx = env->CallObjectMethodA(view, mid_View_getContext, NULL); // getContext() @0x2c2500
    jobject activity = NULL;
    while (ctx != NULL) {
        if (env->IsInstanceOf(ctx, ActivityCls)) { activity = ctx; break; } // IsInstanceOf (0x100)
        if (env->IsInstanceOf(ctx, ContextWrapperCls)) {
            jobject base = env->CallObjectMethodA(ctx, mid_CW_getBaseCtx, NULL); // ContextWrapper.getBaseContext()
            ctx = base;
        } else break;
    }
    jobject weakActivity = activity ? new_WeakReference(env, activity) : NULL;

    jobject rec = env->AllocObject(RecordCls_ᛲᛳᲇᛶ);
    env->CallVoidMethodA(rec, mid_rec_init, ...);                           // ᛲᛳᲇᛶ.<init>
    env->SetObjectField(rec, fid_refA, weakView);                           // SetObjectField (0x340)
    env->SetObjectField(rec, fid_attach, attachListener);
    env->SetObjectField(rec, fid_refActivity, weakActivity);
    env->SetObjectField(rec, fid_focusCb, focusHandler);
    env->SetObjectField(rec, fid_drawCb, drawHandler);
    return rec;  // 类型为 Lyyds/ᛲᛳᲇᛶ;
}
```

---

### #9 `ᛸᛳᛱᛷ(Landroid/view/View;)V` — VA `0x2c3024`（实例方法）

- **文件偏移 / 存档**：`0x2bf024` / [`disasm/09_0x2c3024.txt`](disasm/09_0x2c3024.txt)
- **对应 `<clinit>` 字符串键**：**`android.view.ViewRootImpl$SurfaceChangedCallback`**（`0x2c6318`）与 **`addSurfaceChangedCallback`**（`0x2cbe08`）。其它解码字符串：`'focus listener registration'`（`0x2c827c`）、`'draw listener registration'`（`0x2cb508`）、`'surface callback registration'`（`0x2cc728`）。
- **关键证据**（`bridge_backscan` 行 203–376，10,609 行线性反汇编，是整个桥最大的函数）：
  - 入口处 `0x2c3198` 解析签名 `(Landroid/view/View;)Z` 并在 `0x2c55f0` 以 `CallStaticBooleanMethodA`（slot `0x3b8`）调用静态方法（查重/前置检查，静态 `(View)Z` 候选为 #6 或 #15，结合随后立即注册监听器的逻辑，为先对 View 执行一次 skipScreenshot 应用/检查状态）；
  - `android/view/View.getViewTreeObserver()Landroid/view/ViewTreeObserver;`（`0x2c56bc`）与 `ViewTreeObserver.isAlive()Z`（`0x2c5804`、`0x2c72cc`、`0x2c8ce8`、`0x2c9d20`）；
  - `WeakHashMap.get(view)`（`0x2c5acc` 等）取 `ᛲᛳᲇᛶ` 记录，读取其 `WeakReference` 字段（`Reference.get()`）判断旧监听器引用；若已存在旧监听器，先执行 **`ViewTreeObserver.removeOnWindowFocusChangeListener(...)`**（`0x2c7634`）与 **`removeOnDrawListener`**（`0x2ca2c0`），然后重新 `addOnWindowFocusChangeListener`（`0x2c7850`）和 `addOnDrawListener`（`0x2ca948`）——这是“先移除旧实例再挂新实例”的幂等重绑定逻辑，避免重复注册导致回调泄漏；
  - 用 `view.getClass().getClassLoader()`（`0x2c6524` `getClassLoader`、`0x2ca890`）取得 `ClassLoader`，调 **`java/lang/Class.forName(String, boolean, ClassLoader)`**（`0x2c65fc` 解析签名 `(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;`）加载 `android.view.ViewRootImpl$SurfaceChangedCallback` 接口类；
  - 构造 `InvocationHandler`（字段含 `WeakReference` 的 `ᛴᲁᛳ` 等），调 **`java/lang/reflect/Proxy.newProxyInstance(ClassLoader, Class[], InvocationHandler)`**（`0x2cb184` 精确解析该签名）生成动态代理对象；
  - 通过 `CALL_HIDE`（`0x2cc074` 解析 `(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;`）用字符串 `'addSurfaceChangedCallback'`（`0x2cbe08`）把代理注册到 `ViewRootImpl`；
  - 在 `0x2c9950` / `0x2c9a08` 解析 `(Landroid/view/View;)Z` 与 `(Landroid/view/View;I)V`（后者正是 **#18 `ᲇᲈᛱᛵ(View, int)V`**），触发后续状态刷新；异常分别用 `'surface callback registration'`、`'focus listener registration'`、`'draw listener registration'` 调 **#7**（`(Ljava/lang/String;Ljava/lang/Throwable;)V` 出现于 `0x2cb90c`、`0x2ccc38`、`0x2ccd9...` 等）记录日志。
  - smali 直接调用方：`Lyyds/ᛳᛷᲀᛸ`（`OnAttachStateChangeListener`）与 `Lyyds/ᲀᛶᲇᛱ->onActivityStarted(Activity)`（Activity 启动时重新挂载保护）。
- **伪 C 代码**：

```c
void JNICALL Bridge_installCallbacks(JNIEnv* env, jobject thiz, jobject view) {
    if (view == NULL) THROW_NPE(env, "java/lang/NullPointerException", "view");

    // 前置状态检查/立即尝试应用（CallStaticBooleanMethodA (View)Z @0x2c55f0）
    env->CallStaticBooleanMethodA(bridgeCls, mid_static_View_Z_check, view);

    jobject lock = get_lock_obj(env);
    env->MonitorEnter(lock);
    jobject rec = get_or_create_record_for_view(env, view);   // WeakHashMap.get(view) 等

    // ---------- 1) 维护 ViewTreeObserver 焦点监听 ----------
    jobject vto = env->CallObjectMethodA(view, mid_View_getVTO, NULL);         // view.getViewTreeObserver()
    if (vto != NULL && env->CallBooleanMethodA(vto, mid_VTO_isAlive, NULL)) {  // isAlive()Z
        try {
            // 若 WeakReference 中存有旧的焦点监听对象，先 removeOnWindowFocusChangeListener
            jobject oldFocus = weakref_get_field(env, rec, fid_oldFocusRef);
            if (oldFocus != NULL) {
                env->CallVoidMethodA(vto, mid_VTO_removeFocusL, oldFocus);     // removeOnWindowFocusChangeListener @0x2c7634
            }
            jobject newFocusHandler = new FocusInvocationHandler(env, view /*弱引用封装*/); // <init>(WeakReference)V 系列
            jobject newFocusProxy   = newProxyForInterface(env, "android.view.ViewTreeObserver$OnWindowFocusChangeListener", newFocusHandler);
            env->CallVoidMethodA(vto, mid_VTO_addFocusL, newFocusProxy);       // addOnWindowFocusChangeListener @0x2c7850
            update_record_weakref(env, rec, fid_oldFocusRef, newFocusProxy);
            env->SetObjectField(rec, fid_vtoWeak, new_WeakReference(env, vto));
        } catch (...) {
            LOG_FAIL(env, make_str("focus listener registration"), caught_throwable(env));
        }
    }

    // ---------- 2) 维护 ViewTreeObserver 绘制监听 ----------
    if (vto != NULL && env->CallBooleanMethodA(vto, mid_VTO_isAlive, NULL)) {
        try {
            jobject oldDraw = weakref_get_field(env, rec, fid_oldDrawRef);
            if (oldDraw != NULL) {
                env->CallVoidMethodA(vto, mid_VTO_removeDrawL, oldDraw);       // removeOnDrawListener @0x2ca2c0
            }
            jobject drawHandler = alloc_init_obj_byte(env, DrawHandlerCls, new_WeakReference(env, view)); // <init>(Object, B)V
            jobject newDrawProxy = newProxyForInterface(env, "android.view.ViewTreeObserver$OnDrawListener", drawHandler);
            env->CallVoidMethodA(vto, mid_VTO_addDrawL, newDrawProxy);         // addOnDrawListener @0x2ca948
            update_record_weakref(env, rec, fid_oldDrawRef, newDrawProxy);
        } catch (...) {
            LOG_FAIL(env, make_str("draw listener registration"), caught_throwable(env));
        }
    }

    // ---------- 3) 创建 ViewRootImpl$SurfaceChangedCallback 动态代理并注册 ----------
    try {
        jobject vri = get_viewrootimpl(env, view);                             // 取 ViewRootImpl（记录缓存 ᲁᲈᲁᛶ 或 #3）
        jclass loaderClsObj = env->CallObjectMethodA(env->GetObjectClass(vri), mid_getClass, NULL);
        jobject cl = env->CallObjectMethodA(env->GetObjectClass(loaderClsObj), mid_Class_getClassLoader, NULL);
        jstring cbClassName = decode_str_via_yyy(env, SEED_AT_0x2c6318);       // "android.view.ViewRootImpl$SurfaceChangedCallback"
        jboolean init = JNI_TRUE;
        jobject cbInterface = env->CallStaticObjectMethodA(ClassCls, mid_Class_forName,
                                  cbClassName, init, cl);                      // Class.forName(String, Z, ClassLoader) @0x2c65fc

        jobject ih = new_SurfaceCallbackInvocationHandler(env, weak_view_or_record(env, view));
        // Proxy.newProxyInstance(loader, new Class[]{ cbInterface }, ih)      @0x2cb184
        jobjectArray ifaces = env->NewObjectArray(1, ClassCls, NULL);
        env->SetObjectArrayElement(ifaces, 0, cbInterface);                    // slot 174 (0x570)
        jobject proxyCb = env->CallStaticObjectMethodA(ProxyCls, mid_Proxy_newProxyInstance, cl, ifaces, ih);

        // 调用隐藏方法 addSurfaceChangedCallback(proxyCb)                       @0x2cc074 / CALL_HIDE
        jstring addName = decode_str_via_yyy(env, SEED_AT_0x2cbe08);            // "addSurfaceChangedCallback"
        jobjectArray mArgs = env->NewObjectArray(1, ObjectCls, proxyCb);
        jobject mClazz = env->CallObjectMethodA(vri, mid_Object_getClass, NULL); // vri.getClass()
        env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, mClazz, vri, addName, mArgs);

        env->SetObjectField(rec, fid_surfaceProxy, proxyCb);                    // 保存代理引用
    } catch (...) {
        LOG_FAIL(env, make_str("surface callback registration"), caught_throwable(env));
    }
    env->MonitorExit(lock);

    // 触发下一帧/立即刷新状态（#18 (View, I)V 等，@0x2c9950 / 0x2c9a08）
    jvalue a2[2] = { { (jobject)view }, { (jint)0 } };
    env->CallStaticVoidMethodA(bridgeCls, mid18_postReevaluate, a2);            // (Landroid/view/View;I)V
}
```

---

### #10 `ᛸᛳᛶᲁ(Landroid/view/View;Ljava/lang/Object;)V` — VA `0x2cd5e4`（static）

- **文件偏移 / 存档**：`0x2c95e4` / [`disasm/10_0x2cd5e4.txt`](disasm/10_0x2cd5e4.txt)
- **`<clinit>` 键关系**：不直接解码键；属于解除登记/清理链（与 `setSkipScreenshot(sc, false)` 的 #16 及监听器移除的 #11/#19 协同）。
- **关键证据**：
  - 字符串 `'view'`（`0x2cdf3c`）、`'owner'`（`0x2ce044`）、`'iterator(...)'`（`0x2ce858`）；
  - `WeakHashMap.get(view)`（`0x2ce310`）取得记录，`CHECK_IS_INSTANCE` 类型校验（`0x2ce3b8`、`0x2ce3e4`、`0x2ce414`）；读取 `Ljava/util/ArrayList;` 字段（`0x2ce680`）；
  - `ArrayList.iterator()Ljava/util/Iterator;`（`0x2ce758`）→ 循环 `Iterator.hasNext()Z`（`0x2ce938`）、`Iterator.next()Object`（`0x2cf260`），比较项与入参 `owner`（对象 `equals` / `IsSameObject`）→ 命中时 **`Iterator.remove()V`**（`0x2cef80` 精确解析）；同时 `GetIntField`/`SetIntField`（slot `0x320`/`0x368`）于 `0x2cebbc`/`0x2cec68` 更新记录中的 `int` 计数/标志字段（对应 `Ჲᛳᲇᛶ.ᲀᛵᛵᲁ:I`）；
  - **`WeakHashMap.remove(Object)Object`**（`0x2cf328` 精确解析）移除整个 View 的映射项，`Reference.get()`（`0x2cf36c`）检查弱引用存活，调用 `()Z` 方法（`0x2cf4f4`）做条件判断；全程 `MonitorEnter`/`MonitorExit` 保护（`0x2ce190` 等）；后半段有 `CallVoidMethodA` 调清理方法（`real_call_seq` 第 10 节 `0x2cef80` 后出现 `CallVoidMethodA@...`）。
  - smali 调用方：`Lyyds/ᲁᛴᛱᲲ->ᛶᛴᛵᲁ(Lyyds/ᛱᛴᲀᲁ;)V`（配置/页面销毁回调）。内部被 #4、#13 调用。
- **伪 C 代码**：

```c
void JNICALL Bridge_releaseOwner(JNIEnv* env, jclass cls, jobject view, jobject owner) {
    if (view == NULL)  THROW_NPE(env, "java/lang/NullPointerException", "view");
    if (owner == NULL) THROW_NPE(env, "java/lang/NullPointerException", "owner");

    jobject lock = get_lock_obj(env);
    env->MonitorEnter(lock);
    bool becameEmpty = false;
    jobject map = get_map_b(env);                                             // WeakHashMap
    jobject state = env->CallObjectMethodA(map, mid_WHM_get, view);            // WeakHashMap.get(view) @0x2ce310
    if (state != NULL) {
        jobject list = env->GetObjectField(state, fid_ownerWeakList);         // Ljava/util/ArrayList;
        jobject it = env->CallObjectMethodA(list, mid_List_iterator, NULL);    // iterator() @0x2ce758
        while (env->CallBooleanMethodA(it, mid_It_hasNext, NULL)) {            // hasNext
            jobject item = env->CallObjectMethodA(it, mid_It_next, NULL);      // next() @0x2cf260
            jobject referent = (jobject)env->CallObjectMethodA(item, mid_Ref_get, NULL); // WeakReference.get()
            if (referent == NULL || same_owner(referent, owner)) {
                env->CallVoidMethodA(it, mid_It_remove, NULL);                 // Iterator.remove() @0x2cef80
                // 同步递减/清除记录的 int 计数标志字段
                jint cur = env->GetIntField(state, fid_countFlag);             // GetIntField (0x320)
                env->SetIntField(state, fid_countFlag, cur > 0 ? cur - 1 : 0); // SetIntField (0x368)
            }
            if (referent) env->DeleteLocalRef(referent);
        }
        env->CallBooleanMethodA(list, mid_List_isEmpty, NULL);
        if (is_list_empty(env, list)) {                                        // 关联 owner 已全部释放
            env->CallObjectMethodA(map, mid_WHM_remove, view);                 // WeakHashMap.remove(view) @0x2cf328
            becameEmpty = true;
        }
    }
    env->MonitorExit(lock);

    if (becameEmpty) {
        // 外部清理：注销监听器 / 清除 Surface 截屏排除（通过内部 CallStaticVoid / CallObjectMethod 调用链）
        call_cleanup_listeners_and_clear_skip(env, view);
    }
}
```

---

### #11 `ᲀᛵᛵᲁ(Ljava/lang/Object;Ljava/lang/Object;)V` — VA `0x2cfa08`（static）

- **文件偏移 / 存档**：`0x2cba08` / [`disasm/11_0x2cfa08.txt`](disasm/11_0x2cfa08.txt)
- **对应 `<clinit>` 字符串键**：**`removeSurfaceChangedCallback`**（直接解码于 `0x2d00c8`）。另一解密字符串：`'surface callback removal'`（`0x2d0518`）。
- **关键证据**：
  - 对入参 `obj1` 调 `java/lang/Object.getClass()Ljava/lang/Class;`（`0x2cfde8` 解析，`CallObjectMethodA` 于 `0x2cfe1c`）——得到其真实运行时 Class（即 `ViewRootImpl`）；
  - `NewObjectArray` 构造参数数组（`0x2d02d4` 解析 `"java/lang/Object"`，`0x2d0304` 分配，`0x2d0328` `PACK_VARARGS` 打包 `[arg2]`）；
  - 用解密出的方法名 `removeSurfaceChangedCallback`（`0x2d0088`/`0x2d0218` 解析字符串方法，实际种子串于 `0x2d00c8` 解出）调用 `Lyyds/ᲈᲁᛸᲇ->ᛶᛴᛵᲁ`（`0x2d03c4` 解析签名，`CallStaticObjectMethodA` 于 `0x2d041c`）；
  - 失败/异常时拼接 `'surface callback removal'`（`0x2d04d8`/`0x2d0518`）并调用 #7（`(Ljava/lang/String;Ljava/lang/Throwable;)V` 于 `0x2d07e0` 解析）记录日志。与 #9 的 `addSurfaceChangedCallback` + 动态代理构成完全对称的添加/移除对。
- **伪 C 代码**：

```c
void JNICALL Bridge_removeSurfaceChangedCallback(JNIEnv* env, jclass cls, jobject targetVri, jobject callbackProxy) {
    jthrowable caught = NULL;
    try {
        if (targetVri == NULL) THROW_NPE(env, "java/lang/NullPointerException", "target");
        jclass targetClass = (jclass)env->CallObjectMethodA(targetVri, mid_Object_getClass, NULL); // getClass() @0x2cfe1c

        jclass objCls = RESOLVE_CLASS(env, ..., "java/lang/Object");
        jobjectArray args = env->NewObjectArray(1, objCls, NULL);
        env->SetObjectArrayElement(args, 0, callbackProxy);                    // PACK_VARARGS @0x2d0328 -> SetObjectArrayElement

        jstring mName = decode_str_via_yyy(env, SEED_AT_0x2d00c8);             // "removeSurfaceChangedCallback" @0x2d00c8
        jvalue v4[4] = { { (jobject)targetClass }, { targetVri }, { (jobject)mName }, { (jobject)args } };
        env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, v4[0].l, v4[1].l, v4[2].l, v4[3].l); // @0x2d041c
        if (env->ExceptionCheck()) {
            caught = env->ExceptionOccurred(); env->ExceptionClear();
        }
    } catch (...) {
        caught = caught_throwable(env);
    }
    if (caught != NULL || log_detail) {
        jstring ctxMsg = decode_str_via_yyy(env, SEED_AT_0x2d0518);             // "surface callback removal"
        env->CallStaticVoidMethodA(bridgeCls, mid7_log, ctxMsg, caught);        // #7 记录日志
    }
}
```

---

### #12 `ᲁᛱᲇᛳ(Landroid/view/SurfaceControlViewHost$SurfacePackage;)Z` — VA `0x2d0858`（static）

- **文件偏移 / 存档**：`0x2cc858` / [`disasm/12_0x2d0858.txt`](disasm/12_0x2d0858.txt)
- **对应 `<clinit>` 字符串键**：**`getSurfaceControl`**（`0x2d1610`）与 **`setSkipScreenshot`**（`0x2d27e0`）。其它字符串：`'surfacePackage'`（`0x2d13c8`）、`'surfaceControl'`（`0x2d1f0c`）、`'surface transaction'`（`0x2d2a10`）。
- **关键证据**：
  - `android/os/Build$VERSION.SDK_INT`（`GetStaticIntField` 于 `0x2d14cc`）；
  - `RESOLVE_CLASS` `"android/view/SurfaceControlViewHost$SurfacePackage"`（`0x2d153c`）；解密 `'getSurfaceControl'` → 调 `CALL_HIDE`（`0x2d1738` 签名，`0x2d176c` `CallStaticObjectMethodA`）在 `SurfacePackage` 上执行隐藏方法 `getSurfaceControl()`；
  - `RESOLVE_CLASS` `"android/view/SurfaceControl"`（`0x2d1820`）+ `IsInstanceOf`（`0x100`）/`CHECK_IS_INSTANCE`（`0x2d1cbc`、`0x2d1d5c`）验证返回的 `SurfaceControl`；
  - `SurfaceControl.isValid()Z`（`0x2d2098` 解析，`CallBooleanMethodA` 于 `0x2d20d4`）；
  - `new SurfaceControl.Transaction()`（`0x2d217c` FindClass，`0x2d2288` `<init>()V` 解析，`0x2d22b8` `CallVoidMethodA`）→ 解密 `'setSkipScreenshot'`（`0x2d27f8`）+ 读取 `Boolean.TRUE`（`0x2d28ac`）→ `CALL_HIDE`（`0x2d2cdc` 调用 `CallStaticObjectMethodA`）调用 `setSkipScreenshot(tx, sc, true)` → `Transaction.apply()`（`0x2d2dd8` 解析，`0x2d2e...`/`CallVoidMethodA` 于 real_seq 后段）→ `Transaction.close()`（`0x2d3370` 解析调用）；
  - 成功/异常结果通过 `Boolean.TRUE`/`Boolean.FALSE`（`0x2d3500` 读 `Boolean.FALSE`）→ `Boolean.booleanValue()Z`（`0x2d37e8`）转 `boolean` 返回；异常上下文串为 `'surface transaction'`。
  - smali 直接调用方：`Lyyds/ᲀᲈᛸᛳ->ᲈᛵᲇᛶ()V`（处理 `SurfaceControlViewHost` / Surface 包宿主窗口的函数）。
- **伪 C 代码**：

```c
jboolean JNICALL Bridge_setSurfacePackageSkipScreenshot(JNIEnv* env, jclass cls, jobject surfacePackage) {
    // 要求 Android 支持 SurfaceControlViewHost（SDK 判断）
    jint sdk = env->GetStaticIntField(BuildVersionCls, fid_SDK_INT);           // GetStaticIntField (0x4a0)
    if (surfacePackage == NULL || sdk < MIN_SDK_FOR_SURFACE_PACKAGE) return JNI_FALSE;

    try {
        jclass pkgCls = RESOLVE_CLASS(env, ..., "android/view/SurfaceControlViewHost$SurfacePackage");
        jclass objCls = RESOLVE_CLASS(env, ..., "java/lang/Object");
        jobjectArray noArgs = env->NewObjectArray(0, objCls, NULL);
        jstring gscName = decode_str_via_yyy(env, SEED_AT_0x2d1610);            // "getSurfaceControl"
        jobject scObj = env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, pkgCls, surfacePackage, gscName, noArgs);

        jclass scCls = RESOLVE_CLASS(env, ..., "android/view/SurfaceControl");
        if (!env->IsInstanceOf(scObj, scCls)) {                                // 失败返回 false
            LOG_FAIL(env, make_str("surfaceControl"), NULL);
            return JNI_FALSE;
        }
        jobject sc = (jobject)scObj;
        jboolean valid = env->CallBooleanMethodA(sc, mid_SC_isValid, NULL);     // SurfaceControl.isValid()Z @0x2d20d4
        if (!valid) return JNI_FALSE;

        // Transaction tx = new Transaction(); setSkipScreenshot(sc, true); tx.apply(); tx.close();
        jclass txCls = RESOLVE_CLASS(env, ..., "android/view/SurfaceControl$Transaction");
        jobject tx = env->AllocObject(txCls);
        env->CallVoidMethodA(tx, mid_tx_init, NULL);
        jobject bTrue = env->GetStaticObjectField(BooleanCls, fid_TRUE);       // Boolean.TRUE @0x2d28ac
        jobjectArray tArgs = env->NewObjectArray(2, objCls, NULL);
        env->SetObjectArrayElement(tArgs, 0, sc);
        env->SetObjectArrayElement(tArgs, 1, bTrue);
        jstring sssName = decode_str_via_yyy(env, SEED_AT_0x2d27e0);            // "setSkipScreenshot"
        env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, txCls, tx, sssName, tArgs); // @0x2d2cdc
        env->CallVoidMethodA(tx, mid_tx_apply, NULL);                           // Transaction.apply()V @0x2d2dd8
        env->CallVoidMethodA(tx, mid_tx_close, NULL);                           // Transaction.close()V @0x2d3370

        jobject bRet = env->GetStaticObjectField(BooleanCls, fid_TRUE_or_FALSE); // @0x2d3500
        return env->CallBooleanMethodA(bRet, mid_Boolean_boolValue, NULL);      // booleanValue()Z @0x2d37e8
    } catch (...) {
        LOG_FAIL(env, make_str("surface transaction"), caught_throwable(env));
        jobject bFalse = env->GetStaticObjectField(BooleanCls, fid_FALSE);
        return env->CallBooleanMethodA(bFalse, mid_Boolean_boolValue, NULL);    // -> false
    }
}
```

---

### #13 `ᲁᛵᲀᛵ(Landroid/view/Window;Ljava/lang/Object;)V` — VA `0x2d385c`（static）

- **文件偏移 / 存档**：`0x2cf85c` / [`disasm/13_0x2d385c.txt`](disasm/13_0x2d385c.txt)
- **`<clinit>` 键关系**：间接（经 #10 释放登记）。其它解码字符串：`'window'`（`0x2d3a34`）、`'owner'`（`0x2d3b3c`）、`'getDecorView(...)'`（`0x2d3d20`）。
- **关键证据**：
  - 与 #2 结构镜像，但它是 **static** 方法：先 `CallStaticObjectMethodA`（经 `ᛲᛶᛷ` 解 `'window'`、`'owner'` 空检查提示），随后精确解析并调用 **`android/view/Window.getDecorView()Landroid/view/View;`**（`0x2d3be0` 解析，`CallObjectMethodA` 于 `0x2d3c10`）；
  - 在 `0x2d3dac` 解析签名 `(Landroid/view/View;Ljava/lang/Object;)V`，于 `0x2d3de0` 以 **`CallStaticVoidMethodA`**（slot `0x468`）调用静态方法 —— 本类唯一静态 `(View, Object)V` 就是 **#10 `ᛸᛳᛶᲁ`**（对比 #2 用的是 `CallBooleanMethodA` 调实例方法 #5）。
  - smali 调用方：`Lyyds/ᛴᛶᛱᲁ`、`Lyyds/ᲈᛱᛶᛳ`、`Lyyds/ᲈᛴᛱᲇ` 的 Dialog `onDismiss`，以及 `Lyyds/ᲇᲀᲇᛶ->onStop(DialogInterface)` —— 典型的窗口关闭清理点。
- **伪 C 代码**：

```c
void JNICALL Bridge_winRelease(JNIEnv* env, jclass cls, jobject window, jobject owner) {
    if (window == NULL) THROW_NPE(env, "java/lang/NullPointerException", "window");
    if (owner  == NULL) THROW_NPE(env, "java/lang/NullPointerException", "owner");

    jobject decor = env->CallObjectMethodA(window, mid_Window_getDecorView /* ()View */, NULL); // @0x2d3c10
    if (env->ExceptionCheck() || decor == NULL) {
        THROW_NPE(env, "java/lang/NullPointerException", "getDecorView(...)");
        return;
    }
    // 静态调用 #10 ᛸᛳᛶᲁ(decor, owner)
    jvalue a2[2] = { { (jobject)decor }, { (jobject)owner } };
    env->CallStaticVoidMethodA(bridgeCls, mid10_releaseOwner /* (View,Object)V */, a2); // CallStaticVoidMethodA (0x468) @0x2d3de0
    env->DeleteLocalRef(decor);
}
```

---

### #14 `ᲁᲈᛳᛸ(Landroid/view/View;)V` — VA `0x2d3e00`（实例方法）

- **文件偏移 / 存档**：`0x2cfe00` / [`disasm/14_0x2d3e00.txt`](disasm/14_0x2d3e00.txt)
- **`<clinit>` 键关系**：间接（经 #5/#6 链使用 `getViewRootImpl`、`setSkipScreenshot`）。自身只解码 `'view'`（`0x2d3f40`）用于空指针提示。
- **关键证据**：
  - 仅 192 行反汇编（最短的桥函数之一）：`RESOLVE_METHOD`（`0x2d3e90`）+ `CallStaticObjectMethodA`（`0x2d3f38` 取 `'view'` 字符串）→ `GetStaticObjectField`（slot `0x488`，`0x2d3ff4`）取静态默认 `Object`（`owner` 标记）；
  - 在 `0x2d4068` 解析签名 `(Landroid/view/View;Ljava/lang/Object;)Z` → 于 `0x2d409c` 以 **`CallBooleanMethodA`**（slot `0x138`，实例调用）调用 —— 实例方法 `(View,Object)Z` 唯一对应 **#5 `ᛶᛲᲁᲀ`**；参数为空走 `THROW_NEW`（`0x2d40cc`）。
  - smali 调用方：`Lyyds/ᛳᛷᲀᛸ->onViewAttachedToWindow(Landroid/view/View;)V`、`Lyyds/ᛴᛸᛳᛵ->onShow`、`Lyyds/ᲇᲁᛶᛷ`（自定义 View 工厂创建视图后）。即“用默认 `owner` 对一个 View 启用屏幕保护”的便捷入口。
- **伪 C 代码**：

```c
void JNICALL Bridge_enableViewWithDefaultOwner(JNIEnv* env, jobject thiz, jobject view) {
    if (view == NULL) THROW_NPE(env, "java/lang/NullPointerException", "view");
    jobject defaultOwner = env->GetStaticObjectField(bridgeCls, fid_defaultOwnerObj); // GetStaticObjectField (0x488) @0x2d3ff4
    jmethodID mid5 = RESOLVE_METHOD(env, ..., "yyds/ᛲᛲᛸᛴ", "ᛶᛲᲁᲀ", "(Landroid/view/View;Ljava/lang/Object;)Z", 0);
    jvalue a2[2] = { { (jobject)view }, { defaultOwner } };
    jboolean ret = env->CallBooleanMethodA(thiz, mid5, a2[0].l, a2[1].l);   // CallBooleanMethodA (0x138) @0x2d409c -> this.#5(...)
    (void)ret;
}
```

---

### #15 `ᲁᲈᲁᛶ(Landroid/view/View;)Z` — VA `0x2d40fc`（static）

- **文件偏移 / 存档**：`0x2d00fc` / [`disasm/15_0x2d40fc.txt`](disasm/15_0x2d40fc.txt)
- **`<clinit>` 键关系**：无直接键解码（状态查询函数）。
- **关键证据**（`bridge_backscan` 行 496–506 + `real_call_seq`）：
  - `GetStaticObjectField` 读取锁对象（`0x2d4390`）→ `MonitorEnter`（`0x2d43e8`）→ `GetStaticObjectField` 读取 `Ljava/util/WeakHashMap;`（`0x2d448c`）；
  - `WeakHashMap.get(view)`（`0x2d4520` 解析，`CallObjectMethodA` 于 `0x2d4554`）→ 对返回值做 `CHECK_IS_INSTANCE`（`0x2d45c4`、`0x2d45f8`）→ `GetObjectField`（slot `0x2f8`）于 `0x2d46b4` 读取记录内部的对象字段 → `CallBooleanMethodA` 调用 `()Z` 方法（`0x2d4748` 解析签名 `()Z`，于 `0x2d4778` 调用）→ 作为返回值；
  - 异常路径先 `MonitorExit`（`0x2d485c`）再 `Throw`/`THROW_NEW`（`0x2d48c8`、`0x2d493c`），保证锁不泄漏。
- **伪 C 代码**：

```c
jboolean JNICALL Bridge_queryViewState(JNIEnv* env, jclass cls, jobject view) {
    jobject lock = env->GetStaticObjectField(bridgeCls, fid_lockObj);         // 静态锁对象
    env->MonitorEnter(lock);                                                  // slot 217 (0x6c8)
    jboolean result = JNI_FALSE;
    try {
        jobject map = env->GetStaticObjectField(bridgeCls, fid_weakMap);      // Ljava/util/WeakHashMap;
        jobject entryOrState = env->CallObjectMethodA(map, mid_WHM_get, view);// WeakHashMap.get(view) @0x2d4554
        if (entryOrState != NULL) {
            jobject sub = env->GetObjectField(entryOrState, fid_innerState);  // GetObjectField (0x2f8) @0x2d46b4
            if (sub != NULL) {
                result = env->CallBooleanMethodA(sub, mid_boolQuery /* ()Z */, NULL); // @0x2d4778
            }
        }
    } catch (...) {
        env->MonitorExit(lock);                                               // 异常路径释放锁 @0x2d485c
        env->Throw(caught_throwable(env));
        return JNI_FALSE;
    }
    env->MonitorExit(lock);
    return result;
}
```

---

### #16 `ᲇᛲᛲᛳ(Ljava/lang/Object;)V` — VA `0x2d49d0`（static）

- **文件偏移 / 存档**：`0x2d09d0` / [`disasm/16_0x2d49d0.txt`](disasm/16_0x2d49d0.txt)
- **对应 `<clinit>` 字符串键**：**`setSkipScreenshot`**（直接解码于 `0x2d5610`），但使用 **`Boolean.FALSE`**（`0x2d56b4` 读取 `Boolean.FALSE`）——这是本函数与 #6/#12 最本质的区别！另一字符串 `'surface exclusion clearing'`（`0x2d6318`）意为“清除 Surface 截屏排除”。
- **关键证据**：
  - 开头解析签名 `(Ljava/lang/Object;)Landroid/view/SurfaceControl;`（`0x2d4ab0`）并调用 `CallStaticObjectMethodA`（`0x2d5194`）——即调用 **#17 `getSurfaceControl(Object)`** 从入参对象取 `SurfaceControl`；
  - `SurfaceControl.isValid()Z`（`0x2d52f8`）检查有效性 → `new SurfaceControl.Transaction()`（`0x2d53ac` FindClass，`0x2d548c` `<init>()V`）→ 调 `'setSkipScreenshot'` 时传入 **`Boolean.FALSE`**（`0x2d56b4` 精确字段名，`NewObjectArray` + `PACK_VARARGS` 打包 `[sc, Boolean.FALSE]`，`0x2d584c` 解析 `CALL_HIDE` 签名）；
  - `Transaction.apply()`（`0x2d5938` 解析并调用）→ `Transaction.close()`（`0x2d5d64`）+ Closeable 异常抑制处理（`0x2d5bd0` 解析 `(Ljava/io/Closeable;Ljava/lang/Throwable;)V`）；
  - 异常分支以 `'surface exclusion clearing'` 调 #7（`(Ljava/lang/String;Ljava/lang/Throwable;)V` 于 `0x2d65bc` 附近解析）；返回值处理读 `Boolean.TRUE`（`0x2d5e34`）/`Boolean.FALSE`（`0x2d667c`）做内部状态标记，方法本身 `void`。
- **伪 C 代码**：

```c
void JNICALL Bridge_clearSkipScreenshot(JNIEnv* env, jclass cls, jobject surfaceHolderObj) {
    // surfaceHolderObj: ViewRootImpl 或 SurfacePackage 等带 getSurfaceControl() 的对象
    jobject sc = env->CallStaticObjectMethodA(bridgeCls, mid17_getSurfaceControl /* (Object)SurfaceControl */,
                                              surfaceHolderObj);               // @0x2d5194 调用 #17
    if (sc == NULL || !env->CallBooleanMethodA(sc, mid_SC_isValid, NULL)) {
        if (env->ExceptionCheck()) env->ExceptionClear();
        return;
    }

    try {
        jclass txCls = RESOLVE_CLASS(env, ..., "android/view/SurfaceControl$Transaction");
        jobject tx = env->AllocObject(txCls);
        env->CallVoidMethodA(tx, mid_tx_init, NULL);                            // Transaction.<init>()V
        jclass objCls = RESOLVE_CLASS(env, ..., "java/lang/Object");
        jobjectArray args = env->NewObjectArray(2, objCls, NULL);
        jobject bFalse = env->GetStaticObjectField(BooleanCls, fid_FALSE);     // Boolean.FALSE @0x2d56b4（关键！）
        env->SetObjectArrayElement(args, 0, sc);
        env->SetObjectArrayElement(args, 1, bFalse);

        jstring mName = decode_str_via_yyy(env, SEED_AT_0x2d5610);             // "setSkipScreenshot" @0x2d5610
        env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, txCls, tx, mName, args); // setSkipScreenshot(sc, false) @0x2d584c
        env->CallVoidMethodA(tx, mid_tx_apply, NULL);                           // Transaction.apply()V @0x2d5938
        env->CallVoidMethodA(tx, mid_tx_close, NULL);                           // Transaction.close()V @0x2d5d64
    } catch (...) {
        jstring tag = decode_str_via_yyy(env, SEED_AT_0x2d6318);                // "surface exclusion clearing" @0x2d6318
        LOG_FAIL(env, tag, caught_throwable(env));                              // 调 #7 记录恢复失败日志
    }
}
```

---

### #17 `ᲇᛸᛵᛶ(Ljava/lang/Object;)Landroid/view/SurfaceControl;` — VA `0x2d68dc`（static）

- **文件偏移 / 存档**：`0x2d28dc` / [`disasm/17_0x2d68dc.txt`](disasm/17_0x2d68dc.txt)
- **对应 `<clinit>` 字符串键**：**`getSurfaceControl`**（直接解码于 `0x2d7094`，`jstring` 于 `0x2d70a8` 传给 `CALL_HIDE`）。
- **关键证据**：
  - `Object.getClass()`（`0x2d6c38` 解析 `java/lang/Object.getClass` → `0x2d6c70` `CallObjectMethodA`），NPE 检查 `0x2d6ce4`；
  - 构造空参数 `Object[]`（`NewObjectArray` 于 `0x2d7148`），解密 `'getSurfaceControl'`（`0x2d7094`），通过 `CALL_HIDE`（`0x2d7284` 解析签名，`CallStaticObjectMethodA` 于 `0x2d72bc`）调用隐藏方法；
  - 提前 `RESOLVE_CLASS` 加载 `"android/view/SurfaceControl"`（`0x2d7210`），对调用结果反复做 `CHECK_IS_INSTANCE` / `IsInstanceOf`（`0x2d7240`、`0x2d7344` FindClass、`0x2d7404`、`0x2d74b0`、`0x2d74fc`、`0x2d752c` —— 在 `IsInstanceOf` 分支与强转分支间跳转，确保返回值非空且类型为 `SurfaceControl` 才返回，否则返回 `null` 或抛出）。
- **伪 C 代码**：

```c
jobject JNICALL Bridge_getSurfaceControl(JNIEnv* env, jclass cls, jobject target) {
    if (target == NULL) return NULL;
    jobject result = NULL;
    try {
        jclass targetCls = (jclass)env->CallObjectMethodA(target, mid_Object_getClass, NULL); // getClass() @0x2d6c70
        jclass scCls = RESOLVE_CLASS(env, ..., "android/view/SurfaceControl");
        jclass objCls = RESOLVE_CLASS(env, ..., "java/lang/Object");
        jobjectArray emptyArgs = env->NewObjectArray(0, objCls, NULL);        // NewObjectArray @0x2d7148
        jstring mName = decode_str_via_yyy(env, SEED_AT_0x2d7094);            // "getSurfaceControl" @0x2d70a8

        jobject ret = env->CallStaticObjectMethodA(InvokerCls, mid_CALL_HIDE, targetCls, target, mName, emptyArgs); // @0x2d72bc
        if (ret != NULL && env->IsInstanceOf(ret, scCls)) {                   // IsInstanceOf + CHECK_IS_INSTANCE
            result = ret;  // 类型安全的 SurfaceControl 对象
        }
    } catch (...) {
        // Throwable 分支：包装或返回 null（保持与 #6/#16 调用方空检查兼容）
        handle_or_wrap_throwable(env, caught_throwable(env));
    }
    return result;
}
```

---

### #18 `ᲇᲈᛱᛵ(Landroid/view/View;I)V` — VA `0x2d7590`（static）

- **文件偏移 / 存档**：`0x2d3590` / [`disasm/18_0x2d7590.txt`](disasm/18_0x2d7590.txt)
- **`<clinit>` 键关系**：无直接键解码（重评估调度函数）。
- **关键证据**（`bridge_backscan` 行 563–580）：
  - 锁保护下 `WeakHashMap.get(view)`（`0x2d7b54` 解析 `WeakHashMap.get`），`CHECK_IS_INSTANCE` 检查记录类型，读取 `GetObjectField` 字段与 `()Z` 方法（`0x2d7f78`）判断状态；
  - **`java/lang/Integer.valueOf(I)Ljava/lang/Integer;`**（`0x2d8134` 精确解析）把参数 `I` 装箱成 `Integer`，与记录中已有的 `int` 字段（`GetIntField` 于 `0x2d80b8`）一并作为构造参数：`RESOLVE_METHOD` 解析签名 **`<init>(Landroid/view/View;II)V`**（`0x2d83b4` 精确解析）并用 `CallVoidMethodA`（于 `0x2d83e8`）在 `AllocObject`（`0x2d831c`）出的新对象上调用构造函数；
  - 最后解析并调用 **`android/view/View.postOnAnimation(Ljava/lang/Runnable;)V`**（`0x2d8488` 精确解析，`0x2d84bc` `CallVoidMethodA` 调用）——即创建一个 Runnable 投递到 View 的下一帧动画回调执行。
- **伪 C 代码**：

```c
void JNICALL Bridge_scheduleReevaluate(JNIEnv* env, jclass cls, jobject view, jint reasonCode) {
    jobject lock = get_lock_obj(env);
    env->MonitorEnter(lock);
    jobject state = env->CallObjectMethodA(map_b, mid_WHM_get, view);          // WeakHashMap.get(view) @0x2d7b54
    jint extraFlag = 0;
    if (state != NULL) {
        // 检查状态是否仍然需要保护（()Z 调用 @0x2d7fa8）
        if (!env->CallBooleanMethodA(state, mid_state_active /* ()Z */, NULL)) {
            env->MonitorExit(lock);
            return;
        }
        extraFlag = env->GetIntField(state, fid_reasonOrFlag);                 // GetIntField @0x2d80b8
    }
    env->MonitorExit(lock);

    jobject boxed = env->CallStaticObjectMethodA(IntegerCls, mid_Integer_valueOf,
                             make_jint_args(reasonCode));                     // Integer.valueOf(I) @0x2d8134
    (void)boxed; // 用于内部计数/去重或构造参数装箱比较
    // 构造 Runnable: new ViewReevaluateRunnable(view, reasonCode, extraFlag)  <init>(View, int, int)V
    jobject runnable = env->AllocObject(RunnableCls);
    env->CallVoidMethodA(runnable, mid_R_init_view_ii /* (Landroid/view/View;II)V */, view, reasonCode, extraFlag); // @0x2d83e8
    // view.postOnAnimation(runnable)
    env->CallVoidMethodA(view, mid_View_postOnAnimation /* (Runnable)V */, runnable); // @0x2d84bc
}
```

---

### #19 `ᲈᛵᲇᛶ(Landroid/view/View;Lyyds/ᲈᲈᛲᛱ;)V` — VA `0x2d84d8`（static）

- **文件偏移 / 存档**：`0x2d44d8` / [`disasm/19_0x2d84d8.txt`](disasm/19_0x2d84d8.txt)
- **`<clinit>` 键关系**：不直接解码键，但内部通过 `(Ljava/lang/Object;Ljava/lang/Object;)V` 静态调用 **#11 `removeSurfaceChangedCallback`**（从而间接走键 `removeSurfaceChangedCallback`）以及 `(Landroid/view/View;Ljava/lang/Object;)Z`（**#1**）等。
- **关键证据**（`bridge_backscan` 行 582–614）：
  - 读取 `snapshot`（`Lyyds/ᲈᲈᛲᛱ`）的多个 `Object` 字段（`GetObjectField` 于 `0x2d8dd8`、`0x2d8ec4`、`0x2d9064`、`0x2d91a0`、`0x2d9434`、`0x2d950c`、`0x2d97e8`）；
  - **`android/view/View.removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V`**（`0x2d8f8c` 精确解析，`CallVoidMethodA` 于 `0x2d8fc0`）；
  - 对 VTO1 检查 `isAlive()`（`0x2d921c`）后调 **`ViewTreeObserver.removeOnWindowFocusChangeListener(...)`**（`0x2d92e0` 精确解析）；
  - 对 VTO2 检查 `isAlive()`（`0x2d95dc`）后调 **`ViewTreeObserver.removeOnDrawListener(...)`**（`0x2d96c8` 精确解析）；
  - `RESOLVE_CLASS` `"java/util/ArrayList"`（`0x2d98dc`）+ 构造 `new ArrayList(I)V`（`0x2d9a60` 精确解析 `<init>(I)V`）→ `ArrayList.add(Object)`（`0x2d9b28`）添加 `view`（`0x2d9bd4` 出现 `(Landroid/view/View;)Ljava/lang/Object;` 转换）→ 遍历列表 `iterator`/`hasNext`/`next`（`0x2d9e80`–`0x2da2cc`）对每个关联项调用 `(Landroid/view/View;Ljava/lang/Object;)Z`（`0x2da598` 出现该签名，即 **#1** 查询/状态更新）与 `(Ljava/lang/Object;)V`（`0x2da684` —— **`(Object)V` 对应 #16 `ᲇᛲᛲᛳ`（`setSkipScreenshot(sc, false)`）或对象清理方法**，与移除 `SurfaceChangedCallback` 的 `(Object,Object)V` @ `0x2d9928` 一起完成解除屏幕保护）；全程异常捕获记录。
  - smali 调用方：`Lyyds/ᛳᛷᲀᛸ->onViewDetachedFromWindow(View)`（View 脱离窗口）和 `Lyyds/ᲀᛶᲇᛱ->onActivityDestroyed(Activity)`（Activity 销毁），是确定的** teardown 生命周期入口**。
- **伪 C 代码**：

```c
void JNICALL Bridge_detachCallbacksAndRelease(JNIEnv* env, jclass cls, jobject view, jobject snapshot) {
    if (view == NULL || snapshot == NULL) return;

    jobject attachL = env->GetObjectField(snapshot, fid_snap_attach);          // Lyyds/ᛳᛷᲀᛸ (OnAttachStateChangeListener)
    if (attachL != NULL) {
        env->CallVoidMethodA(view, mid_View_removeAttachL, attachL);           // removeOnAttachStateChangeListener @0x2d8fc0
    }

    jobject vto1 = env->GetObjectField(snapshot, fid_snap_vto1);               // ViewTreeObserver ᛸᛲᛵᲁ
    jobject focusL = env->GetObjectField(snapshot, fid_snap_focus);
    if (vto1 != NULL && env->CallBooleanMethodA(vto1, mid_VTO_isAlive, NULL)) { // isAlive() @0x2d921c
        env->CallVoidMethodA(vto1, mid_VTO_removeFocusL, focusL);              // removeOnWindowFocusChangeListener @0x2d92e0
    }

    jobject vto2 = env->GetObjectField(snapshot, fid_snap_vto2);               // ViewTreeObserver ᲈᛵᲇᛶ
    jobject drawL = env->GetObjectField(snapshot, fid_snap_draw);
    if (vto2 != NULL && env->CallBooleanMethodA(vto2, mid_VTO_isAlive, NULL)) { // isAlive() @0x2d95dc
        env->CallVoidMethodA(vto2, mid_VTO_removeDrawL, drawL);                // removeOnDrawListener @0x2d96c8
    }

    // 从 ViewRootImpl 移除 SurfaceChangedCallback 代理（#11 (Object,Object)V），并恢复图层截屏
    jobject vri = get_cached_vri_or_proxy_owner(env, snapshot);
    if (vri != NULL) {
        env->CallStaticVoidMethodA(bridgeCls, mid11_removeCb /* (Object,Object)V */, vri, surfaceProxyObj); // @0x2d9928 路径
    }

    // 遍历关联列表（ArrayList）调用 #1 (View, Object)Z 检查其它 owner，并对不再受保护的 Surface 调 #16 清除 skipScreenshot
    jobject list = make_arraylist_of_view(env, view);
    jobject it = env->CallObjectMethodA(list, mid_List_iterator, NULL);
    while (env->CallBooleanMethodA(it, mid_It_hasNext, NULL)) {
        jobject item = env->CallObjectMethodA(it, mid_It_next, NULL);
        env->CallStaticBooleanMethodA(bridgeCls, mid1_check /* (View,Object)Z */, view, item); // @0x2da598 链
    }
    clear_skip_screenshot_on_target(env, view_or_vri); // (Ljava/lang/Object;)V @0x2da684 -> #16 清除截屏排除
}
```

---

### #20 `ᲈᛶᛱᛳ(Lyyds/ᛲᛳᲇᛶ;Z)Lyyds/ᲈᲈᛲᛱ;` — VA `0x2da754`（static）

- **文件偏移 / 存档**：`0x2d6754` / [`disasm/20_0x2da754.txt`](disasm/20_0x2da754.txt)
- **`<clinit>` 键关系**：不直接解码键（构造 #19 所需的 `ᲈᲈᛲᛱ` 快照）。
- **关键证据**（`bridge_backscan` 行 616–638 + `real_call_seq` 第 40 节）：
  - 连续 4 次 `GetObjectField`（slot `0x2f8`，`0x2dac28`、`0x2dafc`、`0x2db2ec`、`0x2db370`）从 `Lyyds/ᛲᛳᲇᛶ` 记录中取出 `WeakReference` 字段，每次调 `java/lang/ref/Reference.get()`（`0x2dad9c`、`0x2db114`、`0x2db48c` 解析 `Reference.get` 并 `CallObjectMethodA`）；
  - 用 `RESOLVE_CLASS` 加载 `"android/view/ViewTreeObserver"`（`0x2dae54`、`0x2db1cc`）并对取出的对象做 `CHECK_IS_INSTANCE`（`0x2dae8c`、`0x2db204`），确认哪些弱引用仍存活且确为 `ViewTreeObserver`；
  - `FindClass` 目标记录类并 `AllocObject`（`0x2db604`）+ 调 `<init>`（`0x2db684` 解析、`0x2db6c0` `CallVoidMethodA`）创建 **`Lyyds/ᲈᲈᛲᛱ`**；
  - 随后连续 **6 次 `SetObjectField`**（slot `0x340`）在 `0x2db7e0`、`0x2db898`、`0x2db950`、`0x2dba08`、`0x2dbab8` 等把解析出的 VTO、监听器对象、包装器写入 `ᲈᲈᛲᛱ` 的 7 个字段中的 6 个（第 7 个保留默认引用或构造赋值）；布尔参数 `Z`（`w3` 入参）控制是否在提取的同时做保留/重绑或仅快照分支选择；返回该 `ᲈᲈᛲᛱ` 对象。
- **伪 C 代码**：

```c
jobject JNICALL Bridge_snapshotListeners(JNIEnv* env, jclass cls, jobject record, jboolean rebindFlag) {
    if (record == NULL) return NULL;

    // 从记录（Lyyds/ᛲᛳᲇᛶ）的 4 个 WeakReference 字段逐一解引用
    jobject wr1 = env->GetObjectField(record, fid_rec_wr1);       // 例如焦点监听包装
    jobject wr2 = env->GetObjectField(record, fid_rec_wr2);       // VTO WeakReference 1
    jobject wr3 = env->GetObjectField(record, fid_rec_wr3);       // 绘制监听包装
    jobject wr4 = env->GetObjectField(record, fid_rec_wr4);       // VTO WeakReference 2

    jobject obj1 = wr1 ? env->CallObjectMethodA(wr1, mid_Ref_get, NULL) : NULL; // Reference.get() @0x2dad9c
    jobject obj2 = wr2 ? env->CallObjectMethodA(wr2, mid_Ref_get, NULL) : NULL; // Reference.get() @0x2db114
    jobject obj3 = wr3 ? env->CallObjectMethodA(wr3, mid_Ref_get, NULL) : NULL; // Reference.get() @0x2db48c

    // 对 ViewTreeObserver 字段做类型检查（CHECK_IS_INSTANCE 目标为 android/view/ViewTreeObserver）
    jobject vtoA = as_viewtreeobserver_checked(env, obj1);        // CHECK_IS_INSTANCE @0x2dae8c
    jobject vtoB = as_viewtreeobserver_checked(env, obj2);        // CHECK_IS_INSTANCE @0x2db204

    // new Lyyds/ᲈᲈᛲᛱ(...) 并填充各监听器/包装器引用与 VTO 字段
    jobject snap = env->AllocObject(SnapshotCls_ᲈᲈᛲᛱ);            // AllocObject @0x2db604
    env->CallVoidMethodA(snap, mid_snap_init, /* 构造参数 */);     // <init> @0x2db6c0

    env->SetObjectField(snap, fid_snap_1, obj3);                  // SetObjectField (0x340) 序列 @0x2db7e0..0x2dbab8
    env->SetObjectField(snap, fid_snap_2, obj2);
    env->SetObjectField(snap, fid_snap_3, get_field(rec, ATTACH));
    env->SetObjectField(snap, fid_snap_vto1, vtoA);
    env->SetObjectField(snap, fid_snap_vto2, vtoB);
    env->SetObjectField(snap, fid_snap_rest, rebindFlag ? obj1 : get_handler_field(record));

    return snap; // 交给 #19 做 removeOn* 监听器注销
}
```

---

## 6. 与 V10 19+1 方案的对应核对（一句话回顾）

- `green_v10.py` 修改的是文件偏移 `file_off = VA - 0x4000`：
  - 唯一保留：`0x2bc2d0` = VA **`0x2c02d0`** = **`#7 ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V`**（只写 `'屏幕保护应用失败: '` 错误日志的日志器，不影响截屏保护本身）。
  - 其余 19 个（#1–#6、#8–#20）全部是**开启/维持 `SurfaceControl` 的 `setSkipScreenshot(true)` 截屏排除**，或者**清除排除、移除回调监听器、管理多 `owner` 登记**的功能函数；把这些函数入口 patch 成提前返回后，“屏幕保护”不再启用，窗口图层恢复可被系统截屏。
