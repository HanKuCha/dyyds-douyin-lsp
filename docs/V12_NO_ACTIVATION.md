# V12 免激活补丁原理与精确偏移说明

本文解释为什么旧绿化版（V1–V10）在「直接全新安装、不装原版同意协议」的情况下，抖音内完全无效果；以及 V12 如何在 `lib/arm64-v8a/libnative.so` 中消除这一依赖。

## 1. 抖音内模块加载链路（与模块 App 主页完全分离）

- 模块 APK 入口类 `com.ss.android.ugc.awemes.ModuleMain` 继承 `io.github.libxposed.api.XposedModule`，使用 `XposedModule.hook(...).intercept(...)` API 102 风格 Hook。
- Java 承诺弹窗方法 `yyds.ᲈᛳᛷᛷ.ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity;Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V` **只在单独打开模块 App 的 `MainActivity` 时执行**，抖音进程注入路径根本不调用它。因此早期把它 `return-void` 只能让你打开模块 APK 时不弹「我承诺」窗口。
- 抖音进程内的真正加载入口在 native（`libnative.so` 中入口点附近 VA `0x238444`）：
  1. 先通过 LSPosed RemotePreferences（组名 `xy`）或内部 RPC 触发 native 初始化方法 `nativeInit`；
  2. 只有返回值形如 `success(...)` 时，Java/native 入口才会继续 Hook 抖音 `AwemeHostApplication.attachBaseContext` 并加载内置/释放出的业务 DEX（含 `dex/VIP_...` 等）；
  3. 若返回 `failure(...)` 或初始化中途主动 return，则本次进程内模块业务功能完全不挂载，且不产生 `Dyyds` 业务 Hook 日志，从外部看就是「LSP 里显示已启用，但打开抖音没任何效果」。

## 2. native 初始化中的协议凭据检查

`nativeInit` 流程中的关键解密字符串与分支（偏移为字符串种子指令位置或字符串引用所在位置，可用脚本内建字符串解码器 `yyds/ᲁᛱᛶᛷ.ᛸᛳᛶᲁ` 种子算法复核）：

| 字符串/日志文本 | 种子引用 VA | 含义 |
|---|---:|---|
| `dyyds` | `0x2ac1a0` | 日志/标签标识 |
| `agreement` | `0x2ac4d0` | 协议标识键 |
| `privacy_agreement_sec` | `0x2b0414` | 协议凭据键（写入/读取于 `RemotePreferences` 的 `xy` 组） |
| `协议凭据为空，已停止本次初始化` | `0x2b076c` | `privacy_agreement_sec` 读出来为空时打印并中止初始化 |
| `user/` | `0x2b0f78` | 后续业务路径拼接 |
| `init vip dex error` | `0x2b5914` | 业务 VIP dex 加载失败日志 |
| `当前用户已在黑名单中，停止加载模块，userId = ` | `0x2b5fe0` | 黑名单校验提示 |
| `privacy_agreement` | `0x2b6a08` | 布尔开关 `privacy_agreement`（`getBoolean`） |
| `未同意使用协议，请打开模块主页同意协议后再试` | `0x2b6bf4` | `privacy_agreement=false` 时的提示并停止加载 |
| `readCredential` / `协议凭据无效，已停止本次初始化` | `0x2b6ce8` / `0x2b6f3c` | 凭据读取或格式校验失败分支 |

原版「朕同意」点击回调（`yyds.ᲇᛴᲁᛸ.onClick`，该方法是 Dex2C/native 方法）会在 native 中完成：校验输入文本是否为承诺语 → 把 `privacy_agreement=true`、`privacy_agreement_time=<now>`、`privacy_agreement_sec=<64字符凭据>` 写入 LSPosed 远程配置库 `module_configs`（表位于 `/data/adb/lspd/config/modules_config.db`，`group_name='xy'` 等组，`data` 列为 Java 序列化对象，字符串前缀 `AC ED 00 05 74` + 2 字节大端长度）。

因此用户观察到「必须先装原版手动激活一次，再用核心破解覆盖安装修改版才有效」的本质原因是：**原版替你在 LSPosed 的 `module_configs` 里留下了 `privacy_agreement` 和 `privacy_agreement_sec` 两行持久化记录**，核心破解让修改版绕过了 Java 签名检查，从而吃到了原版留下的这份配置。一旦清空配置或卸载重装把记录清掉，旧绿化版就会卡在 native 初始化门禁。

## 3. V12 的精确 SO 补丁（文件偏移与 VA）

映射关系（本 SO 的可执行 `PT_LOAD` 段）：`VA = file_offset + 0x4000`。

### 补丁 1：强制 `getBoolean("privacy_agreement")` 结果为 true

