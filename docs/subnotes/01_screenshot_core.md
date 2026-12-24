# 01 · 截屏限制核心：Window FLAG_SECURE 层

分析对象：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\classes.dex`（6,692,300 字节，SHA-256 `e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`）。只读静态分析，未改原文件。

**约定**：下文 `@idx` 指 androguard `get_code().get_bc().get_instructions()` 返回列表的 0-based 指令序号；同一方法内按此计数。所有反混淆字符串均为 DEX 原样。

## 结论

**主因（第一层，也是单独就能解释“打开模块设置页截不到图”的原因）：`com.ss.android.ugc.awemes.MainActivity.onCreate(Landroid/os/Bundle;)V` 的 idx 16–19 给 Activity 自己的 Window 加了 `WindowManager.LayoutParams.FLAG_SECURE`（`const/16 v4, 8192` → `Window.addFlags(8192)`）。** 这是系统窗口级标志，整块 Activity 窗口成为 secure surface：系统截屏、`adb screencap`、录屏、`MediaProjection` 投屏/录屏对该窗口只能得到黑块或直接拒拍。不是抖音做了检测，也不需要任何“截图检测”代码。

同一 `onCreate` 的 idx 20–23（仅 `SDK_INT >= 33`）还会调 `Lyyds/ᛴᛴᛷᛸ;->ᛵᛷᛶ(MainActivity)V`，其实现只有 3 条指令并调用 `Activity.setRecentsScreenshotEnabled(false)`。**该 API 只禁止系统把 Activity 截图用作最近任务（Overview）缩略图，系统文档明确它不影响用户主动截屏，不能当作主因。**

**第二层（独立生效，必须一起处理）：** 模块的 Dialog 使用 `Lyyds/ᛴᛸᛳᛵ`（implements `DialogInterface$OnShowListener`）。它的 `onShow(DialogInterface)` 在字段字节为 3（case 3）时于 idx 13–14 执行 `const/16 v0,8192` → `dialog.getWindow().addFlags(8192)`，给 **Dialog 自己另外一个 Window** 也加上 FLAG_SECURE。全 DEX 只有 5 个它的构造点，只有 1 个传 3（「主题风格」对话框），其余传 0/1/2/4 不进该分支。该 dialog 的窗口不属于 Activity 窗口，所以只去掉 Activity 的 flag 后，打开这个对话框仍可能截不到。

**按线索逐条核实**：① MainActivity idx16–19 的 8192 属实，是根因；② `Lyyds/ᛴᛸᛳᛵ.onShow` 的 8192 属实，但仅在 case3 分支且只覆盖该 dialog window；③ **`Lyyds/ᛲᛴᲁᛴ;->ᛸᛳᛱᛷ(I I)V` 原 index 95 的 addFlags 不是 8192，而是 0x80000000（`FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS`），是误报**；④ `Lyyds/ᛳᲈᛶᛱ;->ᛲᛲᛸᲈ` 确实有 `const/16 v6,-8193`，但它在 `if (原 flags & 8192 != 0)` 的 **else** 分支，只在原来没有 FLAG_SECURE 时才走，调用 `Window.setFlags(-8193, 8192)` 只是确认清除一个本来就不存在的位；原来有 FLAG_SECURE 时走 `setFlags(8192,8192)` 原样再设。**它只做状态保持的 round-trip，永远不清掉已设的 FLAG_SECURE，不是去除点、也不是“自毁开关”。**

**边界**：以上均为 classes.dex 静态证据，未做真机/模拟器动态验证。`Lyyds/ᛲᛲᛸᛴ` 的静态 native 方法（包括被 `onShow` 各分支调用的 `ᛲᛴᲁᛷ(Window,Object)V`）实现不在 DEX，无法判断其内部是否还会改 window flags——这是本层唯一未决点（见“不确定性”）。`Lyyds/ᲀᲈᛸᛳ` 的 `SurfaceView.setSecure(true)` 是另一个 Surface 级的层，简述见 §4，细节由 hidden-region 子笔记负责。

---

## 1. 第一层：MainActivity 窗口 FLAG_SECURE（根因）

方法：`Lcom/ss/android/ugc/awemes/MainActivity; -> onCreate(Landroid/os/Bundle;)V`

```text
16 invoke-virtual   {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;
17 move-result-object v3
18 const/16         v4, 8192
19 invoke-virtual   {v3, v4}, Landroid/view/Window;->addFlags(I)V
20 sget             v3, Landroid/os/Build$VERSION;->SDK_INT
21 const/16         v4, 33
22 if-lt            v3, v4, +005h              # SDK_INT < 33 时跳过 23
23 invoke-static    {v0}, Lyyds/ᛴᛴᛷᛸ;->ᛵᛷᛶ(Lcom/ss/android/ugc/awemes/MainActivity;)V
```

- `android.view.Window.addFlags(int flags)` 等价 `setFlags(flags, flags)`。`0x00002000 = 8192` 是 `WindowManager.LayoutParams.FLAG_SECURE` 的常量值（android 官方参考：`FLAG_SECURE` — “treat the content of the window as secure, preventing it from appearing in screenshots or from being viewed on non-secure displays”，常量 8192）。该指令把 Activity window 的 `LayoutParams.flags` 的 bit 0x2000 置上。**该 Activity 的 DecorView / 其内容全部被窗口级保护，不需要 ContentProvider/权限，只在窗口层级生效。**
- 对截图路径的影响：系统截图（电源+音量）、`adb exec-out screencap`、系统屏幕录制、第三方 `MediaProjection` 屏幕录制/投屏，遇到 FLAG_SECURE window 时该窗口内容不参与合成（通常显示为黑块/黑屏，有的 OEM 直接提示禁止截图）；不会把内容给调用者。引用：Android `WindowManager.LayoutParams.FLAG_SECURE` 文档和 “Secure sensitive activities” 文档（链接见 §7）。
- 对该 Activity 是“一进页面就生效”：`onCreate` 在 setContentView 之前就执行（本方法内这些指令出现在方法开头，super.onCreate 后接 DialogX 初始化，随后便是 idx16–19），窗口绘制第一帧前 flag 已在。
- 触发条件：无。只要 `MainActivity.onCreate` 被系统调用一次即设置；不是 build flag 或远程开关，没有分支挡它。

### 1.1 同方法 idx20–23：setRecentsScreenshotEnabled(false) 只关最近任务缩略图

被调方法完整字节码（仅 3 条）：

```text
Lyyds/ᛴᛴᛷᛸ;->ᛵᛷᛶ(Lcom/ss/android/ugc/awemes/MainActivity;)V
  0 const/4 v0, 0
  1 invoke-virtual v1, v0, Landroid/app/Activity;->setRecentsScreenshotEnabled(Z)V
  2 return-void
```

- 调用条件：`onCreate` idx20 `sget v3, Build$VERSION.SDK_INT`、idx21 `const/16 v4,33`、idx22 `if-lt v3,v4,+005h` → 只有 `SDK_INT >= 33` 才执行 idx23。目标 SDK 是 37，所以现代系统会走。
- 含义：`Activity.setRecentsScreenshotEnabled(false)` 的官方文档：若设为 false，系统“should never take a screenshot of the activity to be used as a representation in recents screen”；文档同时注明 **“in comparison to WindowManager.LayoutParams.FLAG_SECURE, this only affects the behavior when the activity's screenshot would be used as a representation when the activity is not in a started state, i.e. in Overview. The system may still take screenshots of the activity in other contexts; for example, when the user takes a screenshot of the entire screen”**。因此它只能解释“最近任务卡片没有预览”，**不能解释前台截屏/录屏被挡**；但它确实是一个“禁止系统拍该 Activity”的 API，是辅助限制，若只把 FLAG_SECURE 删掉、它还会继续生效（只影响 Overview）。
- `Lyyds/ᛴᛴᛷᛸ` 是 `public abstract synthetic` 的兼容辅助类（另有若干空/转发 stub）；被调的 `ᛵᛷᛶ` 只有上面 3 条，无其他逻辑。

---

## 2. 第二层：Dialog OnShowListener 给每个 Dialog 窗口加 FLAG_SECURE

### 2.1 类与 onShow 的精确字节码

`Lyyds/ᛴᛸᛳᛵ` 是 `final synthetic`，实现 `Landroid/content/DialogInterface$OnShowListener;`，字段：

- `ᛶᛴᛵᲁ B`（构造传入的 switch 值）
- `ᲈᛵᲇᛶ Landroid/app/AlertDialog;`（构造传入的 dialog）

构造 `<init>(Landroid/app/AlertDialog; B)V`：idx0 `iput-byte v2, v0, ᛶᛴᛵᲁ`；idx1 `iput-object v1, v0, ᲈᛵᲇᛶ`；idx2 `Object.<init>`；idx3 `return-void`。

`onShow(Landroid/content/DialogInterface;)V` 共 48 条指令：

```text
 0 iget-byte   v3, v2, Lyyds/ᛴᛸᛳᛵ;->ᛶᛴᛵᲁ:B
 1 iget-object v2, v2, Lyyds/ᛴᛸᛳᛵ;->ᲈᛵᲇᛶ:Landroid/app/AlertDialog;
 2 packed-switch v3, +0000064h           # payload @47：first_key=0, size=4, targets=[88,64,52,15]
 3 invoke-virtual v2, Landroid/app/Dialog;->getWindow()Landroid/view/Window;   # 默认 fallthrough 块（字段不在 0..3）；case 0 的块在 idx 41
 ...
 9 sget-object v3, Lcom/ss/android/ugc/awemes/MainActivity;->ᛴᛸᲁᛷ Ljava/util/List;   # ← case 3 入口（idx 9）
10 invoke-virtual v2, Landroid/app/Dialog;->getWindow()Landroid/view/Window;
11 move-result-object v3
12 if-eqz v3, +007h
13 const/16 v0, 8192
14 invoke-virtual v3, v0, Landroid/view/Window;->addFlags(I)V     # ★ dialog window 的 FLAG_SECURE
15 invoke-virtual v2, Landroid/app/Dialog;->getWindow()Landroid/view/Window;
16 move-result-object v2
17 if-eqz v2, +013h
18 sget-object v3, Lyyds/ᛲᛲᛸᛴ;->ᛶᛴᛵᲁ Lyyds/ᛲᛲᛸᛴ;
19 invoke-virtual v2, Landroid/view/Window;->getDecorView()Landroid/view/View;
20 move-result-object v2
21 const-wide v0, -416741221470208
22 invoke-static v0, v1, Lyyds/ᲁᛱᛶᛷ;->ᛸᛳᛶᲁ(J)Ljava/lang/String;
23 invoke-virtual v3, v2, Lyyds/ᛲᛲᛸᛴ;->ᲁᲈᛳᛸ(Landroid/view/View;)V
24 return-void
```

分支表（`packed-switch-payload` @47，target 是相对 switch 的 code-unit 偏移）：**case 0 → idx41，case 1 → idx31，case 2 → idx25，case 3 → idx9**。只有 case3 的 idx13–14 是 `addFlags(8192)`；case0/1/2 的块只做 `getWindow`/`getDecorView` 并调 `Lyyds/ᛲᛲᛸᛴ` 的 static native helper（`ᛲᛴᲁᛷ(Window,Object)V` / `ᲁᲈᛳᛸ(View)V`），块内没有 `const 8192` 也没有 Window.addFlags；这些 native 方法没有 DEX 实现，内部未知。
（注意：不要用 androguard `get_output` 显示的 `+0000064h` 去推分支索引；用 payload @47 的 `.targets = [88,64,52,15]` 与 switch 指令自身的 code-unit offset 4 相加：`4+15=19` → idx9，`4+88=92` → idx41，依此类推。）

### 2.2 有哪些地方构造它（全 DEX 5 处）——只有「主题风格」命中

搜索全 DEX `new-instance Lyyds/ᛴᛸᛳᛵ` 只有以下 5 处。构造时第二参（byte）决定 `onShow` 的 switch case：

| # | 构造点（类→方法 @ new-instance 的 idx） | 传入 byte | 是否进 case3→8192 |
|---|---|---:|---|
| 1 | `Lyyds/ᛲᛸᛸᛲ;->ᲈᛶᛱᛳ(Landroid/content/Context; Lyyds/ᲈᛶᛶᛱ; Lyyds/ᛷᛲᲁᛶ;)V` @291：292 `const/4 v1,2`，293 `<init>` | 2 | 否 → idx25 |
| 2 | `Lyyds/ᛳᲈᲁᛲ;->ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` @150：151 `const/4 v3,4`，152 `<init>` | 4 | 否（超出 0..3，落 default，未见 case3） |
| 3 | `Lyyds/ᛴᛶᛲᲀ;->ᛲᲀᛳᛶ(Landroid/content/Context; Ljava/lang/String; Ljava/lang/String; Ljava/lang/String; Ljava/lang/String; Lyyds/ᲀᛸᲁᛱ;)V` @187：v6 在 @16 `const/4 v6,0`，188–189 `<init>` | 0 | 否 → idx41 |
| 4 | **`Lyyds/ᛵᲇᛴᲇ;->onClick(Landroid/view/View;)V` @673**：674 `const/4 v3,3`，675 `<init>`，676 `Dialog.setOnShowListener` | **3** | **是 → idx9 → 13–14 加 8192** |
| 5 | `Lyyds/ᲈᛳᛷᛷ;->ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity; Landroid/content/SharedPreferences; Ljava/lang/Boolean;)V` @218：v4 在 @67 `const/4 v4,1`，219 `<init>` | 1 | 否 → idx31 |

因此：“OnShowListener 被大量类引用”不等于到处设防。按实际构造点统计，**只有 #4 的「主题风格」对话框**会走到 addFlags(8192)。

### 2.3 #4 的触发路径（主题风格对话框）

1. `MainActivity.onCreate` @569–572：给 view v6 设置 contentDescription（解码明文 `选择主题`）；@591 `new-instance v8, Lyyds/ᛵᲇᛴᲇ`，@592 `const/16 v10,9`，@593 `<init>(Ljava/lang/Object;B)V`（v0 为 MainActivity this），@594 `v6.setOnClickListener(v8)`。→ 这个点击监听器实例的 `ᛴᛱᛲᛵ B = 9`。
2. 点击后 `Lyyds/ᛵᲇᛴᲇ.onClick(View)`（1491 条指令）的 `packed-switch v1`（idx10，payload @1490，first_key=0，size=18）。`targets[9]=616`，switch 的 code-unit offset 14，`14+616=630` → **idx279**（case9 块入口 `check-cast v10, Lcom/ss/android/ugc/awemes/MainActivity;`）。
3. 从 idx279 起是「主题风格」对话框 UI：@327 解出 `主题风格`，@342 `选择一套喜欢的卡片配色，点选即时预览`，@361 `完成`；@301 `new AlertDialog$Builder(v10).create()` 得 dialog v1。
4. @673 `new-instance v0, Lyyds/ᛴᛸᛳᛵ`；@674 `const/4 v3,3`；@675 `<init>(AlertDialog,B)`；@676 `v1.setOnShowListener(v0)`；@682 `v1.show()`。
5. `Dialog.show()` 触发 `onShow` → 读字段 byte=3 → case3 → @13 `const/16 v0,8192` → @14 `v3(dialog.getWindow()).addFlags(8192)`。**给这个 Dialog 的独立 Window 打上 FLAG_SECURE**（与 MainActivity window 的 flag 不互相继承）。
6. 对照：5 个构造点的分布说明其余对话框（case0/1/2）没有这条 addFlags；case4 非法散到 default，也没有 8192。

---

## 3. 其余候选：全量搜索结果与误报

### 3.1 全量计数（classes.dex 全 4,775 类 / 24,776 方法 / 643,252 条指令）

| 模式 | 命中 |
|---|---:|
| `getWindow` | 182（绝大多数只是普通取窗口；逐条看过与 addFlags/setFlags 邻接的只有下面） |
| `addFlags`（`invoke-*->addFlags(I)`） | 23 = 13 `Landroid/content/Intent;->addFlags` + **10 `Landroid/view/Window;->addFlags`**（下表） |
| `setFlags` | 5 = 2 Window + 2 Paint + 1 ContentInfo.Builder |
| `clearFlags`（`invoke-*->clearFlags(I)`） | 0 |
| `setSecure` | 1（唯一的 `SurfaceView.setSecure(Z)`，见 §4） |
| `setRecentsScreenshotEnabled` | 1（见 §1.1） |
| `SurfaceView` 字符串/指令 | 9（类引用/构造/回调，只有 1 个 setSecure） |
| `FLAG_SECURE` 名称 | 0 字节出现（javac 把常量内联为 8192；所以只能按数值/数据流找） |
| 字面 8192 的常量 | 140（绝大多数 Unicode 字面量/缓冲区长度；真正窗口 flag 只有下面 3 处：2×addFlags 的 const + 1×setFlags 的 const） |

### 3.2 全部 10 个 `Landroid/view/Window;->addFlags(I)V` 调用点（逐一核对实参）

| 类.方法 @invoke idx | 实参常量（来自紧邻的 const） | 判定 |
|---|---:|---|
| `Lcom/ss/android/ugc/awemes/MainActivity;.onCreate` @19 | 8192 (`const/16 v4`) | **✔ FLAG_SECURE，主因** |
| `Lyyds/ᛴᛸᛳᛵ.onShow` @14 | 8192 (`const/16 v0`) | **✔ FLAG_SECURE，仅 case3 Dialog window** |
| `Lyyds/ᛳᛱᛳᛲ.onCreate` @14 | 2 | ✘ FLAG_DIM_BEHIND（窗口背后压暗），无关 |
| `Lyyds/ᛴᛳᛳᛵ.ᛲᛲᛱᲀ` @83 | 2 | ✘ FLAG_DIM_BEHIND |
| `Lyyds/ᛴᛳᛳᛵ.ᛶᛷᛷᛶ` @259 | 2 | ✘ FLAG_DIM_BEHIND |
| `Lyyds/ᛷᛳᛳᲀ.<init>` @146 | 2 | ✘ FLAG_DIM_BEHIND |
| `Lyyds/ᲀᛲᛳᲁ.run` @475 | 2 | ✘ FLAG_DIM_BEHIND |
| `Lyyds/ᲁᛸᛲᛶ.ᛶᛲᲁᲀ` @334 | 2 | ✘ FLAG_DIM_BEHIND |
| `Lyyds/ᲇᲀᲇᛶ.ᛶᛴᛵᲁ` @27 | 2 | ✘ FLAG_DIM_BEHIND |
| `Lyyds/ᛲᛴᲁᛴ.ᛸᛳᛱᛷ` @95 | **0x80000000（`const/high16 v7,-2147483648` @14）** | ✘ **FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS，不是 FLAG_SECURE**（官方常量 -2147483648） |

（FLAG_DIM_BEHIND 官方值 2：把窗口后的内容变暗，不阻止捕获；FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS 官方值 0x80000000：让 Window 画系统栏背景，也不阻止捕获。）剩下 13 个 Intent.addFlags 全是 intent flag（例如 FLAG_ACTIVITY_NEW_TASK），与截屏无关。

### 3.3 唯一 2 个 Window.setFlags 与「疑似 clear」真相

**`Lyyds/ᛳᲈᛶᛱ;->ᛲᛲᛸᲈ(Lyyds/ᛷᛲᲁᛶ; Lyyds/ᛷᛸᛷᛶ; Lyyds/ᲀᲈᲈᲁ;)V`（87 条指令）** 里确有 `const/16 v6,-8193`（idx40）。完整关键流：

```text
14 const/4 v0, 1
15 const/16 v1, 8192
16 const/4 v2, 0
17 if-eqz v6, +009h
18 iget v6, v6, Landroid/view/WindowManager$LayoutParams;->flags I
19 and-int/2addr v6, v1
20 if-eqz v6, +004h
21 move v6, v0              # 原 flags 有 8192 → v6=1
22 goto +2h
23 move v6, v2             # 原 flags 没有 → v6=0
24 invoke-static v0, Lyyds/ᲁᛸᛵᛴ;->ᛸᛴᲈᛳ(I)I     # v0=1，helper 返回 0
25 move-result v3
26 if-eqz v3, +00eh       # v3==0 → 跳到 35（不是 34）
...
34 move v6, v0             # 只有 v3==1 才走到，v0=1
35 invoke-virtual v5, Landroid/app/Dialog;->getWindow()...
...
37 if-eqz v6, +004h
38 move v6, v1              # 原 flags 有 8192：setFlags(8192,8192) 同值再设
39 goto +3h
40 const/16 v6, -8193
41 invoke-virtual v3, v6, v1, Landroid/view/Window;->setFlags(I I)V   # 原 flags 无 8192：setFlags(-8193,8192) 清一个本来就没有的位
```

- `Lyyds/ᲁᛸᛵᛴ;->ᛸᛴᲈᛳ(I)I`（5 条）：`if-eqz v0,+005h` → `add-int/lit8 v0,v0,-1` → `return v0`；arg=0 时 `const/4 v0,0` → `throw v0`。此处传入字面 v0=1，返回 0；所以分支 `if-eqz v3` 总跳 35，**v6=原 flags 是否含 8192 的布尔值保持不变**。
- 另两个分支只有 `v3==1 → v6=1` / `v3==2 → v6=0`，其余调 `Lyyds/ᛶᲀᲁᛲ;->ᲈᛵᲇᛶ()V` 抛 RuntimeException（`new-instance Lyyds/ᲀᛸᛳᲀ; RuntimeException.<init>; throw`，3 条，不可走）。
- 结论：**这个函数是“按原状态原样写回”的 self-check，无 net effect；没有一条可达路径会让已有 FLAG_SECURE 的窗口清掉 flag。把它当清 FLAG_SECURE 的捷径是误读。** 若想真去掉，不要改这两个分支（会调成原状态）；见 §5。

另一个 Window.setFlags：`Lyyds/ᛶᲇᛳᲀ;->onCreate(Landroid/os/Bundle;)V` @24 `invoke-virtual v0, v8, v8, Window;->setFlags(I I)V`，v8 在 @22–23 是 `const v8, 131072`（0x20000=`FLAG_ALT_FOCUSABLE_IM`，让输入法可覆盖），与截屏无关。其余 setFlags 是 Paint/ContentInfo，无关。

### 3.4 `Lyyds/ᛲᛴᲁᛴ->ᛸᛳᛱᛷ` @95 的上下文（为何不是）

- 方法内 @14 是它的唯一 v7 赋值：`const/high16 v7, -2147483648`；到 @95 `invoke-virtual v6, v7, Landroid/view/Window;->addFlags(I)V` 之间没有 v7 的写入（其余出现只是读取）。0x80000000 在 `WindowManager.LayoutParams` 的常量名是 `FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS`，官方常量值 -2147483648。
- 它的调用条件在 @92–94：`... getWindowManager.layoutParams.height` 比较屏幕高度 `if-ne v13,v5,+00dh`（大致为“布局高度 != 屏幕高度才加”）。这是让 Window 自绘状态栏背景的代码，视觉排版，不是安全位。**不是截屏限制。**
- `Lyyds/ᛲᛴᲁᛴ` 的 class 是 `Lyyds/ᛷᲀᛸᛶ` 子类；该类的别的方法和其他字段与本题无关。

---

## 4. SurfaceView.setSecure（只作区分，另一子代理负责 hidden-region）

全 DEX 只有一个 `android.view.SurfaceView->setSecure(Z)V` 调用点：

- 类 `Lyyds/ᲀᲈᛸᛳ`（`final`，extends `Landroid/view/SurfaceView;`）的 `<init>(Landroid/content/Context;)V`：
  - idx5 `const/4 v3,1`
  - idx6 `invoke-virtual v2, v3, Landroid/view/SurfaceView;->setSecure(Z)V`
  - idx7–9 同一个 v3=1 还用于 `setZOrderOnTop(1)`、`setClickable(1)`、`setFocusable(1)`；idx0–4 先调 `SurfaceView.<init>(Context, AttributeSet,int)`。
- 语义：`SurfaceView.setSecure(boolean)` 是对 **该 SurfaceView 自己的独立 Surface** 设置 `SurfaceControl.SECURE`，不是给 Activity 的 Window 加 FLAG_SECURE；官方文档说必须在 surface view 的包含窗口 attach 到 WindowManager 之前设置。它只覆盖这个 Surface 的区域，不能解释整页截不到；没有看到 `setSecure(false)` 调用。它是否实际承载“隐藏区域/防截”属于另一子代理的 hidden-region 子题；本笔记只确认全 DEX 的 `setSecure` 只有这 1 处，且与窗口层 FLAG_SECURE 是两条独立机制。
- 另外，本层没有发现 `View.setContentSensitivity`、`addScreenRecordingCallback`、`FLAG_SECURE` 字段引用等其他截屏限制 API（DEX 里 `FLAG_SECURE` 0 字节、上述关键字计数见 §3.1）。

---

## 5. 对应去除办法（静态 patch 指引，未执行、未改原文件）

目标文件为 `classes.dex`（只在副本上改）。以下都在 DEX 指令层面，不对原文件操作。改后需重签名/重打包；没有做真机验证，属静态推演。

按层逐条（**必须全做**，否则漏掉的独立 window 仍截不到）：

| 层 | 位置 | 现有 | 改成 | 说明 |
|---|---|---|---|---:|
| ① Activity window | `MainActivity.onCreate` **idx18** | `const/16 v4, 8192`（code units：`13 04 00 20`） | `const/16 v4, 0`（同段 `13 04 00 00`），长度不变，不改后继指令/分支偏移 | 等价于 addFlags(0)。**最小首选 patch**；或把 idx19 的 6 个字节全改 `00`（3 个 nop，同为 3 code units/6 bytes）也可以。只改 idx18 即可，不要改 19 的寄存器/目标。改完 Activity 窗口无 FLAG_SECURE。 |
| ② Dialog window | `Lyyds/ᛴᛸᛳᛵ.onShow` **idx13** | `const/16 v0, 8192`（`13 00 00 20`） | `const/16 v0, 0`（`13 00 00 00`） | 只影响 case3 块（其他 case 的 v0 此句不会执行到）。或把 idx14 的 6 个字节全改 `00`（3 个 nop）替代 `Window->addFlags`；这不影响 5 个构造点 switch 分支判定。首选 idx13→0，保守且等价于“这一层关掉”。 |
| ② 可选（更广） | 想一次性关掉所有该 listener 的 OnShow 效果可不 patch `onShow`，在 5 个构造点把 `Dialog.setOnShowListener(v0)` 的 invoke（如 #4 的 `Lyyds/ᛵᲇᛴᲇ.onClick` @676）改 `nop`。但每个调用点寄存器不同，不如直接改 idx13/14 一个位置 | — | — | 只改 `onShow` idx13 最集中。 |
| ③ Recents（辅助） | `Lyyds/ᛴᛴᛷᛸ->ᛵᛷᛶ` **idx0** | `const/4 v0, 0`（`12 00`） | `const/4 v0, 1`（`12 01`） | 把 `setRecentsScreenshotEnabled(false)` 变成 true（默认允许）。只影响 Overview；不修它不影响前台截图，但如果你想连最近任务缩略图一起恢复就要改。也可把 idx1 的 invoke 改 nop。 |
| ④ SurfaceView | `Lyyds/ᲀᲈᛸᛳ.<init>` idx5 的 v3=1 供 idx6 setSecure、7 setZOrderOnTop、8 setClickable、9 setFocusable 共用，不能盲改 v3（会顺手改三个无关属性）。 | — | 详见 hidden-region 笔记；若要只关 setSecure，需要同长度重写（把 setSecure 的引用改成布尔0 的独立寄存器或改 invoke 目标）。 | 若该页面用到了这个 SurfaceView 的 hidden region（另一子题），才需要；与主窗口 FLAG_SECURE 分开。 |

**不建议、也去不掉的“捷径”**：`Lyyds/ᛳᲈᛶᛱ->ᛲᛲᛸᲈ` 的 `const/16 v6,-8193` 保持原样；改它（例如把 -8193 改成 0/8192）只会破坏其“按原 flags 原样刷回”的语义，不会解除上面两处独立 window 的 flag。`Lyyds/ᛲᛴᲁᛴ` 的 0x80000000 不要改（改掉只会破坏状态栏背景的绘制，不会改 FLAG_SECURE）。`Lyyds/ᛲᛲᛸᛴ` 的 native methods 不在 DEX，不能从 DEX 判断其作用，若要动先看 native 实现。

**验证建议（未执行）**：改 ①+② 后，用 `adb exec-out screencap -p` 看 MainActivity 及其「主题风格」Dialog；再用 MediaProjection 录屏验证黑块。若只有 ① 改，可预期 Activity 内容可截但打开 dialog 仍黑，从而证明第二层独立生效；剩 `setRecentsScreenshotEnabled(false)` 时 Overview 缩略图仍空，可用来验证 ③。此即逐层隔离验证。未运行任何真机命令：本报告仅静态。

---

## 6. 触发路径总览（从入口到两条设防）

```text
AndroidManifest：activity com.ss.android.ugc.awemes.MainActivity（exported=true）；
                activity-alias com.ss.android.ugc.awemes.Home → MAIN/LAUNCHER → 该 Activity
  └─ Activity.onCreate(Bundle)  [入口]
       16 getWindow → 17 result v3 → 18 const/16 v4,8192 → 19 v3.addFlags(8192)
          └─► ★ Activity Window FLAG_SECURE（整页；独立于后面的一切）
       20 sget SDK_INT → 21 const 33 → 22 if-lt(<33 skip) → 23 Lyyds/ᛴᛴᛷᛸ.ᛵᛷᛶ(this)
          └─ 0 const/4 v0,0 → 1 Activity.setRecentsScreenshotEnabled(false) → 2 return
             └─► 仅 SDK>=33 的 Overview 缩略图禁用（非主因）
  └─ 用户点「选择主题」：MainActivity.onCreate @569-572 contentDescription；@591-594 new Lyyds/ᛵᲇᛴᲇ(this,9).setOnClickListener
        └─ Lyyds/ᛵᲇᛴᲇ.onClick @10 packed-switch(v1=9) -> target 630 -> idx279
             └─ @301 Builder.create → @673-676 new Lyyds/ᛴᛸᛳᛵ(dialog,3); dialog.setOnShowListener(...)
                  └─ dialog @682 show() → onShow: iget-byte 3 → switch case3 -> idx9
                       → 13 const/16 v0,8192 → 14 dialog.getWindow().addFlags(8192)
                          └─► ★ Dialog 独立 Window FLAG_SECURE（secondary；「主题风格」专属）
