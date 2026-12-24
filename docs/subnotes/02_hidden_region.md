# 02 隐藏区域 —— 设置页整页被替换成 secure SurfaceView

- 对象：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\classes.dex`
- classes.dex：6,692,300 字节，SHA-256 `e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`
- 2026-12-24；只读分析，未改动原文件。以下 `@N` 指 androguard `get_bc().get_instructions()` 的 0-based 指令序号（不是字节偏移）。

## 0. 结论

隐藏的是**设置页的整页内容根容器**：`MainActivity.onCreate` 先建一个 `android.widget.FrameLayout`（`v2_39`，DAD 行 367）并 `setContentView(v2_39)`（行 412、`@794`），随后在 SDK>=31 的块（行 413–443、`@795-847`）里新建 `Lyyds/ᲀᲈᛸᛳ`（一个 `SurfaceView` 子类），把原 root 的 LayoutParams、alpha、visibility 复制过去，调 `v5_7.ᛸᛲᛵᲁ(v2_39)` 把原 root 从旧 parent 摘掉，再在同一 `indexOfChild` 位置 `addView(v5_7, v3_25)`。原整棵 View 树交给 `SurfaceControlViewHost.setView(...)` 渲染并作为 `SurfacePackage` 嵌进这个 SurfaceView 的 surface。

真正让“截图/投屏看不到”的是 `Lyyds/ᲀᲈᛸᛳ.<init>` `@6` 的 `SurfaceView.setSecure(true)`：给他自己的 SurfaceControl 打 `SurfaceControl.SECURE`，该 surface 不参与普通 screenshot / screenrecord / 非安全显示器合成。另有全窗口级 `Window.addFlags(8192)`（`FLAG_SECURE`，`@18-19`）和 SDK>=33 的 `Activity.setRecentsScreenshotEnabled(false)`（`@20-23`）两层；Dialog 里还有一处 case3 的 `addFlags(8192)`。全 dex 的 `setSecure`/`setZOrderOnTop` 各只有 `<init>` 这一处，没有第二个同构隐藏区域类。

---

## 1. 被替换的原 View：设置页整页 root FrameLayout（v2_39）

- `MainActivity.onCreate(Landroid/os/Bundle;)V`：`code_off=3526300`（0x35ce9c），`insns_size=2220` 个 16-bit code unit（927 条指令），regs 24。
- DAD 伪码 `hr_main_oncreate_decomp.txt:367`：`int v2_39 = new android.widget.FrameLayout(this);` → 对应 `@736 new-instance v2, android/widget/FrameLayout`、`@737 invoke-direct ...<init>(Context)`。
- 行 369：给 `v2_39` 设 `GradientDrawable` 背景；行 370–411 依次 `v2_39.addView(...)` 7 个孩子：`ᲁᛱᲇᛳ`（`Lyyds/ᛱᛴᲇᛴ`，starFieldOverlay）、`ᛶᛲᲁᲀ`（`Lyyds/ᛳᛲᲀᲁ`，matrixRainOverlay）、`ᛷᲈᛸᲀ`（`Lyyds/ᛶᛱᛳᛴ`，auroraOverlay）、`ᛲᛴᲁᛷ`（`Lyyds/ᲇᛶᲀᛵ`，hologramScanOverlay）、`ᲁᲈᲁᛶ`（主 `LinearLayout` root）、`ᲀᛵᛵᲁ`（particleOverlay）、`ᲁᲈᛳᛸ`（shockwaveOverlay）。它套住整页，不是单个开关或某个小控件。
- 行 412 / `@794`：`this.setContentView(v2_39)` → `invoke-virtual {v0, v2}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V`，传进去的就是 `v2_39`。

**判定**：被替换的原 View = `setContentView` 的实参 `v2_39`，即 `MainActivity.onCreate` 建的这个 `android.widget.FrameLayout` 根容器（设置页整个 content view）。

### 1.1 SDK>=31 替换块（decomp 413–443 / `@795`–`@847`）

```
413 if (v1_2 >= 31) {                       // v1_2 = SDK_INT，@55 sget
424   v3_25 = v1_4.indexOfChild(v2_39);
425   v4_41 = v2_39.getLayoutParams();
428   v5_7 = new Lyyds/ᲀᲈᛸᛳ(v2_39.getContext());
429   v5_7.setLayoutParams(v4_41);
430   v5_7.setAlpha(v2_39.getAlpha());
431   v5_7.setVisibility(v2_39.getVisibility());
432   v5_7.ᛸᛲᛵᲁ(v2_39);                  // 摘原 root，记进 ᛴᛱᛲᛵ
433   v1_4.addView(v5_7, v3_25);           // 同一 index 换上去
437   this.ᲈᛴᛱᲇ = v5_7;                      // 保存为字段
439   Lyyds/ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(decorView, new Lyyds/ᲀᛱᲀ(this, v5_7, 4));
440   decorView.requestApplyInsets();
441   v5_7.post(new Lyyds/ᲈᲈᲁᲀ(this, v5_7, 14));
443 }
```

对应关键指令（`@N`）：

- `@795 const/16 v3,31`；`@796 if-lt v1,v3,+076h` → 跳 `@848`（SDK<31 完全跳过 797–847）。`v1` 是 `@55 sget v1, Build$VERSION->SDK_INT`。
- `@797 sget v1, Lyyds/ᲀᲈᛸᛳ->ᛸᛳᛱᛷ`（立即被 `@800` 的 getParent 覆盖；该静态字段无 `<clinit>`、默认 0，是混淆残留噪声）。
- `@800 invoke-virtual v2, View.getParent` → `@801 move-result-object v1`；`@802 instance-of v3,v1,ViewGroup`；`@803 if-eqz` → `@806 const/4 v1,0`；`@804 check-cast v1,ViewGroup`。
- `@810 v1_4.indexOfChild(v2_39)`→`@811 move-result v3`（index）；`@812 v2_39.getLayoutParams()`→`@813 move-result-object v4`。
- `@814 new-instance v5, Lyyds/ᲀᲈᛸᛳ`；`@815 getContext`→`@816 move-result v6`；`@819 invoke-direct v5,v6,<init>(Context)`。
- `@820 setLayoutParams(v4)`；`@821-823 setAlpha(v2_39.getAlpha())`；`@824-826 setVisibility(v2_39.getVisibility())`。
- `@827 invoke-virtual v5,v2, Lyyds/ᲀᲈᛸᛳ->ᛸᛲᛵᲁ(ViewGroup)V`；`@828 invoke-virtual v1,v5,v3, ViewGroup->addView(View,int)V`；`@829 iput-object v5 -> MainActivity.ᲈᛴᛱᲇ`。
- `@830 if-eqz v5,+028h`→`@848`。非空时 `@835-838` 注册 `new Lyyds/ᲀᛱᲀ(this,v5,4)` 的 `OnApplyWindowInsetsListener`；`@839-843 decorView.requestApplyInsets()`；`@844-847 v5.post(new Lyyds/ᲈᲈᲁᲀ(this,v5,14))`；`@848` 继续 `this.ᛵᛸᛵᛴ()`（原流程）。
- `MainActivity.onDestroy @1 iput-object null -> MainActivity.ᲈᛴᛱᲇ`。

### 1.2 `ᛸᛲᛵᲁ(ViewGroup)` 内部（code_off 5761380，48 code units，22 条指令）

- `@2-4`：`if (this.ᛴᛱᛲᛵ == arg) return;`
- `@5 invoke-virtual this.ᲇᛲᛲᛳ()` （先 cleanup 旧 host）
- `@6-14`：取 arg.getParent(); `if parent instanceof ViewGroup) parent.removeView(arg)`（**把原 root 从原 parent 移除**）
- `@15 iput-object arg -> this.ᛴᛱᛲᛵ`；`@16 requestLayout()`；`@17-20 new Lyyds/ᛵᲇᛵᲇ(this,0); post`。

所以设置页整棵原 View 树并非还留在原窗口，而是成为 `ᛴᛱᛲᛵ` 这个字段的“嵌入根”，由下面的 SurfaceControlViewHost 渲染。

---

## 2. `Lyyds/ᲀᲈᛸᛳ` 类与完整调用链

`class Lyyds/ᲀᲈᛸᛳ extends Landroid/view/SurfaceView implements []`（access 0x11）。字段 4 个：
`ᛸᛳᛱᛷ I`（static public final，0x1019，无 `<clinit>`）；`ᛲᛲᛸᲈ Landroid/view/SurfaceControlViewHost`；`ᛴᛱᛲᛵ Landroid/view/ViewGroup`；`ᲁᲈᲁᛶ Landroid/view/SurfaceControlViewHost$SurfacePackage`。

方法表（code_off / insns_size，括号内 instruction 条数）：`<init>(Context) 5760972/27(11)`；`setContentView$lambda$0 5761044/4(2)`；`ᛶᛴᛵᲁ 5761068/4(2)`；`onAttachedToWindow 5761092/13(6)`；`onDetachedFromWindow 5761136/7(3)`；`onMeasure 5761168/31(15)`；`onSizeChanged 5761248/13(6)`；`onTouchEvent 5761292/30(14)`；`ᛸᛲᛵᲁ 5761380/48(22)`；`ᲇᛲᛲᛳ 5761492/29(14)`；`ᲈᛵᲇᛶ 5761592/214(109)`。完整逐条反汇编见附录 A。

### 2.1 构造器 —— `setSecure(true)` 就在这里（`<init>` code_off 5760972）

```
0 const-wide v0, -920583834963968
1 invoke-static {v0,v1}, Lyyds/ᲁᛱᛶᛷ->ᛸᛳᛶᲁ(J)Ljava/lang/String;   // 混淆字符串（参数）
2 const/4 v0, 0
3 const/4 v1, 0
4 invoke-direct {v2,v3,v0,v1}, Landroid/view/SurfaceView;-><init>(Context,AttributeSet,I)V
5 const/4 v3, 1
6 invoke-virtual {v2,v3}, Landroid/view/SurfaceView;->setSecure(Z)V      ← 关键
7 invoke-virtual {v2,v3}, Landroid/view/SurfaceView;->setZOrderOnTop(Z)V
8 invoke-virtual {v2,v3}, Landroid/view/View;->setClickable(Z)V
9 invoke-virtual {v2,v3}, Landroid/view/View;->setFocusable(Z)V
10 return-void
```

`@5` 的 `v3=1` 被 `@6-9` 四条连续复用：setSecure(true)、setZOrderOnTop(true)、setClickable(true)、setFocusable(true)。构造器在 `@819 invoke-direct` 里、addView 之前执行，符合 `setSecure` 文档“必须在 view 的 containing window 附着前调用”。

### 2.2 事件链：怎么从 onCreate 走到 `SurfaceControlViewHost`

1. `MainActivity.onCreate @814/819` → `new Lyyds/ᲀᲈᛸᛳ(context)`（构造器设 4 个 flag）→ `@827 ᛸᛲᛵᲁ(v2_39)` 设 `ᛴᛱᛲᛵ` 并 post `Lyyds/ᛵᲇᛵᲇ(this,0)` → `@828 addView`、`@829 字段 = v5`。
2. `onAttachedToWindow`：`@0 invoke-super`；`@1-3 new Lyyds/ᛵᲇᛵᲇ(this,1)`；`@4 v2.post(runnable)`。
3. `onSizeChanged`：`@0 invoke-super`；`@1-3 new Lyyds/ᛵᲇᛵᲇ(this,3)`；`@4 post`。
4. `Lyyds/ᛵᲇᛵᲇ.run()`：`@0-2` `tableswitch`；`@3/5/7/9` case→调 `this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ()`；`@9 invoke-static ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ) → setContentView$lambda$0 → ᲈᛵᲇᛶ()`。即无论 attach、size 或 `ᛸᛲᛵᲁ` 的 post，都会回到同一个 `ᲈᛵᲇᛶ()`。
5. `ᲈᛵᲇᛶ()`（214 code units，109 条）是核心：
   - `0 sget SDK_INT; 1 const/16 31; 2 if-lt → return`；
   - `3-13` 守卫：`isAttachedToWindow()==0` return、`getWidth()>0`、`getHeight()>0`、`this.ᛴᛱᛲᛵ != null`，任一失败返回。
   - `14-20`：`this.ᛲᛲᛸᲈ != null` 时 `relayout(getWidth(), getHeight())`（直接走成功路径）；
   - `41-60`：`getDisplay()` 判 null、`SurfaceView.getHostToken()`（catch 后 null 检查）、`new SurfaceControlViewHost(Context, Display, IBinder)`（@57-60），失败进 catch；
   - `70-75`：`host.setView(this.ᛴᛱᛲᛵ, getWidth(), getHeight())` → `host.getSurfacePackage() → SurfacePackage`；
   - `@89 invoke-virtual {v6,v4}, SurfaceView.setChildSurfacePackage(SurfacePackage)`；`@90 iput-object v3 -> ᛲᛲᛸᲈ`；`@91 iput-object v4 -> ᲁᲈᲁᛶ`；`@92-94` 调 `Lyyds/ᛲᛲᛸᛴ->ᲁᛱᲇᛳ(pkg)Z`（伴随 probe）。
   - 异常走 `Lyyds/ᛴᲇᛴᛶ`（Exception wrapper）→ `this.ᲇᛲᛲᛳ()` + `post(new ᛵᲇᛵᲇ(this,2))` 重试。
6. `ᲇᛲᛲᛳ()`（5761492）清理：`0-2 if SDK_INT>=31`；`@3 invoke-static Lyyds/ᲀᲁᲇᲈ.ᲇᛲᛲᛳ(this)`→内为 `p0.clearChildSurfacePackage()`（SurfaceView 的清 child package）；`@4-8 …ᲁᲈᲁᛶ.release()`→置 null；`@9-12 ᛲᛲᛸᲈ.release()`→置 null。
7. `onDetachedFromWindow` @0 → `ᲇᛲᛲᛳ()` → super；`onTouchEvent` @0-9 → `MotionEvent.obtain(ev)`→`this.ᛴᛱᛲᛵ.dispatchTouchEvent(ev)`→`recycle`→`return true`：触摸转发给原 ViewGroup，所以界面还能点；`onMeasure` @4 把 `ᛴᛱᛲᛵ.measure(w,h)` 再 `resolveSize`；`onSizeChanged` 触发 host layout。
8. WindowInsets：`MainActivity.ᲈᛵᲇᛶ(ᲀᲈᛸᛳ,ᲀᲇᲈᲇ)` 41 条指令：读 insets 的 left/top/right/bottom →改 `MarginLayoutParams` 边距→`setLayoutParams`+`setPadding(0,8dp,0,0)`；由 `Lyyds/ᲀᛱᲀ.ᲇᛲᛲᛳ`（new 时 byte=4 → default 分支 `@11` 调它）与 `Lyyds/ᲈᲈᲁᲀ.run @838 @848` 触发。

### 2.3 `setSecure(true)` 的效果（Android 语义）

- `SurfaceView.setSecure(boolean)` 官方文档：*"Control whether the surface view's content should be treated as secure, preventing it from appearing in screenshots or from being viewed on non-secure displays. Note that this must be set before the surface view's containing window is attached to the window manager."*（<https://developer.android.com/reference/android/view/SurfaceView#setSecure(boolean)>）
- AOSP 源码：`if (isSecure) mSurfaceFlags |= SurfaceControl.SECURE; else mSurfaceFlags &= ~SurfaceControl.SECURE;`（<https://android.googlesource.com/platform/frameworks/base/+/refs/heads/main/core/java/android/view/SurfaceView.java>）。它只作用于这个 SurfaceView 的私有 SurfaceControl/surface，不影响同窗口其他 View；surface layer 带 SECURE 后，SurfaceFlinger 不把它合成进普通屏幕截图（screencap）或 MediaProjection 录屏/ADB 投屏；这类采集里该区域为空/黑，但物理屏正常显示。`setZOrderOnTop(true)` 把此 surface 放在窗口 view 层之上（否则 SurfaceView 的 surface 默认在窗口 view 下面）——`setChildSurfacePackage` 文档明确只有 SurfaceView 在 host Surface 之上嵌入 layer 才能收输入。`setClickable(true)` / `onTouchEvent` 转发保证原界面仍能交互。`setSecure` 必须 attach 前调用：构造器在 `@819` 新建时调用，符合。
- `SurfaceControlViewHost` 用途：把 View hierarchy 放进独立 `SurfaceControl`，`getSurfacePackage()`（@75）得到 `SurfaceControlViewHost$SurfacePackage`，交给 `SurfaceView.setChildSurfacePackage`（@89）嵌入该 SurfaceView。所以原 Framelayout（原先在 window 主 View 树）被全部搬到 secure surface 里画。

---

## 3. “是否还有第二处” —— 全量扫描结果

全 dex 中 `setSecure` 字符串/调用只有 1 处：`Lyyds/ᲀᲈᛸᛳ.<init> @6`。`setZOrderOnTop` 也仅 `@7`（同方法）。`SurfaceControlViewHost` 只在 `Lyyds/ᲀᲈᛸᛳ` 及 helper（`Lyyds/ᲀᲁᲇᲈ`）出现。**没有第二个同构类**。但同一 Activity 还有三处**窗口级**截屏限制，不是同一套区域隐藏：

| 位置 | 指令 | 作用 |
|---|---|---|
| `MainActivity.onCreate` `@18-19` | `@18 const/16 v4,8192`（`13 04 00 20`）；`@19 invoke-virtual {v3,v4}, Window->addFlags(I)V` | `WindowManager.LayoutParams.FLAG_SECURE`=0x2000=8192。整个 Activity window 一进入 onCreate 就标 secure：全窗截图/投屏都空（不只设置区）。这个是**最大范围的第二层** |
| `MainActivity.onCreate` `@20-23` | `@20 sget v3, Build$VERSION->SDK_INT`；`@21 const/16 v4,33`；`@22 if-lt`；`@23 invoke-static v0, Lyyds/ᛴᛴᛷᛸ->ᛵᛷᛶ(MainActivity)V`（其 `@1 Activity.setRecentsScreenshotEnabled(0)`） | API≥33 关最近任务里的任务截图；仅 SDK33+，不拦前台 screenshot |
| `Lyyds/ᛴᛸᛳᛵ.onShow(DialogInterface)` case3 `@35-45` | `case 3: window.addFlags(8192); decorView ... ᲁᲈᛳᛸ(...)` | Dialog 打开时给它的 Window 加 FLAG_SECURE。由 `Lyyds/ᛵᲇᛴᲇ.onClick @674 const/4 v3,3; @675 new Lyyds/ᛴᛸᛳᛵ(...); @676 setOnShowListener` 构造。其它构造点传 2/4 等 byte。 |

数值 8192（0x2000）全 dex 的 addFlags 只有 `MainActivity.onCreate@18-19` 和 `Lyyds/ᛴᛸᛳᛵ.onShow case3@13-14` 两处。`Lyyds/ᛴᛴᛷᛸ.ᛵᛷᛶ` 反编译实为 `p1.setRecentsScreenshotEnabled(0);`（`hr_decomp_related.out:3-7`）。`hr_scan_shot.out` 其余命中仅为 `Settings$Secure`/`SecureRandom` 等同名噪声。

### 3.1 不是隐藏：三个装饰 View

`Lyyds/ᛳᛲᲀᲁ`（数码雨）、`Lyyds/ᛸᲇᲁᛲ`（emoji）、`Lyyds/ᲇᲈᲀᛴ`（粒子）都只是 `View.onDraw` 里 `drawText` 的普通背景动画；它们是 `v2_39` 的 7 个 addView 子项之一，画在普通 window view hierarchy 里，没有 `setSecure`/`SurfaceControlViewHost` 调用（scan 无命中）。普通 View 的 onDraw 挡不住系统截图，它们不是截屏隐藏。真正隐藏是 `Lyyds/ᲀᲈᛸᛳ`。

---

## 4. 指令级 patch 建议（仅建议，未改 classes.dex）

文件偏移 = `code_off + 16 + 2×code_unit 地址`（已对原始字节核过）。改完 DEX 要重算 header：`SHA1` 写 offset 12–31（hash `b[32:]`）、`Adler32` 写 offset 8–11（`b[12:]`），否则 androguard 报 `ValueError: Wrong Adler32 checksum for DEX file!`。改后还需重打包/重签 APK（原签名失效）。

### A. 让整个替换块不生效（症状消失，原整页恢复普通 View）

`MainActivity.onCreate @795` 的 `const/16 v3, 31` 占 `fileoff 3530126 (0x35dd8e)` 4 字节 `13 03 1f 00`。改**立即数** `fileoff 3530128–3530129 (0x35dd90–0x35dd91)`：`1F 00` → `FF 7F`。

- 改后 `@795 const/16 v3,32767`，`@796 if-lt v1,v3,+076h` 对所有真实 SDK 恒 true → 跳 `@848`，`@797–@847` 全部跳过 → 不会 new `Lyyds/ᲀᲈᛸᛳ`，原 `v2_39` 仍留原 parent（等价于 SDK<31 路径）。`MainActivity.ᲈᛴᛱᲇ` 保持 0。
- 等价替代：`@796` 4 字节 `34 31 76 00`（fileoff 3530130）改 `29 00 76 00`（`goto/16 +0x76` 同目标 @848）。

### B. 只让这一层 SurfaceView 不 setSecure（保留其余功能）

`Lyyds/ᲀᲈᛸᛳ.<init> @6`，`fileoff 5761016 (0x57e7f8)`，6 字节：`6E 20 49 07 32 00`（`invoke-virtual {v2,v3}, SurfaceView->setSecure(Z)V`）→ 改成 3 个 NOP：`00 00 00 00 00 00`。

- 执行流会落到原 `@7` setZOrderOnTop(true)/@8 setClickable/@9 setFocusable，保持 SurfaceView 层和交互不变；只是该 surface 无 `SurfaceControl.SECURE`，截图/录屏就能重新采到整页。修改后 androguard 把 3 个 nop 折成 3 条指令，后续 index 右移 2（原 @7→列表 index 9），属预期。
- 切勿只把 `@5` 的 `12 13`（fileoff 5761014 0x57e7f6，`const/4 v3,1`）改 `12 03` 变 0：`v3` 只设一次并被 @6–9 四条共用，会把 `setZOrderOnTop`、`setClickable`、`setFocusable` 全变 false，SurfaceView 的 surface 不再置顶、页面大概率空白。要 setSecure(false) 又可留其它 flag，只能 NOP 单条 invoke（上法），不要动 @5。
- 只把 `ᲈᛵᲇᛶ` 首指令改 `return` **不行**：原 `v2_39` 已在 `ᛸᛲᛵᲁ @5–14` 被 parent.removeView 摘掉，会白屏。不要用。
- 验证：我另存 `hr_test_A.dex`（改 A 并重算 checksum）用 androguard 重读：`@795 -> const/16 v3,32767`，可解析；`hr_test_B.dex` 改 B 后 `<init>` 原 @6 变 3×`nop`，@7 位置的 `setZOrderOnTop` 仍在。原 classes.dex 哈希未变（`e446...9302`）。未上设备动态验证。

---

## 5. 引用 / 交叉引用（`hr_xrefs.out` 全 40 条摘要）

- `MainActivity.onCreate`：`@797`（sget 噪声）、`@814 new-instance`、`@819 invoke-direct <init>`、`@827 invoke-virtual ᛸᛲᛵᲁ`、`@829 iput-object`（字段 `ᲈᛴᛱᲇ`）。
- `MainActivity.onDestroy @1`：`iput-object null -> ᲈᛴᛱᲇ`（清字段）。
- 类内：`ᛵᲇᛵᲇ.run @3,5,7,9` 调 `ᲈᛵᲇᛶ`，`@9` 走 `ᛶᛴᛵᲁ→setContentView$lambda$0`；构造函数@1 写 `ᛲᛲᛸᲈ`；`onAttachedToWindow @3` 建 `ᛵᲇᛵᲇ(1)`；`onSizeChanged @3` 建 `(3)`；`ᛸᛲᛵᲁ @2/5/15/19` 的字段读写/清旧 host/post(0)；`onDetachedFromWindow@0→ᲇᛲᛲᛳ`；`ᲇᛲᛲᛳ @3→Lyyds/ᲀᲁᲇᲈ->ᲇᛲᛲᛳ @0 clearChildSurfacePackage` 及 `@4,@6,@9,@12` releases/置空；`ᲈᛵᲇᛶ @12,@14,@29,@32,@35,@90,@91`（字段读写）。
- 回调方：`Lyyds/ᲀᛱᲀ.ᲇᛲᛲᛳ(View,insets) @5 check-cast Lyyds/ᲀᲈᛸᛳ; @11 invoke-virtual MainActivity.ᲈᛵᲇᛶ(...)`；`Lyyds/ᲈᲈᲁᲀ.run @838 check-cast; @848 invoke MainActivity.ᲈᛵᲇᛶ`；`Lyyds/ᲇᛳᲁᛶ.ᲇᛲᛲᛳ @9 iget-object MainActivity.ᲈᛴᛱᲇ`（另一个读取者）。
- 完整列表以 `hr_xrefs.out`（40 行）为准。

## 6. 原始证据索引（本目录）

- `hr_dump_cls.out`：`Lyyds/ᲀᲈᛸᛳ` 的字段、全部 11 方法、逐条指令（第 38–270 行）→ 附录 A 原样收入。
- `hr_dump_main_oncreate.out`：`MainActivity.onCreate` 全 927 条反汇编；`hr_main_oncreate_decomp.txt`：DAD 伪码（行 14-17 flags；367 建 root；412-443 替换）。
- `hr_scan_terms.out`：全 dex setSecure/setZOrderOnTop/SurfaceControlViewHost 扫描（27 行）；`hr_scan_shot.out`：截屏相关 API 全量命中；`hr_decomp_related.out`：`setRecentsScreenshotEnabled`/Dialog onShow/clearChildSurfacePackage 的反编译。
- `hr_patch_offsets.py`/`hr_patch_offsets2.py`/`hr_patch_ctor.py`/`hr_patch_verify.py`：偏移与 patched-copy 复算。
- 证据边界：纯静态 androguard/DAD 反汇编；无设备实机验证。

---

## 附录 A：Lyyds/ᲀᲈᛸᛳ 完整方法表与反汇编（hr_dump_cls.out:38-270 原样）

```text
CLASS Lyyds/ᲀᲈᛸᛳ; super= Landroid/view/SurfaceView; ifaces= []
source= 
fields:
   ᛸᛳᛱᛷ I 4121
   ᛲᛲᛸᲈ Landroid/view/SurfaceControlViewHost; 1
   ᛴᛱᛲᛵ Landroid/view/ViewGroup; 1
   ᲁᲈᲁᛶ Landroid/view/SurfaceControlViewHost$SurfacePackage; 1
