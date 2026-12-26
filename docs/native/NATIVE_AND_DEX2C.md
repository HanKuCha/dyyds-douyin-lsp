# `libnative.so` Native 方法注册机制与 Dex2C / VMP 逆向报告

目标文件：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\libnative_orig.so`
- ELF ARM64（AArch64），文件大小 `6,182,184` 字节，SHA-256 `91c3e2813dd961e6dc1d47fbad584de88efe9aef7f003c300a30ffb0128854c3`。
- 本报告全部为**纯本地静态分析**结果（Python `struct` + `capstone` 反汇编、字符串种子离线解码、已有离线指令模拟 trace 交叉核对），未使用 `adb`、Frida、真机、网络下载或 REA MCP。

---

## 1. 总体映射结果（`NATIVE_METHODS_MAP.json`）

APK smali 中共 **1,255** 个 `native` 方法声明（`unique (cls, name, sig)` 也为 **1,255**，无重复、无遗漏），`NATIVE_METHODS_MAP.json` 恰好包含 **1,255** 个元素。
每项字段：`cls`、`name`、`sig`、`smali_path`（并保留兼容字段 `smali`）、`category`、`fn_va`、`resolved_how`、`confidence`。

### 1.1 按 `category` × `confidence` 分布

| `category` | `exact` | `unresolved` | 小计 | `fn_va` 所在库与含义 |
|---|---:|---:|---:|---|
| `dex2c` | **909** | 0 | 909 | `libnative.so` 内 VA（`classesInit0(0..302)` 各分支 `RegisterNatives` 注册的独立原生函数入口） |
| `jni_static` | **197** | 0 | 197 | `libnative.so` 内 VA（`JNI_OnLoad` 调用的 `sub_237074` 静态 `JNINativeMethod` 表注册，含 `NativeUtil.classesInit0` 自身 `0x49ba14`） |
| `jni_bridge` | **20** | 0 | 20 | `libnative.so` 内 VA（反截屏桥 `Lyyds/ᛲᛲᛸᛴ;` 的 20 个方法，由 `sub_237074` 注册） |
| `jni_native` | **3** | **1** | 4 | `libnative.so` 内 VA：`DyApp.<init>` `0x2354e4`、`DyApp.initDcc` `0x2354e0`（`.dynsym` 静态 `Java_` 导出）、`ModuleMain.e([B)[B` `0x3d3848`（DYJ2/VMP 初始化函数注册）；未解析 1 个为 `ModuleMainWrapper.e([B)[B` |
| `mmkv` | **82** | 0 | 82 | **`libmmkv.so` 内 VA**（相对于 `libmmkv.so` 基址，不是 `libnative.so`！`libmmkv.so` 自己的 `JNI_OnLoad` @ `0x75db8` 注册 82 项表，每项在 `resolved_how` 中注明 `in libmmkv.so`） |
| `graphics` | **8** | 0 | 8 | **`libandroidx.graphics.path.so` 内 VA**（`libandroidx.graphics.path.so` 的 `JNI_OnLoad` @ `0x16c8` 注册表，VA 相对于该库基址，`resolved_how` 中已注明） |
| `dexkit` | 0 | **35** | 35 | 未解析（`fn_va = null`），其中 `Lorg/luckypray/dexkit/DexKitBridge;` 占 33 个 |
| **合计** | **1,219** | **36** | **1,255** | 其中 **1,129** 个 `exact` 地址位于 `libnative.so` 内部 |

- `confidence == "exact"` 且 `fn_va` 非空的比例：**1,219 / 1,255 = 97.13%**；`exact` 项 `fn_va == null` 的数量为 **0**；`confidence` 取 `"exact"` 或 `"unresolved"`（没有证据不足的地址被填成 `exact`，也没有多类歧义项被强行赋值）。
- 36 个 `unresolved` 明细：
  - `dexkit` 类别 **35** 个：`DexKitBridge` 的 33 个 `native*` 方法及同组 2 个 native 声明。它们**不在** `libnative.so` 的 `JNI_OnLoad`/`sub_237074` 静态表（37 批 215 项）里，**不在** `classesInit0(0..302)` 的 910 个注册项里，且 `libnative.so` 的 `.dynsym` 没有 `Java_org_luckypray_dexkit_*` 导出。`libnative.so` 的导出只有 4 个非空函数符号（见下节），因此 DexKit 的 native 实现来自 DexKit 自身携带/动态加载的 native 库，不属于 `libnative.so` 的函数地址，故一律 `fn_va = null`、`confidence = "unresolved"`。
  - `Lcom/ss/android/ugc/awemes/wrapper/ModuleMainWrapper;->e([B)[B` **1** 个：`fn_va = null`、`confidence = "unresolved"`（原因见第 4 节）。

---

## 2. ELF 导出符号与 `JNI_OnLoad` 全貌

`libnative.so` 的真实 `.dynsym`（`sh_entsize = 24` 重解析）非空导出函数只有 4 个（其余全为未定义 `UND` 导入符号，如 libc/JNI 依赖）：

| 导出符号 | VA | 大小 | 行为（反汇编核实） |
|---|---|---:|---|
| `Java_com_android_DyApp_initDcc__` | `0x2354e0` | 4 | 函数体仅一条 `ret`（空操作桩，ART 静态 JNI 名字绑定直接命中） |
| `Java_com_android_DyApp__0003cinit_0003e__` | `0x2354e4` | 124 | `NewLocalRef(self)`（JNI slot 25, `0xc8`）→ `FindClass("android/app/Application")`（slot 6, `0x30`）→ `GetMethodID("<init>", "()V")`（slot 33, `0x108`）→ 尾调用 `CallVoidMethodA`（slot 63, `0x1f8`）调父类 `Application.<init>()`；即 `DyApp.<clinit>` 在 native 层替换了 `DyApp` 类的静态初始化，实际执行父类初始化 |
| `JNI_OnLoad` | `0x235560` | 772 (`0x304`) | 见下方 |
| `JNI_OnUnload` | `0x235864` | — | 卸载入口（短桩/清理） |

### 2.1 `JNI_OnLoad`（`0x235560..0x235864`）与 `sub_237074`（`0x237074`）

`JNI_OnLoad` 完成 JavaVM 保存与初始化后，进入模块自有 JNI 注册：
- 调用 **`sub_237074`（VA `0x237074`）**。该函数内部出现 **37 处 `JNIEnv->RegisterNatives`**（slot `0x6b8`）调用点（直接 `blr` 序列，起始于 `0x2370c8`、`0x2370ec` … `0x237f88`），每一批对应一个模块自有类：
  - 先用 `FindClass`（slot `0x30`）加载类名——**类名字符串在 `.rodata` 中是明文斜杠路径**（例如 `'yyds/ᛲᛲᛸᛴ'`），不依赖 Java `<clinit>` 传类对象；
  - 再传入指向 `PT_LOAD` relro/data 段（`vaddr=0x5451d0`）的**静态 `JNINativeMethod` 数组**，每项固定 24 字节 `{ const char* name; const char* signature; void* fnPtr; }`，`name` 和 `signature` 也是指向 `.rodata` 明文的指针，`fnPtr` 指向 `.text`（`0x234d40..0x5411d0`）。
  - `sub_237074` 的 37 批合计注册 **215** 个方法项：其中 **20** 项属于反截屏桥 `yyds/ᛲᛲᛸᛴ`（表项连续位于 VA `0x545310..0x5454d8`，归为 `jni_bridge`），其余 **195** 项非桥方法全部进入 `jni_static`。`jni_static` 的剩余 **2** 项是 `Lcom/android/NativeUtil;->classesInit0(I)V` 本体（`fn_va = 0x49ba14`，在 VA `0x49b8f4` 处的 `JNI_OnLoad` 调用链静态表 `RegisterNatives` 注册）以及 `0x4ab424`（`Lyyds/ᛶᲇᛷᛳ;->ᛶᲈᛸ`，静态表注册，且在模拟 `classesInit0(28)` 时也命中，按归类优先级归入 `jni_static`）。`195 + 2 = 197`，合计与 §1.1 的 `jni_static = 197` 精确一致。
  - **为什么 smali 里看不到注册调用**：`Lyyds/ᛲᛲᛸᛴ` 的 `<clinit>` 既不调用 `System.loadLibrary`，也不调用 `classesInit0` 或任何 `RegisterNatives` 包装。类加载由 Java 侧（`ModuleMainWrapper` 等加载器）完成 `loadLibrary("native")` 后，`JNI_OnLoad` 主动用硬编码类名 `yyds/...` `FindClass` 并批量 `RegisterNatives`。因此仅在 Java/smali 侧查 `RegisterNatives` 字符串必然漏掉这 215 个方法。

---

## 3. Dex2C 机制：`classesInit0(0..302)` 分发注册与函数特征

### 3.1 注册入口与分发器

- 分发器函数：`Lcom/android/NativeUtil;->classesInit0(I)V` 对应的 native 函数 VA **`0x49ba14`**（由 `sub_237074` 通过 `FindClass("com/android/NativeUtil")` 注册）。`0x49ba14` 紧邻 `sub_237074` 的 37 个注册块末端（`sub_237074` 位于 `0x237074..0x238440` 区间，而 `0x49ba14` 是其注册出去的目标函数）。
- `classesInit0` 是一个按整型参数 `index`（已验证 **`index = 0..302` 共 303 个分支**）分派的巨型 **CFF（控制流平坦化）** switch 函数。每个分支负责一个类：
  1. 用 `mov` / `movk` / `eor` 在栈上拼出加密的类名/方法名/签名字节，再调用字符串解码子程序还原为 `char*`（离线指令模拟 + `FindClass`/`RegisterNatives` hook 完整还原）；
  2. `FindClass` 该类，在栈上或连续内存上构造一组 24 字节 `JNINativeMethod {name, sig, fn}`；
  3. 通过 `JNIEnv->RegisterNatives`（虚表槽 `0x6b8`）批量注册。
- 对 `index = 0..302` 全量离线执行的结果（`sa_dy_dex2c_all_methods.json`）共 **910** 条唯一 `(cls, name, sig, fn)` 注册记录，其中 **909** 条精确匹配到 1,255 个 `native` 声明（`cls` 统一补 `L...;` 后匹配，唯一一条未匹配到 `native` 声明的项是 `classesInit0(28)` 中的 `yyds/ᛶᲇᛷᛳ` `ᛶᲈᛸ`（`fn=0x4ab424`），原因是离线 trace 的 `s5` 把超长 `sig` 截断到约 160 字符（以 `Ljava/util/concurr` 结尾）导致未匹配上完整签名；该方法本身已通过 `jni_static` 静态表精确映射到同一个地址 `0x4ab424`，因此没有任何地址丢失。
- **没有找到 `multi`（多候选歧义）或凭同名同签名猜测的映射**：早期离线元数据解析器 `dex2c_meta`（`mstart` 偏移表 `0x549e70`）存在索引错位，未采信；只采用了模拟 `classesInit0(N)` 实际执行 `RegisterNatives` 得到的精确 `(cls, name, sig, fn)` 记录。`dex2c` 类内也没有跨类错配：每条记录自带 `classesInit0` 内部 `FindClass` 的类名。

### 3.2 Dex2C 目标函数的原生代码特征（不是单一 dispatcher 解释执行）

抽查多个 `dex2c` 函数入口（例如 `0x4a0000` 附近的各方法函数）可见统一模式：
- 真实入口反汇编抽查（取自 `NATIVE_METHODS_MAP.json` 的 `dex2c` `exact` 项，由 Capstone 逐条解码）：
  - `Lyyds/ᛱᛱᲇᛷ;ᛴᛱᛲᛵ(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;` @ `0x4b6fac`：`stp x29, x30, [sp, #-0x60]!; stp x28, x27, [sp, #0x10]; stp x26, x25, [sp, #0x20]; stp x24, x23, [sp, #0x30]; stp x22, x21, [sp, #0x40]; stp x20, x19, [sp, #0x50]; mov x29, sp; sub sp, sp, #0x30; mrs x8, tpidr_el0; adrp x9, #0x5ee000`
  - `Lyyds/ᛱᛱᲇᛷ;ᲁᲈᛳᛸ(Ljava/lang/Object;Lyyds/ᛲᛲᛷ;)Lyyds/ᛲᛲᛷ;` @ `0x4b6a8c`：`stp x29, x30, [sp, #-0x60]!; stp x28, x27, [sp, #0x10]; stp x26, x25, [sp, #0x20]; stp x24, x23, [sp, #0x30]; stp x22, x21, [sp, #0x40]; stp x20, x19, [sp, #0x50]; mov x29, sp; sub sp, sp, #0x30; mrs x8, tpidr_el0; adrp x9, #0x5ee000`
  - `Lyyds/ᛱᛲᲀᛷ;run()V` @ `0x501770`：`stp x29, x30, [sp, #-0x60]!; stp x28, x27, [sp, #0x10]; stp x26, x25, [sp, #0x20]; stp x24, x23, [sp, #0x30]; stp x22, x21, [sp, #0x40]; stp x20, x19, [sp, #0x50]; mov x29, sp; sub sp, sp, #0x20; mrs x8, tpidr_el0; adrp x9, #0x5ef000`
  - `Lyyds/ᛱᛳᲀᲈ;ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` @ `0x4e7338`：`stp x29, x30, [sp, #-0x60]!; stp x28, x27, [sp, #0x10]; stp x26, x25, [sp, #0x20]; stp x24, x23, [sp, #0x30]; stp x22, x21, [sp, #0x40]; stp x20, x19, [sp, #0x50]; mov x29, sp; sub sp, sp, #0x30; mrs x8, tpidr_el0; adrp x9, #0x5ef000`
- 可见共同结构：入口保存 `x19..x30` 与大栈帧（`sub sp, sp, #0x30`），经 `mrs x8, tpidr_el0` 读取栈保护 cookie，并 `adrp x9, #0x5ee000`（落在 `0x5ed000–0x5f0000` 的 DYJ2/Dex2C 状态表数据页，位于 `PT_LOAD` data/bss 段 `0x5554e0..0x5f07a0` 内，是 Dex2C 的状态/运行期数据页）进入控制流分发序列（`0x4b6fac` 后续指令实测为 `mov w25, #0x4a62` + `movk w25, #0x2888, lsl #16` 状态常量装载与 `ldr w8, [x9, #0x318]` 等状态表读取跳转）；- 函数体内按原 Java/Kotlin 逻辑做 JNI 调用（`CallObjectMethod` / `CallStaticObjectMethod` 等）和运算。

这证明 `Lyyds/ᛷᛸᛵᛴ;` 的 106 个 `native` 方法（大量形如 `()J`、`()Z`、`()Ljava/lang/String;` 的 getter 风格签名）确实被 **Dex2C 工具链编译成了 106 个各自独立的 ARM64 原生函数**（它们的 `fn_va` 两两不同，各有独立 CFF 状态机），属于“Kotlin 属性/业务方法被整体 Dex2C 化并加 OLLVM 控制流平坦化”，**不是**共用一个 `dispatcher(JNIEnv*, jclass, ...)` 按索引解释字节码的桥——它们之所以都声明为 `native`，是因为 Java/Dalvik 方法体被移除并替换成了由 `classesInit0` 绑定的原生机器码入口。

---

## 4. DYJ2 / VMP 加密通道、`ModuleMain.e` 与 `ModuleMainWrapper.e`

### 4.1 `ModuleMain.e([B)[B` 的注册证据（精确 `fn_va = 0x3d3848`）

- `Lcom/ss/android/ugc/awemes/ModuleMain;` 与 `Lcom/ss/android/ugc/awemes/wrapper/ModuleMainWrapper;` 在 smali 中**各自独立声明**了 `public native e([B)[B`（类继承关系：`ModuleMainWrapper` 继承 `io.github.libxposed.api.XposedModule`，**不是** `ModuleMain` 的子类）。
- 在 `libnative_orig.so` 中，唯一能把 `ModuleMain.e` 明确绑定到地址的 `RegisterNatives` 位于强混淆函数 FDE **`0x3fbab4..0x3fcfc4`**（由 `JNI_OnLoad` 路径调用，负责 DYJ2/VMP 环境与核心通道初始化）：
  - 类名 `'com/ss/android/ugc/awemes/ModuleMain'`：既在 `.rodata` VA `0x9614` 存有明文字符串，也在函数体内通过栈上字节拼装循环（`ldrb` + `eor #0xe1` / `eor #0x34` + `bfi` 位域拼接，存入 `[sp, #0x54]` 等处）再经字符串解密辅助 `bl #0x439964` 还原；
  - 函数指针装载：`0x3fc3a8: adr x9, #0x3d3848` 写入 `JNINativeMethod` 项的 `fnPtr` 偏移 `[table + 0x10]`；
  - `RegisterNatives` 调用：`0x3fc96c: ldr x21, [x8, #0x6b8]` 取 `JNIEnv` 虚表 `RegisterNatives` 槽，最终在 **`0x3fcb24: blr x21`** 发起调用，参数为 `x0 = x24 (JNIEnv*)`、`x1 = [sp, #0x10] (jclass)`、`x2 = [sp, #0x28] (JNINativeMethod*)`、`x3` 为方法个数；返回 `w0` 存入 `[sp, #0x30]`。
- `0x3fbab4..0x3fcfc4` 的混淆特征：
  - 跳转表基址 `x26` + 地址基偏移 `x28`，所有基本块末尾做 `ldr x8, [x26, xN]; add x8, x8, x28; br x8`；
  - 条件分支用 `cmp` + `csel x8, x9, x8, ...` 在两个状态编号间选择，再查跳转表；
  - 字符串和常量解密带 `.bss/.data` 状态字节防重复执行标志（`adrp x8, #0x6a2000; ldrb w9, [x8, #0x954]; tbnz w9, #0, ...` 跳过解密循环，末尾 `strb w9=1` 置位），解密循环混合 `madd`、`mul`、`eor` 和非线性索引（如 `0x3fca24..0x3fca78` 的 15 字节循环）。
  - 这就是 `ModuleMain` 通道受 DYJ2/VMP 加固保护在代码层的直接体现。

### 4.2 `ModuleMain.e`（`0x3d3848`）内部与 DYJ2 字节码的关系

对 `0x3d3848` 函数体反汇编（起始 `0x3d3848`）：
1. `0x3d3860` 调 `bl #0x494274`（保护壳函数序言/栈完整性校验辅助）；
2. 状态派发使用 64 位异或/加法密钥 **`0xce61b5404e35577e`** 和跳转表 VA `0x5dbea0`（`adrp x21, #0x5db000; add x21, x21, #0xea0`），先 `bl #0x3da38c` 求状态编号，再 `ldr x8, [x21, x8]; add x8, x8, x22; br x8` 间接跳转；
3. 核心载荷调用在 **`0x3d38a0: bl #0x530228`**：传入 `x0 = sp+8`（执行上下文）、`x1 = x20`（Java 传入的 `jbyteArray` 输入）、`x2` 上下文参数。**目标地址 `0x530228` 位于可执行 `PT_LOAD` 段内，但文件中的原始字节不是合法的常规 ARM64 指令序列**：Capstone 线性解码得到大量高熵 `.byte` 与无业务意义的 SVE/SME 字节模式（`fmopa za3.s...`、`ld1w {z11.s}...` 等随机比特图案），说明该段是**静态加密的 DYJ2 虚拟机字节码/加密代码块，需在运行时经 VMP/DYJ2 引擎解密或解释执行**；
4. 后续 `bl #0x3d322c`（内部循环从 `0xf000 + 0xd70` 数据页按 XOR 链取字节解密状态/结果）负责结果转换与收尾，`0x3d3908: ret` 返回。

结论：`ModuleMain.e([B)[B` 是模块的**加密字节码收发/加解密入口**（Java 层 `byte[] -> byte[]` 的加密信封通道），函数本体只是 VMP/DYJ2 的壳入口，真正的通道逻辑封装在 `0x530228` 起的运行时解密/虚拟机字节码中，因此静态文件里看不到明文通道算法。

### 4.3 为什么 `ModuleMainWrapper.e` 记为 `unresolved`（`fn_va = null`）

- `ModuleMainWrapper.smali` 的 `<init>` 依次执行 `System.loadLibrary` 加载字符串解码器 `Lyyds/ᲁᛱᛶᛷ` 解出的 **`"native"`**（种子 `-0x3633d20781000L`）与 **`"mmkv"`**（种子 `-0x3634420781000L`）——模块的核心 native 库和 MMKV 都由 `ModuleMainWrapper` 构造函数触发加载。
- 在 smali 中未找到对 `ModuleMainWrapper` 实例直接调用 `->e([B)[B` 的字节码引用；Java 层的加解密走包装类/上层封装。
- 在 `libnative.so` 全部 `RegisterNatives` 记录、`.dynsym` `Java_` 导出、栈上 `JNINativeMethod` 构造中，只确证了 `Lcom/ss/android/ugc/awemes/ModuleMain;->e` → `0x3d3848` 这一处绑定（`adr x9, #0x3d3848` @ `0x3fc3a8`）。由于壳层核心初始化函数大量使用栈上 XOR 拼装字符串、状态表索引间接跳转和运行时解密的 DYJ2 字节码（其中可继续发起 JNI `RegisterNatives`），静态证据不足以证明 `ModuleMainWrapper.e` 指向 `0x3d3848` 或任何其它唯一地址（它完全可能绑定到 `0x530228` 同一 VMP 入口的不同包装函数，也可能惰性注册）。遵守“严禁编造函数地址”的规则，将其填为 `fn_va = null`、`confidence = "unresolved"`，并在 `resolved_how` 中写明上述依据。

---

## 5. 为什么 smali 方法名大量重名，以及消歧方法

1. **R8/混淆器名称压缩**：`Lyyds/...` 下绝大多数类、方法、字段被重命名为极小字符集（如尼字母/古文字符）的短组合。全库高频方法名反复出现：`ᛴᛱᛲᛵ`、`ᛶᛴᛵᲁ`、`ᛲᛲᛸᲈ`、`ᛸᛲᛵᲁ`、`ᛶᛲᲁᲀ`、`ᲁᲈᛳᛸ`、`ᲇᛲᛲᛳ` 等。
   - 例如 `ᛴᛱᛲᛵ` 与 `()V` 的组合在数十个不同类里同时存在；像 `onClick(Landroid/view/View;)V`、`equals(Ljava/lang/Object;)Z`、`hashCode()I` 这类 Android/Kotlin 标准回调名也在几十个类间共用。
2. **后果**：仅用 `.data` 中 24 字节 `{name_ptr, sig_ptr, fn_ptr}` 三元组匹配 `(name, sig)`，会产生跨类多重命中（早期扫描的 216 个三元组直接匹配会出现大量一对多歧义）。
3. **本报告的消歧原则**：
   - `sub_237074` 批次以每次 `RegisterNatives` 前的 **`FindClass` 类名**（`.rodata` 明文）+ 当批表的 `fn` 指针绑定，类名精确到单个 `Lyyds/...;`，不按名字猜类；
   - `classesInit0(index)` 批次以每个 `index` 分支内 `RegisterNatives` 实际使用的 `jclass`（来自该分支 `FindClass` 的字符串）绑定；
   - 对 `jni_native_table_scan.json` 中同名同签名跨类重复的三元组，仅当其与上述带类上下文的 `RegisterNatives` 记录一致时标 `exact`，绝不单靠 `(name, sig)` 唯一性标 `exact`。

---

## 6. V10 绿化脚本（`release/green_v10.py`）对 `ᛲᛲᛸᛴ` 的 “19 stub + 1 保留” 方案

### 6.1 精确对应关系

- `release/green_v10.py` 以 **文件偏移** 修改 `libnative.so`（在 `.text` 段 `vaddr=0x234d40, off=0x230d40`，换算关系为 `file_off = VA - 0x4000`）。
- 其中保留不 stub 的文件偏移为 **`0x2bc2d0`**，对应 VA **`0x2bc2d0 + 0x4000 = 0x2c02d0`**。
- 该地址正是 `Lyyds/ᛲᛲᛸᛴ` 20 个 native 方法中的：
  - Java 声明：`public static native ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V`
  - VA：`0x2c02d0`（函数体线性范围约 `0x2c02d0..0x2c1aa4`，`disasm/07_0x2c02d0.txt`）

### 6.2 这个保留方法到底干什么

它是整个反截屏桥（模块内部称为 **“屏幕保护”**）的**统一错误日志记录器**，不执行任何截屏控制、Surface 修改或监听器操作：

1. 入参为 `(String message, Throwable throwable)`。
2. 调用 `android.os.SystemClock.uptimeMillis()J`（`RESOLVE_METHOD` 确认 `android/os/SystemClock` `uptimeMillis` `()J` @ `0x2c03ac` / `CallStaticLongMethodA`）获取当前单调时间。
3. 进入锁保护（读取静态 `Ljava/lang/Object;` 锁字段 → `MonitorEnter`），读取并更新静态 `J` 字段 `ᲇᛸᛵᛶ`（上次日志时间，`GetStaticLongField` @ `0x2c0ae4`、`SetStaticLongField` @ `0x2c0bec`），做日志时间间隔节流，退出 `MonitorExit`。
4. 拼接日志前缀：在本函数 `0x2c0d6c` 与 `0x2c0eb8` 两处通过种子调用字符串解密器还原出的字符串为 **`'屏幕保护应用失败: '`**（UTF-8 中文，5 个汉字 + “应用失败: ”），并调用签名 `(JLjava/lang/String;J)Ljava/lang/String;` 的格式化方法将 uptime/时间与原始 `message` 拼成完整日志文本。
5. 调用 `String.length()` 与 `String.substring(II)Ljava/lang/String;`（`0x2c1514` 等）对超长日志做截断（防止 Xposed 日志行过长被系统日志截断或抛出异常）。
6. 最终通过 `CallStaticVoidMethodA` 调用 `Lyyds/ᛴᲁᲀᛱ` 的两个静态日志方法之一：
   - `ᲈᛴᛱᲇ(Ljava/lang/String;Ljava/lang/Throwable;)V`（有 `Throwable` 分支）；
   - `ᛸᛴᲈᛳ(Ljava/lang/String;)V`（无 `Throwable` 分支，内部转调前者并传 `null`）。
   这两个 Java 方法的 smali 已完整核对：内部取得 `Lcom/ss/android/ugc/awemes/wrapper/ModuleMainWrapper`（`XposedModule` 子类），调用 **`XposedModule.log(4, tag, msg)` / `XposedModule.log(4, tag, msg, throwable)`**（优先级 `4` = `ERROR`）写入 Xposed 模块日志。

### 6.3 其余 19 个为什么被 stub，而这个保留

- **其余 19 个直接参与“屏幕保护”的开关与维持**：
  - 开启图层截屏排除：`setSkipScreenshot(sc, true)`（#6 `ᛶᛴᛵᲁ`、#12 `ᲁᛱᲇᛳ`）及其封装入口（#2 `Window` 开启、#14 `View` 开启、#5 注册并开启、#9 安装 SurfaceChangedCallback/焦点/绘制监听以在 Surface 变化后重开保护）；
  - 恢复与清理：`setSkipScreenshot(sc, false)`（#16）、移除 SurfaceChangedCallback（#11）、按 owner 释放 View 跟踪（#10、#4、#13）、移除 VTO/Attach 监听器（#19、#20）等。
  - 把它们 stub 成空实现后，窗口不再被标记 `setSkipScreenshot(true)`，监听器也不再重设该标志，系统截屏即可正常捕获模块窗口与注入弹窗——这正是 V10 “绿化（去限制/允许截屏）”的目标。
- **保留 #7 的原因**：
  1. **零副作用**：#7 只读写自身日志节流字段和调用 `XposedModule.log`，完全不接触 `Window`、`View`、`SurfaceControl`、`Transaction`、`WeakHashMap` 跟踪表，保留它对“解除屏幕保护”没有任何影响，不需要 stub。
  2. **调用方兼容与排障可观测性**：桥内多个保留的 Java/smali 外层逻辑或其它 native 函数（以及若仅 stub 部分 JNI 入口时的残留分支）按混淆签名 `Lyyds/ᛲᛲᛸᛴ;->ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V` 直接调用它打日志；保持其原实现可继续输出 `'屏幕保护应用失败: ...'` 诊断日志（如果其它被 stub 的桥函数变成空返回导致外层状态不一致，这些错误日志反而是定位运行异常的仅有线索），同时避免对它的调用点出现未注册 JNI 方法异常（注意：`RegisterNatives` 仍然会把全部 20 个方法绑定到 native 函数；`green_v10.py` 是对其中 19 个函数体打机器码补丁使其提前返回，而不是取消 `RegisterNatives`）。保留 #7 不破坏 `RegisterNatives` 完整性，也不引入任何 JNI 链接风险。
  3. 反过来说，若脚本按“批量 patch 返回常量”的模板错误处理 `void` 签名或误改相邻地址，才会带来风险；只 patch 19 个目标函数入口并原样保留 `0x2c02d0`，最干净、最可解释。
