# 04 · 使用前承诺门禁（privacy_agreement）全链路

分析对象：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\classes.dex`（text 原样，只读，不改）。
下标约定：`iN` 是方法内 Dalvik 指令 index（0 起始、androguard 顺序，不是字节偏移）；`gate_annot.txt` 同时给了 `地址 = code_off + 2×i`。反汇编依据：`gate_annot.txt`（328 条逐条）、`decoded_strings.txt`、`decoded_calls.txt`、`dump_gate_annot.py`、`dump_cancelcls*.py`。

## 0. 身份

```
Lyyds/ᲈᛳᛷᛷ;->ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity; Landroid/content/SharedPreferences; Ljava/lang/Boolean;)V
access=public static   code_off=0x601e74   insns_size=757 code units（1514 bytes）  328 条  19 registers
smali: apktool_out/smali/yyds/ᲈᛳᛷᛷ.smali:2437
```

返回值 `V`。**调用者不读任何返回值**：它只负责弹窗/记日志/提前 return，没有“通过/失败”的 boolean 输出。

## 1. 谁调用它（全 DEX xref 仅 2 条直接调用）

1. **正常自动入口**：`Lyyds/ᲈᲈᲁᲀ->run()V @872`。`run()V` 读本对象 byte 字段 `ᛴᛱᛲᛵ`，在 i8 做 packed-switch（26 个 case）：**case 13 → block i850–873**，该块 i872 调 `ᛶᲈᛸ(..., Boolean.FALSE)`。case 14 → i835 是另一条逻辑（`Lyyds/ᲀᲈᛸᛳ`），**不是本门禁**。case13 的 `ᲈᲈᲁᲀ` 构造点（全 Dex 只这 3 处，均 const/16 13 → `runOnUiThread`）：
   - `com.ss.android.ugc.awemes.MainActivity.onStart` i10–13
   - `io.github.libxposed.service.XposedProvider.call` i63–66
   - `Lyyds/ᛷᛳᛲᛴ->ᛶᛴᛵᲁ(MainApp)V` i43–46（Xposed service 连接/换绑时遍历 `MainApp.ᛲᛲᛸᲈ` 里的 MainActivity）
   - 关键：**`MainActivity.onCreate` i844–847 的 const/16 是 14 → i835，不是本 gate**（07 写的主入口是对错表）。
2. **隐藏重入口**：`Lyyds/ᛴᲀᲈᲀ->onLongClick(View)Z @122` → 传 `Boolean.TRUE`（`MainActivity.onCreate` 把该 listener 绑定在文字“模块概览”的 TextView）。长按可重置 `privacy_agreement` 再走一遍。

`ᲈᲈᲁᲀ.run` block i850–873 的守卫：i855 `MainActivity.isFinishing`、i858 `isDestroyed` 任一 true 就跳过；i861 把 `MainActivity.ᛱᛸᛷᛸ` 置为 `ᛶᛵᲀᛱ` 对象后调 `MainActivity.ᛱᛸᛷᛸ()`；i863 `if-eqz`（该单例的 `ᛲᛲᛸᲈ` 为 null 时跳过）；i867 取 `service.ᛴᛱᛲᛵ("xy")`（SharedPreferences）；i871 置 Boolean.FALSE；i872 才进 gate。因此没有 service / Activity 正在结束会自然跳过，不产生 gate 调用。

## 2. 三个参数语义

- `p0` = v16→v3：**MainActivity**（`com.ss.android.ugc.awemes.MainActivity` 实例）。用于 `Context.getPackageName()`、`getPackageManager().getPackageInfo(...)`、`LayoutInflater.from`、`getResources`、`getSystemService(WindowManager)`、`MainActivity.ᛶᛱᛳᛸ(String,Throwable)` 日志。不用于带包的授权判断，只是当前 Activity 的 Context。
- `p1` = v17→v6：**SharedPreferences**。来自 `Lyyds/ᛶᛵᲀᛱ->ᛴᛱᛲᛵ("xy")`：`Lyyds/ᛶᛵᲀᛱ` 是缓存类，内部 `HashMap`→ lambda `Lyyds/ᛶᲈᛲᛴ`→Xposed 的 remote prefs（全 Dex 唯一真正的 `XposedModule.getRemotePreferences` 调用在 `Lyyds/ᛶᲇᲁᲇ->ᲈᛵᲇᛶ@363`，名字固定 `"xy"`）。全部门禁 key 都在这一份 remote sp：`disabled`、`privacy_agreement`、`privacy_agreement_time`。
- `p2` = v18→v2：**Boolean（可为 null）**。i20 是 `Boolean.TRUE.equals(p2)`（不是 p2.booleanValue 直接拆箱）：**TRUE = 长按“模块概览”强制重入口**（先清已同意标记），**FALSE/null = 正常自动入口**。源码注释没有，语义由两处 caller 的实参 + 分支产物给出。

## 3. 状态机（i0 → i327 的全部有效分支）

```
i0–17   if (sp.contains("disabled")) {                 // 优先级最高
            MainActivity.ᛶᛱᛳᛸ("disabled", null);    // i15 日志
            Lyyds/ᲈᛳᛷᛷ->ᛲᲀᛳᛶ(p0);                 // i16：系统“卸载本模块”Intent
            return-void;                              // i17：不弹同意框、不进签名检查 = 阻断
        }
