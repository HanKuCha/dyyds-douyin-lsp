# 03 水印（「把抖音 id 铺满设置页面」）—— 未坐实

- 对象：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\classes.dex`
- classes.dex SHA-256：`e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`
- 2026-12-25；只读分析，未改原文件。以下 `@N` 是 androguard `get_bc().get_instructions()` 的 0-based 指令序号（不是字节偏移）。

## 0. 结论

**未坐实**：遍历完 onDraw/draw/drawText、TextView.setText/setTextSize、getCurUserId/getUid/getSecUid/getNickname/getUniqueId 以及「水印/防截图」字串后，没有找到任何把当前登录用户 ID 铺满设置页/全屏的绘制实现（无 UID→Canvas、无 UID→重复文本、无 UID→超大字号）。

唯一把 getCurUserId() 的返回值直接写进 UI 文本的代码在 `Lyyds/ᛴᛳᛳᛵ->ᲇᛴᲈᲈ(Context)V`：把 `"模块设置-"` 拼上当前用户 ID，放进 `ᛱᛷᲇᛸ.ᛱᛸᛷᛸ`（CharSequence，对话框构建器字段）后弹 Dialog。它只出现一次，不循环、不经 Canvas、无放大铺满逻辑，不是所求「铺满整页」水印；如果用户看到的其实是「模块设置-<UID>」标题，这才是相关点（见 §1）。

## 1. 唯一候选：设置对话框「模块设置-<UID>」

- 方法：`Lyyds/ᛴᛳᛳᛵ;->ᲇᛴᲈᲈ(Landroid/content/Context;)V`（staticmethod；`source/sources/yyds/ᛴᛳᛳᛵ.java:1944` 起，`@0–@1141`，1142 条指令）。
- androguard 指令（`subnotes/_wm_callctx.txt` 的 1098 块）：
  - `@1095 const-wide v10, -308559585218560` → `@1096 invoke-static ...ᛸᛳᛶᲁ(J)String` → `@1097 move-result-object v10`，解得字符串 `'模块设置-'`（`decoded_calls.txt`：`ᛴᛳᛳᛵ->ᲇᛴᲈᲈ@1096 :: '模块设置-'`）。
  - `@1098 invoke-static {} Lyyds/ᛵᛸᛶᛳ;->ᲁᛱᲇᛳ()Ljava/lang/String;` → `@1099 move-result-object v11`。
  - `@1100 invoke-virtual {v10, v11} String.concat(String)String` → `@1101 move-result-object v10`（结果 `"模块设置-" + getCurUserId()`）。
  - `@1102 invoke-static {v2} Lyyds/ᛱᛷᲇᛸ;->ᲁᛳᛵᲀ(Context)Lyyds/ᛱᛷᲇᛸ;` → `@1103 move-result-object v11`。
  - `@1104 iput v3 -> ᛱᛴᲀᲁ.ᲈᛴᛱᲇ I`；`@1105 iput-object v10 -> ᛱᛷᲇᛸ.ᛱᛸᛷᛸ Ljava/lang/CharSequence;`；`@1106 invoke-virtual {v11} ᛱᛷᲇᛸ.ᛶᛷᛷᛶ()V`（设置完立刻 rebuild/show）。
- 对应 jadx：`source/sources/yyds/ᛴᛳᛳᛵ.java:2413-2417`
  ```java
  String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308559585218560L).concat(ᛵᛸᛶᛳ.ᲁᛱᲇᛳ());
  ᛱᛷᲇᛸ r11 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(topActivity);
  r11.ᲈᛴᛱᲇ = i2;
  r11.ᛱᛸᛷᛸ = strConcat;
  r11.ᛶᛷᛷᛶ();
  ```
  `ᛱᛷᲇᛸ.ᛱᛸᛷᛸ` 在 `source/sources/yyds/ᛱᛷᲇᛸ.java:10` 声明为 `public CharSequence ᛱᛸᛷᛸ;`，类 `ᛱᛷᲇᛸ extends ᛱᛴᲀᲁ`（Dialog 构建器）。随后 `@1111–@1113` 才给 `r11.ᲇᲀᛴᛸ` 挂操作回调；这说明该字串只进普通对话框字段，不是自绘 View。
- `getCurUserId()` 来源：`Lyyds/ᛵᛸᛶᛳ;->ᲁᛱᲇᛳ()Ljava/lang/String;`（`ᛵᛸᛶᛳ.java:1378` 起）。它是静态取当前登录用户 ID 的封装：经反射调 `AccountProxyService` 的 `userService` 的 `getCurUserId`（`ᛵᛸᛶᛳ.ᲁᛱᲇᛳ@34 :: 'getCurUserId'`）；拿不到时值为 `"0"`。方法 `ᲇᛴᲈᲈ` 开头 `@5` 也调它并与 `"0"` 比较（`@5–@10 String.equals`；未登录分支），进入 `@1098` 时已是正常登录状态。
- 条件：只有走 `Lyyds/ᛴᛳᛳᛵ.ᲇᛴᲈᲈ(Context)` 这条设置对话框路径才构造该字串（另两处 getCurUserId 只是同一方法的登录判断 @5；`ᛴᛳᛳᛵ` 方法内共 2 次 xref）。未发现从该字段再到 `TextView`/`Canvas` 的文本放大或重复绘制。
- 若要破坏这个候选（不是已坐实的全屏水印）：最小语义 patch 点是 `ᛴᛳᛳᛵ.ᲇᛴᲈᲈ` 的 `@1098` 处——把 `invoke-static … ᲁᛱᲇᛳ()` 之后返回的 `v11` 改为 `const-string v11, ""`（或让 `@1100` 的 concat 结果只保留 `'模块设置-'`），再 `@1105 iput-object` 前生效；不要改 `ᛵᛸᛶᛳ.ᲁᛱᲇᛳ()` 本体（会影响登录判断和全部设置逻辑）。若要在 smali 里最小改：`@1098` 的 `invoke-static {}` 换 `const-string v11, ""`，并处理同处指令对齐/NOP，保留 `@1100 – @1105` 原样。
- 判定为「候选而非水印」的原因：无 `repeat`/循环、无 `drawText`、无 `TextView.setTextSize` 放大；字段是普通 CharSequence 对话框文案，显示一次。

## 2. 已排除（关键证据）

- 全 `decoded_strings.txt` 搜 `水印`：仅 `'评论区水印'`（另 `watermark=0` 是视频 URL 参数）。`decoded_calls.txt`：唯一 `COMMENT_WATERMARK`/`getCommentWatermark`/`评论区水印` 三元组在 `Lyyds/ᛴᲈᛵᛷ.<clinit>@7544–7555`（设置项描述表，int 543），除 `<clinit>` 自身与 `ᛶᛴᛵᲁ@1631–1632` 外无调用，不是渲染路径。
- onDraw 全量：23 个 onDraw（`subnotes/_wm_ondraw_list.txt`）；只有 3 个 onDraw 含 `Canvas.drawText`：`Lyyds/ᛳᛲᲀᲁ->onDraw@97`（数码雨：字符集是 `'0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZアイウエオ…'`，按 `cCharValue` 画单字符，与 UID 无关）、`Lyyds/ᛸᲇᲁᛲ->onDraw@64`、`Lyyds/ᲇᲈᲀᛴ->onDraw@132/190/194`。其余 onDraw 全是形状/背景，不画字。全 source 直接 `canvas.drawText` 仅 6 个文件：上述 3 个 + Canvas 代理 `ᛶᛷᛶᛳ`（18 个转发方法）+ TextPaint helper `ᲀᛶᛵᲀ.java:78`、`ᲈᛷᛲᛷ.java:31`（ReplacementSpan，不接 UID）。
- draw(Canvas)/dispatchDraw 的其它 View 子类也无 drawText/UID 路径；`ᛶᛷᛶᛳ` 只是 Canvas 包装转发类。
- 全 source `setTextSize` 78 次 / 34 文件，多为 8–22px 常量；无按 UID 长度/屏幕宽度设字号的代码。`_wm_settext.txt` 226 个含 `TextView.setText` 的方法也逐条无 getCurUserId 值来源（最高：`ᲇᛴᛸᲇ->ᲇᛸᛵᛶ 21`、`ᲀᛲᛳᲁ->run 13`、`ᛵᲇᛴᲇ->onClick 13`、`ᛴᛳᛲᛶ.<init> 11`、`ᛸᲀᛱᛳ->ᛸᛳᛱᛷ 11`）；无一个 setText 参数来自 getCurUserId。
- `getCurUserId` 全 DEX 20 个 xref（`subnotes/_wm_callctx.txt`）：除 §1 的 @1098 外，全是 `equals("0")`/过滤/比较/日志/本地值（`ᛳᛷᲁᲈ@2`、`ᛳᲈᲁᛲ@430`、`ᛴᲀᛷᲀ@236`、`ᛴᲀᲈᲀ@99`、`ᛴᲁᛱᛳ@132`、`ᛵᛷᛳᛵ@2/@37`、`ᛵᛸᛶᛳ` 内部 7 处、`ᛵᲇᛱᲀ@243`、`ᛶᛲᲈᲈ@52`、`ᛸᛳᛳ@236`、`ᲁᛱᲀᲈ@295`、`ᲇᛸᲲᲁ@49`、`ᲈᛶᛱᛳ@784`），无 Text/Canvas 流；该 onClick 方法是 WeakHashMap<TextView,ᛲᛸᛳᛱ> 的数值刷新，不是 UID 文案。
- `getSecUid`/`getNickname` 只在通用反射工具 `Lyyds/ᛵᛸᛶᛳ->ᲀᲈᛳᲁ(Object,String)ArrayList`（@130/@171/@220/@285）和 `ᲈᛵᲇᛶ`（@672/@736）等字段抽取中出现，无 UI。`getUniqueId` 全 DEX 唯一是 `android.view.accessibility.AccessibilityNodeInfo.getUniqueId`（`ᛵᲇᛱᲀ.java`），与用户无关；`uniqueId` 只是 `ᛱᛴᛱᛱ` 数据类 JSON key（`ᛱᛴᛱᛱ.java:9`）。`getUid` 同样仅在 `ᛵᛸᛶᛳ.ᲇᛲᛲᛳ@2`/`ᲀᲈᛳᲁ@65` 反射字符串里。
- 资源：全 apktool_out 的 XML/strings 无「水印/防截屏」设置文案，唯一是 `res/layout/dialog_setting_layout.xml:14` 的空态提示「试试更短的关键词，比如“水印”“导航”」；`view_ext_watermark_tag` 只在 `res/values/public.xml:2551` 与 `res/values/ids.xml:1574` 出现、零引用。无 `WindowManager.addView`（全 DEX 0 命中）；无 `String.repeat`；`libnative.so` 无 water/水印 字面。
- 「全屏覆盖」相关 `SurfaceView.setSecure(true)`（`Lyyds/ᲀᲈᛸᛳ.<init>@6`）和 `MainActivity.onCreate@18-19` FLAG_SECURE 属 01/02 两个 subnote 的防截屏问题，不画任何文字，别混同。

## 3. 未决点

- 本 dex 内**不存在**满足描述的 UID 水印绘制实现，无类/方法/指令索引可报；若某版本真出现「抖音 id 铺满设置页」，更可能是宿主/系统层、另一 dex/so 或旧版本，当前包证不到。
- 可复核入口：`subnotes/_wm_loops.txt`（93 个 setText+循环候选，最高 `ᛶᲀᛱᛴ->ᛲᛲᛸᲈ 764` 等，已抽查为文本解析）、`_wm_callctx.txt`、`_wm_settext.txt`、`_wm_ondraw_list.txt`。本次未改 `classes.dex` 等原文件。