==================== <init>(Landroid/content/Context;)V access 0x10001 code_off 5760972
regs 4 ins 2 outs 4 insns 27
   0 const-wide                 | v0, -920583834963968
   1 invoke-static              | v0, v1, Lyyds/ᲁᛱᛶᛷ;->ᛸᛳᛶᲁ(J)Ljava/lang/String;
   2 const/4                    | v0, 0
   3 const/4                    | v1, 0
   4 invoke-direct              | v2, v3, v0, v1, Landroid/view/SurfaceView;-><init>(Landroid/content/Context; Landroid/util/AttributeSet; I)V
   5 const/4                    | v3, 1
   6 invoke-virtual             | v2, v3, Landroid/view/SurfaceView;->setSecure(Z)V
   7 invoke-virtual             | v2, v3, Landroid/view/SurfaceView;->setZOrderOnTop(Z)V
   8 invoke-virtual             | v2, v3, Landroid/view/View;->setClickable(Z)V
   9 invoke-virtual             | v2, v3, Landroid/view/View;->setFocusable(Z)V
  10 return-void                | 
==================== setContentView$lambda$0(Lyyds/ᲀᲈᛸᛳ;)V access 0x1a code_off 5761044
regs 1 ins 1 outs 1 insns 4
   0 invoke-virtual             | v0, Lyyds/ᲀᲈᛸᛳ;->ᲈᛵᲇᛶ()V
   1 return-void                | 