i18–29  if (Boolean.TRUE.equals(p2))                   // i20
            sp.edit().remove("privacy_agreement").apply(); // i23–29；只删这一个 key！
i30–63  if (sp.contains("privacy_agreement")) {          // i33；v0=contains
            MainActivity.ᛶᛱᛳᛸ("privacy_agreement", null); // i37–40 日志
            long t = sp.getLong("privacy_agreement_time", 0); // i41–47
            if (Math.abs(System.currentTimeMillis() - t) <= 2592000000L) // i49–54: 30 天
                return-void;                        // i63 → 已同意未过期：直通（不弹窗）
            sp.edit().remove("privacy_agreement").apply(); // i55–61；只删这一个 key
        }                                            // 否则（无记录 / 过期）落到 i64
i64–131  【try】自检（见 §4）
i132–174  【catch-all】异常 → 取空串的 MD5 → equals 失败 → i169 v0=0 → i175 弹窗
i169     if (equalsResult == true) → i170–174 记“模块签名不匹配，已停止初始化” → return-void（阻断）
         if (equalsResult == false) → i175 → 弹窗（见 §5）
i175–316 创建 / 展示 45 秒倒计时 + 手输承诺的不可取消 AlertDialog
i317–327 缺 view 的 IllegalArgumentException("Missing required view with ID: "+name) 栈
```

细节与坑：

- **30 天阈值**：`2592000000L = 30×24×3600×1000`，比较是 `if-lez`（`abs(now - t) <= 阈值` 才 return）。`t=0` 的缺省值 + 有 agreement 无 time 会算超期，删 agreement 后重弹。未来时间也因 `Math.abs` 视作有效。
- **`Boolean.TRUE` 分支实际只 remove `privacy_agreement` 一次**（i23–29），**没有 remove `privacy_agreement_time`**；超时分支也只 remove `privacy_agreement` 一次（i55–61），**没有删 time**。07 说“两个都 remove”是错的。结果是对之后的无害：`contains("privacy_agreement")` 已 false，不会再读 time；下次同意会覆盖 time。
- 全 Dex 找不到 `SharedPreferences$Editor->putLong`；`putBoolean` 只见 1 处无关的 `Lyyds/ᛲᲀᛴᛷ.onCheckedChanged@21`（不涉这些 key）。这两 key 的所有 string 引用也只在 gate 的 i33/i37/i42/i58 与上面分支。**DEX 里没有给 `privacy_agreement` / `privacy_agreement_time` 的写入点**→ 写入只能在 `ᲇᛴᲁᛸ.onClick` 的 native 实现中（经构造器拿到的 p1 引用）→ 见 §5。
- `disabled` 的写入点在 DEX 也找不到（全串引用只有 i5 `contains` 与 i12 日志），只能来自 Xposed remote prefs 的外部下压。`disabled` 分支会调用 `ᛲᲀᛳᛶ(p0)`：`Uri.fromParts("package", context.getPackageName(), null)` → `Intent("android.intent.action.DELETE", uri)` →（非 Activity context 时）addFlags(0x10000000) → `startActivity`；Throwable fallback → `Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri)` → startActivity → return。**不是 finish 自身**。

## 4. i64–174 签名自检：真实方向（05/07 都读反了）

- i69 `Context.getPackageName()`，i74 与字面 `com.ss.android.ugc.aweme.yyds` 比（`Lyyds/ᛸᲁᛴᛵ->ᛶᛴᛵᲁ`，String equals）；i76 `if-eqz` 不相等跳 i124。
- i77–93：`PackageManager.getPackageInfo(pkg, 0x08000000 /*GET_SIGNING_CERTIFICATES*/)`→`.signingInfo.getApkContentsSigners()`→`Signature.toByteArray()`；i85 空 signingInfo→0-length 数组；i93 `array-length == 1` 否则 i116–131 `throw new IllegalArgumentException("Failed requirement.")`（`if-ne v7,v4`）。
- i95–115 `MessageDigest.getInstance("SHA-256")` → digest → `Lyyds/ᲁᲇᲁᲈ->ᛲᲁᛷᛶ(byte[], String, ...)`（lambda `ᲈᛷᛵᛷ`）转成**大写冒号分隔** hex；i146–162 再 `MessageDigest.getInstance("MD5")` → `digest(s.getBytes(Charset))` → hex（`ᲁᲇᲁᲈ`）；i165 常量 `bb50b81ef7091ca50b8a3983fb76a903`；i167 `String.equals`→v0；**i169 `if-nez v0,+00fh` → i175**。
- **所以：equals==true（v0=1）→ fallthrough i170**：i171 `'模块签名不匹配，已停止初始化'`，i173 `MainActivity.ᛶᛱᛳᛸ(str,null)`，i174 `return-void`。**equals==false（v0=0）→ 跳过报错，直接 i175 弹窗**。equals==true 的那个证书是**原包自己的**：apksigner 证书 SHA-256=`f70954f4f440e7451e7317921cd066ef6de9d8774b5c545f073edbe174b66c9f`，其 uppercase colon 串的 MD5 恰 =`bb50b81ef7091ca50b8a3983fb76a903`（已回算）。即**未改的原包被拒（报错 return），任何重签改包的证书反而进弹窗**——这是反重签的“反向门”。
- **异常路径是吞掉继续，不是阻断**：`get_code().get_tries()` 仅 1 条，try 覆盖 i64–i131，catch_all 目标 = i132 的 `move-exception`（EncodedCatchHandler.size=0）。处理链 i133–144 取异常/空串→ toString→（给 `Lyyds/ᛴᲇᛴᛶ`）→ i144–163`MessageDigest MD5`→ i167 equals→ 空串 MD5=`d41d8cd98f00b204e9800998ecf8427e`≠常量 → v0=0 → i175。**i64–131 里抛出的 `IllegalArgumentException("Failed requirement.")`（包名不等、signer 数量≠1）、NoSuchAlgorithm 等全被 catch，最终走弹窗，不会阻断**。别再按 05 的第19行/07 第90行“不相等走 @171”的旧文。
- 原样包的正常路径：`contains privacy_agreement` 无 → 到 i64 → 原签名 equals → i170–174「模块签名不匹配，已停止初始化」后 return。**不弹同意框**。只有重签（不同证书）后才会弹框。

## 5. i175–316：同意弹窗与 `Lyyds/ᲇᛴᲁᛸ` 同意按钮

- i175 `LayoutInflater.from(p0).inflate(1712062630 /*0x660c00a6 = privacy_agreement_layout*/, null, false)`；查 id：1711866093（`@id/btn_cancel`）→v8 Button，1711866098（`@id/btn_confirm`）→v9 Button，1711866382（`@id/et_commitment_input`）→v10 EditText，1711866816（`@id/privacy_content_scroll`）→v11 ScrollView。缺 view→i317–327 抛 `IllegalArgumentException("Missing required view with ID: ...")`。i200–202 new `Lyyds/ᲁᛴᛱᛵ(LinearLayout, v8, v9, v10)` 绑定对象（viewbinding，字段都是通用 Object 名）。
- i204–224 `new AlertDialog.Builder(p0,1712259276).setView(...).create()` → `setCancelable(false)`（i212）→ window 背景 17170445 → `setOnShowListener(Lyyds/ᛴᛸᛳᛵ(dialog,1))` i218–220 → `setOnDismissListener(Lyyds/ᛴᛶᛱᲁ(dialog,1))` i221–223 → `.show()` i224。`b=1`（jadx 源 line 495），onShow 的 case 1 只对 decorView 调 `Lyyds/ᛲᛲᛸᛴ->ᲁᲈᛳᛸ(decorView)`；case 3 才是 `window.addFlags(8192 /*FLAG_SECURE*/)`+该 helper，case 0/2 调 `ᛲᛴᲁᛷ(window,dialog)`，default 同。onDismiss 同按 b switch 清理。属于窗口防截屏/清理，不是门禁判断。
- i268–269：`new Lyyds/ᛷᛷᛳᛸ(); .ᛴᛱᛲᛵ = 45`（int 初始倒计时）。i270–272：`new Lyyds/ᛶᲀᛳᛲ()`（一个 holder，只有 `ᛴᛱᛲᛵ Object` 字段），i306–308 把 `ᛸᲁᲇᛱ->ᛵᛷᛶ(45, 任务, 回调, ...)` 返回的 job 存进它；i304 `Lyyds/ᛳᲁᛱᲀ(holder, binding, .., B)` 是调度回调。i290–301 把 v9 文案设成 `"朕同意 (" + holder.ᛴᛱᛲᛵ(45) + ")"`。
- i273 常量全文（唯一）：`免费模块我承诺不倒卖我承诺不在国内传播我承诺不用于商业用途及非法用途我承诺不截图炫耀`。i275 `v10.setLongClickable(false)`；i276 `setTextIsSelectable(false)`；i277–282 设 `Lyyds/ᛳᛴᛴᛸ` 的 customInsertion/customSelection ActionModeCallback（B=0、1）；i283–285 `Lyyds/ᲀᲀᛷᛱ` 的 OnKeyListener 赋 v10（防粘贴等键盘）。i289 `v9.setEnabled(false)`（初始不可点，等倒计时）；i288 `v8.setOnClickListener(new Lyyds/ᲈᛶᛱᛳ(p0, holder, dialog))`→「朕不同意」。
- i310–315：`new Lyyds/ᲇᛴᲁᛸ(v7=binding, v13=承诺串, p0=MainActivity, v12=holder, v0=dialog, p1=sp)`；`v9.setOnClickListener(它)`。**这就是同意按钮对象（gate 的 B=0 特化）**：
  - 字段由该构造器写（dump_agreebtn.out: METHOD `<init>(Lyyds/ᲁᛴᛱᛵ; Ljava/lang/String; Lcom/ss/android/ugc/awemes/MainActivity; Lyyds/ᛶᲀᛳᛲ; Landroid/app/AlertDialog; Landroid/content/SharedPreferences;)V` 10 条）：`ᛴᛱᛲᛵ=0`（判别），`ᲁᲈᲁᛶ=binding`，`ᛲᛲᛸᲈ=承诺串`，`ᛸᛳᛱᛷ=MainActivity`，`ᲀᛵᛵᲁ=holder`，`ᛷᲈᛸᲀ=dialog`，`ᲁᲈᛳᛸ=sp`。
  - **`public final native onClick(Landroid/view/View;)V`，code_off=0（无 Dalvik 指令）**；同类还有几个其它 B 值的同族构造器（3/5 等）给别的弹窗用。只能看出 native（libnative.so 已抽，6.18 MB；REA 开过但 `list_procedures/search_strings` timeout，没拿到 native 函数级指令）。
  - 可由数据流确定的用途：该对象只做 v9 的 OnClickListener，构造器唯一携带 `String 承诺` + `SharedPreferences sp`；DEX 里所有 `privacy_agreement` key 的读写除本 gate 无别处 → **同意行为的实际写入只能在这里发生**。行为顺理成章是“拿 EditText 内容与承诺串比较→相等才 sp.edit().putBoolean+putLong（写现在毫秒）并 dismiss/推进，不等则 toast”——但这是**语义推断，非逐条核实**（native 未解出）；要写报告结论时就标“待验证”。按钮只在倒计时结束后 `setEnabled(true)` 才可点。
  - 旁路：`Lyyds/ᲈᛶᛱᛳ.onClick`（v8“朕不同意” handler，1516 指令）case 2 block i1440 起：AlertDialog 标题 `卸载模块确认`、正文 `由于您未同意相关使用规则，请卸载模块。`、按钮 `我在想想`（原文四字）与 `卸载模块`；不是退出只是再确认。
  - `Lyyds/ᛶᲀᛳᛲ.ᛴᛱᛲᛵ` (job object) 是倒计时状态；`Lyyds/ᛷᛷᛳᛸ` 只存 45 int；`Lyyds/ᛳᲁᛱᲀ` 是倒计时 callback 的 handler。
- 布局证据 `apktool_out/res/layout/privacy_agreement_layout.xml`：标题“使用须知与免责声明”；`btn_cancel` 文案“朕不同意”、`btn_confirm` 默认 `android:enabled=false` 文案“朕同意 (5)”、`et_commitment_input` hint=`请输入：`+承诺句；提示行也有承诺句全文。`android:tag="ugc_parent"`。

## 6. “先开模块 APK 才给抖音注入 hook” 是否还有别的校验

**没有。** 全指令扫描（`scan_otherchecks2.py`，case-insensitive 对每条指令 output）：`isModuleActive / ModuleActive / moduleActive` = **0 条**；`ACTION_MAIN / CATEGORY_LAUNCHER / category.LAUNCHER` 指令字面 0 条（只在 Manifest 有）；`getLaunchIntentForPackage` 全 Dex **1 条**在 `Lyyds/ᲇᛴᛸᲇ->ᲇᛸᛵᛶ@388`（适配应用列表的可见性，非 gate）；`queryIntentActivities` 2 条（列表/解析包），`getInstalledApplications` 2 条（列表）都与 privacy key 无关；`getPackageName` 55 条，除 gate i69/i79 的全是正常。`com.ss.android.ugc.aweme.yyds` 字面只出现在 gate 的 i72 自包名比较、`ᛲᲀᛳᛶ` 的 `Uri.fromParts("package", context.getPackageName()...)`。
- 全 Dex `privacy_agreement` / `privacy_agreement_time` 串引用只在 `ᛶᲈᛸ`（及日志整句）；除了 §3 的 contains/getLong/remove 没有其它读/写。`disabled` 同。
- **hook 注入的代码链完全不读这些 key**：`META-INF/xposed/java_init.list` → `com.ss.android.ugc.awemes.ModuleMain` → `ModuleMainWrapper` → `ModuleMain.onModuleLoaded/onPackageLoaded`：`onPackageLoaded` 的过滤（源码 `ModuleMain.java`）只有 `getPackageName()=="com.miui.contentcatcher"` 或 `!isFirstPackage()` 或 `Process.isIsolated()` → return；否则设全局→`Lyyds/ᛱᛲᲈᛵ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ()`，完全没碰隐私 prefs。`MainApp.onCreate→Lyyds/ᛷᛳᛲᛴ.ᛶᛴᛵᲁ` 也只是 service 注册（会重投 case13）。**所以“必须先在模块 APK 里同意”不是 DEX 的授权门：它只是 MainActivity.onStart 的 UI 弹窗；不同意不会 finish、不会禁 hook；目标进程的 hook chain 不检查任何同意状态。**
- Manifest 入口（08）：`MainActivity` exported=true，filter `MAIN` + category `de.robv.android.xposed.category.MODULE_SETTINGS`（**无 LAUNCHER**）；`activity-alias com.ss.android.ugc.awemes.Home` exported=true→target MainActivity，filter `MAIN`+`LAUNCHER`。无“曾启动”标志读取。即“先打开 APK”的实际路径是点桌面 alias → MainActivity.onStart → 上述异步 gate；没有别的启动检测。
- 结论的边界：以上是 DEX 静态；native（libnative）没能反编译到函数级（REA 超时），只能确认 DEX 没有其它入口。

## 7. 最小 patch 点（按可信度）

1. **推荐、整段门禁死掉（lead 已做的那个）**：`ᛶᲈᛸ` 的 i0，文件偏移 `0x601e84`（code_off 0x601e74+0x10），原 2 个 code unit 字节 `08 03 10 00`（`move-object/from16 v3,v16`）→ **改成 `0e 00 00 00`（`return-void` + `nop`）**。method 顶部立刻 return：i0–327 全部不可达，所有 2 个 caller 进入都到此为止。没有别的副作用：这个方法只做上述门禁和本地 UI 创建，不写全局状态（没有对变量的赋值，除 local）。smali 版本：`apktool_out/smali/yyds/ᲈᛳᛷᛷ.smali:2441` 的 `move-object/from16 v3, p0`→`return-void`。**所有 case13/长按入口共用此方法头，均被覆盖。**
2. **只改一个 if 的等价短切（若不能用 i0）**：i35 `if-eqz v0,+046h`（0x00b0，v0=contains agreement）改成一个无条件 `goto` 到 i63（0x013a，`return-void`）的 goto（即 `goto +0x43`）；这样“没同意”也直接 return，不再走签名/弹窗。保留了顶部 `disabled` 检查（它仍阻断），但绕过了同意。**注意它不绕过 disabled。**
3. 若想保留弹窗但有原签名被拒问题：i169 `if-nez v0,+00fh`（0x0328，raw `39 00 0f 00`）→ **无条件 `goto +0x0f`（`28 0f 00 00`）永远去 i175**，即可在“原签名相等”时也弹窗。**但重签后的 APK 本来 equals=0 已自动到 i175，不用改**；只有在用原证书的未改包上需要。要“保留弹窗+重签”不需再改。**别把 07 的“改 i169 才能过”当成必须。**
4. 只废掉已同意直通：i54 `if-lez v0,+016h` 改成无条件 fallthrough/remove 等（不必要，推荐 1）。

## 8. 对现有 subnotes 的硬纠正（务必照此，不改原文件）

- 07 line80：`MainActivity.onCreate i844` 的 const/16 v2,0xe=**14** → block i835，**不是 gate**（gate 是 case13=i850，由 MainActivity.onStart 等 3 处触发）。
- 07 line85/86：TRUE 分支与超时分支**各自只 remove `privacy_agreement`，从不 remove `privacy_agreement_time`**。
- 05 line19 / 07 line90/95：`i169 if-nez` 的 v0=1(相等)才 fallthrough 170 报“模块签名不匹配”，v0=0(不等)才跳 175 弹窗。**等号是原签名→被拒；改签（不等）→放行。**原证书 MD5 回算已复核。
- 05 line19 “i93 要求 signer 数组长度==1 否则异常” 成立，但异常被 catch 吞→进 i175；不是“直接走异常路径 stop”。
- 07 line77/89 的 i0 改 return-void 可行；不影响其它（本方法无全局副作用）。07 的“必须改 i169”对重签包是反的。