- 位置：VA `0x2b6b54`，文件偏移 `0x2b2b54`。
- 原指令（4 字节）：`f8 03 00 2a` → `mov w24, w0`（把 `SharedPreferences.getBoolean` 的 JNI 返回布尔值 `w0` 存入 `w24`）。
- 补丁指令：`38 00 80 52` → `mov w24, #1`（无条件令后续协议同意判断为真）。

### 补丁 2：让 `privacy_agreement_sec` 读取点返回内置 64 字符凭据 `jstring`

读取点位于 VA `0x2b054c`（文件偏移 `0x2ac54c`），紧跟解密字符串 `privacy_agreement_sec`（引用 VA `0x2b0414`）之后：

- 原指令（4 字节）：`e8 02 40 f9` → `ldr x8, [x23]`（`x23` 为 `JNIEnv*`），后续指令在 VA `0x2b0550` 处为 `mov x22, x0`（将返回的 `jstring` 保存到 `x22` 供后续 RemotePreferences `getString` 流程使用），且 `0x2b0558` 会用到 `x8`（所以桩代码返回前恢复 `x8 = [x23]` 保持原始副作用）。

- 改造：把 VA `0x2b054c` 的 `ldr x8, [x23]` 替换为 `b 0x2b76a4`（机器码 `56 1c 00 14`），跳入死代码区执行一段 32 字节桩代码：

```
VA 0x2b76a4 (file 0x2b36a4):
    add x0, x23, #0          ; mov x0, x23  (x0 = JNIEnv*)
    adrp x1, #0x2b7000       ; 凭据字符串所在页
    add  x1, x1, #0x6e4      ; x1 = &cred_string (VA 0x2b76e4)
    ldr  x8, [x23]           ; x8 = JNIEnv vtable
    ldr  x8, [x8, #0x538]    ; x8 = JNINativeInterface.NewStringUTF (slot 0x538/8 = 167)
    blr  x8                  ; x0 = NewStringUTF(env, cred_str)
    ldr  x8, [x23]           ; 恢复 0x2b054c 原指令对 x8 的副作用
    b    #0x2b0550           ; 回到原函数 mov x22, x0 ...
```

  机器码 hex（32 字节）：
  `e00200910100009021901b91e80240f9089d42f900013fd6e80240f9a4e3ff17`

- 凭据字符串存放位置：VA `0x2b76e4`（文件偏移 `0x2b36e4`），64 字节 ASCII + NUL 终止符（共 65 字节）：
  `2Pq0KEeTxv11d0veDrqwbtf69LHu+2MY8HY0XPsM9Pn8+8zkDiQn9edM4wqoEBIT`
  （该 64 字符值与原版配置库中实测的 `privacy_agreement_sec` 字符串完全一致，跨包签名重签后被 V12 实测接受。）

### 死代码 cave 选取与安全性验证

V10 已将 19 个反截屏/图层保护 JNI 桥的函数入口（前 8 字节）改写为 `mov w0, #0; ret`，正常执行流在入口第 2 条指令就返回了，函数体 `entry+16` 之后永远不会被执行到。

V12 选择第一个被屏蔽的 JNI 桥入口 VA `0x2b7694`（文件偏移 `0x2b3694`）作为宿主：
- 桩代码位于 `entry + 16` = VA `0x2b76a4`（不覆盖入口已改好的 `mov w0, #0; ret`）；
- 字符串位于 `entry + 0x40` = VA `0x2b76e4`；
- 整个占用区间 `VA [0x2b76a4, 0x2b7784)` 经过两项静态扫描验证：
  1. 对原 SO 整个可执行 `PT_LOAD` 做 Capstone 反汇编，收集全部直接分支（`b`、`b.cond`、`cbz/cbnz`、`tbz/tbnz`）目标地址，**落入该区间内的直接跳转目标数为 0**；
  2. 在全文件扫描该区间的全部 4 字节对齐 8 字节小端绝对指针，**引用数为 0**（排除 switch 跳转表或函数指针表指向）。

因此补丁不会破坏任何仍会被执行的代码路径。

## 4. 一键脚本与字节级一致性

仓库脚本 `green/green_v12.py` 已包含上述全部 DEX 与 SO 补丁及原字节断言。
使用仓库成品同一证书（`green.keystore`，密码 `douyin-green-2026`，alias `green`）对原始 `1223130608-release.apk` 运行：

```
python -X utf8 green/green_v12.py 1223130608-release.apk -o out.apk --keystore green.keystore
```

得到的 `out.apk` 与仓库 `dist/1223130608-release-green-v12.apk`、真机纯净全新安装实测通过的 APK **整个文件 SHA-256 完全一致**：
`f02864aed1074eba5d52321e86f0129273e91c37eeda86a7c9c6ad79b7b4bba6`。
