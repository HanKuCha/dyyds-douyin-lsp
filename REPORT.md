# 抖音 LSP 模块（Dyyds）逆向与绿化报告

- 目标：`C:\Users\Lenovo\Downloads\AyuGram Desktop\1223130608-release.apk`
- 文件：10,874,411 bytes，SHA-256 `65acda27f611b49779235f39abaeae5805d2ab9c0c1d887abc06367298a5496c`
- 包名：`com.ss.android.ugc.aweme.yyds`，versionName `261223130608`，versionCode 127，minSdk 30 / targetSdk 37
- `classes.dex`：6,692,300 bytes，SHA-256 `e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`
- 反编译：JADX 1.5.7，4,522 个 .java，4,775/4,775 类、24,733/24,776 方法可定位（99.83%），489,373 行

## 一、对三条现象的直接回答

### 1) 在抖音里打开模块的设置页，截图截不到、设置区域隐藏、adb 投屏也看不到

三条不同的防截屏机制叠在一起，全部在 `com.ss.android.ugc.awemes.MainActivity.onCreate`（原版 smali 约 1519 行，Java 313 行）里：

1. **整窗 FLAG_SECURE**：`getWindow().addFlags(8192)`（0x2000 = `WindowManager.LayoutParams.FLAG_SECURE`）。
   整个窗口的屏幕截图/录屏会被系统置黑（ADB 的 MediaProjection 投屏同理）。**“单独打开模块 apk 屏幕全黑”也是这一条**。
   这行在 `super.onCreate(bundle)` 之后立即执行，早于 `setContentView`。
2. **Android 13+ 再禁最近任务截图**：`if (Build.VERSION.SDK_INT >= 33) setRecentsScreenshotEnabled(false);`（MainActivity.java:314-316）。
   受影响的是 `Lyyds/ᛴᛴᛷᛸ->ᛵᛷᛶ` 那个 helper；把它的 `const/4 v0, 0x0` 改 0x1 即恢复。
3. **设置区被搬到安全 SurfaceView，所以即使窗口本身能截，那一块是“镂空”的**：
   `onCreate` 在 `setContentView(frameLayout3)` 之后（Java 709-734）当 `Build.VERSION.SDK_INT >= 31` 时：
   取 `frameLayout3.getParent()`，记下 index 和 LayoutParams，new 一个 `yyds.ᲀᲈᛸᛳ`（`extends SurfaceView`），
   `setLayoutParams/setAlpha/setVisibility` 后 `ᛸᛲᛵᲁ(frameLayout3)` 把原内容交给 `SurfaceControlViewHost` 托管，
   `viewGroup.addView(r5, iIndexOfChild)` 把它塞回原位置。它的构造器 `ᲀᲈᛸᛳ.java:24-30` 依次：
   `setSecure(true); setZOrderOnTop(true); setClickable(true); setFocusable(true);`
   `SurfaceView.setSecure(true)` 的图层被系统合成器排除在截屏之外 → 这一整块内容对截图和 adb 投屏都不可见。
4. **部分 Dialog 也单独 FLAG_SECURE**：共享 OnShow 监听器 `yyds.ᛴᛸᛳᛵ.onShow`（Java 51 行，smali 97 行）
   对 dialog window 做 `addFlags(8192)`（其 switch 的 case 3 分支）。所有同类未解压截图问题的弹窗同源。

> 覆盖范围：全 DEX 搜 `Window.addFlags` + `const/16 0x2000` 只有这 2 个调用点（MainActivity i19、onShow i14），别的 addFlags 都是 FLAG_DIM_BEHIND 等普通标志。全 DEX 搜 `SurfaceView.setSecure(Z)V` 仅此 1 个调用点。没有第二条隐藏路径。

### 2) “我承诺不倒卖……”使用前强制门禁

- 方法：`Lyyds/ᲈᛳᛷᛷ.ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity; Landroid/content/SharedPreferences; Ljava/lang/Boolean;)V`
  （code_off 0x601e74，757 code units，328 条指令，public static）。
- 调用点全 DEX 只有 2 个：`Lyyds/ᲈᲈᲁᲀ.run` case 13 的 i850–873（`MainActivity.onStart` i10-13 → 经 XposedProvider.call、`ᛷᛳᛲᛴ->ᛶᛴᛵᲁ` 三处投递、Boolean.FALSE，正常自动入口）
  和 `Lyyds/ᛴᲀᲈᲀ.onLongClick` i122（长按模块概览，Boolean.TRUE 重置入口）。**不是 onCreate i845 的 case 14** —— 早期 `07_patchplan.md` 写的那条是误读，`04_gate.md` 是更正版。
- 状态机：`sp.contains("disabled")` 时弹“卸载本模块”Intent 并 return → 否则 Boolean.TRUE 只删 `privacy_agreement` → `sp.contains("privacy_agreement")` 且 `abs(now - privacy_agreement_time) <= 2592000000L`（30 天）直接 return → 否则做包签名自检 → 弹 45 秒倒计时手输承诺框。
  关键坑：i169 的 `if-nez` 方向是**反的**：相等（v0=1，原包证书）→ i170 报“模块签名不匹配，已停止初始化”后 return；不相等（v0=0，重签改包）或自检抛异常（catch-all 吞掉）→ i175 继续弹窗。自检异常不是阻断。