==================== ᛶᛴᛵᲁ(Lyyds/ᲀᲈᛸᛳ;)V access 0x1009 code_off 5761068
regs 1 ins 1 outs 1 insns 4
   0 invoke-static              | v0, Lyyds/ᲀᲈᛸᛳ;->setContentView$lambda$0(Lyyds/ᲀᲈᛸᛳ;)V
   1 return-void                | 
==================== onAttachedToWindow()V access 0x11 code_off 5761092
regs 3 ins 1 outs 3 insns 13
   0 invoke-super               | v2, Landroid/view/SurfaceView;->onAttachedToWindow()V
   1 new-instance               | v0, Lyyds/ᛵᲇᛵᲇ;
   2 const/4                    | v1, 1
   3 invoke-direct              | v0, v2, v1, Lyyds/ᛵᲇᛵᲇ;-><init>(Lyyds/ᲀᲈᛸᛳ; B)V
   4 invoke-virtual             | v2, v0, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
   5 return-void                | 
==================== onDetachedFromWindow()V access 0x11 code_off 5761136
regs 1 ins 1 outs 1 insns 7
   0 invoke-virtual             | v0, Lyyds/ᲀᲈᛸᛳ;->ᲇᛲᛲᛳ()V
   1 invoke-super               | v0, Landroid/view/SurfaceView;->onDetachedFromWindow()V
   2 return-void                | 
