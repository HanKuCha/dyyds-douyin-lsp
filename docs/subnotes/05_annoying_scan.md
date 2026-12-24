# 05 · 「恶心用户」检查/限制/反制扫描

扫描范围：`decoded_strings.txt`（6154 条）、`decoded_calls.txt`（11842 条）、`classes.dex`、`AndroidManifest.xml`、`subnotes/08_apk_surface.md`。
方法：关键字全扫（禁止/不能/限制/校验/验证/失败/风险/检测/签名/授权/过期/到期/试用/收费/付费/加群/关注/公众号/卡密/激活/设备/绑定/IP/频率/风控/盗版/倒卖/传播/声明/隐私/协议/免责/反馈/统计/上报/上传/收集/IMEI/OAID/序列号/Android ID 等）＋ 对命中的方法逐条读 Dalvik 指令确认控制流。下面的 `@N` 都是 `decoded_calls.txt` 的指令 index（不是字节偏移）。

**结论：除已知的截屏限制/设置页隐藏/黑屏/抖音ID铺屏/承诺门禁之外，确认 2 个额外的强 gate，另有 1 组「退出倒计时 → killProcess」的完整反制代码（入口未证实，候选未定）。**

---

## A. 值得删（新增，确认）

### A1. 签名校验：非指定签名直接停止初始化 —— 确认 gate

- 方法：`Lyyds/ᲈᛳᛷᛷ;->ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity; Landroid/content/SharedPreferences; Ljava/lang/Boolean;)V`（328 条指令，0–327）。
- 原文：`'bb50b81ef7091ca50b8a3983fb76a903'`（@165）、`'模块签名不匹配，已停止初始化'`（@171）。
- 控制流（能证明是 gate）：
  - @74 `getPackageName()` 与 `'com.ss.android.ugc.aweme.yyds'` 相等才进入校验（否则跳过）。
  - @77–113 `PackageManager.getPackageInfo(pkg, 134217728 /*GET_SIGNING_CERTIFICATES*/)` → `signingInfo.getApkContentsSigners()` → `Signature.toByteArray()`；@93 要求 signer 数组长度 == 1（否则走异常路径 'Failed requirement.'@117/@125）。
  - @95 `MessageDigest.getInstance("SHA-256")` → digest → 摘要转 hex 字符串（@113 的 lambda 调用）→ @146 `MessageDigest.getInstance("MD5")` → @162 转 hex → @165 常量 → @167 `equals` → @169 `if-nez` 不相等即走 @171 报 `模块签名不匹配，已停止初始化` → @173 `MainActivity->ᛶᛱᛳᛸ(String,Throwable)` → @174 `return-void`（初始化中止）。相等才继续到 @175 的弹窗。
- 判定：**确认，值得删**。它不依赖网络、不依赖用户选择，是硬性启动门槛；删法：去掉整个 @64–174 的签名块（保留 @175 起正常流程），最窄改法是 @169 的 `if-nez` 改成无条件跳转到 @175。

### A2. 远程禁用名单 `disabled` → 直接拉起「卸载」意图 —— 确认 gate

- 位置：同方法 `Lyyds/ᲈᛳᛷᛷ;->ᛶᲈᛸ` 的开头 @0–17，优先级最高（在隐私/签名之前）。
- 原文：`'disabled'`（@5、@12）。
- 控制流：@7 `prefs.contains("disabled")` → 为真 @16 调 `Lyyds/ᲈᛳᛷᛷ;->ᛲᲀᛳᛶ(Context)` → @17 return-void（不再初始化）。
- `Lyyds/ᲈᛳᛷᛷ;->ᛲᲀᛳᛶ`（37 条指令）拼 `Uri.fromParts("package", "com.ss.android.ugc.aweme.yyds", null)` → `new Intent("android.intent.action.DELETE", uri)` → `addFlags(268435456)` → `startActivity`；失败走 catch → `new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri)` → `startActivity`。即弹系统的卸载/应用详情页。
- 该 prefs 是 `Lyyds/ᛶᛵᲀᛱ;->ᛴᛱᛲᛵ("xy")` 得到的 remote SharedPreferences：`Lyyds/ᲈᲈᲁᲀ;->run@865-872`（`MainActivity->ᛱᛸᛷᛸ` 重置为 `ᛶᛵᲀᛱ` 后）和 `Lyyds/ᛴᲀᲈᲀ;->onLongClick@115-122` 均如此。DEX 内没有写 `disabled` 的代码，唯一引用就是这里 → 由外部 remote pref 下发，不是用户设置。功能上等于模块作者的远程禁用开关。
- 判定：**确认，值得删**。把 @0–17 的 contains 分支和 `ᛲᲀᛳᛶ` 的调用/整个方法一起删掉，不留 `disabled` 字符串。

### A3. 「退出倒计时」→ `Process.killProcess` —— 机制确认，入口未证实（候选未定）