- **绿化方法**：该方法首条指令（第 0 条，虚拟地址 `0x601e84`，原字节 `08 03 10 00`→`0e 00 00 00` 即 return-void）直接 `return-void`，整段门禁（所有分支、弹窗计时器、`Lyyds/ᲇᛴᲁᛸ` 同意按钮）全跳过。smali 改法是 `yyds/ᲈᛳᛷᛷ.smali:2441` 的 `move-object/from16 v3, p0` 换成 `return-void`。

### 3) “有些页面把抖音 ID 铺满整个设置页面”

**未坐实**：全量遍历 onDraw/drawText、TextView.setText/setTextSize、getCurUserId/getUid/getSecUid/getNickname/getUniqueId、水印/防截图字串后，当前 `classes.dex` 没有找到「UID→Canvas/重复文本/超大字号」的绘制实现。
唯一把 `getCurUserId()` 写进 UI 的候选是 `Lyyds/ᛴᛳᛳᛵ->ᲇᛴᲈᲈ(Context)` @1098：拼 `"模块设置-" + 当前登录用户ID` 写进一个普通对话框的 `CharSequence` 字段（`yyds/ᛴᛳᛳᛵ.java:2413-2417`），只出现一次、无循环、无放大，不是“铺满”水印。若看到的是“模块设置-<UID>”标题，这才是相关点；最小语义 patch 点是 @1098 的 `invoke-static ...ᲁᛱᲇᛳ()` 换 `const-string v11, ""`（不要改 `getCurUserId` 本体）。详见 `docs/subnotes/03_watermark.md`。

## 二、绿化补丁（已构建、已复验）

成品：`dist/1223130608-release-green.apk`，11,024,207 bytes，SHA-256 `84F1F7533B03E0AECBD3B97741990A608A12253EEB3FD4F7CB88D9908EFBC3A5`。

| # | smali 文件 | 行 | 原 | 改 |
|---|---|---:|---|---|
| 1 | `com/ss/android/ugc/awemes/MainActivity.smali` | 1519 | `const/16 v4, 0x2000` | `const/16 v4, 0x0` |
| 2 | `yyds/ᛴᛸᛳᛵ.smali` | 97 | `const/16 v0, 0x2000` | `const/16 v0, 0x0` |
| 3 | `yyds/ᛴᛴᛷᛸ.smali` | 88 | `const/4 v0, 0x0` | `const/4 v0, 0x1` |
| 4 | `yyds/ᲀᲈᛸᛳ.smali` | 49 | `invoke-virtual {p0, p1}, Landroid/view/SurfaceView;->setSecure(Z)V` | 3× `nop` |
| 5 | `yyds/ᲈᛳᛷᛷ.smali` | 2441 | `move-object/from16 v3, p0` | `return-void` |

每处都只改指令，不改寄存器/栈：1 是 `addFlags(0)` 仍消费 v4 寄存器；4 是保留 v3=1 再给 `setZOrderOnTop(true)`/`setClickable(true)` 用（只删 setSecure）。补丁后的 classes.dex 6,692,280 B，SHA-256 `56e8d50f6f181849863575dac8a94d00216731120dce07a1d7d231ed5750ee51`。

### 构建链与验证

```
apktool 3.0.3 d -f 1223130608-release.apk -o apktool_green
（apply 上表 5 条 smali 补丁）
java -Xmx2g -jar apktool_3.0.3.jar b apktool_green -o out_unsigned.apk      # 10,928,963 B
zipalign -p -f 4 out_unsigned.apk out_aligned.apk                          # 10,936,408 B
apksigner sign --ks green.keystore --ks-key-alias green --v2-signing-enabled true --v3-signing-enabled true --out out_signed.apk out_aligned.apk
apksigner verify --verbose --print-certs out_signed.apk                    # v3: true
```

- `apksigner verify`：v3 true；signer DN `CN=green, O=lab, C=CN`；证书 SHA-256 `976c728b26699f4109f01403e588707e3b1fe004862bb01ba40db3ea729a00d2`；`zipalign -c` exit 0。
- dex 复验（`verify_patched.py`，androguard）：4,775 classes；`Window.addFlags` 共 23 处，其中 0x2000 的 2 处都已变 0；`setSecure` 总计 0 处；`setRecentsScreenshotEnabled` 1 处；`ᛶᲈᛸ` 方法首条为 return-void。结果见 `docs/verification/verify.txt`。
- **限制**：本机 `adb devices` 为空，无 Android 设备，没有做安装/运行级实测。以上为构建 + 静态 dex 复验结论。

## 三、可重复使用：green.py 一键绿化器

`green/green.py`：解包 → 按上面的规则做 5 组 smali 文本补丁（每组计数校验，未命中就拒绝构建）→ apktool b → zipalign -p 4 → apksigner v2/v3 签名 → apksigner verify。已验证从中文路径根目录运行成功（注意：aapt2 在非 UTF-8 argv 下会乱码，脚本内部统一 cwd=work 并使用 ASCII 相对文件名规避；不是靠 short path）。原版测试跑通并生成的 APK 也与上表补丁一致（dex sha `56e8d50f...`）。

最少一条：

```
python -X utf8 green/green.py <原版.apk> -o <绿化版.apk> --apktool green/tools/apktool_3.0.3.jar
```

详见 `green/README.md`。当未来新版本改动导致某条规则未命中，脚本会抛 `补丁规则 ... 未命中` 并停止，不会产出坏包——看 `REPORT.md` 的规则表手工核对后改用下一个滑点。