==================== onMeasure(I I)V access 0x11 code_off 5761168
regs 5 ins 3 outs 3 insns 31
   0 iget-object                | v0, v2, Lyyds/ᲀᲈᛸᛳ;->ᛴᛱᛲᛵ Landroid/view/ViewGroup;
   1 if-nez                     | v0, +006h
   2 invoke-super               | v2, v3, v4, Landroid/view/SurfaceView;->onMeasure(I I)V
   3 return-void                | 
   4 invoke-virtual             | v0, v3, v4, Landroid/view/View;->measure(I I)V
   5 invoke-virtual             | v0, Landroid/view/View;->getMeasuredWidth()I
   6 move-result                | v1
   7 invoke-static              | v1, v3, Landroid/view/View;->resolveSize(I I)I
   8 move-result                | v3
   9 invoke-virtual             | v0, Landroid/view/View;->getMeasuredHeight()I
  10 move-result                | v0
  11 invoke-static              | v0, v4, Landroid/view/View;->resolveSize(I I)I
  12 move-result                | v4
  13 invoke-virtual             | v2, v3, v4, Landroid/view/View;->setMeasuredDimension(I I)V
  14 return-void                | 
==================== onSizeChanged(I I I I)V access 0x11 code_off 5761248
regs 5 ins 5 outs 5 insns 13
   0 invoke-super               | v0, v1, v2, v3, v4, Landroid/view/View;->onSizeChanged(I I I I)V
   1 new-instance               | v1, Lyyds/ᛵᲇᛵᲇ;
   2 const/4                    | v2, 3
   3 invoke-direct              | v1, v0, v2, Lyyds/ᛵᲇᛵᲇ;-><init>(Lyyds/ᲀᲈᛸᛳ; B)V
   4 invoke-virtual             | v0, v1, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
   5 return-void                | 