- 入口状态链：`Lyyds/ᛵᛱᲀᛲ;->ᛲᛴᲁᛷ`（44 条）@15/@29 读 `Lyyds/ᛱᲁᛷᲀ;->ᛸᛲᛵᲁ` bool；为 true 时 @24–27 `delay(1000)` 循环，与 `this.ᛷᲈᛸᲀ J` 比较（@18 `currentTimeMillis`）→ @33 new `Lyyds/ᛶᛱᲀᲁ` → @38 `ᛸᲁᲇᛱ;->ᛲᲀᛳᛶ`。
- 弹窗文案（`Lyyds/ᛶᛱᲀᲁ;->ᛲᛴᲁᛷ`）：`'即将退出应用...'`（@18）、`'系统提示'`（@29）、`'忽略本次'`（@34）、`'立即退出'`（@41）；另 `Lyyds/ᛲᛲᛶᛸ;->ᛲᛴᲁᛷ@30` `' 秒后退出应用'`，@25 `'将在 '`。
- 杀进程：`Lyyds/ᛷᲀᲀᛶ;->ᛲᛴᲁᛷ` 在 @11/@25 再查 flag，@27 `android.os.Process.myPid()`，@29 `android.os.Process.killProcess(I)V`；@19–24 delay 1000。
- 相关：`Lyyds/ᛱᲁᛷᲀ;->ᛶᛴᛵᲁ` @1 `'Cancelling exit jobs'`，@25 置 `ᛸᛲᛵᲁ=true`，@26–32 取消两个 job 并清 flag；`<clinit>` 从 `Lyyds/ᛸᛶᲇᲇ` 的 pref 取 `ᛶᛴᛵᲁ`。字段：`ᛶᛴᛵᲁ Lyyds/ᛲᲁᲇᛱ`、`ᛸᛲᛵᲁ Z`、两个 job 字段。
- **未定原因**：全 DEX 引用搜索（get_output 子串全扫）没有发现 `Lyyds/ᛵᛱᲀᛲ` 的任何外部构造/调用点，`Lyyds/ᛱᲁᛷᲀ;->ᛶᛴᛵᲁ` 也无任何外类 call 指令；DEX 无 invoke-custom 0 条。这是完整的“罚款式”退出惩罚实现，但当前快照里入口未接线，不能断言用户实际会被触发。**候选未定，建议连类一起清掉**（删 `ᛵᛱᲀᛲ`、`ᛶᛱᲀᲁ`、`ᛲᛲᛶᛸ`、`ᛷᲀᲀᛶ`、`ᛱᲁᛷᲀ` 及关联字段/字符串）。

---

## B. 与已知门禁重叠：隐私协议/承诺弹窗（不重复计入）

- 同一 `Lyyds/ᲈᛳᛷᛷ;->ᛶᲈᛸ`：@30–35 `prefs.contains("privacy_agreement")`；@41–54 读 `'privacy_agreement_time'`，`Math.abs(now-time) > 2592000000`（30 天）→ 删掉 `privacy_agreement` 重新弹；未过期直接 return。
- 弹窗 @175–316：@273 `'免费模块我承诺不倒卖我承诺不在国内传播我承诺不用于商业用途及非法用途我承诺不截图炫耀'`；@292 `'朕同意 ('` 带 `ᛴᛱᛲᛵ=45` 秒倒计时（@268-269）的同意按钮；@288 `Button onClick→ᲈᛶᛱᛳ`，点后按钮 disabled。拒绝路径 `Lyyds/ᲈᛶᛱᛳ;->onClick@1440` `'卸载模块确认'`、@1445 `'由于您未同意相关使用规则，请卸载模块。'`、@1455 `'卸载模块'`。
- 另：`Lyyds/ᛴᲀᲈᲀ;->onLongClick@122` 传 `Boolean.TRUE`，会把 `privacy_agreement` 删掉（隐藏长按重置入口）；`Lyyds/ᲈᲈᲁᲀ;->run@872` 传 `Boolean.FALSE` 是正常启动入口。

---

## C. 查到但判定为「正常功能文案/开关」——不要删