```

---

## 7. 参考（官方文档）

- Android `WindowManager.LayoutParams.FLAG_SECURE`：https://developer.android.com/reference/android/view/WindowManager.LayoutParams#FLAG_SECURE （“treat the content of the window as secure, preventing it from appearing in screenshots or from being viewed on non-secure displays”；constant 8192/0x00002000）。
- Android “Secure sensitive activities”：https://developer.android.com/security/fraud-prevention/activities （FLAG_SECURE 是 Window flag，适用每个 window；截图时内容为空白）。
- Android `Activity.setRecentsScreenshotEnabled(boolean)`：https://developer.android.com/reference/android/app/Activity#setRecentsScreenshotEnabled(boolean) （只影响 Overview 表示，不影响一般全屏截图）。
- Android `SurfaceView.setSecure(boolean)`：https://developer.android.com/reference/android/view/SurfaceView#setSecure(boolean) （必须 in containing window attach 前调用；只对该 Surface 的 content）。
- Android `WindowManager.LayoutParams.FLAG_DIM_BEHIND` / `FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS`：同 WindowManager.LayoutParams 页，常数 2 / 0x80000000。

---

## 8. 不确定性与取证边界

1. **静态 only**：全部结论来自 classes.dex 的字节码，没有真机/模拟器截屏或 MediaProjection 实测；“黑屏/拒拍”的表述依据 Android 官方 FLAG_SECURE 文档，设备实际提示因 OEM/系统版本而异。需要动态复核才可写“已实机”。
2. **native 空档**：`Lyyds/ᛲᛲᛸᛴ` 的 `ᛲᛴᲁᛷ(Landroid/view/Window;Ljava/lang/Object;)V`、`ᲁᲈᛳᛸ(Landroid/view/View;)V` 等全部是 `public static native`（DEX code=False），实现不在 classes.dex（可能在 libnative.so，未在本层验证）。所以无法从 DEX 排除：非 case3 的 onShow 调用这些 native 时内部也会设置安全标志的可能——本报告只能确认 Java 层没有 8192 的直接调用。**这是唯一实质未决点**；把 native 视为黑盒前不宣称“非 case3 绝无保护”。
3. **API 33 分支**：`if-lt v3,v4,+005h` 的偏移按 androguard 打印为 +5（code unit）→ 低版本跳过 23；高版本调用。对此反汇编直读；未在低版本设备复核。targetSdk=37、minSdk=30（08 子笔记）→ 大部分用户会被走 setRecents false。
4. **“大量引用”说法的粒度**：类型层引用很多，但可直接构造 `new-instance Lyyds/ᛴᛸᛳᛵ` 的全 DEX 只有 5 处；如果有人从其他未直接 new 的反射路径构造不在扫描内，未发现迹象。反射/动态代码未深挖。
5. **字节偏移**：报告用“指令索引”而非文件绝对偏移，不同 dexdump 工具索引可能从 0 起；以同 SHA-256 的 classes.dex 与 androguard `get_instructions()` 返回顺序为准。已用本机 androguard（python -X utf8）复算。

---

## 9. 复核命令/文件

（工作目录 `D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp`）

- 全量扫描与计数：`_counts.py` → 4775 classes/24776 methods/643252 insns；`_flagcats.py` → addFlags 13 Intent +10 Window；`_showaddargs.py` → 10 个 Window.addFlags 的实参；`_allflags.out` → 全列表。
- 核心 dump：`_main_oncreate.out`、`_dump_sec.out`（setRecents/onShow）、`_dump_onclick.out`（onClick 1491）、`_dump_winflag.out`、`_dump_winutil.out`、`_dump_statehelpers.out`、`_dump_lastctor.out`。
- 切换值：`_swcalc.py`/`_calc_onshow.py`（onShow 4 case 目标）、`_calc_onclick.py`（case9→offset630→idx279）、`_ctorhits.py`（5 构造点）。
- 依赖：`C:\Users\Lenovo\.dsh\dsh-runtimes\dsh-primary-runtime\dependencies\python\python.exe -X utf8`。