==================== onTouchEvent(Landroid/view/MotionEvent;)Z access 0x11 code_off 5761292
regs 4 ins 2 outs 2 insns 30
   0 const-wide                 | v0, -920618194702336
   1 invoke-static              | v0, v1, Lyyds/ᲁᛱᛶᛷ;->ᛸᛳᛶᲁ(J)Ljava/lang/String;
   2 iget-object                | v2, v2, Lyyds/ᲀᲈᛸᛳ;->ᛴᛱᛲᛵ Landroid/view/ViewGroup;
   3 const/4                    | v0, 1
   4 if-eqz                     | v2, +012h
   5 invoke-static              | v3, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;
   6 move-result-object         | v3
   7 invoke-virtual             | v2, v3, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z
   8 invoke-virtual             | v3, Landroid/view/MotionEvent;->recycle()V
   9 return                     | v0
  10 move-exception             | v2
  11 invoke-virtual             | v3, Landroid/view/MotionEvent;->recycle()V
  12 throw                      | v2
  13 return                     | v0
==================== ᛸᛲᛵᲁ(Landroid/view/ViewGroup;)V access 0x11 code_off 5761380
regs 4 ins 2 outs 3 insns 48
   0 const-wide                 | v0, -920643964506112
   1 invoke-static              | v0, v1, Lyyds/ᲁᛱᛶᛷ;->ᛸᛳᛶᲁ(J)Ljava/lang/String;
   2 iget-object                | v0, v2, Lyyds/ᲀᲈᛸᛳ;->ᛴᛱᛲᛵ Landroid/view/ViewGroup;
   3 if-ne                      | v0, v3, +003h
   4 return-void                | 
   5 invoke-virtual             | v2, Lyyds/ᲀᲈᛸᛳ;->ᲇᛲᛲᛳ()V
   6 invoke-virtual             | v3, Landroid/view/View;->getParent()Landroid/view/ViewParent;
   7 move-result-object         | v0
   8 instance-of                | v1, v0, Landroid/view/ViewGroup;
   9 if-eqz                     | v1, +005h
  10 check-cast                 | v0, Landroid/view/ViewGroup;
  11 goto                       | +2h
  12 const/4                    | v0, 0
  13 if-eqz                     | v0, +005h
  14 invoke-virtual             | v0, v3, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V
  15 iput-object                | v3, v2, Lyyds/ᲀᲈᛸᛳ;->ᛴᛱᛲᛵ Landroid/view/ViewGroup;
  16 invoke-virtual             | v2, Landroid/view/View;->requestLayout()V
  17 new-instance               | v3, Lyyds/ᛵᲇᛵᲇ;
  18 const/4                    | v0, 0
  19 invoke-direct              | v3, v2, v0, Lyyds/ᛵᲇᛵᲇ;-><init>(Lyyds/ᲀᲈᛸᛳ; B)V
  20 invoke-virtual             | v2, v3, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
  21 return-void                | 