| 类->方法@index | 原文字符串 | 判定依据 |
|---|---|---|
| `Lyyds/ᛴᲁᛱᛳ;->ᲁᲈᲁᛶ@34` | `'用户统计 ('` | 插眼统计菜单项，非埋点 |
| `Lyyds/ᲁᛵᲇᛳ;->ᲁᲈᲁᛶ@30` | `'分类统计 ('` | 同上 |
| `Lyyds/ᛴᲈᛵᛷ;-><clinit>@4993` / @358 | `'聊天截屏上报'` / `'输入状态上报'` | 是抖音设置项显示名列表（配置项名），不是本模块上报 |
| `Lyyds/ᛴᲈᛵᛷ;-><clinit>@2690/@2704/@2718` | `'听抖音忽略版权限制'` | 用户可选项 |
| `Lyyds/ᛴᲈᛵᛷ;-><clinit>@7314` | `'禁止打开评论缩放'` | 用户功能开关 |
| `Lyyds/ᛵᛸᲁ;->onCheckedChanged@84` | `'保存成功，已恢复抖音30条限制'` | 设置保存 toast |
| `Lyyds/ᛳᛷᛶᛱ;->ᛶᛴᛵᲁ@61` | `'文件验证成功: 大小 '` / `'验证成功，目录可访问（'` | 选目录/文件校验提示；`'插眼数据条数校验失败'` 为数据校验 |
| `Lyyds/ᲇᛴᛸᲇ;->ᲇᛸᛵᛶ@854` | `'更新版本'`（与 @842 `'当前版本'`、@871 `'适配数量'` 同块） | 适配版本表列名，不是更新检查 |
| `MainActivity->onCreate@271` | `'正在检查…'` | 模块概览状态文字 |
| `MainActivity->ᛶᛵ@51/@197/@146/@151` | `'未激活'` / `'已激活 · '` / `'API调用保护'` / `'未开启API调用保护'` | 框架服务连接/状态显示，无阻断证据 |
| `Lyyds/ᛳᛵᛶᛴ->onClick@242`；`Lyyds/ᛲᲈᲁᛷ->onClick@958/@965` | `'请先设置API密钥'` / `'API密钥已保存'` / `'API密钥不能为空'` | TTS/API 设置文案 |
| `MainActivity->ᛵᲇᛴᲇ@18/@24`；`Lyyds/ᛶᲀᛸᛱ;->ᛴᛱᛲᛵ@20/@23/@26` | `'需要读取应用列表权限'` / `'去授权'` / `'未授予权限'` / `'暂时无法判断当前设备已安装的适配应用。授权后可以重新读取列表。'` / `'重新授权'` | 适配应用扫描的权限向导，不是 gate |
| `Lyyds/ᛶᲁᛵᛱ` enum | `线路 1/2/3` URL（dy.51web.eu.org、black-lab-dd4b.in1996.workers.dev、parse.lxin.us.ci） | 解析线路，非遥测 |

- 全部“禁用/封禁/黑名单/白名单/拉黑/屏蔽”命中均为用户功能开关名/提示（如 `'禁用头像日常圆环'`、`'禁用点击日常圆环跳日常'`、`'弹幕屏蔽词数量限制'`、`'分享私信提示最终策略已拦截'`、`'返回面板拦截'`、`'忽略首页隐私双检召回'` 等），无禁用名单。
- “广告/统计/上报/收集/追踪/crash”：无 analytics SDK、无第三方上报 toast；命中均为设置名或通用文案。
- “关注/分享”：无强制关注/转发/分享门槛的指令证据。`'主页访客列表强制解锁'`、`'赞赏视频'` 只是功能名。
- 未发现 付费/试用/到期/卡密/授权码/加群/公众号/更新检查/IMEI/OAID/Serial/Android ID 的有效命中（`getDeviceId` 全是 `MotionEvent.getDeviceId`）；无 `getServices`/无障碍/通讯录/短信权限。
- `AndroidManifest` 权限只有：POST_NOTIFICATIONS、`com.android.permission.GET_INSTALLED_APPS`、DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION（signature 自用）、INTERNET；`<meta-data allowUpload="false"/>`。**`GET_INSTALLED_APPS` 与大量 getInstalledApplications/getPackageInfo/queryIntentActivities 是适配安装包扫描（正常功能），不是用户敌意采集；未见把应用列表上传的代码。** 无 IMEI/OAID 采集权限或调用。

---

## D. 未定/待复核（不要当已证实 gate）

1. **A3 退出倒计时链**：机制完整（delay 循环 + 弹窗 + killProcess），但全 DEX 无外部引用，无法证明触发入口；候选未定。
2. `Lyyds/ᛱᲁᛷᲀ;->ᛶᛴᛵᲁ` 的 `'Cancelling exit jobs'` 仅出现在该方法内，无外类调用；同 1。
3. 未发现其它候选。批量搜出的 "首次/第二次/校验" 等均为设置保存逻辑（已在 C 排除），无静态证明是 gate。

---

## E. 一句话交付 Top 删单

1. **签名校验**：`Lyyds/ᲈᛳᛷᛷ;->ᛶᲈᛸ@64–174`，不匹配 `'bb50b81ef7091ca50b8a3983fb76a903'` → `'模块签名不匹配，已停止初始化'`（@171）→ 停止初始化；整块删。
2. **remote 禁用 `disabled` → 卸载**：同方法 @0–17 → `Lyyds/ᲈᛳᛷᛷ;->ᛲᲀᛳᛶ` `ACTION_DELETE package:com.ss.android.ugc.aweme.yyds`；连 remote prefs `"xy"` 一起断。
3. **退出倒计时 → killProcess**（候选，入口未证实）：`Lyyds/ᛵᛱᲀᛲ` / `ᛶᛱᲀᲁ` / `ᛲᛲᛶᛸ` / `ᛷᲀᲀᛶ` / `ᛱᲁᛷᲀ` 整组，`'即将退出应用...'`→`'立即退出'`→`Process.killProcess(myPid())`。
4. 若尚未算入「承诺门禁」：`privacy_agreement` + 30 天 `privacy_agreement_time` 复验 + `'朕同意 ('` 45 秒倒计时 + 拒绝→`'卸载模块确认'`（`ᛶᲈᛸ@18–54/@175–316`，`ᲈᛶᛱᛳ->onClick@1440`）。
