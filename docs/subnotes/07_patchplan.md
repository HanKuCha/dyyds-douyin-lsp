# 07 · 「绿化版 APK」可执行补丁方案

状态：只读分析（androguard 4.1.4，JDK 21，apktool 3.0.3）。未改原 APK、未改 `classes.dex`、未改 `apktool_out` 源码。以下偏移均由原始 `classes.dex` 用 androguard 计算并回验。

输入：`C:\Users\Lenovo\Downloads\AyuGram Desktop\1223130608-release.apk`
（10,874,411 B；SHA-256 `65acda27f611b49779235f39abaeae5805d2ab9c0c1d887abc06367298a5496c`；`classes.dex` 6,692,300 B / SHA-256 `e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`）
解码树：`apktool_out/`（apktool 把 `Lyyds/` 输出到 `apktool_out\smali\yyds\`）。

**偏移口径**：`insn[i]` 为 androguard 的 0-based 指令序号；`code_off` 是 `method.get_code().get_off()`。文件偏移 = `code_off + 0x10 + Σ get_length(instr[0:i])`（`get_length()` 返回字节数）。表里的 raw 一律是原 `classes.dex` 的 `get_raw().hex()`。改 DEX 时按这些字节改；改 smali 时改对应行再由 apktool 重编即可。所有推荐改法均为等长 in-place 改字节，不需要改指令布局。

---

## 1. 已确认的补丁点（逐一验证）

### 1.1 MainActivity.onCreate 的 `Window.addFlags(8192)`（FLAG_SECURE）

`com.ss.android.ugc.awemes.MainActivity -> onCreate(Landroid/os/Bundle;)V`：
`code_off 0x35ce9c`，`insns_size 2220`，共 927 条指令。

| i | file offset | raw（16 进制） | 指令 |
|---|---|---|---:|
| 16 | 0x35cef0 | `6e1033000000` | `invoke-virtual {v0}, Activity->getWindow()Window` |
| 17 | 0x35cef6 | `0c03` | `move-result-object v3` |
| 18 | 0x35cef8 | `13040020` | `const/16 v4, 0x2000`（8192 = `WindowManager.LayoutParams.FLAG_SECURE`） |
| 19 | 0x35cefc | `6e204e094300` | `invoke-virtual {v3, v4}, Window->addFlags(I)V` |
| 20 | 0x35cf02 | `6003a500` | `sget v3, Build$VERSION.SDK_INT` |
| 21 | 0x35cf06 | `13042100` | `const/16 v4, 0x21`（33） |
| 22 | 0x35cf0a | `34430500` | `if-lt v3, v4, +5` |
| 23 | 0x35cf0e | `71103d380000` | `invoke-static {v0}, Lyyds/ᛴᛴᛷᛸ;->ᛵᛷᛶ(Lcom/ss/android/ugc/awemes/MainActivity;)V` |

改法（任选一，建议先改常量，最小且可读）：
- 把 i18 的 `const/16 v4, 0x2000` 改为 `const/16 v4, 0`：整条 `13 04 00 20` → `13 04 00 00`，只改 file 0x35cefb 的 `20`→`00`，或整 4 字节写 `13040000`，之后 `addFlags(0)` 无操作。对应 `MainActivity.smali:1519`。
- 或把 i19（`MainActivity.smali:1523`）6 字节片 NOP：0x35cefc..0x35cf01 → `000000000000`。

### 1.2 MainActivity.onCreate 的 `setRecentsScreenshotEnabled(false)` 调用

同一方法 i23（0x35cf0e，raw `71103d380000`）调用 `Lyyds/ᛴᛴᛷᛸ;->ᛵᛷᛶ(Lcom/ss/android/ugc/awemes/MainActivity;)V`；
该方法 `code_off 0x42c024`，`insns_size 5`，n=3：

- i0 0x42c034 raw `1200`：`const/4 v0, 0`
- i1 0x42c036 raw `6e2054000100`：`invoke-virtual {v1, v0}, Activity->setRecentsScreenshotEnabled(Z)V`（`v1`=this）
- i2 0x42c03c raw `0e00`：`return-void`

该调用受 `MainActivity.onCreate` i22 的 `if-lt v3, 0x21, +5` 保护（Android 13+ 才进入）。改法（任选一）：
- 改 helper 的 i0：0x42c034 的 `1200` → `1210`（`const/4 v0, 1`），于是 `setRecentsScreenshotEnabled(true)`；对应 `yyds\ᛴᛴᛷᛸ.smali:88`（方法 84–97 行）。
- 或把 `MainActivity.onCreate` i23（0x35cf0e）6 字节 NOP：`000000000000`（直接不调用）。
- 不要改 i22 的条件（连带跳转语义会破坏 onCreate 后续的控制流），不推荐。

### 1.3 Dialog onShowListener `Lyyds/ᛴᛸᛳᛵ->onShow(Landroid/content/DialogInterface;)V` 的 addFlags(8192)

`code_off 0x443724`，`insns_size 116`，n=48；类 implements `DialogInterface$OnShowListener`，`onShow` 是 `:pswitch_0` 分支（前面 `iget-byte` 读 synthetic 的 `ᛶᛴᛵᲁ:B` 后 `packed-switch`，i2）。

- i13 file 0x44376a raw `13000020`：`const/16 v0, 0x2000`
- i14 file 0x44376e raw `6e204e090300`：`invoke-virtual {v3, v0}, Window->addFlags(I)V`
- 上下文 `yyds\ᛴᛸᛳᛵ.smali:97-101`（`const/16 v0, 0x2000` / `addFlags`）、`onShow` 定义 38 行。
- 改法：0x44376d 的 `20`→`00`（`13000020`→`13000000`），或把 i14 的 6 字节片 0x44376e..0x443773 → `000000000000`。这是弹窗显示时再次给 Dialog 窗口加 FLAG_SECURE，故必须单独改这一处。

### 1.4 `Lyyds/ᛲᛴᲁᛴ->ᛸᛳᛱᛷ(II)V` 的 addFlags —— 复核结论：不是 FLAG_SECURE，不要改

`code_off 0x3ba430`，`insns_size 186`，n=101。
- i14 file 0x3ba474 raw `15070080`：`const/high16 v7, -2147483648` = 0x80000000 = **`WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS`**（绘制系统栏背景用的普通窗口 flag），**不是 FLAG_SECURE（0x2000）**，也不会拦截屏。
- i95 file 0x3ba59c raw `6e204e097600`：`invoke-virtual {v6, v7}, Window->addFlags(I)V`；只此一次 addFlags。
- 该调用只在 onMeasure 的布局分支（普通绘制逻辑）。这条不能算截屏限制；不要按 0x2000 去“删”，改了反而丢系统栏背景绘制。原样保留。

### 1.5 SurfaceView 子类 `Lyyds/ᲀᲈᛸᛳ-><init>(Landroid/content/Context;)V` 的 `setSecure(true)`（MainActivity.onCreate 795–830 的替换调用）

- 类 `.super Landroid/view/SurfaceView;`；构造 `code_off 0x57e7cc`，`insns_size 27`，n=11。
- i2 0x57e7ec raw `1200`: `const/4 v0, 0`；i3 0x57e7ee raw `1201`: `const/4 v1, 0`；i4 0x57e7f0 构造 `SurfaceView.<init>(Context, AttributeSet, I)`。
- i5 0x57e7f6 raw `1213`：`const/4 v3, 1`
- **i6 0x57e7f8 raw `6e2049073200`：`invoke-virtual {v2, v3}, Landroid/view/SurfaceView;->setSecure(Z)V`**
- i7 0x57e7fe raw `6e204a073200`：`setZOrderOnTop(Z)V`；i8 0x57e804：`setClickable(Z)V`；i9 0x57e80a：`setFocusable(Z)V` —— 后 3 条也共用 v3=1，**不能把 i5 的 const 改 0**，否则连带关掉置顶/可点/可聚焦。
- 正确改法：把 i6 的 6 字节 NOP 成 `000000000000`（0x57e7f8..0x57e7fd）。备选：把 i6 的实参寄存器从 v3 改成 v0（v0=0）——只能用 smali 改 `yyds\ᲀᲈᛸᛳ.smali:49` 把 `{p0, p1}` 改 `{p0, v0}` 再重编，不要手改寄存器 nibble。
- 调用点确认：`MainActivity.onCreate` i814 0x35ddda `22053a12` `new-instance v5, Lyyds/ᲀᲈᛸᛳ`；i819 0x35ddf6 raw `702074606500` `invoke-direct {v5, v6}, ...-><init>(Context)V`（`MainActivity.smali:5051-5075`，i829 0x35de2a 把对象存字段 `ᲈᛴᛱᲇ`）。即 MainActivity.onCreate 795–830 的这段替换调用所 new 的 SurfaceView 子类；类只在此处 new。

### 1.6 privacy_agreement 门禁：`Lyyds/ᲈᛳᛷᛷ->ᛶᲈᛸ(MainActivity; SharedPreferences; Boolean)V`

`public static`，`code_off 0x601e74`，`insns_size 757`，n=328；smali 2437 行起。

**入口（全库 xref 仅 2 个，无 onCreate 直接调用，是异步 post）：**
1. 主入口：`MainActivity.onCreate` i844 0x35de6a `new-instance v1, Lyyds/ᲈᲈᲁᲀ`；i845 0x35de6e `13020e00` `const/16 v2, 0xe`（14）；i846 0x35de72 `7040a1730125` 调其 `<init>(Object,Object,B)V`；i847 0x35de78 `6e2025081500` 调 `View.post(Runnable)`。`Lyyds/ᲈᲈᲁᲀ->run()V` 的 i872 → `ᛶᲈᛸ(..., Boolean.FALSE)`（`find_gate_xrefs.out` 全库仅此与下一处）。
2. 隐藏重入口：`Lyyds/ᛴᲀᲈᲀ->onLongClick(View)Z` i121 `sget-object v0, Ljava/lang/Boolean;->TRUE` → i122 调 `ᛶᲈᛸ(..., TRUE)` → 先 remove `privacy_agreement`/`privacy_agreement_time` 再重弹门禁。该 Listener 由 `MainActivity.onCreate` 在 `MainActivity.smali:2577-2586` 绑在文字 `模块概览` 的 TextView `setOnLongClickListener`（解码 −0x1727f20781000L → 模块概览）。即长按“模块概览”可重置并重走隐私门禁。

**门禁逻辑（解码串回填）：**
- i7 `SharedPreferences.contains("disabled")`：有 → i15 打日志 `disabled` → 调 `Lyyds/ᲈᛳᛷᛷ->ᛲᲀᛳᛶ(Context)` → i17 `return-void`（这是禁用出口）。
- i20 `Boolean.TRUE.equals(param)`：真（长按重入口）→ 依次 `remove("privacy_agreement")`, `remove("privacy_agreement_time")`。
- i33 `contains("privacy_agreement")` 假 → i35 `if-eqz v0,+046h` 跳到签名检查之后的 inflate 路径（要弹框）；真 → 取 `getLong("privacy_agreement_time",0)`，`abs(now-time)<=2592000000`(30 天) → return（视为已同意、直通）；超时 → remove 两 key → 继续弹框。
- i64 起是签名自检，i175 起才 `LayoutInflater.from(ctx)->inflate(0x660c00a6)` 生成同意弹窗（按钮文案 `朕同意 (`+倒计时 45）。**未同意的默认路径必先过 i169 的自检，不通过会在 i170–174 报 `模块签名不匹配，已停止初始化` 并 return-void，不会弹框**。

**最简门禁补丁（推荐）：** 在方法最前把 i0（0x601e84，raw `08031000`，`move-object/from16 v3, v16`，2 个 code unit）改成 `return-void` + 一个 NOP = 4 字节 `0e000000`；smali 把 `ᲈᛳᛷᛷ.smali:2441` 的 `move-object/from16 v3, p0` 改成 `return-void`（下行可留不可达）。整条门禁（含其内签名自检）即不再执行，onCreate 后面 i848 起的 `ᛵᛸᛵᛴ()` 等继续跑。这是只针对门禁崩溃链的最短改法（未上机验证）。
**若保留原同意弹窗流程**，则必须另外让 i169 无条件走成功支：i169 0x6021ac raw `39000f00` 是 `if-nez v0, +00fh`（v0=1 相等时跳 i175 成功），把 4 字节改为 `280f0000`（`goto +0fh` + nop）。因为重签名后必然不相等，否则落 i170–174。也可同时把 i169 改成永远 goto。

### 1.7 签名自检计算链（`ᛶᲈᛸ` 内，不是宿主签名）

- i69 `getPackageName()` 得 `com.ss.android.ugc.aweme.yyds`（本模块自身包名），i82 `getPackageInfo(pkg, 0x8000000)`，i86 `signingInfo.getApkContentsSigners()`；i93 `array-length == 1` 否则 i119-131 抛 `IllegalArgumentException`。
- i95 `MessageDigest.getInstance("SHA-256")` → i104 `digest(Signature[0].toByteArray())`（证书 DER）；i113 `ᛲᲁᛷᛶ([B,String...)` 转成**大写冒号分隔**的 SHA-256 串；i146 `MessageDigest.getInstance("MD5")` → i155 `digest(getBytes(...))` → i162 再转 hex（小写）→ i167 `equals`；i165 的常量是 **`bb50b81ef7091ca50b8a3983fb76a903`**；i168 move-result v0，i169 `if-nez v0, +00fh`（v0!=0 → i175 成功，v0==0 → i170–174 记“模块签名不匹配，已停止初始化”并 return-void）。
- 已回算验证：原 v3 签名证书 DER=800 B，SHA-256=`f70954f4f440e7451e7317921cd066ef6de9d8774b5c545f073edbe174b66c9f`；其大写冒号串做 MD5 恰得 `bb50b81ef7091ca50b8a3983fb76a903`。所以该 hash 校验的是**本模块自己的已安装 APK 签名证书**（`getPackageName()`），不是宿主 `com.ss.android.ugc.aweme` 的签名；没有另一处签名比较（全库 `getApkContentsSigners` 仅此一处）。
- 影响：改包后用新密钥重签 → 证书 DER 变 → 自检必失败 → 门禁在 i170 报错并 return-void，到不了同意弹窗（并且其它流程也以该 gate 的调用为入口）。所以：**走“门禁整段 return-void”的补丁即可一并绕过这条自检**；若保留弹窗，则必改 i169（见 1.6）或同时另改预期 hash（不建议，字符串是 `ᛸᛳᛶᲁ(J)` 解密常量，改源难）。

---

## 2. 产出可安装改版 APK 的实际流程（按本机环境实测）

### 2.1 可用工具与版本

- `tools\apktool_3.0.3.jar`：`java -jar ... --version` → `3.0.3`；能从原 APK 完整解码到 `apktool_out/`（已有，含 smali、资源、原 manifest）。**首选 apktool 改 smali → build**：可读、可审查、可回滚；全量重编 `classes.dex`（未改重建测试 6,692,300→6,692,308 B、SHA-256 变 `7a5a77…eda142`，属 apktool 重汇编，不是原字节相等）。
- Android build-tools 36.0.0（`C:\Users\Lenovo\AppData\Local\Android\Sdk\build-tools\36.0.0\`）：`apksigner.bat`（`--version` 0.9）、`zipalign.exe`；另有 35.0.0。JDK 21 的 `keytool.exe`/`jarsigner.exe` 在 PATH（`C:\Program Files\Microsoft\jdk-21.0.13.21-hotspot\bin\`）。
- **直接改 dex 也可行**（按 §1 的 file offset/raw 等长改 `classes.dex`），但 `classes.dex` 在 ZIP 里是 deflate（compress_type=8）；改完要重写 zip 条目（python zipfile）且会破坏四字节对齐，之后一样要 zipalign→重签。故推荐走 apktool（或 apktool build 后再用 §1 偏移校验），别手工整包重压。
- 不要用 `jarsigner` 当最终签名：它只做 v1 JAR 签名（生成 META-INF/MANIFEST.MF），本包 minSdk 30/targetSdk 37、Android 11+ 要 APK Signature Scheme v2+，v1-only 不满足；`keytool` 仅用来生成 keystore，最终签名用 apksigner。apktool build 输出本身没有签名（实测 `apksigner verify`：`DOES NOT VERIFY ERROR: Missing META-INF/MANIFEST.MF`，exit1）。

### 2.2 实测的构建/重签命令（PowerShell；<PASSWORD> 自定）

```powershell
$BT="$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0"
$WS="D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp"
# 0) 备份原包；把 apktool_out 复制成工作副本（保留未改的 apktool_out 作基准）
# 1) 按 §1 改 apktool_out 的 smali 后重建 —— 未改树已实测 exit 0、输出 10,928,844 B
java -Xmx2g -jar "$WS\tools\apktool_3.0.3.jar" b "$WS\apktool_out" -o "$WS\work\out_unsigned.apk"

# 2) 对齐（必须在 apksigner 之前；apktool 输出实测 zipalign -c 4 exit 1，很多 BAD）
& "$BT\zipalign.exe" -p -f 4 "$WS\work\out_unsigned.apk" "$WS\work\out_aligned.apk"

# 3) 一次性生成新 keystore（PKCS12；密码自己定）
& keytool -genkeypair -keystore "$WS\work\green.keystore" -storetype PKCS12 -alias green `
  -keyalg RSA -keysize 2048 -validity 3650 -storepass <PASSWORD> -keypass <PASSWORD> `
  -dname "CN=green, O=lab, C=CN"

# 4) 用 apksigner 签 v2/v3（--v1-signing-enabled 可省；用 --ks-pass/--key-pass）
& "$BT\apksigner.bat" sign --ks "$WS\work\green.keystore" --ks-key-alias green `
  --ks-pass pass:<PASSWORD> --key-pass pass:<PASSWORD> `
  --v2-signing-enabled true --v3-signing-enabled true `
  --out "$WS\work\out_signed.apk" "$WS\work\out_aligned.apk"

# 5) 验证（必须 Verifies；再 adb uninstall com.ss.android.ugc.aweme.yyds 后 adb install -r）
& "$BT\apksigner.bat" verify --verbose --print-certs "$WS\work\out_signed.apk"
```

实测（未改树的探针，全程在 $env:TEMP 的副本）：`apktool b` exit0 → `zipalign -p -f 4` exit0 → `apksigner sign` exit0 → `apksigner verify --verbose`：`Verifies`，v1 false、v2 false、v3 true、v3.1 false、v4 false；新证书 DN `CN=patch,O=lab,C=CN`、SHA-256 `bcba43db…ce4d8`（每次新 key 都会变）。**用 --v2-signing-enabled true --v3-signing-enabled true 时 apksigner 在本包（minSdk30）只落 v3=true、v2=false（已实测）**；若想实测 v2 也要 true 须 `--v3-signing-enabled false`（单独 v2 时 verify 显示 v2 true）--原包就是 v3-only，v3 足够，别把“v2 false”误判为失败。
因换了签名证书，**必须先卸载原包**（签名不同不能覆盖安装；`adb uninstall com.ss.android.ugc.aweme.yyds`，会清数据）再 `adb install -r out_signed.apk`。装机后需手测：主界面无 FLAG_SECURE（可截屏/录屏）、最近任务里缩略图可见、无隐私同意弹窗、无“模块签名不匹配”。以上构建/签名/verify 实测过，**改后 APK 的运行时行为未实测**。

### 2.3 签名与 zipalign 现状（原 APK，实测）

`apksigner verify --verbose --print-certs "…\1223130608-release.apk"` → `Verifies`（exit0）：
`v1 false; v2 false; v3 true; v3.1 false; v4 false; SourceStamp false；1 signer`。即原包**没有 v2 签名**，是 APK Signature Scheme v3-only（V3 block）。minSdk30≥28 所以 v3-only 能装；重签后同样 verifies 即可，不要求有 v2。
原包 `zipalign -c -v 4` exit0（所有条目 OK，含 3 个未压缩 .so）——原包已对齐。**apktool 重打包后必须重新 zipalign**：同一命令在未改重建的临时包 exit1 且 `res/drawable/*.webp BAD - 1/2/3` 等大量 BAD（实测）。顺序不可倒：**apktool b → zipalign -p -f 4 → apksigner sign → apksigner verify**；签名之后不要再 zipalign（会破坏 v2/v3 签名块覆盖）。`-p` 对未压缩 so 做页对齐（原包 libmmkv.so 16384、libnative.so 1179648 等均 4K/64K 对齐）。