==================== ᲇᛲᛲᛳ()V access 0x11 code_off 5761492
regs 3 ins 1 outs 1 insns 29
   0 sget                       | v0, Landroid/os/Build$VERSION;->SDK_INT I
   1 const/16                   | v1, 31
   2 if-lt                      | v0, v1, +005h
   3 invoke-static              | v2, Lyyds/ᲀᲁᲇᲈ;->ᲇᛲᛲᛳ(Lyyds/ᲀᲈᛸᛳ;)V
   4 iget-object                | v0, v2, Lyyds/ᲀᲈᛸᛳ;->ᲁᲈᲁᛶ Landroid/view/SurfaceControlViewHost$SurfacePackage;
   5 const/4                    | v1, 0
   6 iput-object                | v1, v2, Lyyds/ᲀᲈᛸᛳ;->ᲁᲈᲁᛶ Landroid/view/SurfaceControlViewHost$SurfacePackage;
   7 if-eqz                     | v0, +005h
   8 invoke-virtual             | v0, Landroid/view/SurfaceControlViewHost$SurfacePackage;->release()V
   9 iget-object                | v0, v2, Lyyds/ᲀᲈᛸᛳ;->ᛲᛲᛸᲈ Landroid/view/SurfaceControlViewHost;
  10 if-eqz                     | v0, +005h
  11 invoke-virtual             | v0, Landroid/view/SurfaceControlViewHost;->release()V
  12 iput-object                | v1, v2, Lyyds/ᲀᲈᛸᛳ;->ᛲᛲᛸᲈ Landroid/view/SurfaceControlViewHost;
  13 return-void                | 
==================== ᲈᛵᲇᛶ()V access 0x11 code_off 5761592
regs 7 ins 1 outs 4 insns 214
   0 sget                       | v0, Landroid/os/Build$VERSION;->SDK_INT I
   1 const/16                   | v1, 31
   2 if-lt                      | v0, v1, +0d1h
   3 invoke-virtual             | v6, Landroid/view/View;->isAttachedToWindow()Z
   4 move-result                | v0
   5 if-eqz                     | v0, +0cbh
   6 invoke-virtual             | v6, Landroid/view/View;->getWidth()I
   7 move-result                | v0
   8 if-lez                     | v0, +0c5h
   9 invoke-virtual             | v6, Landroid/view/View;->getHeight()I
  10 move-result                | v0
  11 if-lez                     | v0, +0bfh
  12 iget-object                | v0, v6, Lyyds/ᲀᲈᛸᛳ;->ᛴᛱᛲᛵ Landroid/view/ViewGroup;
  13 if-eqz                     | v0, +0bbh
  14 iget-object                | v1, v6, Lyyds/ᲀᲈᛸᛳ;->ᛲᛲᛸᲈ Landroid/view/SurfaceControlViewHost;
  15 if-eqz                     | v1, +036h
  16 invoke-virtual             | v6, Landroid/view/View;->getWidth()I
  17 move-result                | v0
  18 invoke-virtual             | v6, Landroid/view/View;->getHeight()I
  19 move-result                | v2
  20 invoke-virtual             | v1, v0, v2, Landroid/view/SurfaceControlViewHost;->relayout(I I)V
  21 sget-object                | v0, Lyyds/ᛲᛱᛴᲀ;->ᛶᛴᛵᲁ Lyyds/ᛲᛱᛴᲀ;
  22 goto                       | +8h
  23 move-exception             | v0
  24 new-instance               | v1, Lyyds/ᛴᲇᛴᛶ;
  25 invoke-direct              | v1, v0, Lyyds/ᛴᲇᛴᛶ;-><init>(Ljava/lang/Throwable;)V
  26 move-object                | v0, v1
  27 instance-of                | v0, v0, Lyyds/ᛴᲇᛴᛶ;
  28 if-eqz                     | v0, +00fh
  29 invoke-virtual             | v6, Lyyds/ᲀᲈᛸᛳ;->ᲇᛲᛲᛳ()V
  30 new-instance               | v0, Lyyds/ᛵᲇᛵᲇ;
  31 const/4                    | v1, 2
  32 invoke-direct              | v0, v6, v1, Lyyds/ᛵᲇᛵᲇ;-><init>(Lyyds/ᲀᲈᛸᛳ; B)V
  33 invoke-virtual             | v6, v0, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
  34 return-void                | 
  35 iget-object                | v6, v6, Lyyds/ᲀᲈᛸᛳ;->ᲁᲈᲁᛶ Landroid/view/SurfaceControlViewHost$SurfacePackage;
  36 if-eqz                     | v6, +08dh
  37 sget-object                | v0, Lyyds/ᛲᛲᛸᛴ;->ᛶᛴᛵᲁ Lyyds/ᛲᛲᛸᛴ;
  38 invoke-virtual             | v0, Ljava/lang/Object;->getClass()Ljava/lang/Class;
  39 invoke-static              | v6, Lyyds/ᛲᛲᛸᛴ;->ᲁᛱᲇᛳ(Landroid/view/SurfaceControlViewHost$SurfacePackage;)Z
  40 goto/16                    | +083h
  41 invoke-virtual             | v6, Landroid/view/View;->getDisplay()Landroid/view/Display;
  42 move-result-object         | v1
  43 if-eqz                     | v1, +07dh
  44 invoke-virtual             | v6, Landroid/view/SurfaceView;->getHostToken()Landroid/os/IBinder;
  45 move-result-object         | v2
  46 goto                       | +8h
  47 move-exception             | v2
  48 new-instance               | v3, Lyyds/ᛴᲇᛴᛶ;
  49 invoke-direct              | v3, v2, Lyyds/ᛴᲇᛴᛶ;-><init>(Ljava/lang/Throwable;)V
  50 move-object                | v2, v3
  51 instance-of                | v3, v2, Lyyds/ᛴᲇᛴᛶ;
  52 const/4                    | v4, 0
  53 if-eqz                     | v3, +003h
  54 move-object                | v2, v4
  55 check-cast                 | v2, Landroid/os/IBinder;
  56 if-eqz                     | v2, +067h
  57 new-instance               | v3, Landroid/view/SurfaceControlViewHost;
  58 invoke-virtual             | v6, Landroid/view/View;->getContext()Landroid/content/Context;
  59 move-result-object         | v5
  60 invoke-direct              | v3, v5, v1, v2, Landroid/view/SurfaceControlViewHost;-><init>(Landroid/content/Context; Landroid/view/Display; Landroid/os/IBinder;)V
  61 goto                       | +7h
  62 move-exception             | v1
  63 new-instance               | v3, Lyyds/ᛴᲇᛴᛶ;
  64 invoke-direct              | v3, v1, Lyyds/ᛴᲇᛴᛶ;-><init>(Ljava/lang/Throwable;)V
  65 instance-of                | v1, v3, Lyyds/ᛴᲇᛴᛶ;
  66 if-eqz                     | v1, +003h
  67 move-object                | v3, v4
  68 check-cast                 | v3, Landroid/view/SurfaceControlViewHost;
  69 if-eqz                     | v3, +04eh
  70 invoke-virtual             | v6, Landroid/view/View;->getWidth()I
  71 move-result                | v1
  72 invoke-virtual             | v6, Landroid/view/View;->getHeight()I
  73 move-result                | v2
  74 invoke-virtual             | v3, v0, v1, v2, Landroid/view/SurfaceControlViewHost;->setView(Landroid/view/View; I I)V
  75 invoke-virtual             | v3, Landroid/view/SurfaceControlViewHost;->getSurfacePackage()Landroid/view/SurfaceControlViewHost$SurfacePackage;
  76 move-result-object         | v0
  77 goto                       | +8h
  78 move-exception             | v0
  79 new-instance               | v1, Lyyds/ᛴᲇᛴᛶ;
  80 invoke-direct              | v1, v0, Lyyds/ᛴᲇᛴᛶ;-><init>(Ljava/lang/Throwable;)V
  81 move-object                | v0, v1
  82 instance-of                | v1, v0, Lyyds/ᛴᲇᛴᛶ;
  83 if-nez                     | v1, +003h
  84 move-object                | v4, v0
  85 check-cast                 | v4, Landroid/view/SurfaceControlViewHost$SurfacePackage;
  86 if-nez                     | v4, +006h
  87 invoke-virtual             | v3, Landroid/view/SurfaceControlViewHost;->release()V
  88 return-void                | 
  89 invoke-virtual             | v6, v4, Landroid/view/SurfaceView;->setChildSurfacePackage(Landroid/view/SurfaceControlViewHost$SurfacePackage;)V
  90 iput-object                | v3, v6, Lyyds/ᲀᲈᛸᛳ;->ᛲᛲᛸᲈ Landroid/view/SurfaceControlViewHost;
  91 iput-object                | v4, v6, Lyyds/ᲀᲈᛸᛳ;->ᲁᲈᲁᛶ Landroid/view/SurfaceControlViewHost$SurfacePackage;
  92 sget-object                | v6, Lyyds/ᛲᛲᛸᛴ;->ᛶᛴᛵᲁ Lyyds/ᛲᛲᛸᛴ;
  93 invoke-virtual             | v6, Ljava/lang/Object;->getClass()Ljava/lang/Class;
  94 invoke-static              | v4, Lyyds/ᛲᛲᛸᛴ;->ᲁᛱᲇᛳ(Landroid/view/SurfaceControlViewHost$SurfacePackage;)Z
  95 move-result                | v6
  96 invoke-static              | v6, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
  97 move-result-object         | v6
  98 goto                       | +8h
  99 move-exception             | v6
 100 new-instance               | v0, Lyyds/ᛴᲇᛴᛶ;
 101 invoke-direct              | v0, v6, Lyyds/ᛴᲇᛴᛶ;-><init>(Ljava/lang/Throwable;)V
 102 move-object                | v6, v0
 103 invoke-static              | v6, Lyyds/ᲈᲈᲇᛲ;->ᛶᛴᛵᲁ(Ljava/lang/Object;)Ljava/lang/Throwable;
 104 move-result-object         | v6
 105 if-eqz                     | v6, +008h
 106 invoke-virtual             | v4, Landroid/view/SurfaceControlViewHost$SurfacePackage;->release()V
 107 invoke-virtual             | v3, Landroid/view/SurfaceControlViewHost;->release()V
 108 return-void                | 
```

