# 抖音 LSP 模块混淆类 / 方法语义映射对照表

> 本表由静态源码（`source_decoded/sources/`、`apktool_out/smali/`）与 `decoded_calls` 明文证据生成。
> 每条映射均附源码文件路径、继承/接口关系或特征 `const-string` 字符串作为依据。
> 由于 R8 合并了大量不相关类（合并类内部常混有 Compose/Glide/Kotlin 工具方法），**英文别名只代表该类的核心业务角色**；检索同名方法时请同时核对参数签名 `(descriptor)`。

- 映射类总数：**162**
- 映射方法总数：**309**


## 防截屏与图层隐藏（`anti_screenshot`，类 4 / 方法 7）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛲᛲᛸᛴ` | `yyds/ᛲᛲᛸᛴ` | `AntiScreenshotNativeBridge` | 防截屏 native JNI 桥：20 个实例 native 方法（在 libnative.so 中独立实现，VA 0x2b7694~0x2da754），<clinit> 缓存 getViewRootImpl/getSurfaceControl/getRenderingSurfaceControl/setSkipScreenshot/addSurfaceChangedCallback 等 ViewRootImpl 与 SurfaceControl 反射/方法句柄，对 Dialog/View 图层执行 SurfaceFlinger skipScreenshot 隐藏 | source_decoded/sources/yyds/ᛲᛲᛸᛴ.java；含 20 个 native 方法；特征字符串: getViewRootImpl / getSurfaceControl / getRenderingSurfaceControl；<clinit> 字符串 getViewRootImpl、getSurfaceControl、getRenderingSurfaceControl、setSkipScreenshot、addSurfaceChangedCallback；native fn 0x2d49d0 调 0x2d68dc 取 SurfaceControl；被 ᛴᛸᛳᛵ.onShow 调用 |
| `yyds.ᲀᲈᛸᛳ` | `yyds/ᲀᲈᛸᛳ` | `SecureSurfaceContainer` | 防截屏安全 SurfaceView 容器：构造器调用 setSecure(true)、setZOrderOnTop(true)，通过 SurfaceControlViewHost 接管独立 App 设置页整棵 FrameLayout 视图树并封装为 SurfacePackage，使图层带 SurfaceControl.SECURE 标志不被普通截屏/录屏合成 | source_decoded/sources/yyds/ᲀᲈᛸᛳ.java；构造器 setSecure(true)/setZOrderOnTop(true)；方法 ᛸᛲᛵᲁ(ViewGroup) 把原 root 从 parent 摘除并交给 SurfaceControlViewHost.setView；MainActivity.onCreate 在 SDK>=31 用其替换 setContentView 的 root |
| `yyds.ᛴᛸᛳᛵ` | `yyds/ᛴᛸᛳᛵ` | `DialogSecureOnShowListener` | Dialog 共享 OnShowListener（构造参数含 AlertDialog 与 byte 分支码）：onShow 中 case 3 对 window 调 Java addFlags(0x2000 FLAG_SECURE)，case 0/1/2 调 ᛲᛲᛸᛴ 的 native 图层隐藏方法 | source_decoded/sources/yyds/ᛴᛸᛳᛵ.java；特征字符串: getDecorView(...)；onShow 方法含 getWindow/getDecorView，case3 const 0x2000；case 调用 ᛲᛲᛸᛴ->ᲁᲈᛳᛸ(View) 与 ᛲᛴᲁᛷ(Window,Object) |
| `yyds.ᛴᛴᛷᛸ` | `yyds/ᛴᛴᛷᛸ` | `SdkCompatBridge` | Android SDK 高版本兼容桥（R8 合并类）：包含 MainActivity 在 SDK>=33 禁用最近任务截图的辅助方法 ᛵᛷᛶ(MainActivity)、PackageManager flags 兼容、OnBackInvokedDispatcher 预测性返回兼容等 | source_decoded/sources/yyds/ᛴᛴᛷᛸ.java；方法 ᛵᛷᛶ(Lcom/ss/android/ugc/awemes/MainActivity;)V 对应 setRecentsScreenshotEnabled(false)（subnotes/02_hidden_region.md @20-23） |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛲᛲᛸᛴ` | `ᲁᲈᛳᛸ(Landroid/view/View;)V` | `hideViewLayerNative` | native 图层隐藏入口（fn=0x2d3e00）：被 Dialog OnShowListener case0 调用，内部查 WeakHashMap 并调 View/SurfaceControl 处理方法 | source_decoded/sources/yyds/ᛲᛲᛸᛴ.java；smali: apktool_out/smali/yyds/ᛲᛲᛸᛴ.smali；native 方法（JNI/Dex2C 实现） |
| `yyds.ᛲᛲᛸᛴ` | `ᛲᛴᲁᛷ(Landroid/view/Window;Ljava/lang/Object;)V` | `applyWindowSurfaceProtectionNative` | Window 图层保护入口（fn=0x2b9628 / 0x2d385c 等重载之一）：内部取 Window.getDecorView() 后对 View/SurfaceControl 做隐藏处理（被 OnShowListener 调用） | source_decoded/sources/yyds/ᛲᛲᛸᛴ.java；smali: apktool_out/smali/yyds/ᛲᛲᛸᛴ.smali；native 方法（JNI/Dex2C 实现） |
| `yyds.ᛲᛲᛸᛴ` | `ᲇᛸᛵᛶ(Ljava/lang/Object;)Landroid/view/SurfaceControl;` | `obtainSurfaceControlNative` | native 方法（fn=0x2d68dc）：通过反射/JNI 从目标对象（ViewRootImpl 等）提取 SurfaceControl 实例 | source_decoded/sources/yyds/ᛲᛲᛸᛴ.java；smali: apktool_out/smali/yyds/ᛲᛲᛸᛴ.smali；native 方法（JNI/Dex2C 实现） |
| `yyds.ᛲᛲᛸᛴ` | `ᲇᛲᛲᛳ(Ljava/lang/Object;)V` | `applySkipScreenshotOnSurfaceNative` | native 方法（fn=0x2d49d0）：先调 ᲇᛸᛵᛶ(Object)SurfaceControl 取得 SurfaceControl，再执行图层属性设置（配合 <clinit> 缓存的 setSkipScreenshot） | source_decoded/sources/yyds/ᛲᛲᛸᛴ.java；smali: apktool_out/smali/yyds/ᛲᛲᛸᛴ.smali；native 方法（JNI/Dex2C 实现） |
| `yyds.ᛲᛲᛸᛴ` | `ᛷᲈᛸᲀ(Ljava/lang/String;Ljava/lang/Throwable;)V` | `logNativeBridgeError` | native 日志方法（fn=0x2c02d0）：内部调用 SystemClock.uptimeMillis 并记录 native 桥异常 | source_decoded/sources/yyds/ᛲᛲᛸᛴ.java；smali: apktool_out/smali/yyds/ᛲᛲᛸᛴ.smali；native 方法（JNI/Dex2C 实现） |
| `yyds.ᲀᲈᛸᛳ` | `ᛸᛲᛵᲁ(Landroid/view/ViewGroup;)V` | `attachSecureSurfaceHost` | 将外部传入的原设置 root ViewGroup 从父容器摘除并交由内部 SurfaceControlViewHost.setView 托管显示 | source_decoded/sources/yyds/ᲀᲈᛸᛳ.java；方法内字符串: view |
| `yyds.ᛴᛸᛳᛵ` | `onShow(Landroid/content/DialogInterface;)V` | `onDialogShowSecure` | Dialog OnShow 回调：按 switch 分支为弹窗 Window 添加 FLAG_SECURE(0x2000) 或调用 ᛲᛲᛸᛴ native 图层隐藏桥 | source_decoded/sources/yyds/ᛴᛸᛳᛵ.java；方法内字符串: getDecorView(...) |

## 语音合成(TTS)、语音替换与表情（`audio_tts_emoji`，类 11 / 方法 20）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛷᛶᛱ` | `yyds/ᛳᛷᛶᛱ` | `TtsHistoryStore` | TTS 语音历史记录存储：使用 MMKV（key 'tts_history_list'、目录/前缀 'tts_audio'）读写历史 JSON 数组（字段 mark/text/voiceId/voiceName/audioFilePath/duration/createTime） | source_decoded/sources/yyds/ᛳᛷᛶᛱ.java；特征字符串: 添加TTS历史记录:  / , 路径:  / , 时长: ；字符串 'tts_history_list'、'tts_audio'、'添加TTS历史记录: '、'保存TTS历史记录失败'、'历史记录已保存，当前总数: ' |
| `yyds.ᲈᛲᛴᛷ` | `yyds/ᲈᛲᛴᛷ` | `TtsAudioFileStore` | TTS 音频文件写入器：把合成后的音频字节写入文件并记录文件大小，处理写入失败异常 | source_decoded/sources/yyds/ᲈᛲᛴᛷ.java；特征字符串: TTS音频已保存, 大小: ；字符串 'TTS音频已保存, 大小: '、'音频文件保存失败'、'下载失败: ' |
| `yyds.ᲁᛸᛲᛶ` | `yyds/ᲁᛸᛲᛶ` | `CommentVoiceTrimmer` | 评论语音时长裁剪与提交器：显示最长允许秒数、按选中片段裁剪音频时长并提交评论语音 | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；特征字符串: 评论语音最长  /  秒，超时音频可裁剪后使用 / 裁剪语音；字符串 '评论语音最长 '、' 秒，超时音频可裁剪后使用'、'裁剪语音'、'提交评论语音失败' |
| `yyds.ᛵᛲᛷᛴ` | `yyds/ᛵᛲᛷᛴ` | `CommentVoiceTranscoder` | 评论语音格式标准化转码器：将输入音频转码为抖音评论兼容格式并读取时长 | source_decoded/sources/yyds/ᛵᛲᛷᛴ.java；特征字符串: 0个文件 / 个文件夹 / 个文件；字符串 '评论语音标准化转码失败'、'无法读取音频时长，请重新生成' |
| `yyds.ᛱᲇᲇᲀ` | `yyds/ᛱᲇᲇᲀ` | `ChatVoicePanelInjector` | 聊天语音替换面板注入辅助：定位聊天加号控件与语音气泡容器，挂载自定义语音选择/替换入口 | source_decoded/sources/yyds/ᛱᲇᲇᲀ.java；含 1 个 native 方法；特征字符串: 聊天加号控件创建结果为空 / 聊天语音替换容器未找到；字符串 '聊天加号控件创建结果为空'、'读取聊天语音气泡失败 '、'聊天语音替换容器未找到' |
| `yyds.ᛶᲇᛸᲇ` | `yyds/ᛶᲇᛸᲇ` | `AudioMediaCodecTranscoder` | 评论语音 MediaCodec 解码->编码->MediaMuxer 封装 M4A 的音频转码器：含超时保护、时长校验与 comment_audio_ 临时文件处理 | source_decoded/sources/yyds/ᛶᲇᛸᲇ.java；特征字符串: 音频编码器无响应 / 复用器尚未启动 / 无法读取编码输出；MediaCodec / MediaMuxer / '音频编码器无响应' / '音频转码超时' |
| `yyds.ᛲᲀᛳᛶ` | `yyds/ᛲᲀᛳᛶ` | `VoiceOverrideController` | 语音覆盖/替换控制辅助：读取直播间信息、直接发送聊天语音、应用 '覆盖已启用，重启抖音后完整生效' 开关 | source_decoded/sources/yyds/ᛲᲀᛳᛶ.java；特征字符串: 直播间信息 / 原因 / 替换语音 ；字符串 '读取直播间信息失败'、'直播间信息'、'直接发送聊天语音失败 '、'覆盖已启用，重启抖音后完整生效' |
| `yyds.ᛸᛸᲈᛶ` | `yyds/ᛸᛸᲈᛶ` | `FavoriteEmojiDeleter` | 收藏表情批量删除器：调用抖音表情服务删除收藏表情并反馈批量删除失败数量 | source_decoded/sources/yyds/ᛸᛸᲈᛶ.java；特征字符串: 请先选择要删除的表情 / 删除请求已提交；字符串 '删除失败: 抖音删除接口不可用'、'删除失败: 抖音表情服务未初始化'、'批量删除收藏表情失败, count=' |
| `yyds.ᛳᛷᲁᲈ` | `yyds/ᛳᛷᲁᲈ` | `FavoriteEmojiSyncer` | 收藏表情同步加载器：读取当前账号爱心/收藏表情列表并显示 '正在读取收藏表情…'/'暂无收藏表情' 状态 | source_decoded/sources/yyds/ᛳᛷᲁᲈ.java；特征字符串: 暂未选择 / 已选  /  个，将在发送时随机选择；字符串 '正在同步我的收藏…'、'正在读取收藏表情…'、'当前账号暂无收藏' |
| `yyds.ᛶᲀᛱᛴ` | `yyds/ᛶᲀᛱᛴ` | `EmojiParseBridge` | 小表情解析桥：调用抖音原生 EmojiViewHelper 解析文本中的小表情资源 | source_decoded/sources/yyds/ᛶᲀᛱᛴ.java；特征字符串: 小表情已使用抖音解析器 / 小表情资源未找到: ；字符串 '小表情已使用抖音解析器'、'com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper' |
| `yyds.ᛷᛳᛸᛲ` | `yyds/ᛷᛳᛸᛲ` | `CommentVoiceEntryHookHelper` | 评论语音入口长按注入辅助：在评论面板就绪后挂载长按语音入口并管理音频目录 | source_decoded/sources/yyds/ᛷᛳᛸᛲ.java；特征字符串: 当前评论面板未就绪 / 选择音频 / 评论语音入口长按 ；字符串 '当前评论面板未就绪'、'评论语音入口长按 '、'长按目录: ' |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛷᛶᛱ` | `ᲈᛵᲇᛶ()Ljava/util/List;` | `loadTtsHistoryList` | 从 MMKV 'tts_history_list' 读取 TTS 历史记录列表并解析为对象集合 | source_decoded/sources/yyds/ᛳᛷᛶᛱ.java；方法内字符串: tts_history_list / id / text / getString(...) |
| `yyds.ᛳᛷᛶᛱ` | `ᛶᛴᛵᲁ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V` | `addTtsHistoryRecord` | 新增一条 TTS 历史记录（文本、音色ID/名称、音频路径、时长）并持久化到 MMKV | source_decoded/sources/yyds/ᛳᛷᛶᛱ.java；方法内字符串: text / voiceId / voiceName / audioFilePath |
| `yyds.ᛳᛷᛶᛱ` | `ᲇᛲᛲᛳ(Ljava/util/ArrayList;)V` | `saveTtsHistoryList` | 把 TTS 历史记录（id/text/voiceId/voiceName/audioFilePath/duration/createTime）序列化为 JSON 写入 MMKV('tts_history_list') | source_decoded/sources/yyds/ᛳᛷᛶᛱ.java；方法内字符串: id / text / voiceId / voiceName |
| `yyds.ᲈᛲᛴᛷ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `saveTtsAudioFile` | 把合成的 TTS 音频字节保存为 .mp3 文件并记录保存大小日志 | source_decoded/sources/yyds/ᲈᛲᛴᛷ.java；方法内字符串: getName(...) / ROOT / toLowerCase(...) / .mp3；特征匹配串: 'TTS音频已保存'（按精确签名唯一命中） |
| `yyds.ᛶᲇᛸᲇ` | `ᛲᛲᛸᲈ(Landroid/media/MediaCodec;Landroid/media/MediaCodec$BufferInfo;Lyyds/ᲇᲇᛱᛱ;Lyyds/ᛷᛷᛳᛸ;Landroid/media/MediaMuxer;Lyyds/ᲇᲇᛱᛱ;)I` | `drainAudioEncoderOutput` | 从 MediaCodec 编码器输出缓冲区读取编码后数据（带无响应超时检测）并交给 MediaMuxer | source_decoded/sources/yyds/ᛶᲇᛸᲇ.java；方法内字符串: 音频编码器无响应；特征匹配串: '音频编码器无响应'（按精确签名唯一命中） |
| `yyds.ᛶᲇᛸᲇ` | `ᲇᛲᛲᛳ(Ljava/io/File;)Lyyds/ᛳᛴᛸ;` | `readAudioTrackFormat` | 使用 MediaExtractor 读取音频文件轨道 mime 与 durationUs 信息 | source_decoded/sources/yyds/ᛶᲇᛸᲇ.java；方法内字符串: file / getTrackFormat(...) / mime / durationUs；特征匹配串: '读取音频信息失败'（按精确签名唯一命中） |
| `yyds.ᛶᲇᛸᲇ` | `ᲇᛸᛵᛶ(Lyyds/ᛶᲇᛸᲇ;Ljava/io/File;Ljava/io/File;JJI)Lyyds/ᛳᛴᛵᛴ;` | `transcodeAudioSegmentToM4a` | 解码源音频指定区间并经 MediaCodec 编码封装为 M4A 输出文件 | source_decoded/sources/yyds/ᛶᲇᛸᲇ.java；方法内字符串: sourceFile / outputFile / 无法覆盖已有导出文件 / getTrackFormat(...)；特征匹配串: '无法覆盖已有导出文件'（按精确签名唯一命中） |
| `yyds.ᛱᲇᲇᲀ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `hookChatPlusPanelVoiceEntry` | native Hook 回调：拦截聊天加号面板控件创建结果并注入/接管自定义语音入口 | source_decoded/sources/yyds/ᛱᲇᲇᲀ.java；smali: apktool_out/smali/yyds/ᛱᲇᲇᲀ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a0524）；方法内字符串: substring(...) / message / $this$hookAfter / it；特征匹配串: '聊天加号控件创建结果为空'（按精确签名唯一命中） |
| `yyds.ᛸᛸᲈᛶ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `deleteSelectedFavoriteEmojis` | 批量删除用户在收藏表情面板勾选的表情（调用抖音删除接口并提示'删除请求已提交'） | source_decoded/sources/yyds/ᛸᛸᲈᛶ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / emojis / 删除失败: 抖音删除接口不可用 / 请先选择要删除的表情；特征匹配串: '请先选择要删除的表情'（按精确签名唯一命中） |
| `yyds.ᛳᛷᲁᲈ` | `ᛷᲈᛸᲀ(Lyyds/ᛶᲀᛳᛲ;Lyyds/ᲇᲇᛱᛱ;Lyyds/ᛳᲇᲁᛱ;Landroid/widget/TextView;Lcom/android/app/CustomRecyclerView;Landroid/widget/TextView;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/List;Z)V` | `syncFavoriteEmojiList` | 从抖音服务端同步当前账号收藏表情列表并刷新分组 UI | source_decoded/sources/yyds/ᛳᛷᲁᲈ.java；方法内字符串: 正在同步我的收藏… / 当前账号暂无收藏 / 共  /  个收藏；特征匹配串: '正在同步我的收藏…'（按精确签名唯一命中） |
| `yyds.ᛳᛷᲁᲈ` | `ᛲᛲᛸᲈ(Lyyds/ᲁᲀᛵᲇ;Lyyds/ᛶᲀᛳᛲ;)V` | `updateRandomEmojiSelectionHint` | 更新收藏表情随机发送选择提示（'暂未选择' / '已选 N 个，将在发送时随机选择'） | source_decoded/sources/yyds/ᛳᛷᲁᲈ.java；方法内字符串: 暂未选择 / 已选  /  个，将在发送时随机选择；特征匹配串: '将在发送时随机选择'（按精确签名唯一命中） |
| `yyds.ᛳᛷᲁᲈ` | `ᲇᛲᛲᛳ(Landroid/content/Context;Lyyds/ᲀᛷᛶᛳ;Lyyds/ᛷᛲᲁᛶ;)V` | `buildEmojiSourcePickerDialog` | 构建表情来源选择面板（来自网络/网易云/抖机灵等第三方表情包源） | source_decoded/sources/yyds/ᛳᛷᲁᲈ.java；方法内字符串: inflate(...) / 动画 / 漫画 / 游戏；特征匹配串: '来自网络'（按精确签名唯一命中） |
| `yyds.ᛶᲀᛱᛴ` | `ᛲᛲᛸᲈ(Landroid/widget/TextView;Ljava/lang/String;)V` | `parseEmojiWithDouyinParser` | 调用抖音自带小表情解析器替换 TextView 中的 Emoji Span | source_decoded/sources/yyds/ᛶᲀᛱᛴ.java；方法内字符串: Start index out of bounds: 0, input length: ；特征匹配串: '小表情已使用抖音解析器'（按精确签名唯一命中） |
| `yyds.ᛷᛳᛸᛲ` | `onLongClick(Landroid/view/View;)Z` | `onCommentVoiceEntryLongPress` | 处理评论语音入口长按事件：面板未就绪时拦截，否则打开音频文件选择器 | source_decoded/sources/yyds/ᛷᛳᛸᛲ.java；方法内字符串: dismiss / <this> / callMethod error / message；特征匹配串: '当前评论面板未就绪'（按精确签名唯一命中） |
| `yyds.ᲁᛸᛲᛶ` | `ᛶᛲᲁᲀ(Ljava/io/File;J)V` | `showAudioTrimDialog` | 弹出'裁剪语音'对话框让用户截取不超过指定秒数的片段（导出转 M4A） | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；方法内字符串: context / sourceFile / onPrepared / 裁剪语音；精确签名命中串: '裁剪语音' |
| `yyds.ᲁᛸᛲᛶ` | `ᛶᛴᛵᲁ()V` | `clearTtsVoiceListCache` | 清除本地缓存的 TTS 音色列表（tts_voice_list_cache_1/2）并重新加载音色 | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；方法内字符串: tts_voice_list_cache_1 / tts_voice_list_cache_2 / 已清除音色缓存，正在重新加载...；精确签名命中串: '已清除音色缓存' |
| `yyds.ᲁᛸᛲᛶ` | `ᛸᛳᛱᛷ(Ljava/io/File;)J` | `probeAudioDurationMs` | 读取音频文件时长，失败时捕获异常返回默认值 | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；方法内字符串: 获取音频时长失败 / message / throwable；精确签名命中串: '获取音频时长失败' |
| `yyds.ᲁᛸᛲᛶ` | `ᲁᲈᛳᛸ()V` | `validateCommentAudioDuration` | 校验所选语音片段时长是否超过评论语音最长秒数限制 | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；方法内字符串: 评论语音最长  /  秒，超时请裁剪后使用；精确签名命中串: '评论语音最长' |
| `yyds.ᲁᛸᛲᛶ` | `ᲇᛸᛵᛶ(Ljava/io/File;)V` | `previewAudioFile` | 初始化播放器预览所选音频文件并处理'音频预览失败'异常 | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；方法内字符串: 00:00 / --:-- / 初始化播放器失败 / message；精确签名命中串: '初始化播放器失败' |
| `yyds.ᲁᛸᛲᛶ` | `ᲈᛵᲇᛶ(Ljava/io/File;)V` | `submitCommentVoiceAudio` | 将裁剪/转换后的音频提交给评论语音发送流程 | source_decoded/sources/yyds/ᲁᛸᛲᛶ.java；方法内字符串: 提交评论语音失败 / message / throwable / 音频使用失败，请重试；精确签名命中串: '提交评论语音失败' |

## 配置体系与偏好存储（`config_system`，类 9 / 方法 20）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛷᛸᛵᛴ` | `yyds/ᛷᛸᛵᛴ` | `ModuleConfigProperties` | 全局功能配置属性注册表：100+ 个 public static ᲈᲀᲈᲀ 属性委托字段（对应 homeTopKeyWord、hideHomeTopRedDot、homeBottomKeyWord 等配置 key）与 106 个 native 读写方法 | source_decoded/sources/yyds/ᛷᛸᛵᛴ.java；含 106 个 native 方法；特征字符串: {time} 发布地: {location} / 经验/探索/商城/拍摄/朋友 / 反馈图标（测试版才有）；<clinit> 每个配置构造 new ᲇᛶᛲᛵ(ᛷᛸᛵᛴ.class, 属性名, 'getXxx()L...;', 0) 并经 ᲁᲇᛸᲁ.ᲈᛵᲇᛶ 处理 |
| `yyds.ᲇᛶᛲᛵ` | `yyds/ᲇᛶᛲᛵ` | `ConfigPropertyReference` | Kotlin PropertyReference1 子类（反射属性引用描述对象），仅用于配置属性的名称/getter 签名校验载体；get() 抛 'Kotlin reflection is not yet supported' | source_decoded/sources/yyds/ᲇᛶᛲᛵ.java；extends Kotlin PropertyReference1（ᛴᛸᲇᛲ），构造 super(i, cls, name, signature, 0)，'Kotlin reflection is not yet supported...' |
| `yyds.ᲁᲇᛸᲁ` | `yyds/ᲁᲇᛸᲁ` | `KotlinReflectionStub` | Kotlin Reflection 兼容桩：尝试 Class.forName('kotlin.reflect.jvm.internal.ReflectionFactoryImpl')，对配置 PropertyReference1 的注册方法 ᲈᛵᲇᛶ 实际只触发 getClass() 空操作（运行时精简/混淆残留） | source_decoded/sources/yyds/ᲁᲇᛸᲁ.java；源码 <clinit> Class.forName('kotlin.reflect.jvm.internal.ReflectionFactoryImpl')；ᲈᛵᲇᛶ(ᲇᛶᛲᛵ) 方法体仅 getClass() |
| `yyds.ᲈᲀᲈᲀ` | `yyds/ᲈᲀᲈᲀ` | `ObservableConfigDelegate` | 可观察配置属性委托（Kotlin ReadWriteProperty 风格）：持有默认值、getter/setter 函数引用（ᛶᲀᲇᲁ），读值调 getValue，写值更新 lastModified 时间戳（System.currentTimeMillis），支持注册属性变更监听 | source_decoded/sources/yyds/ᲈᲀᲈᲀ.java；特征字符串: getter；构造参数标记 'getter'/'setter'，getValue 参数 'property'，setValue 写 ᛸᛲᛵᲁ = System.currentTimeMillis() |
| `yyds.ᲈᛶᲇᛷ` | `yyds/ᲈᛶᲇᛷ` | `MmkvInstanceHolder` | 懒加载加密 MMKV 实例持有者：通过 ᛶᲇᲁᲇ case 26/27/28 懒初始化 3 个 MMKV（'city'、'dexkit'、'config'），并声明 native 默认实例访问器 ᛶᛴᛵᲁ() | source_decoded/sources/yyds/ᲈᛶᲇᛷ.java；含 1 个 native 方法；静态字段 3 个 ᛷᲀᛲᛶ 分别包装 new ᛶᲇᲁᲇ(26)/(27)/(28)；native ᛶᛴᛵᲁ()MMKV |
| `yyds.ᛶᲇᲁᲇ` | `yyds/ᛶᲇᲁᲇ` | `LazyHostAndConfigProvider` | 懒加载提供者 lambda 分发类（实现 Function0 接口 ᛷᛲᲁᛶ，byte case 0..28）：case 5 返回 getRemotePreferences('xy')；case 26/27/28 返回加密 MMKV 'city'/'dexkit'/'config'（cryptKey 分别经 base64 解码后 %uXXXX 转为 '你看我'/'大佬'/'代码干嘛'，模式字节 2）；其余 case 懒解析 DexKit 方法/字段/Handler | source_decoded/sources/yyds/ᛶᲇᲁᲇ.java；特征字符串: com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent / getRemotePreferences(...)；case 5 getRemotePreferences('xy')；case 26 'city'+密钥'你看我'、case 27 'dexkit'+密钥'大佬'、case 28 'config'+密钥'代码干嘛'，mmkvWithID(...) |
| `yyds.ᛸᛲᛱᛱ` | `yyds/ᛸᛲᛱᛱ` | `RemotePreferencesClient` | 跨进程 SharedPreferences 客户端实现：通过 IXposedService Binder（接口描述符 'io.github.libxposed.service.IXposedService'，transaction code 21）拉取指定名称远程偏好 map 并缓存为不可变 Map，edit() 返回远程编辑器 ᛶᛴᛳᛶ，供独立 App 侧无宿主环境读写远程配置 | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java；源码 implements SharedPreferences；构造参数 (ᛶᛵᲀᛱ, String 偏好名)；transact(21) 返回 Bundle.getSerializable('map') |
| `yyds.ᛶᛴᛳᛶ` | `yyds/ᛶᛴᛳᛶ` | `RemotePreferencesEditor` | 远程 SharedPreferences.Editor 实现：将 putString/putBoolean/remove/clear 累积为 Bundle 变更集，commit() 同步提交，apply() 通过单线程 Executor 异步投递到 Xposed 服务侧 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；implements SharedPreferences.Editor，构造参数 ᛸᛲᛱᛱ；commit 调 ᲈᛵᲇᛶ(Bundle)，apply 调 execute |
| `yyds.ᲈᛶᛸᛱ` | `yyds/ᲈᛶᛸᛱ` | `CategoryTagPrefsStore` | 视频分类标签收藏的普通 SharedPreferences('category_preferences') 存取：记录上次选中分类、自定义分类列表及初始化标记（默认含美食/旅行/学习等13个分类） | source_decoded/sources/yyds/ᲈᛶᛸᛱ.java；特征字符串: ❤️ 美女 / \ 有趣 / ⏰ 稍后再看；category_preferences / last_selected_category |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲈᲀᲈᲀ` | `ᛶᛴᛵᲁ(Lyyds/ᛳᛲᲇᲇ;)Ljava/lang/Object;` | `getConfigValue` | 配置委托 getValue：返回配置当前值（内部经 getter 委托读写底层存储） | source_decoded/sources/yyds/ᲈᲀᲈᲀ.java；方法内字符串: property |
| `yyds.ᲈᲀᲈᲀ` | `ᲇᛲᛲᛳ(Lyyds/ᛳᛲᲇᲇ;Ljava/lang/Object;)V` | `setConfigValue` | 配置委托 setValue：写入新配置值并更新最后修改时间戳 | source_decoded/sources/yyds/ᲈᲀᲈᲀ.java；方法内字符串: property |
| `yyds.ᲈᲀᲈᲀ` | `ᲈᛵᲇᛶ(Lyyds/ᛳᛲᲇᲇ;)V` | `registerConfigListener` | 注册配置变更监听器到全局监听表 | source_decoded/sources/yyds/ᲈᲀᲈᲀ.java；方法内字符串: property |
| `yyds.ᛶᲇᲁᲇ` | `ᲈᛵᲇᛶ()Ljava/lang/Object;` | `invokeLazyProvider` | 按 byte 分支码惰性产出依赖对象（分支5返回 getRemotePreferences('xy')，分支26/27/28 返回加密 MMKV） | source_decoded/sources/yyds/ᛶᲇᲁᲇ.java；方法内字符串: Unexpected call to default provider |
| `yyds.ᛸᛲᛱᛱ` | `edit()Landroid/content/SharedPreferences$Editor;` | `editRemotePreferences` | 创建远程配置编辑器 RemotePreferencesEditor（Bundle 累积后跨 Binder 提交） | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java |
| `yyds.ᛸᛲᛱᛱ` | `getAll()Ljava/util/Map;` | `getAllRemotePreferences` | 通过 IXposedService Binder 拉取指定名称远程偏好全部键值并缓存为不可变 Map | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java |
| `yyds.ᛸᛲᛱᛱ` | `ᛶᛴᛵᲁ(Lyyds/ᛶᛵᲀᛱ;Ljava/lang/String;)Lyyds/ᛸᛲᛱᛱ;` | `createRemotePreferencesClient` | 静态工厂：为给定 XposedService 与偏好文件名创建跨进程 SharedPreferences 客户端 | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java；方法内字符串: io.github.libxposed.service.IXposedService / map / Framework returns null |
| `yyds.ᛶᛴᛳᛶ` | `commit()Z` | `commitRemoteEdits` | 将累积的键值修改打包为 Bundle 同步提交到宿主侧远程偏好 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java |
| `yyds.ᛶᛴᛳᛶ` | `apply()V` | `applyRemoteEditsAsync` | 异步提交累积的键值修改到 Executor 线程执行 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java |
| `yyds.ᲈᛶᛸᛱ` | `ᛸᛲᛵᲁ(Landroid/content/Context;)Landroid/content/SharedPreferences;` | `getCategorySharedPreferences` | 返回普通 SharedPreferences 'category_preferences'（存储用户自定义视频分类标签与上次选中分类） | source_decoded/sources/yyds/ᲈᛶᛸᛱ.java；方法内字符串: category_preferences / getSharedPreferences(...) |
| `yyds.ᛸᛲᛱᛱ` | `getBoolean(Ljava/lang/String;Z)Z` | `getRemoteBoolean` | 远程偏好读取 boolean：缓存命中直接返回，否则经 XposedService Binder 跨进程查询 | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java |
| `yyds.ᛸᛲᛱᛱ` | `getInt(Ljava/lang/String;I)I` | `getRemoteInt` | 远程偏好读取 int：优先读本地缓存 Map，未命中走 Binder 远程查询 | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java |
| `yyds.ᛸᛲᛱᛱ` | `contains(Ljava/lang/String;)Z` | `containsRemoteKey` | 查询远程偏好是否包含指定 key（走缓存与远端 getAll） | source_decoded/sources/yyds/ᛸᛲᛱᛱ.java |
| `yyds.ᛶᛴᛳᛶ` | `ᛶᛴᛵᲁ()Landroid/os/Bundle;` | `packRemoteChangesBundle` | 把本地累积的 put/remove/clear 变更打包成跨进程传输用的 Bundle | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；方法内字符串: clear / delete / put |
| `yyds.ᛶᛴᛳᛶ` | `ᲈᛵᲇᛶ(Landroid/os/Bundle;)Z` | `commitBundleOverBinder` | 将打包好的变更 Bundle 通过 XposedService Binder 同步提交到宿主侧远程偏好并返回是否成功 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；方法内字符串: RemotePreferences / Failed to commit changes to framework |
| `yyds.ᛶᛴᛳᛶ` | `putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;` | `putString` | 暂存字符串类型的远程配置修改到本地待提交表 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；实现 android.content.SharedPreferences.Editor 接口方法 |
| `yyds.ᛶᛴᛳᛶ` | `putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;` | `putInt` | 暂存 int 类型的远程配置修改到本地待提交表 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；实现 android.content.SharedPreferences.Editor 接口方法 |
| `yyds.ᛶᛴᛳᛶ` | `putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;` | `putBoolean` | 暂存 boolean 类型的远程配置修改到本地待提交表 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；实现 android.content.SharedPreferences.Editor 接口方法 |
| `yyds.ᛶᛴᛳᛶ` | `remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;` | `removeKey` | 暂存删除指定 key 的远程配置修改 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；实现 android.content.SharedPreferences.Editor 接口方法 |
| `yyds.ᛶᛴᛳᛶ` | `clear()Landroid/content/SharedPreferences$Editor;` | `clearAll` | 暂存清空全部远程配置的修改 | source_decoded/sources/yyds/ᛶᛴᛳᛶ.java；实现 android.content.SharedPreferences.Editor 接口方法 |

## DexKit 定位与目标解析（`dexkit_resolver`，类 3 / 方法 70）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᲈᛵᛷ` | `yyds/ᛴᲈᛵᛷ` | `DexKitFeatureTargetEnum` | DexKit 目标功能枚举表（571 个枚举常量）：每个常量携带方法标识名（如 getEncodeLivePhoto）、中文功能标签（如 '实况'、'首页底部菜单'、'评论区水印'）与布尔标志，供 Hook 基类与 native DexKit 定位使用 | source_decoded/sources/yyds/ᛴᲈᛵᛷ.java；含 2 个 native 方法；特征字符串: 实况 / 首页标签 / 首页顶部标签；<clinit> 三联组 'GET_ENCODE_LIVE_PHOTO'/'getEncodeLivePhoto'/'实况'、'首页顶部标签'、'模块设置'、'INIT_KEVA' 等 571 项 |
| `yyds.ᛸᛳᛱ` | `yyds/ᛸᛳᛱ` | `DexKitMethodResolver` | DexKit 方法/类解析门面：68 个 native 方法（每个对应一类功能目标，内部字符串含 'getXxx' 标识与中文标签），以及按 ᛴᲈᛵᛷ 枚举入参返回方法描述 ᲁᛷᲁᛳ、类名描述 ᛱᛳᛳᛵ 或字段描述 ᛱᲀᛳᲀ 的通用解析方法 | source_decoded/sources/yyds/ᛸᛳᛱ.java；含 68 个 native 方法；特征字符串: 附近吃喝玩乐 / 搜索中间页热榜开关 / 主页 作品视图；native 方法逐个含 'getCommentTreeFlatten'/'评论树过滤'、'getHomeTopRedPoint' 等标签；解析结果走 MMKV 'dexkit' 缓存 |
| `yyds.ᲁᛷᲁᛳ` | `yyds/ᲁᛷᲁᛳ` | `DexTargetMethodRef` | DexKit 目标方法描述封装：保存解析得到的签名描述字符串，提供按 ClassLoader 解析出 java.lang.reflect.Method 或 Constructor、以及有效性检查 ᛸᛲᛵᲁ()Z | source_decoded/sources/yyds/ᲁᛷᲁᛳ.java；方法 ᲈᛵᲇᛶ(ClassLoader, Boolean)Method、ᛶᛴᛵᲁ(ClassLoader)Constructor、字段 String 描述，被 BaseFeatureHook.hookBefore/hookAfter 调用 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲁᛷᲁᛳ` | `ᲈᛵᲇᛶ(Ljava/lang/ClassLoader;Ljava/lang/Boolean;)Ljava/lang/reflect/Method;` | `resolveTargetMethod` | 按封装的签名描述在给定 ClassLoader 中解析出目标 java.lang.reflect.Method | source_decoded/sources/yyds/ᲁᛷᲁᛳ.java；方法内字符串: <clinit> / Method  /  not found /  not available: return type missing |
| `yyds.ᲁᛷᲁᛳ` | `ᛶᛴᛵᲁ(Ljava/lang/ClassLoader;)Ljava/lang/reflect/Constructor;` | `resolveTargetConstructor` | 按封装的签名描述在给定 ClassLoader 中解析出目标 Constructor | source_decoded/sources/yyds/ᲁᛷᲁᛳ.java；方法内字符串: Constructor  / )V /  not found /  not available: parameter type(s) missing |
| `yyds.ᲁᛷᲁᛳ` | `ᛸᛲᛵᲁ()Z` | `isTargetResolvedValid` | 检查目标方法/构造器描述是否非空有效 | source_decoded/sources/yyds/ᲁᛷᲁᛳ.java；方法内字符串: <init> |
| `yyds.ᛸᛳᛱ` | `ᛱᛸᛷᛸ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentNestedLayoutAnimateVisibility` | DexKit 目标方法解析器：定位功能“评论面板显隐动画”（DexKit 标识 getCommentNestedLayoutAnimateVisibility），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2bfc）；方法内字符串: getCommentNestedLayoutAnimateVisibility / 评论面板显隐动画；解析器字符串标签: getCommentNestedLayoutAnimateVisibility / 评论面板显隐动画 |
| `yyds.ᛸᛳᛱ` | `ᛱᲀᛲᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveNearbyFeedDistanceRender` | DexKit 目标方法解析器：定位功能“附近吃喝玩乐”（DexKit 标识 nearbyFeedDistanceRender），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e42e4）；方法内字符串: nearbyFeedDistanceRender / 附近吃喝玩乐；解析器字符串标签: nearbyFeedDistanceRender / 附近吃喝玩乐 |
| `yyds.ᛸᛳᛱ` | `ᛲᛲᛱᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveStory25ColorRingExp` | DexKit 目标方法解析器：定位功能“禁用头像日常圆环”（DexKit 标识 getStory25ColorRingExp），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e567c）；方法内字符串: getStory25ColorRingExp / 禁用头像日常圆环；解析器字符串标签: getStory25ColorRingExp / 禁用头像日常圆环 |
| `yyds.ᛸᛳᛱ` | `ᛲᛴᲁᛷ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatContactAllFriends` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatContactAllFriends），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1eb0）；方法内字符串: getChatContactAllFriends / 会话选择；解析器字符串标签: getChatContactAllFriends / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᛲᲀᛳᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentInitColorMode` | DexKit 目标方法解析器：定位功能“评论区背景”（DexKit 标识 getCommentInitColorMode），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e5ba0）；方法内字符串: getCommentInitColorMode / 评论区背景；解析器字符串标签: getCommentInitColorMode / 评论区背景 |
| `yyds.ᛸᛳᛱ` | `ᛲᲁᛷᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveSearchMiddlePageRankCloseProvider` | DexKit 目标方法解析器：定位功能“搜索中间页热榜开关”（DexKit 标识 getSearchMiddlePageRankCloseProvider），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e436c）；方法内字符串: getSearchMiddlePageRankCloseProvider / 搜索中间页热榜开关；解析器字符串标签: getSearchMiddlePageRankCloseProvider / 搜索中间页热榜开关 |
| `yyds.ᛸᛳᛱ` | `ᛳᛱᲈᛳ()Lyyds/ᲁᛷᲁᛳ;` | `resolvePostTabRefreshLayout` | DexKit 目标方法解析器：定位功能“主页 作品视图”（DexKit 标识 getPostTabRefreshLayout），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e5704）；方法内字符串: getPostTabRefreshLayout / 主页 作品视图；解析器字符串标签: getPostTabRefreshLayout / 主页 作品视图 |
| `yyds.ᛸᛳᛱ` | `ᛳᛵᲀᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveLiveShowCapsule` | DexKit 目标方法解析器：定位功能“直播发现”（DexKit 标识 liveShowCapsule），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4de9f8）；方法内字符串: liveShowCapsule / 直播发现；解析器字符串标签: liveShowCapsule / 直播发现 |
| `yyds.ᛸᛳᛱ` | `ᛳᛶᲇᛵ()Lyyds/ᲁᛷᲁᛳ;` | `resolveShowCommentList` | DexKit 目标方法解析器：定位功能“显示评论框”（DexKit 标识 showCommentList），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e26bc）；方法内字符串: showCommentList / 显示评论框；解析器字符串标签: showCommentList / 显示评论框 |
| `yyds.ᛸᛳᛱ` | `ᛳᲁᲇ()Lyyds/ᲁᛷᲁᛳ;` | `resolveLongPressFastSpeedHotArea` | DexKit 目标方法解析器：定位功能“长按倍速热区”（DexKit 标识 getLongPressFastSpeedHotArea），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e5130）；方法内字符串: getLongPressFastSpeedHotArea / 长按倍速热区；解析器字符串标签: getLongPressFastSpeedHotArea / 长按倍速热区 |
| `yyds.ᛸᛳᛱ` | `ᛳᲈᲁᛲ()Lyyds/ᛱᛳᛳᛵ;` | `resolveCommentAdViewClass` | DexKit 目标方法解析器：定位功能“过滤评论区广告评论”（DexKit 标识 getCommentAdViewClass），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4def50）；方法内字符串: getCommentAdViewClass / 过滤评论区广告评论；解析器字符串标签: getCommentAdViewClass / 过滤评论区广告评论 |
| `yyds.ᛸᛳᛱ` | `ᛴᛸᲁᛷ()Lyyds/ᲁᛷᲁᛳ;` | `resolveLongPressFastSpeedFullAreaEnabled` | DexKit 目标方法解析器：定位功能“长按倍速热区”（DexKit 标识 getLongPressFastSpeedFullAreaEnabled），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e0608）；方法内字符串: getLongPressFastSpeedFullAreaEnabled / 长按倍速热区；解析器字符串标签: getLongPressFastSpeedFullAreaEnabled / 长按倍速热区 |
| `yyds.ᛸᛳᛱ` | `ᛵᛱᛲᛴ()Lyyds/ᲁᛷᲁᛳ;` | `resolveFluxComponentRootView` | DexKit 目标方法解析器：定位功能“视频控件”（DexKit 标识 getFluxComponentRootView），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1394）；方法内字符串: getFluxComponentRootView / 视频控件；解析器字符串标签: getFluxComponentRootView / 视频控件 |
| `yyds.ᛸᛳᛱ` | `ᛵᛵᛴ()Lyyds/ᲁᛷᲁᛳ;` | `resolveNearbyFeedDistanceShow` | DexKit 目标方法解析器：定位功能“附近吃喝玩乐”（DexKit 标识 nearbyFeedDistanceShow），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2744）；方法内字符串: nearbyFeedDistanceShow / 附近吃喝玩乐；解析器字符串标签: nearbyFeedDistanceShow / 附近吃喝玩乐 |
| `yyds.ᛸᛳᛱ` | `ᛵᛷᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatContactUser` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatContactUser），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4df1c8）；方法内字符串: getChatContactUser / 会话选择；解析器字符串标签: getChatContactUser / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᛵᛸᛵᛴ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentTreeFlatten` | DexKit 目标方法解析器：定位功能“评论树过滤”（DexKit 标识 getCommentTreeFlatten），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e0a0c）；方法内字符串: getCommentTreeFlatten / 评论树过滤；解析器字符串标签: getCommentTreeFlatten / 评论树过滤 |
| `yyds.ᛸᛳᛱ` | `ᛵᲇᛴᲇ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatConversationLoadRemain` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatConversationLoadRemain），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e3210）；方法内字符串: getChatConversationLoadRemain / 会话选择；解析器字符串标签: getChatConversationLoadRemain / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᛶᛱᛳᛸ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatStorageScanInit` | DexKit 目标方法解析器：定位功能“聊天记录导出”（DexKit 标识 getChatStorageScanInit），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e4870）；方法内字符串: getChatStorageScanInit / 聊天记录导出；解析器字符串标签: getChatStorageScanInit / 聊天记录导出 |
| `yyds.ᛸᛳᛱ` | `ᛶᛱᛸᛲ()Lyyds/ᛱᲀᛳᲀ;` | `resolveLongPressFastSpeedRuntimeField` | DexKit 目标方法解析器：定位功能“长按倍速运行时值”（DexKit 标识 getLongPressFastSpeedRuntimeField），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e342c）；方法内字符串: getLongPressFastSpeedRuntimeField / 长按倍速运行时值；解析器字符串标签: getLongPressFastSpeedRuntimeField / 长按倍速运行时值 |
| `yyds.ᛸᛳᛱ` | `ᛶᛱᲇᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveOnRenderFirstFrame` | DexKit 目标方法解析器：定位功能“倍速相关”（DexKit 标识 onRenderFirstFrame），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4df7cc）；方法内字符串: onRenderFirstFrame / 倍速相关；解析器字符串标签: onRenderFirstFrame / 倍速相关 |
| `yyds.ᛸᛳᛱ` | `ᛶᛲᲁᲀ()Lyyds/ᛱᛳᛳᛵ;` | `resolveBaseAdapterClass` | DexKit 目标方法解析器：定位功能“评论过滤”（DexKit 标识 getBaseAdapterClass），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e5414）；方法内字符串: getBaseAdapterClass / 评论过滤；解析器字符串标签: getBaseAdapterClass / 评论过滤 |
| `yyds.ᛸᛳᛱ` | `ᛶᛲᲈᲈ()Lyyds/ᲁᛷᲁᛳ;` | `resolveHidePandaComponentKey` | DexKit 目标方法解析器：定位功能“个人主页 贡献指南标题横幅”（DexKit 标识 getHidePandaComponentKey），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e48f8）；方法内字符串: getHidePandaComponentKey / 个人主页 贡献指南标题横幅；解析器字符串标签: getHidePandaComponentKey / 个人主页 贡献指南标题横幅 |
| `yyds.ᛸᛳᛱ` | `ᛶᛴᛵᲁ()Lyyds/ᲁᛷᲁᛳ;` | `resolveAnimateSmallEmojiResource` | DexKit 目标方法解析器：定位功能“表情动态图”（DexKit 标识 animateSmallEmojiResource），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1700）；方法内字符串: animateSmallEmojiResource / 表情动态图；解析器字符串标签: animateSmallEmojiResource / 表情动态图 |
| `yyds.ᛸᛳᛱ` | `ᛶᛵ()Lyyds/ᲁᛷᲁᛳ;` | `resolveLongPressFastSpeed` | DexKit 目标方法解析器：定位功能“长按倍速”（DexKit 标识 getLongPressFastSpeed），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4df5c8）；方法内字符串: getLongPressFastSpeed / 长按倍速；解析器字符串标签: getLongPressFastSpeed / 长按倍速 |
| `yyds.ᛸᛳᛱ` | `ᛶᛵᛵᛷ()Lyyds/ᛱᲀᛳᲀ;` | `resolveGifSmallEmojiInfoUrl` | DexKit 目标方法解析器：定位功能“表情动态图url”（DexKit 标识 gifSmallEmojiInfoUrl），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e4e44）；方法内字符串: gifSmallEmojiInfoUrl / 表情动态图url；解析器字符串标签: gifSmallEmojiInfoUrl / 表情动态图url |
| `yyds.ᛸᛳᛱ` | `ᛶᛷᛷᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveOnPlaySpeedClick` | DexKit 目标方法解析器：定位功能“切换倍速”（DexKit 标识 getOnPlaySpeedClick），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2198）；方法内字符串: getOnPlaySpeedClick / 切换倍速；解析器字符串标签: getOnPlaySpeedClick / 切换倍速 |
| `yyds.ᛸᛳᛱ` | `ᛶᲈᛸ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentTextSetTextColor` | DexKit 目标方法解析器：定位功能“评论区文字颜色”（DexKit 标识 getCommentTextSetTextColor），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2464）；方法内字符串: getCommentTextSetTextColor / 评论区文字颜色；解析器字符串标签: getCommentTextSetTextColor / 评论区文字颜色 |
| `yyds.ᛸᛳᛱ` | `ᛷᲀᛴᛱ()Lyyds/ᲁᛷᲁᛳ;` | `resolveFeedAvatarColorRingGuard` | DexKit 目标方法解析器：定位功能“禁用头像日常圆环”（DexKit 标识 getFeedAvatarColorRingGuard），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e08f8）；方法内字符串: getFeedAvatarColorRingGuard / 禁用头像日常圆环；解析器字符串标签: getFeedAvatarColorRingGuard / 禁用头像日常圆环 |
| `yyds.ᛸᛳᛱ` | `ᛷᲀᛸᛶ()Lyyds/ᛱᲀᛳᲀ;` | `resolveProfilePostSortAwemeCountField` | DexKit 目标方法解析器：定位功能“个人主页作品排序”（DexKit 标识 getProfilePostSortAwemeCountField），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e086c）；方法内字符串: getProfilePostSortAwemeCountField / 个人主页作品排序；解析器字符串标签: getProfilePostSortAwemeCountField / 个人主页作品排序 |
| `yyds.ᛸᛳᛱ` | `ᛷᲇᛲᛷ()Lyyds/ᲁᛷᲁᛳ;` | `resolveSearchMiddleNaTabView` | DexKit 目标方法解析器：定位功能“搜索中间页原生榜单视图”（DexKit 标识 getSearchMiddleNaTabView），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2e14）；方法内字符串: getSearchMiddleNaTabView / 搜索中间页原生榜单视图；解析器字符串标签: getSearchMiddleNaTabView / 搜索中间页原生榜单视图 |
| `yyds.ᛸᛳᛱ` | `ᛷᲈᛸᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveAutoSkipMarketingChapter` | DexKit 目标方法解析器：定位功能“自动跳过章节广告”（DexKit 标识 getAutoSkipMarketingChapter），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e3188）；方法内字符串: getAutoSkipMarketingChapter / 自动跳过章节广告；解析器字符串标签: getAutoSkipMarketingChapter / 自动跳过章节广告 |
| `yyds.ᛸᛳᛱ` | `ᛸᛲᛱᲀ()Lyyds/ᛱᲀᛳᲀ;` | `resolveSpeedPlayProviderField` | DexKit 目标方法解析器：定位功能“倍速相关”（DexKit 标识 getSpeedPlayProviderField），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e0980）；方法内字符串: getSpeedPlayProviderField / 倍速相关；解析器字符串标签: getSpeedPlayProviderField / 倍速相关 |
| `yyds.ᛸᛳᛱ` | `ᛸᛲᛵᲁ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentAudioFileMethod` | DexKit 目标方法解析器：定位功能“评论区语音替换”（DexKit 标识 commentAudioFileMethod），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e0128）；方法内字符串: commentAudioFileMethod / 评论区语音替换；解析器字符串标签: commentAudioFileMethod / 评论区语音替换 |
| `yyds.ᛸᛳᛱ` | `ᛸᛲᲁᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveModuleAddCondition` | DexKit 目标方法解析器：定位功能“视频控件”（DexKit 标识 moduleAddCondition），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e50a8）；方法内字符串: moduleAddCondition / 视频控件；解析器字符串标签: moduleAddCondition / 视频控件 |
| `yyds.ᛸᛳᛱ` | `ᛸᛳᛱᛷ()Lyyds/ᲁᛷᲁᛳ;` | `resolveForcePlayFinished` | DexKit 目标方法解析器：定位功能“forcePlayFinished”（DexKit 标识 forcePlayFinished），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1130）；方法内字符串: forcePlayFinished；解析器字符串标签: forcePlayFinished |
| `yyds.ᛸᛳᛱ` | `ᛸᛳᛶᲁ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatConversationByIdDb` | DexKit 目标方法解析器：定位功能“聊天记录导出”（DexKit 标识 getChatConversationByIdDb），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2e9c）；方法内字符串: getChatConversationByIdDb / 聊天记录导出；解析器字符串标签: getChatConversationByIdDb / 聊天记录导出 |
| `yyds.ᛸᛳᛱ` | `ᛸᛴᲈᛳ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatImService` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatImService），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1678）；方法内字符串: getChatImService / 会话选择；解析器字符串标签: getChatImService / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᛸᛷᛶᛳ()Lyyds/ᲁᛷᲁᛳ;` | `resolveProfileMoreBind` | DexKit 目标方法解析器：定位功能“主页插眼”（DexKit 标识 profileMoreBind），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dec68）；方法内字符串: profileMoreBind / 主页插眼；解析器字符串标签: profileMoreBind / 主页插眼 |
| `yyds.ᛸᛳᛱ` | `ᛸᛸᛶᲈ()Lyyds/ᲁᛷᲁᛳ;` | `resolveTopNavigationSetVisibility` | DexKit 目标方法解析器：定位功能“详情页顶部搜索”（DexKit 标识 topNavigationSetVisibility），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e19f0）；方法内字符串: topNavigationSetVisibility / 详情页顶部搜索；解析器字符串标签: topNavigationSetVisibility / 详情页顶部搜索 |
| `yyds.ᛸᛳᛱ` | `ᛸᲀᲇᛲ()Lyyds/ᲁᛷᲁᛳ;` | `resolveSplashAdStatusString` | DexKit 目标方法解析器：定位功能“getSplashAdStatusString”（DexKit 标识 getSplashAdStatusString），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4df364）；方法内字符串: getSplashAdStatusString；解析器字符串标签: getSplashAdStatusString |
| `yyds.ᛸᛳᛱ` | `ᛸᲁᲈᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveSearchTemplateDataFlush` | DexKit 目标方法解析器：定位功能“搜索中间页数据提交”（DexKit 标识 getSearchTemplateDataFlush），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e4008）；方法内字符串: getSearchTemplateDataFlush / 搜索中间页数据提交；解析器字符串标签: getSearchTemplateDataFlush / 搜索中间页数据提交 |
| `yyds.ᛸᛳᛱ` | `ᲀᛱᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolvePlaySpeedRequestConstructor` | DexKit 目标方法解析器：定位功能“倍速相关”（DexKit 标识 getPlaySpeedRequestConstructor），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2220）；方法内字符串: getPlaySpeedRequestConstructor / 倍速相关；解析器字符串标签: getPlaySpeedRequestConstructor / 倍速相关 |
| `yyds.ᛸᛳᛱ` | `ᲀᛵᛵᲁ()Lyyds/ᲁᛷᲁᛳ;` | `resolveApplyPlaySpeed` | DexKit 目标方法解析器：定位功能“倍速相关”（DexKit 标识 getApplyPlaySpeed），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e15f0）；方法内字符串: getApplyPlaySpeed / 倍速相关；解析器字符串标签: getApplyPlaySpeed / 倍速相关 |
| `yyds.ᛸᛳᛱ` | `ᲀᛷᛲᲈ()Lyyds/ᲁᛷᲁᛳ;` | `resolveSearchTemplateDataFiller` | DexKit 目标方法解析器：定位功能“搜索中间页最终数据填充”（DexKit 标识 getSearchTemplateDataFiller），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e538c）；方法内字符串: getSearchTemplateDataFiller / 搜索中间页最终数据填充；解析器字符串标签: getSearchTemplateDataFiller / 搜索中间页最终数据填充 |
| `yyds.ᛸᛳᛱ` | `ᲀᲈᛳᲁ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentReplyItemsReady` | DexKit 目标方法解析器：定位功能“评论回复过滤”（DexKit 标识 getCommentReplyItemsReady），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e4dbc）；方法内字符串: getCommentReplyItemsReady / 评论回复过滤；解析器字符串标签: getCommentReplyItemsReady / 评论回复过滤 |
| `yyds.ᛸᛳᛱ` | `ᲁᛱᲀᲈ()Lyyds/ᛱᛳᛳᛵ;` | `resolveCustomizedUISeekBar` | DexKit 目标方法解析器：定位功能“进度条”（DexKit 标识 getCustomizedUISeekBar），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4df250）；方法内字符串: getCustomizedUISeekBar / 进度条；解析器字符串标签: getCustomizedUISeekBar / 进度条 |
| `yyds.ᛸᛳᛱ` | `ᲁᛱᲇᛳ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatAudio` | DexKit 目标方法解析器：定位功能“聊天语音替换”（DexKit 标识 getChatAudio），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2f24）；方法内字符串: getChatAudio / 聊天语音替换；解析器字符串标签: getChatAudio / 聊天语音替换 |
| `yyds.ᛸᛳᛱ` | `ᲁᛳᛵᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveHomepageBottomSkin` | DexKit 目标方法解析器：定位功能“首页底部皮肤”（DexKit 标识 homepageBottomSkin），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e3684）；方法内字符串: homepageBottomSkin / 首页底部皮肤；解析器字符串标签: homepageBottomSkin / 首页底部皮肤 |
| `yyds.ᛸᛳᛱ` | `ᲁᛵᛵᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentInitColorModeBar` | DexKit 目标方法解析器：定位功能“评论区底部输入背景”（DexKit 标识 getCommentInitColorModeBar），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dfa34）；方法内字符串: getCommentInitColorModeBar / 评论区底部输入背景；解析器字符串标签: getCommentInitColorModeBar / 评论区底部输入背景 |
| `yyds.ᛸᛳᛱ` | `ᲁᛵᲀᛵ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatConversationListNoSort` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatConversationListNoSort），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e5948）；方法内字符串: getChatConversationListNoSort / 会话选择；解析器字符串标签: getChatConversationListNoSort / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᲁᲈᛳᛸ()Lyyds/ᲁᛷᲁᛳ;` | `resolveAvatarFollow` | DexKit 目标方法解析器：定位功能“头像关注按钮”（DexKit 标识 getAvatarFollow），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e47e8）；方法内字符串: getAvatarFollow / 头像关注按钮；解析器字符串标签: getAvatarFollow / 头像关注按钮 |
| `yyds.ᛸᛳᛱ` | `ᲇᛱᲈᛵ()Lyyds/ᲁᛷᲁᛳ;` | `resolveHideTopBar` | DexKit 目标方法解析器：定位功能“详情页顶部搜索”（DexKit 标识 getHideTopBar），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4df2dc）；方法内字符串: getHideTopBar / 详情页顶部搜索；解析器字符串标签: getHideTopBar / 详情页顶部搜索 |
| `yyds.ᛸᛳᛱ` | `ᲇᛲᛲᛳ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentAudioEntranceView` | DexKit 目标方法解析器：定位功能“评论区语音替换”（DexKit 标识 commentAudioEntranceView），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e4b5c）；方法内字符串: commentAudioEntranceView / 评论区语音替换；解析器字符串标签: commentAudioEntranceView / 评论区语音替换 |
| `yyds.ᛸᛳᛱ` | `ᲇᛳᛸᛱ()Lyyds/ᲁᛷᲁᛳ;` | `resolveScaleVideo` | DexKit 目标方法解析器：定位功能“打开评论视频缩放”（DexKit 标识 getScaleVideo），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4deec8）；方法内字符串: getScaleVideo / 打开评论视频缩放；解析器字符串标签: getScaleVideo / 打开评论视频缩放 |
| `yyds.ᛸᛳᛱ` | `ᲇᛴᲈᲈ()Lyyds/ᲁᛷᲁᛳ;` | `resolveSplashDeprecatedNetOpt` | DexKit 目标方法解析器：定位功能“getSplashDeprecatedNetOpt”（DexKit 标识 getSplashDeprecatedNetOpt），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e0edc）；方法内字符串: getSplashDeprecatedNetOpt；解析器字符串标签: getSplashDeprecatedNetOpt |
| `yyds.ᛸᛳᛱ` | `ᲇᛵᲀᛷ()Ljava/util/List;` | `resolveCommentPages` | DexKit 目标方法解析器：定位功能“评论tab”（DexKit 标识 getCommentPages），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e45c0）；方法内字符串: getCommentPages / 评论tab；解析器字符串标签: getCommentPages / 评论tab |
| `yyds.ᛸᛳᛱ` | `ᲇᛸᛵᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentClickBind` | DexKit 目标方法解析器：定位功能“点开评论的右上角搜索”（DexKit 标识 commentClickBind），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1968）；方法内字符串: commentClickBind / 点开评论的右上角搜索；解析器字符串标签: commentClickBind / 点开评论的右上角搜索 |
| `yyds.ᛸᛳᛱ` | `ᲇᲀᛴᛸ()Lyyds/ᲁᛷᲁᛳ;` | `resolveCommentListStateConsumer` | DexKit 目标方法解析器：定位功能“评论动态列表过滤”（DexKit 标识 getCommentListStateConsumer），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e38c0）；方法内字符串: getCommentListStateConsumer / 评论动态列表过滤；解析器字符串标签: getCommentListStateConsumer / 评论动态列表过滤 |
| `yyds.ᛸᛳᛱ` | `ᲇᲈᛱᛵ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatContactService` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatContactService），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e425c）；方法内字符串: getChatContactService / 会话选择；解析器字符串标签: getChatContactService / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᲇᲈᛷᲈ()Lyyds/ᲁᛷᲁᛳ;` | `resolveColorRingInterceptTurnProfile` | DexKit 目标方法解析器：定位功能“禁用点击日常圆环跳日常”（DexKit 标识 getColorRingInterceptTurnProfile），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e3d9c）；方法内字符串: getColorRingInterceptTurnProfile / 禁用点击日常圆环跳日常；解析器字符串标签: getColorRingInterceptTurnProfile / 禁用点击日常圆环跳日常 |
| `yyds.ᛸᛳᛱ` | `ᲈᛴᛱᲇ()Lyyds/ᛱᲀᛳᲀ;` | `resolveChatStorageConversationIdField` | DexKit 目标方法解析器：定位功能“聊天记录导出”（DexKit 标识 getChatStorageConversationIdField），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dfeb4）；方法内字符串: getChatStorageConversationIdField / 聊天记录导出；解析器字符串标签: getChatStorageConversationIdField / 聊天记录导出 |
| `yyds.ᛸᛳᛱ` | `ᲈᛴᛸᲀ()Lyyds/ᲁᛷᲁᛳ;` | `resolveShowPostEmptyGuide` | DexKit 目标方法解析器：定位功能“个人主页空帖子指南”（DexKit 标识 getShowPostEmptyGuide），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dfc90）；方法内字符串: getShowPostEmptyGuide / 个人主页空帖子指南；解析器字符串标签: getShowPostEmptyGuide / 个人主页空帖子指南 |
| `yyds.ᛸᛳᛱ` | `ᲈᛵᛷᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveNearbySkyLightEnterShow` | DexKit 目标方法解析器：定位功能“附近吃喝玩乐”（DexKit 标识 nearbySkyLightEnterShow），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e2998）；方法内字符串: nearbySkyLightEnterShow / 附近吃喝玩乐；解析器字符串标签: nearbySkyLightEnterShow / 附近吃喝玩乐 |
| `yyds.ᛸᛳᛱ` | `ᲈᛵᲇᛶ()Lyyds/ᲁᛷᲁᛳ;` | `resolveAudioComment` | DexKit 目标方法解析器：定位功能“评论区语音替换”（DexKit 标识 audioComment），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e0c78）；方法内字符串: audioComment / 评论区语音替换；解析器字符串标签: audioComment / 评论区语音替换 |
| `yyds.ᛸᛳᛱ` | `ᲈᛶᛱᛳ()Lyyds/ᲁᛷᲁᛳ;` | `resolveChatConversationListSorted` | DexKit 目标方法解析器：定位功能“会话选择”（DexKit 标识 getChatConversationListSorted），返回目标方法描述对象（供 Hook 基类调用） | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e1c50）；方法内字符串: getChatConversationListSorted / 会话选择；解析器字符串标签: getChatConversationListSorted / 会话选择 |
| `yyds.ᛸᛳᛱ` | `ᛲᛲᛸᲈ(Lyyds/ᛴᲈᛵᛷ;)Lyyds/ᲁᛷᲁᛳ;` | `resolveMethodByFeatureTarget` | 按 DexKitFeatureTargetEnum 功能枚举项解析并返回目标方法引用描述 ᲁᛷᲁᛳ | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现）；入参为 yyds.ᛴᲈᛵᛷ 功能枚举 |
| `yyds.ᛸᛳᛱ` | `ᛴᛱᛲᛵ(Lyyds/ᛴᲈᛵᛷ;)Lyyds/ᛱᛳᛳᛵ;` | `resolveClassByFeatureTarget` | 按 DexKitFeatureTargetEnum 功能枚举项解析并返回目标类名描述 ᛱᛳᛳᛵ | source_decoded/sources/yyds/ᛸᛳᛱ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱ.smali；native 方法（JNI/Dex2C 实现）；入参为 yyds.ᛴᲈᛵᛷ 功能枚举 |

## 视频/评论下载与导出（`download_media`，类 6 / 方法 9）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛸᛳᛳ` | `yyds/ᛸᛳᛳ` | `DownloadFileWriter` | 下载文件落地与 SAF 写入器：执行大小限制检查、写入下载文件与 XMP 元数据（失败告警），并响应 ACTION_CANCEL_DOWNLOAD 取消下载 | source_decoded/sources/yyds/ᛸᛳᛳ.java；特征字符串: 下载文件超过大小限制 / SAF 保存目录跳过 XMP 元数据 / 待提交文件不存在: ；字符串 '下载文件超过大小限制'、'写入下载 XMP 元数据失败'、'SAF 保存目录跳过 XMP 元数据'、'com.ss.android.ugc.awemes.ACTION_CANCEL_DOWNLOAD' |
| `yyds.ᛴᲀᛷᲀ` | `yyds/ᛴᲀᛷᲀ` | `DownloadCoordinator` | 下载任务协调回调：处理未登录拦截（'请先登录抖音'）、下载成功/失败/取消状态回调与异常提示 | source_decoded/sources/yyds/ᛴᲀᛷᲀ.java；特征字符串: 下载已取消 / 无法写入选择的文件夹 / 下载成功；字符串 '下载已取消'、'下载失败: '、'下载成功'、'请先登录抖音' |
| `yyds.ᛳᛴᛱᛸ` | `yyds/ᛳᛴᛱᛸ` | `AwemeDownloadResolver` | 视频/图文下载档位与资源解析器：解析可用视频码率档位、提示 '没有可下载的视频档位'，处理实况照片视频配对校验 | source_decoded/sources/yyds/ᛳᛴᛱᛸ.java；特征字符串: 解析结果过大，请重试或切换线路 / 接口没有返回数据 / 接口没有返回视频档位；字符串 '没有可下载的视频档位'、'没有可下载的内容，请重试'、'未配对的实况视频可在图集中单独保存' |
| `yyds.ᛱᛲᛵᲀ` | `yyds/ᛱᛲᛵᲀ` | `MyCommentsBatchManager` | 我的评论批量管理辅助：删除已加载评论、从列表移除失败重试，以及已下载条数状态展示 | source_decoded/sources/yyds/ᛱᛲᛵᲀ.java；特征字符串: 处理后的图片仍然过大 / 处理后的图片仍然过大（动态图不能超过 4MB） / 已下载 ；字符串 '已下载 '、'我的评论列表移除失败'、'评论已删除，请重新打开页面刷新列表' |
| `yyds.ᛴᛷᛵᛶ` | `yyds/ᛴᛷᛵᛶ` | `CommentDataExporter` | 评论/互动数据导出器：将评论列表数据序列化保存到本地文件并 Toast 提示保存路径 | source_decoded/sources/yyds/ᛴᛷᛵᛶ.java；含 3 个 native 方法；特征字符串: 数据已保存到:  / 评论数据已保存到: ；字符串 '数据已保存到: '、'数据保存失败'、'评论数据已保存到: ' |
| `yyds.ᛸᲀᛷᲈ` | `yyds/ᛸᲀᛷᲈ` | `CommentImageSaveHelper` | 评论图片保存辅助：将评论内图片逐张保存为图片文件并附带 '评论时间: ' 信息（使用 QUIManager / Comment 对象） | source_decoded/sources/yyds/ᛸᲀᛷᲈ.java；含 1 个 native 方法；特征字符串: 保存第 / 张图片 / 保存图片；字符串 '保存第'、'保存图片'、'评论时间: '、'com.ss.android.ugc.aweme.comment.model.Comment' |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛸᛳᛳ` | `ᛲᛲᛸᲈ(Ljava/io/File;Ljava/lang/String;J)Z` | `downloadToFileWithLimit` | 流式下载 URL 到本地文件并检查 Content-Length/实际写入字节不超过大小限制 | source_decoded/sources/yyds/ᛸᛳᛳ.java；方法内字符串: saveFile / url / 创建目录失败:  / message；特征匹配串: '下载文件超过大小限制'（按精确签名唯一命中） |
| `yyds.ᛸᛳᛳ` | `ᛶᛲᲁᲀ(Ljava/io/File;Lyyds/ᛴᛲᲀᲈ;Z)V` | `writeDownloadXmpMetadata` | 为非 SAF 或支持的目录写入下载视频的 XMP 元数据（SAF 目录跳过并记录日志） | source_decoded/sources/yyds/ᛸᛳᛳ.java；方法内字符串: SAF 保存目录跳过 XMP 元数据 / substring(...) / 写入下载 XMP 元数据失败 / message；特征匹配串: 'SAF 保存目录跳过 XMP 元数据'（按精确签名唯一命中） |
| `yyds.ᛸᛳᛳ` | `ᲇᛸᛵᛶ(Landroid/content/Context;)V` | `showDownloadProgressNotification` | 发送/更新渠道为 download_channel 的'Dyyds下载'前台进度通知（'显示文件下载进度'） | source_decoded/sources/yyds/ᛸᛳᛳ.java；方法内字符串: Dyyds下载 / 显示文件下载进度 / download_channel / notification；特征匹配串: 'Dyyds下载'（按精确签名唯一命中） |
| `yyds.ᛸᛳᛳ` | `ᛴᛱᛲᛵ(Landroid/content/Context;Ljava/io/File;Z)V` | `cleanupIncompleteDownloadFile` | 下载失败或取消时删除未完成的临时文件并处理删除异常 | source_decoded/sources/yyds/ᛸᛳᛳ.java；方法内字符串: getAbsolutePath(...) / 删除未完成文件失败 / message / throwable；特征匹配串: '删除未完成文件失败'（按精确签名唯一命中） |
| `yyds.ᛸᛳᛳ` | `ᲁᲈᲁᛶ(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lyyds/ᛴᛲᲀᲈ;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `runDownloadTaskWithProgress` | 执行完整下载协程：创建目录、显示'准备下载...'/'下载中'进度、支持'取消下载' | source_decoded/sources/yyds/ᛸᛳᛳ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / getAbsolutePath(...) / 创建目录异常 / message；特征匹配串: '准备下载...'（按精确签名唯一命中） |
| `yyds.ᛴᲀᛷᲀ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `handleDownloadResultCallback` | 处理下载协程最终结果回调（'下载成功'/'下载已取消'/目录写入失败提示） | source_decoded/sources/yyds/ᛴᲀᛷᲀ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / getAbsolutePath(...) / 创建目录失败:  / 创建目录异常；特征匹配串: '下载成功'（按精确签名唯一命中） |
| `yyds.ᛳᛴᛱᛸ` | `ᲁᛵᛵᛶ(Lyyds/ᛶᲁᛵᛱ;Lyyds/ᛸᲈᛸᛷ;Ljava/util/List;)Lyyds/ᛱᛵᛶᛱ;` | `parseThirdPartyDownloadResponse` | 解析第三方解析线路接口返回的视频档位数据并校验非空与体积上限 | source_decoded/sources/yyds/ᛳᛴᛱᛸ.java；方法内字符串: \n；特征匹配串: '接口没有返回视频档位'（按精确签名唯一命中） |
| `yyds.ᛴᛷᛵᛶ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `exportCommentsToFileNative` | native 方法：将筛选后的评论数据写入导出文件并返回'评论数据已保存到: <path>' | source_decoded/sources/yyds/ᛴᛷᛵᛶ.java；smali: apktool_out/smali/yyds/ᛴᛷᛵᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f1ab0）；方法内字符串: 数据已保存到:  / 数据保存失败 / 评论数据已保存到: ；特征匹配串: '评论数据已保存到: '（按精确签名唯一命中） |
| `yyds.ᛸᲀᛷᲈ` | `onShow(Landroid/content/DialogInterface;)V` | `saveCommentImagesSequentially` | native 方法：在评论弹窗中按序批量保存评论图片并提示'保存第 i 张图片' | source_decoded/sources/yyds/ᛸᲀᛷᲈ.java；smali: apktool_out/smali/yyds/ᛸᲀᛷᲈ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ad310）；方法内字符串: com.ss.android.ugc.aweme.kiwi.ui.QUIManager / rootView / com.ss.android.ugc.aweme.comment.model.Comment / content；特征匹配串: '保存第'（按精确签名唯一命中） |

## 入口与加载引导（`entry_bootstrap`，类 5 / 方法 15）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper` | `com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper` | `XposedModuleWrapper` | LibXposed 模块包装基类：继承 XposedModule，加载 libnative.so 与 libmmkv.so，声明 native e(byte[])，将 onModuleLoaded/onPackageLoaded 回调桥接到 yyds 上下文 | source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java；含 1 个 native 方法；extends io.github.libxposed.api.XposedModule; System.loadLibrary('native'/'mmkv'); 回调包装 yyds.ᛶᛵᲇᛳ / yyds.ᛳᛳᲁᛲ |
| `com.ss.android.ugc.awemes.ModuleMain` | `com/ss/android/ugc/awemes/ModuleMain` | `XposedModuleEntry` | Xposed 模块入口（java_init.list 指定）：继承 ModuleMainWrapper，重写 native e([B)[B，onPackageLoaded 中过滤隔离进程/MIUI 捕获器后调用初始化 Hook 编排器 | source_decoded/sources/com/ss/android/ugc/awemes/ModuleMain.java；含 1 个 native 方法；特征字符串: getModuleApplicationInfo(...) / getFrameworkName(...)；META-INF/xposed/java_init.list; 缓存 moduleLoadedParam 到 yyds.ᛴᲁᲀᛱ，末尾调用 ᛱᛲᲈᛵ 单例 ᲇᛵᲀᛷ() |
| `yyds.ᛳᛲᛴᲀ` | `yyds/ᛳᛲᛴᲀ` | `BaseFeatureHook` | 所有功能 Hook 的抽象基类：提供统一入口 ᲇᛵᲀᛷ() 调用子类 ᛴᛱᛲᛵ()，以及基于 DexKit 目标（ᲁᛷᲁᛳ / ᛴᲈᛵᛷ）的 hookBefore/hookAfter/环绕 Hook 封装 | source_decoded/sources/yyds/ᛳᛲᛴᲀ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；特征字符串: getDeclaredConstructors(...)；字符串 'run ' ' hook error'、'DexMethod?.hookBefore error'、'DexMethod?.hookAfter error'、'beforeHookCallback' |
| `yyds.ᛴᲁᲀᛱ` | `yyds/ᛴᲁᲀᛱ` | `ModuleRuntimeContext` | 模块全局运行时上下文与工具门面：静态保存 moduleMain、PackageLoadedParam、ApplicationInfo、processName，提供 XposedModule 实例获取、宿主 ClassLoader/Resources 注入（ensureModuleResources）、Dyyds 日志与反射辅助 | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；特征字符串: getBytes(...) / getExecutable(...) / get field error；字符串 'moduleMain'、'packageLoadedParam'、'hostClassLoader'、'ensureModuleResources failed: context is null'、日志 tag 'Dyyds' |
| `yyds.ᛱᛲᲈᛵ` | `yyds/ᛱᛲᲈᛵ` | `EntryHookOrchestrator` | 模块包加载后的入口 Hook 编排器：ModuleMain.onPackageLoaded 过滤非首包/隔离进程后调其继承自 ᛳᛲᛴᲀ 的 ᲇᛵᲀᛷ()，进入 native 覆写的 ᛴᛱᛲᛵ() 安装首批核心 Hook | source_decoded/sources/yyds/ᛱᛲᲈᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；extends ᛳᛲᛴᲀ，覆写 native ᛴᛱᛲᛵ()V |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛲᛴᲀ` | `ᲇᛵᲀᛷ()V` | `installHookEntry` | Hook 执行总入口：try 调用子类 ᛴᛱᛲᛵ() 并捕获异常打印 'run ... hook error' | source_decoded/sources/yyds/ᛳᛲᛴᲀ.java；方法内字符串: run  /  hook error / message / throwable |
| `yyds.ᛳᛲᛴᲀ` | `ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `hookTargetBefore` | 按 DexTargetMethodRef 解析目标 Method 并注册 before Hook 回调 | source_decoded/sources/yyds/ᛳᛲᛴᲀ.java；方法内字符串: hookCallback / DexMethod?.hookBefore error / message / throwable |
| `yyds.ᛳᛲᛴᲀ` | `ᲁᛱᲇᛳ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)Lyyds/ᛲᛱᛴᲀ;` | `hookTargetAfter` | 按 DexTargetMethodRef 解析目标 Method 并注册 after Hook 回调，返回 Hook 句柄 | source_decoded/sources/yyds/ᛳᛲᛴᲀ.java；方法内字符串: hookCallback / DexMethod?.hookAfter error / message / throwable |
| `yyds.ᛳᛲᛴᲀ` | `ᲁᲈᲁᛶ(Ljava/lang/reflect/Method;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;Lyyds/ᲀᛸᲁᛱ;)V` | `hookMethodAround` | 对已解析的 java.lang.reflect.Method 同时注册 before 与 after 回调 | source_decoded/sources/yyds/ᛳᛲᛴᲀ.java；方法内字符串: beforeHookCallback / afterCallback |
| `yyds.ᛴᲁᲀᛱ` | `ᛲᛴᲁᛷ()Lcom/ss/android/ugc/awemes/wrapper/ModuleMainWrapper;` | `getModuleMain` | 获取 LibXposed 模块入口实例 ModuleMainWrapper | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；方法内字符串: moduleMain |
| `yyds.ᛴᲁᲀᛱ` | `ᲁᛱᲇᛳ()Ljava/lang/ClassLoader;` | `getHostClassLoader` | 获取宿主抖音进程的 ClassLoader | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；方法内字符串: hostClassLoader |
| `yyds.ᛴᲁᲀᛱ` | `ᲇᛲᛲᛳ(Landroid/content/Context;)Z` | `ensureModuleResources` | 为指定 Context 注入/确认模块 APK 资源可用，失败返回 false | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；方法内字符串: ensureModuleResources failed: context is null / moduleApplicationInfo / getResources(...) / getAssets(...) |
| `yyds.ᛴᲁᲀᛱ` | `ᲈᛵᲇᛶ(Landroid/content/Context;Z)Landroid/content/Context;` | `wrapModuleResourcesContext` | 包装带模块资源与主题属性的 ContextWrapper 供模块弹窗布局 inflate 使用 | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；方法内字符串: context |
| `yyds.ᛴᲁᲀᛱ` | `ᛸᛳᛱᛷ(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/reflect/Field;` | `findFieldBySerializedName` | 按字段名或 Gson @SerializedName 注解值查找目标类字段 | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；方法内字符串: obj / serializedName / com.google.gson.annotations.SerializedName / get field error |
| `yyds.ᛴᲁᲀᛱ` | `ᛶᛱᛳᛸ(Ljava/lang/String;)Ljava/lang/String;` | `md5Hex` | 计算字符串的 MD5 摘要（十六进制小写） | source_decoded/sources/yyds/ᛴᲁᲀᛱ.java；方法内字符串: <this> / value / MD5 / getBytes(...) |
| `com.ss.android.ugc.awemes.ModuleMain` | `ᛶᛴᛵᲁ(Lyyds/ᛶᛵᲇᛳ;)V` | `onModuleLoadedBridge` | Xposed onModuleLoaded 桥接：保存 ModuleMain/ModuleAppInfo/ModuleLoadedParam 到全局上下文 ᛴᲁᲀᛱ | source_decoded/sources/com/ss/android/ugc/awemes/ModuleMain.java；方法内字符串: param / module / moduleLoadedParam / <set-?> |
| `com.ss.android.ugc.awemes.ModuleMain` | `ᲈᛵᲇᛶ(Lyyds/ᛳᛳᲁᛲ;)V` | `onPackageLoadedBridge` | Xposed onPackageLoaded 桥接：跳过 MIUI 内容捕获器/非首包/隔离进程，缓存进程与宿主信息并调起 ᛱᛲᲈᛵ 编排器 | source_decoded/sources/com/ss/android/ugc/awemes/ModuleMain.java；方法内字符串: param / com.miui.contentcatcher / moduleLoadedParam / <set-?> |
| `com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper` | `onModuleLoaded(Lio/github/libxposed/api/XposedModuleInterface$ModuleLoadedParam;)V` | `onModuleLoadedCallback` | LibXposed API 102 入口回调 onModuleLoaded：包装参数后调用子类桥接方法并触发 native e(byte[]) 链路 | source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java；方法内字符串: param |
| `com.ss.android.ugc.awemes.wrapper.ModuleMainWrapper` | `onPackageLoaded(Lio/github/libxposed/api/XposedModuleInterface$PackageLoadedParam;)V` | `onPackageLoadedCallback` | LibXposed API 102 包加载回调 onPackageLoaded：包装 PackageLoadedParam 后分发给子类 ᲈᛵᲇᛶ | source_decoded/sources/com/ss/android/ugc/awemes/wrapper/ModuleMainWrapper.java；方法内字符串: param |
| `yyds.ᛱᛲᲈᛵ` | `ᛴᛱᛲᛵ()V` | `installEntryBootstrapHooksNative` | 模块包加载后的入口 Hook 编排器：ModuleMain.onPackageLoaded 过滤非首包/隔离进程后调其继承自 ᛳᛲᛴᲀ 的 ᲇᛵᲀᛷ()，进入 native 覆写的 ᛴᛱᛲᛵ() 安装首批核心 Hook（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛱᛲᲈᛵ.java；smali: apktool_out/smali/yyds/ᛱᛲᲈᛵ.smali；native 方法（JNI/Dex2C 实现）；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## IM 与账号服务桥接（`im_social_bridge`，类 1 / 方法 0）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᛸᛶᛳ` | `yyds/ᛵᛸᛶᛳ` | `HostImAndAccountBridge` | 宿主 IM、账号与收藏表情反射桥（R8 合并大量工具方法）：通过 AccountProxyService 获取当前用户 getCurUserId、getIMInternalService 获取消息服务（getMessageService）、发送图片消息（PhotoParam）、读取真实好友列表（FriendsDataSource）与监听收藏表情（ISelfEmojiObserver），也含字符串解密缓存委托 | source_decoded/sources/yyds/ᛵᛸᛶᛳ.java；特征字符串: 发送成功 / 抖音真实好友列表: count= / 好友入口未适配；字符串 'com.ss.android.ugc.aweme.account.AccountProxyService'、'getIMInternalService is null'、'抖音真实好友列表: count='、'ISelfEmojiObserver'、'发送图片消息失败 id=' |

## Native RPC、DYL2 加载器与底层桥（`native_bridge`，类 4 / 方法 10）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲇᛴᛲᛵ` | `yyds/ᲇᛴᛲᛵ` | `NativeCommandDispatcher` | native 功能命令派发器：维护命令名到 opcode 映射（nativeInit=0x101、loadConfig=0x102、copyAuthInfo=0x103、decodeAuthInfo=0x104、bind=0x105、verifiedApkSigner=0x107），唯一方法 ᛶᛴᛵᲁ(String, Object...) 为 native，返回 ᛶᛲᛲᛶ 包装结果 | source_decoded/sources/yyds/ᲇᛴᛲᛵ.java；含 1 个 native 方法；类仅 12 行 Java，<clinit> Map 含 nativeInit/0x101、loadConfig/0x102、verifiedApkSigner/0x107、0x103/0x104/0x105；native 代码经 JNI 在 VA 0x23d400、0x2e7834 处反向调用该方法 |
| `yyds.ᛶᛲᛲᛶ` | `yyds/ᛶᛲᛲᛶ` | `NativeRpcResult` | native RPC 返回值/错误包装载体（R8 合并类，兼具 Glide Registry 接口与 Context 构造器）：静态工厂 ᛶᛴᛵᲁ(String) 在 native 调用失败时构造携带错误信息的实例（默认 'unknown native error'） | source_decoded/sources/yyds/ᛶᛲᛲᛶ.java；字符串 'unknown native error'，方法 ᛶᛴᛵᲁ(Ljava/lang/String;)Lyyds/ᛶᛲᛲᛶ; 被 native VA 0x23da40 处调用 |
| `yyds.ᛵᛲᛸᛴ` | `yyds/ᛵᛲᛸᛴ` | `Dyl2SecureLoaderCodec` | Java 层 DYL2 安全 native loader 协议编解码器：68 字节大端固定头（magic 'DYL2'+版本2+类型1/2+pid+/proc/self/stat starttime+requestId+时间戳±120s 防重放+nonce+长度）+ AES/GCM/NoPadding（AAD=68字节头，HKDF/HMAC-SHA256 以 dy-jni-loader/v2/request/response 派生会话密钥），发送 opcode 0x106 请求加载 native 库 | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；特征字符串: getBytes(...)；<clinit> 'DYL2'；'dy-jni-loader/v2/request'/'response'；'secure native loader rejected response'；'native library loading failed'；请求写入 tag '0x106' 与字段 'dataDir' |
| `yyds.ᛲᛲᲇᛸ` | `yyds/ᛲᛲᲇᛸ` | `Dyl2RequestHandle` | DYL2 安全加载请求句柄：保存 requestId（16字节）与加密信封 envelope 密文，并带 AtomicBoolean 一次性消费标记防重放 | source_decoded/sources/yyds/ᛲᛲᲇᛸ.java；字段含 requestId / envelope |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲇᛴᛲᛵ` | `ᛶᛴᛵᲁ(Ljava/lang/String;[Ljava/lang/Object;)Lyyds/ᛶᛲᛲᛶ;` | `invokeNativeCommand` | 调用 native 命令分发器执行指定命令（如 nativeInit 0x101、loadConfig 0x102、verifiedApkSigner 0x107 等） | source_decoded/sources/yyds/ᲇᛴᛲᛵ.java；smali: apktool_out/smali/yyds/ᲇᛴᛲᛵ.smali；native 方法（JNI/Dex2C 实现） |
| `yyds.ᛶᛲᛲᛶ` | `ᛶᛴᛵᲁ(Ljava/lang/String;)Lyyds/ᛶᛲᛲᛶ;` | `createErrorResult` | 构造携带 native 错误描述的结果对象（默认文案 'unknown native error'） | source_decoded/sources/yyds/ᛶᛲᛲᛶ.java；方法内字符串: unknown native error |
| `yyds.ᛵᛲᛸᛴ` | `ᲇᛸᛵᛶ(Ljava/lang/String;)Lyyds/ᛲᛲᲇᛸ;` | `buildLoadNativeRequest` | 将目标 dataDir 编码为 opcode 0x106 请求并生成 68 字节 DYL2 头 + AES-GCM 加密信封，返回请求句柄 ᛲᛲᲇᛸ | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: dataDir / getBytes(...) / 0x106 / native loader payload is too large |
| `yyds.ᛵᛲᛸᛴ` | `ᛸᛲᛵᲁ(Lyyds/ᛲᛲᲇᛸ;[B)V` | `verifyAndDecryptResponse` | 校验并解密 DYL2 响应：核对请求句柄消费标记、68 字节头、requestId、时间戳窗口(±120s)与 AES-GCM tag | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: pending / envelope / native library loading failed / message |
| `yyds.ᛵᛲᛸᛴ` | `ᛲᛲᛸᲈ([B[B)[B` | `encryptOrDecryptAesGcm` | 使用派生密钥对载荷执行 AES/GCM/NoPadding（128bit tag）加解密运算 | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: copyOf(...) |
| `yyds.ᛵᛲᛸᛴ` | `ᛴᛱᛲᛵ()J` | `currentTimeMillisClock` | 读取当前系统时间戳（毫秒）用于 DYL2 报文时间窗口校验 | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: secure native loader sequence exhausted |
| `yyds.ᛵᛲᛸᛴ` | `ᛷᲈᛸᲀ()Ljava/lang/SecurityException;` | `rejectedResponseException` | 构造 DYL2 响应被拒绝时的 SecurityException（'secure native loader rejected response'） | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: secure native loader rejected response |
| `yyds.ᛵᛲᛸᛴ` | `ᲁᲈᛳᛸ([B[BJ[B)[B` | `deriveSessionKeyHkdf` | 基于主密钥与会话上下文（salt/info）执行 HKDF/HMAC-SHA256 派生 DYL2 会话密钥 | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: copyOf(...) / Check failed. / secure native loader encryption failed |
| `yyds.ᛵᛲᛸᛴ` | `ᲇᛲᛲᛳ(I[B[BI[B)Ljavax/crypto/Cipher;` | `buildDyl2AeadCipher` | 构造 DYL2 AES/GCM/NoPadding Cipher：设置 12 字节 nonce、128bit tag 长度及以 68 字节报文头作为 AAD | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: requestId / processBinding / dy-jni-loader/v2/response / invalid native transport direction；特征匹配串: 'processBinding'（按精确签名唯一命中） |
| `yyds.ᛵᛲᛸᛴ` | `ᲈᛵᲇᛶ(Ljava/lang/String;Lyyds/ᲀᛸᲁᛱ;)V` | `executeSecureNativeLoadRequest` | 接收外部传入的 dataDir 目录路径与回调 invoker，构造 0x106 加载请求并驱动完整的安全 native 加载流程 | source_decoded/sources/yyds/ᛵᛲᛸᛴ.java；方法内字符串: dataDir / invoker |

## 播放/推荐/直播控制与业务辅助（`playback_feed_ctrl`，类 24 / 方法 21）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲇᛴᲀᲁ` | `yyds/ᲇᛴᲀᲁ` | `LongPressPanelModuleFilter` | 长按面板/播放场景模块适用性判断：判断当前 Aweme 在 HOME/homepage_hot 等场景下是否应用 '听抖音'、'自动连播'、'清屏播放'、'语音控制'、'保存至相册' 及 LPP 推荐模块过滤 | source_decoded/sources/yyds/ᲇᛴᲀᲁ.java；特征字符串: 推荐 / 转发到日常 / 合拍；字符串 'LPPFamiliarRecommendModule'、'LPPForward2StoryModule'、'听抖音'、'自动连播'、'清屏播放'、'语音控制' |
| `yyds.ᛳᛴᲁ` | `yyds/ᛳᛴᲁ` | `LiveQualitySwitchCompat` | 直播默认画质播放器兼容链：解析宿主真实画质档位并反射调用播放器 switchResolution 切换默认画质 | source_decoded/sources/yyds/ᛳᛴᲁ.java；特征字符串: 直播拉流已触发默认画质: mode= / 直播默认画质播放器兼容链: 无法解析真实档位 / 直播默认画质播放器兼容链: 当前已是 ；字符串 '直播拉流已触发默认画质: mode='、'直播默认画质播放器兼容链: 没有匹配档位, mode='、'switchResolution' |
| `yyds.ᲁᛱᲀᲈ` | `yyds/ᲁᛱᲀᲈ` | `LiveQualityStartupManager` | 直播画质初始化管理器：进入直播间时触发默认画质应用、处理宿主未下发档位与用户记忆画质恢复 | source_decoded/sources/yyds/ᲁᛱᲀᲈ.java；特征字符串: 直播画质初始化已触发: mode= / 直播默认画质: 宿主未下发可用档位 / 直播默认画质: 无法解析宿主档位；字符串 '直播画质初始化已触发: mode='、'直播默认画质: 宿主未下发可用档位'、'直播默认画质: 尚未记忆用户选择' |
| `yyds.ᛸᛴᛴᲁ` | `yyds/ᛸᛴᛴᲁ` | `SettingsRefreshApplier` | 设置项实时刷新应用器：应用直播画质记忆、直播间清爽模式等开关变更，并在关闭时尝试恢复底栏消息角标 | source_decoded/sources/yyds/ᛸᛴᛴᲁ.java；特征字符串: 直播画质播放器兼容链 / 直播画质记忆 / 直播默认画质；字符串 '直播画质播放器兼容链'、'直播画质记忆'、'直播间清爽模式'、'恢复底栏消息角标失败' |
| `yyds.ᲈᛳᲈᛳ` | `yyds/ᲈᛳᲈᛳ` | `ProfileBatchScrollController` | 个人主页作品批量下载滚动控制：驱动列表滚动加载下一页、处理超时计数与 smoothScrollToPosition 失败回退 | source_decoded/sources/yyds/ᲈᛳᲈᛳ.java；特征字符串: 主页已关闭 / 加载超时，已保留当前  /  个作品；字符串 '主页已关闭'、'主页批量下载: 请求下一页失败'、'主页作品到底: timeout count=' |
| `yyds.ᛵᲈᛵᛷ` | `yyds/ᛵᲈᛵᛷ` | `ProfileQuickTopResolver` | 主页原生回顶组件解析器：定位个人主页作品列表 RecyclerView 与原生回顶 View/容器以支撑“快速到底”功能 | source_decoded/sources/yyds/ᛵᲈᛵᛷ.java；特征字符串: 主页已关闭 / 粉丝；字符串 '主页作品到底: 获取原生回顶组件失败'、'主页作品到底: 读取作品 RecyclerView 失败' |
| `yyds.ᲀᛸᛷ` | `yyds/ᲀᛸᛷ` | `AutoPlaySpeedToggleHelper` | 自动连播与倍速开关快捷切换器：执行开启/关闭自动连播与倍速播放，并处理当前倍速 Provider 不可用的降级提示 | source_decoded/sources/yyds/ᲀᛸᛷ.java；含 14 个 native 方法；特征字符串: 已关闭自动连播 / 已开启自动连播 / 评论功能暂不可用；字符串 '已关闭自动连播'、'已开启自动连播'、'已关闭倍速播放'、'关闭倍速播放失败：当前倍速 Provider 不可用' |
| `yyds.ᛷᲀᛴᛲ` | `yyds/ᛷᲀᛴᛲ` | `PlaybackSpeedRequestGuard` | 倍速请求校验拦截器：过滤无效或已失效的倍速 Provider 与非法倍速参数，避免异常切换 | source_decoded/sources/yyds/ᛷᲀᛴᛲ.java；特征字符串: 忽略已失效的倍速 Provider:  / 忽略无效倍速:  / 不支持的倍速请求参数: ；字符串 '忽略已失效的倍速 Provider: '、'忽略无效倍速: '、'不支持的倍速请求参数: ' |
| `yyds.ᲈᲀᛷᲁ` | `yyds/ᲈᲀᛷᲁ` | `OriginalVideoUrlApplier` | 原画直链写入守卫：在非计费网络/Wi-Fi 条件下把原画直链写入最终视频播放模型并做完整性校验，失败恢复原地址 | source_decoded/sources/yyds/ᲈᲀᛷᲁ.java；含 1 个 native 方法；字符串 '视频原画直链已跳过：当前不是 Wi-Fi/非计费网络'、'写入视频原画最终模型失败: videoId=' |
| `yyds.ᛳᛳᲀᲀ` | `yyds/ᛳᛳᲀᲀ` | `PrivateContentRecallFilter` | 首页隐私/非公开内容召回过滤器：阻止首页非公开视频错误卡自动切换、忽略推荐非公开召回与隐私双检召回（VideoItemParams / VideoErrorViewHolder） | source_decoded/sources/yyds/ᛳᛳᲀᲀ.java；特征字符串: {time} 发布地: {location} / 反馈图标 /  超出范围，请重新设置手势；字符串 '已阻止首页非公开内容自动切换'、'已忽略首页隐私双检非公开召回'、'com.ss.android.ugc.aweme.feed.model.VideoItemParams' |
| `yyds.ᛵᲀᲀᛷ` | `yyds/ᛵᲀᲀᛷ` | `ListenVideoEntryChecker` | 听抖音入口可用性检测：判断当前 Feed 页面（FeedComponentsRoot）是否支持听抖音并提示入口不可用 | source_decoded/sources/yyds/ᛵᲀᲀᛷ.java；特征字符串: 当前页面暂不支持听抖音 / 听抖音入口不可用；字符串 '当前页面暂不支持听抖音'、'听抖音入口不可用'、'com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot' |
| `yyds.ᛴᲈᛶᛱ` | `yyds/ᛴᲈᛶᛱ` | `ShareToastBlocker` | 分享私信成功提示拦截器：基于 SharePackage 与提示策略抑制分享成功后的 Toast/弹窗提示 | source_decoded/sources/yyds/ᛴᲈᛶᛱ.java；特征字符串: 分享私信提示最终策略已拦截 / 分享私信成功提示已隐藏 / 分享私信成功提示参数未读取到；字符串 '分享私信提示最终策略已拦截'、'分享私信成功提示已隐藏'、'com.ss.android.ugc.aweme.sharer.ui.SharePackage' |
| `yyds.ᲁᛵᲇᛳ` | `yyds/ᲁᛵᲇᛳ` | `SearchFilterResultApplier` | 搜索结果过滤与主页跳转辅助：将过滤后的数据覆盖回搜索首页 AnnieXLynxView，并处理用户主页跳转异常 | source_decoded/sources/yyds/ᲁᛵᲇᛳ.java；特征字符串: 分类统计 ( / 无法打开用户主页 / 搜索首页过滤已覆盖最终数据: latest=；字符串 '搜索首页过滤已覆盖最终数据: latest='、'无法打开用户主页' |
| `yyds.ᲈᲈᛶᛱ` | `yyds/ᲈᲈᛶᛱ` | `CommentVoteConfirmDialog` | 评论点赞/点踩确认弹窗：在用户点击赞/踩时弹出二次确认对话框（支持取消踩/取消点赞文案） | source_decoded/sources/yyds/ᲈᲈᛶᛱ.java；含 2 个 native 方法；特征字符串: 取消踩提示 / 确定要取消踩该评论吗？ / 踩评论提示；字符串 '确定要踩该评论吗？'、'踩评论提示'、'确定要点赞该评论吗？' |
| `yyds.ᛱᛷᲀᛶ` | `yyds/ᛱᛷᲀᛶ` | `BottomPlusIconManager` | 底栏发布加号图标管理器：导入自定义图标图片、实时刷新底栏加号并恢复默认图标 | source_decoded/sources/yyds/ᛱᛷᲀᛶ.java；特征字符串: 自定义背景图片已更新 / 底栏加号图标已更新；字符串 '底栏加号图标已更新'、'导入底栏加号图标失败' |
| `yyds.ᲇᲇᛶ` | `yyds/ᲇᲇᛶ` | `BottomIconPickerHelper` | 底栏图标选择器启动器：唤起底栏普通图标与发布加号图标的自定义选择界面 | source_decoded/sources/yyds/ᲇᲇᛶ.java；特征字符串: 默认 / 选择 / 恢复；字符串 '打开底栏图标选择器失败'、'底栏加号图标，'、'打开底栏加号图标选择器失败' |
| `yyds.ᲀᲇᲈᛷ` | `yyds/ᲀᲇᲈᛷ` | `BottomPlusIconResetter` | 底栏加号图标恢复默认辅助：检测当前是否为默认图标并执行重置 | source_decoded/sources/yyds/ᲀᲇᲈᛷ.java；含 2 个 native 方法；特征字符串: 底栏加号已恢复默认 / 底栏加号当前就是默认图标 / 选择背景图片；字符串 '底栏加号已恢复默认'、'底栏加号当前就是默认图标' |
| `yyds.ᛱᲀᲁᛸ` | `yyds/ᛱᲀᲁᛸ` | `BottomTabTitleRefresher` | 首页底栏文字即时刷新器：在已识别底栏按钮时实时重设标题文本或恢复宿主原标题 | source_decoded/sources/yyds/ᛱᲀᲁᛸ.java；特征字符串: 请先返回首页，让模块识别底栏按钮 / 已恢复底栏原标题；字符串 '请先返回首页，让模块识别底栏按钮'、'刷新首页底栏文字失败: id='、'已恢复底栏原标题' |
| `yyds.ᲁᛴᛶᛳ` | `yyds/ᲁᛴᛶᛳ` | `LiveRoomStateCache` | 直播间状态与画质记忆缓存：缓存已生效的真实观看人数 realCount 与已选择的直播画质并分发切换事件 | source_decoded/sources/yyds/ᲁᛴᛶᛳ.java；含 3 个 native 方法；特征字符串: 直播具体人数已生效: realCount= / 直播具体人数已生效 / 直播画质切换事件: ；字符串 '直播具体人数已生效: realCount='、'直播画质切换事件: '、'已记忆直播画质: ' |
| `yyds.ᛶᛶᛷᲁ` | `yyds/ᛶᛶᛷᲁ` | `MiscUiSwitchStateReader` | 杂项 UI 开关状态读取与应用辅助：处理 '消息页左上角红包按钮'、'详情页底部评论'、当前倍速 Provider 获取与 '评论区打开时保留弹幕' 状态 | source_decoded/sources/yyds/ᛶᛶᛷᲁ.java；含 1 个 native 方法；特征字符串: 消息页左上角红包按钮 / 详情页底部评论 / 底部动作按钮；字符串 '消息页左上角红包按钮'、'详情页底部评论'、'获取当前倍速 Provider 失败'、'评论区打开时保留弹幕' |
| `yyds.ᛸᛴᲇ` | `yyds/ᛸᛴᲇ` | `DanmakuRandomColorStyleHelper` | 弹幕随机颜色样式合并辅助类：负责把随机颜色应用到弹幕正文/描边样式集合并构建 DDanmakuConfig 样式 | source_decoded/sources/yyds/ᛸᛴᲇ.java；特征字符串: 弹幕随机颜色已启用样式集临时着色兜底 / 弹幕随机颜色已应用到正文样式；弹幕随机颜色已应用到正文样式 |
| `yyds.ᛳᛳᲁᛶ` | `yyds/ᛳᛳᲁᛶ` | `DanmakuThemeColorHookHelper` | 弹幕随机颜色 Compose 主题读取 Hook 辅助：接管 Compose 弹幕主题颜色读取链路 | apktool_out/smali/yyds/ᛳᛳᲁᛶ.smali；含 1 个 native 方法；特征字符串: 弹幕随机颜色已接入 Compose 主题读取 / 弹幕随机颜色未找到 Compose 主题对象；字符串 '弹幕随机颜色主题读取 Hook 安装失败'、'弹幕随机颜色已接入 Compose 主题读取' |
| `yyds.ᲀᛲᛸᛱ` | `yyds/ᲀᛲᛸᛱ` | `LiveOrDecodeSwitchSaver` | 播放/解码相关开关保存反馈：保存后提示实时切换生效或下一次播放生效 | apktool_out/smali/yyds/ᲀᛲᛸᛱ.smali；特征字符串: 保存成功，已实时切换 / 保存成功 / 保存成功，下一次播放时生效；字符串 '保存成功，已实时切换'、'保存成功，下一次播放时生效' |
| `yyds.ᛶᛴᛲᛸ` | `yyds/ᛶᛴᛲᛸ` | `DeleteCommentConfirmTask` | 删除评论二次确认回调：提示 '删除后不可恢复' 并执行选定评论删除 | source_decoded/sources/yyds/ᛶᛴᛲᛸ.java；含 1 个 native 方法；特征字符串: 删除评论 / 确定删除选中的  /  条评论吗？删除后不可恢复。；字符串 '删除评论'、' 条评论吗？删除后不可恢复。' |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛴᲁ` | `ᛶᛴᛵᲁ(Ljava/lang/Object;)Ljava/lang/Object;` | `applyLiveDefaultQualityCompat` | 直播默认画质 Hook 回调：从 getStreamData/getPullStreamData 解析可用档位并切换到用户设定画质 | source_decoded/sources/yyds/ᛳᛴᲁ.java；方法内字符串: $this$hookAfter / getStreamData / getPlayerStreamData / getPullStreamData；特征匹配串: '直播默认画质播放器兼容链'（按精确签名唯一命中） |
| `yyds.ᲁᛱᲀᲈ` | `ᛶᛴᛵᲁ(Ljava/lang/Object;)Ljava/lang/Object;` | `onLiveQualityInitHook` | 直播画质初始化 Hook 回调：宿主下发档位后触发默认画质设置 | source_decoded/sources/yyds/ᲁᛱᲀᲈ.java；方法内字符串: $this$hookAfter / 直播画质初始化已触发: mode= / message / substring(...)；特征匹配串: '直播画质初始化已触发'（按精确签名唯一命中） |
| `yyds.ᲁᛱᲀᲈ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `installDanmakuKeywordFilterHook` | 接管宿主弹幕屏蔽词过滤器实现逐条关键词过滤 | source_decoded/sources/yyds/ᲁᛱᲀᲈ.java；方法内字符串: appInfo / packageName / UPDATE_VERSION_CODE / loadIcon(...)；特征匹配串: '弹幕关键词过滤已接管屏蔽词过滤器'（按精确签名唯一命中） |
| `yyds.ᛸᛴᛴᲁ` | `ᲈᛵᲇᛶ()Ljava/lang/Object;` | `resolveLiveQualitySettingChain` | 解析直播画质记忆/直播默认画质/直播画质播放器兼容链相关的 DexKit 目标链 | source_decoded/sources/yyds/ᛸᛴᛴᲁ.java；方法内字符串: android.os.Build / KavaRef / CompositionLocal LocalHostDefaultProvider not present / beginTransaction；特征匹配串: '直播画质播放器兼容链'（按精确签名唯一命中） |
| `yyds.ᲈᛳᲈᛳ` | `run()V` | `handleProfileBatchLoadTimeout` | 处理个人主页批量加载作品超时：保留已加载作品数量并提示用户 | source_decoded/sources/yyds/ᲈᛳᲈᛳ.java；方法内字符串: EmojiCompat.EmojiCompatInitializer.run；特征匹配串: '加载超时，已保留当前'（按精确签名唯一命中） |
| `yyds.ᛵᲈᛵᛷ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `blockMiniGameBannerAd` | 拦截个人主页小游戏横幅广告 show 展示 | source_decoded/sources/yyds/ᛵᲈᛵᛷ.java；方法内字符串: $this$hook / $this$hookBefore / show / Block mini game banner ad show: ；特征匹配串: 'Block mini game banner ad show'（按精确签名唯一命中） |
| `yyds.ᛷᲀᛴᛲ` | `ᛸᛲᛵᲁ(FLjava/lang/Object;Ljava/lang/String;Lyyds/ᲇᲈᛸᛳ;)Z` | `validatePlaybackSpeedRequest` | 校验倍速请求值合法性，过滤无效倍速或已失效的倍速 Provider | source_decoded/sources/yyds/ᛷᲀᛴᛲ.java；方法内字符串: 忽略无效倍速:  / message / substring(...)；特征匹配串: '忽略无效倍速'（按精确签名唯一命中） |
| `yyds.ᛷᲀᛴᛲ` | `ᲇᛲᛲᛳ(Ljava/lang/reflect/Constructor;FLjava/lang/String;)Ljava/lang/Object;` | `constructMemorySpeedRequest` | 通过反射构造带 dyyds_memory_speed 标记的倍速请求参数对象 | source_decoded/sources/yyds/ᛷᲀᛴᛲ.java；方法内字符串: getParameterTypes(...) / dyyds_memory_speed / 不支持的倍速请求参数:  / getDeclaredFields(...)；特征匹配串: '不支持的倍速请求参数'（按精确签名唯一命中） |
| `yyds.ᲈᲀᛷᲁ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `applyOriginalVideoUrlIfAllowed` | 原画视频直链替换 Hook：在非 Wi-Fi/计费网络下自动跳过原画替换以节省流量 | source_decoded/sources/yyds/ᲈᲀᛷᲁ.java；smali: apktool_out/smali/yyds/ᲈᲀᛷᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4acf94）；方法内字符串: message / throwable / $this$before / substring(...)；特征匹配串: '当前不是 Wi-Fi/非计费网络'（按精确签名唯一命中） |
| `yyds.ᛵᲀᲀᛷ` | `ᲇᛲᛲᛳ(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;Ljava/lang/String;)V` | `enterListenAwemeWithCheck` | 带页面支持性检查进入'听抖音'播放模式（不支持页面提示'当前页面暂不支持听抖音'） | source_decoded/sources/yyds/ᛵᲀᲀᛷ.java；方法内字符串: enterMethod / 当前页面暂不支持听抖音 / com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot / getDeclaredFields(...)；特征匹配串: '当前页面暂不支持听抖音'（按精确签名唯一命中） |
| `yyds.ᛴᲈᛶᛱ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `blockShareSuccessPopupTip` | Hook 拦截分享私信成功后的提示弹窗/Toast（'分享私信提示最终策略已拦截'） | source_decoded/sources/yyds/ᛴᲈᛶᛱ.java；方法内字符串: it / android.widget.PopupWindow / $this$hookBefore / 分享私信提示最终策略已拦截；特征匹配串: '分享私信成功提示已隐藏'（按精确签名唯一命中） |
| `yyds.ᲁᛵᲇᛳ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `applySearchFilterResults` | 应用搜索首页关键词过滤后的最终结果列表数据 | source_decoded/sources/yyds/ᲁᛵᲇᛳ.java；方法内字符串: 分类统计 ( / callback / wardItem / user；特征匹配串: '搜索首页过滤已覆盖最终数据'（按精确签名唯一命中） |
| `yyds.ᲈᲈᛶᛱ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `showCancelDislikeCommentConfirm` | 拦截踩评论操作并弹出'取消踩提示'二次确认对话框 | source_decoded/sources/yyds/ᲈᲈᛶᛱ.java；smali: apktool_out/smali/yyds/ᲈᲈᛶᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x505f40）；方法内字符串: message / it / int / $this$hookBefore；特征匹配串: '确定要取消踩该评论吗'（按精确签名唯一命中） |
| `yyds.ᛱᛷᲀᛶ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `applyCustomBottomPlusIcon` | 应用自定义底栏加号图标与自定义背景图片（导入失败给出提示） | source_decoded/sources/yyds/ᛱᛷᲀᛶ.java；方法内字符串: 自定义背景图片已更新 / 导入视频背景图片失败 / message / throwable；特征匹配串: '底栏加号图标已更新'（按精确签名唯一命中） |
| `yyds.ᲇᲇᛶ` | `ᛸᛳᛱᛷ(Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/lang/String;Z)V` | `refreshBottomIconStatePreview` | 刷新底栏图标选中/未选中预览状态（显示'已设置'/'加载中'/'沿用另一状态'） | source_decoded/sources/yyds/ᲇᲇᛶ.java；方法内字符串: getResources(...) / 已设置 / 沿用 / 加载中；特征匹配串: '沿用另一状态'（按精确签名唯一命中） |
| `yyds.ᲀᲇᲈᛷ` | `onClick(Landroid/view/View;)V` | `resetBottomPlusIconDefault` | 把底栏加号图标恢复为抖音默认图标并提示'底栏加号已恢复默认' | source_decoded/sources/yyds/ᲀᲇᲈᛷ.java；smali: apktool_out/smali/yyds/ᲀᲇᲈᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x506738）；方法内字符串: 底栏加号已恢复默认 / 底栏加号当前就是默认图标 / android.intent.action.GET_CONTENT / image/*；特征匹配串: '底栏加号已恢复默认'（按精确签名唯一命中） |
| `yyds.ᲁᛴᛶᛳ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `applyLiveRealViewerCount` | 应用直播间真实人数到界面并记录'直播具体人数已生效: realCount='日志 | source_decoded/sources/yyds/ᲁᛴᛶᛳ.java；smali: apktool_out/smali/yyds/ᲁᛴᛶᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4da130）；方法内字符串: message / substring(...) / $this$after / null cannot be cast to non-null type android.app.Activity；特征匹配串: '直播具体人数已生效'（按精确签名唯一命中） |
| `yyds.ᛳᛳᲁᛶ` | `ᲁᲈᲁᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `applyDanmakuComposeThemeColor` | 在弹幕 Compose 主题颜色读取链路中注入随机颜色配置 | apktool_out/smali/yyds/ᛳᛳᲁᛶ.smali；smali: apktool_out/smali/yyds/ᛳᛳᲁᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x49d09c）；方法内字符串: $this$before / getDeclaredFields(...) / DDanmakuConfig(alpha= / com.bytedance.common.ultra.danmaku.model.IDanmakuItem；特征匹配串: '弹幕随机颜色已接入 Compose'（按精确签名唯一命中） |
| `yyds.ᲀᛲᛸᛱ` | `ᲈᛵᲇᛶ(ILjava/lang/Object;)V` | `saveLiveOrDecodeSwitchConfig` | 保存直播画质/软硬解开关配置并提示是否实时切换或下次播放生效 | apktool_out/smali/yyds/ᲀᛲᛸᛱ.smali；smali: apktool_out/smali/yyds/ᲀᛲᛸᛱ.smali；方法内字符串: 保存成功，已实时切换 / 保存成功 / 保存成功，下一次播放时生效；特征匹配串: '保存成功，已实时切换'（按精确签名唯一命中） |
| `yyds.ᛶᛴᛲᛸ` | `onClick(Landroid/view/View;)V` | `confirmBatchDeleteComments` | 弹出批量删除评论二次确认框（'确定删除选中的 N 条评论吗？删除后不可恢复。'） | source_decoded/sources/yyds/ᛶᛴᛲᛸ.java；smali: apktool_out/smali/yyds/ᛶᛴᛲᛸ.smali；native 方法（JNI/Dex2C 实现 fn=0x4c2c20）；方法内字符串: 删除评论 / 确定删除选中的  /  条评论吗？删除后不可恢复。 / 取消；特征匹配串: '确定删除选中的 '（按精确签名唯一命中） |
| `yyds.ᲇᲇᛶ` | `ᲇᛸᛵᛶ()V` | `openImagePickerForTabIcon` | 通过 ACTION_OPEN_DOCUMENT (image/*) 打开系统图片选择器挑选底栏自定义图标 | source_decoded/sources/yyds/ᲇᲇᛶ.java；方法内字符串: 未找到可用页面 / android.intent.action.OPEN_DOCUMENT / android.intent.category.OPENABLE / image/* |

## 承诺门禁与签名校验（`security_gate`，类 1 / 方法 2）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲈᛳᛷᛷ` | `yyds/ᲈᛳᛷᛷ` | `PromiseGateAndSecurityHelper` | 门禁签名校验与 UI/Compose 合并工具类：方法 ᛶᲈᛸ(MainActivity, SharedPreferences, Boolean) 执行禁用卸载、30 天承诺有效期检查、APK 签名证书校验与 45 秒手输承诺弹窗；Ჲᲀᛳᛶ(Context) 发起卸载自身 Intent；其余多数方法为 Compose/布局辅助 | source_decoded/sources/yyds/ᲈᛳᛷᛷ.java；特征字符串: 模块签名不匹配，已停止初始化 / 朕同意 (；'模块签名不匹配，已停止初始化'、'bb50b81ef7091ca50b8a3983fb76a903'、'disabled'、'agreement'、'免费模块我承诺不倒卖…'、'朕同意 ('、'android.intent.action.DELETE' |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲈᛳᛷᛷ` | `ᛶᲈᛸ(Lcom/ss/android/ugc/awemes/MainActivity;Landroid/content/SharedPreferences;Ljava/lang/Boolean;)V` | `checkPromiseGate` | 执行使用承诺门禁：检查 disabled/agreement(30天有效期)、校验证书 MD5，弹出 45 秒倒计时手输承诺框，异常时触发卸载 | source_decoded/sources/yyds/ᲈᛳᛷᛷ.java；方法内字符串: activity / disabled / privacy_agreement / privacy_agreement_time |
| `yyds.ᲈᛳᛷᛷ` | `ᛲᲀᛳᛶ(Landroid/content/Context;)V` | `uninstallSelf` | 发送 ACTION_DELETE 卸载模块自身（包名 com.ss.android.ugc.aweme.yyds）并跳转应用详情页 | source_decoded/sources/yyds/ᲈᛳᛷᛷ.java；方法内字符串: package / com.ss.android.ugc.aweme.yyds / android.intent.action.DELETE / android.settings.APPLICATION_DETAILS_SETTINGS |

## XposedService 跨进程通信（`service_ipc`，类 3 / 方法 1）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛶᛵᲀᛱ` | `yyds/ᛶᛵᲀᛱ` | `XposedServiceWrapper` | LibXposed XposedService 包装类：封装与模块 App 通信的服务句柄，提供 getRemotePreferences(String)（ᛴᛱᛲᛵ(String) 返回 SharedPreferences）、版本查询、Binder 存活监听（linkToDeath）等 | source_decoded/sources/yyds/ᛶᛵᲀᛱ.java；方法 ᛴᛱᛲᛵ(Ljava/lang/String;)Landroid/content/SharedPreferences;，内部类持有 Binder 并注册 linkToDeath |
| `yyds.ᛵᛶᛴᲁ` | `yyds/ᛵᛶᛴᲁ` | `BinderServiceBridge` | IXposedService Binder 本地代理/桥接载体：asBinder() 暴露底层 IBinder（interface token 'io.github.libxposed.service.IXposedService'），并提供 Bundle 回调发送方法 | source_decoded/sources/yyds/ᛵᛶᛴᲁ.java；asBinder()Landroid/os/IBinder;，被 ᛶᛵᲀᛱ 与 ᛸᛲᛱᛱ 调用 transact |
| `yyds.ᛷᛳᛲᛴ` | `yyds/ᛷᛳᛲᛴ` | `XposedServiceConnector` | 独立 App 侧 XposedService 绑定与分发器（日志 tag 'XposedServiceHelper'）：Application onCreate 时初始化，管理已连接 XposedService 集合（CopyOnWriteArraySet），服务连接后回调所有存活 MainActivity 刷新状态（含触发承诺门禁） | source_decoded/sources/yyds/ᛷᛳᛲᛴ.java；源码字符串 'XposedServiceHelper'，方法 ᛶᛴᛵᲁ(MainApp) 遍历 MainApp 中 Activity 集合 post 任务 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛷᛳᛲᛴ` | `ᛶᛴᛵᲁ(Lcom/ss/android/ugc/awemes/MainApp;)V` | `bindXposedServiceInApp` | 在独立 App 启动时绑定 LibXposed XposedService，维护服务连接集合与死亡重连并回调 MainActivity | source_decoded/sources/yyds/ᛷᛳᛲᛴ.java；方法内字符串: XposedServiceHelper / registerListener |

## 设置弹窗与功能菜单 UI（`settings_ui`，类 10 / 方法 18）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᛳᛳᛵ` | `yyds/ᛴᛳᛳᛵ` | `ModuleSettingsDialogController` | 抖音内注入“模块设置”弹窗总控与设置页组件工厂（R8 合并大量弹窗/下载选择/好友选择辅助）：核心静态方法 ᲇᛴᲈᲈ(Context) 检查登录（getCurUserId!='0'）与模块资源（ensureModuleResources），inflate 0x660c005f(dialog_setting_layout)，用 ᛱᛷᲇᛸ 弹窗构建器以标题 '模块设置-' + 当前用户 UID 弹出设置面板 | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；特征字符串: 正在读取最近会话… / 正在补读本地会话… / 正在补齐本地会话…；ᲇᛴᲈᲈ 内 inflate(1712062559=0x660c005f) 与 '模块设置-' 拼接 getCurUserId()，字符串 '请先登录抖音'、'模块资源加载失败，请重启抖音后重试' |
| `yyds.ᛱᛷᲇᛸ` | `yyds/ᛱᛷᲇᛸ` | `CustomDialogBuilder` | 自定义圆角/底部弹窗构建器（继承弹窗基类 ᛱᛴᲀᲁ）：静态工厂 ᲁᛳᛵᲀ(Context) 创建实例，字段 ᛱᛸᛷᛸ 为标题 CharSequence，方法 ᛶᛷᛷᛶ() 构建并显示 Dialog（模块设置弹窗即用此类显示） | source_decoded/sources/yyds/ᛱᛷᲇᛸ.java；字段 public CharSequence ᛱᛸᛷᛸ，方法 ᲁᛳᛵᲀ(Context)、ᛶᛷᛷᛶ()V 被 ᛴᛳᛳᛵ.ᲇᛴᲈᲈ 连续调用 |
| `yyds.ᛶᛳᲇᛵ` | `yyds/ᛶᛳᲇᛵ` | `SettingsMenuActionCatalog` | 设置入口动作目录构建器：定义长按/分享菜单中的功能项（'打开分享'、'打开评论'、'打开模块设置'、'打开搜索'、'下载视频'）及其键名（<clinit> '忽略'/'ignore'） | source_decoded/sources/yyds/ᛶᛳᲇᛵ.java；特征字符串: 忽略 / 默认 / 打开分享；<clinit>/all_strings 含 '打开分享'、'打开评论'、'打开模块设置'、'打开搜索'、'下载视频' |
| `yyds.ᲁᲇᲇᛴ` | `yyds/ᲁᲇᲇᛴ` | `ShareMenuItemsBuilder` | 长按分享/下载菜单项构建器：产出包含 '下载音乐'(music)、'下载视频'、'解析下载'、'模块设置'、'复制分享链接' 的菜单项列表（图标/键标识 music_link 等） | source_decoded/sources/yyds/ᲁᲇᲇᛴ.java；特征字符串: 下载音乐 / 复制音乐链接 / 下载视频；字符串 'music'/'下载音乐'/'music_link'、'下载视频'、'解析下载'、'模块设置'、'复制分享链接' |
| `yyds.ᲇᲁᲇᲁ` | `yyds/ᲇᲁᲇᲁ` | `SettingsCategoryCatalog` | 设置项分组与选项目录构建：包含 '跟随抖音' 跟随宿主选项及 '首页顶部标签'、'首页底部菜单'、'首页底栏文字'、'头像关注按钮' 等分类标签 | source_decoded/sources/yyds/ᲇᲁᲇᲁ.java；特征字符串: 跟随系统 / 跟随抖音 / 首页顶部标签；all_strings 含 '跟随抖音'、'首页顶部标签'、'首页底部菜单'、'首页底栏文字'、'头像关注按钮' |
| `yyds.ᲁᲁᛴᛶ` | `yyds/ᲁᲁᛴᛶ` | `FeatureSwitchMenuBuilder` | 功能开关菜单构建器：整理底栏按钮/发布加号、主页头像加号关注提示、点击收藏提示、显示 AI 搜索等开关项并触发模块资源加载 | source_decoded/sources/yyds/ᲁᲁᛴᛶ.java；含 16 个 native 方法；特征字符串: 发布入口 / 当前图标 / 暂未识别普通底栏按钮，发布加号仍可单独设置；'模块资源加载失败，请重启抖音后重试'、'主页头像加号关注提示'、'点击收藏提示'、'显示AI搜索' |
| `yyds.ᛶᛸᛵᛶ` | `yyds/ᛶᛸᛵᛶ` | `DouyinIdLookupDialog` | 按抖音号/UID 打开用户主页的输入对话框：支持精确匹配抖音号或直接用 UID 跳转主页 | source_decoded/sources/yyds/ᛶᛸᛵᛶ.java；特征字符串: 查找中… / 输入抖音号 / 将精确匹配抖音号后打开主页；字符串 '输入抖音号'、'将精确匹配抖音号后打开主页'、'直接使用 UID 打开主页' |
| `yyds.ᲈᲈᲁᲀ` | `yyds/ᲈᲈᲁᲀ` | `MainThreadTaskDispatcher` | 通用主线程任务 Runnable（byte 分支 switch）：承载跨模块调度的延迟任务，含 case 13 触发承诺门禁、case 14 初始化安全 SurfaceView 内容、按抖音号查找并打开用户主页、重新隐藏底栏、插眼数据刷新（'wardItems'）等 | source_decoded/sources/yyds/ᲈᲈᲁᲀ.java；特征字符串: 根据抖音号打开用户主页；字符串 'wardItems'、'getUserSearchByDouyinId'、'根据抖音号打开用户主页'、'重新隐藏首页底栏内容失败' |
| `yyds.ᛳᛲᲀᲁ` | `yyds/ᛳᛲᲀᲁ` | `MatrixRainOverlayView` | 独立 App 设置页背景特效 View：矩阵数码雨动画（字符集 '0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZアイウエオ…'），支持 setAccentColor 跟随主题色 | source_decoded/sources/yyds/ᛳᛲᲀᲁ.java；onDraw(Canvas) drawText 绘制字符，构造参数为 MainActivity，字符串 toCharArray |
| `yyds.ᲈᛶᛱᛳ` | `yyds/ᲈᛶᛱᛳ` | `WebDavAndEditDialogCallbacks` | WebDAV 配置弹窗与插眼编辑弹窗的保存按钮回调（R8 合并类）：校验 serverUrl/username/password 完整后写入配置，并处理保存时间/分类修改的确认保存 | source_decoded/sources/yyds/ᲈᛶᛱᛳ.java；特征字符串: 请填写完整信息 / 配置已保存 / 保存时间；方法字符串含 serverUrl/username/password、'请填写完整信息'、'配置已保存'、'保存时间' |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᛳᛳᛵ` | `ᲇᛴᲈᲈ(Landroid/content/Context;)V` | `showModuleSettingsDialog` | 创建并显示抖音内“模块设置”弹窗：校验登录(getCurUserId!='0')与模块资源，inflate dialog_setting_layout(0x660c005f) 并设标题 '模块设置-<uid>' | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: context / 请先登录抖音 / 模块资源加载失败，请重启抖音后重试 / inflate(...) |
| `yyds.ᛴᛳᛳᛵ` | `ᛵᛸᛵᛴ(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;)Ljava/lang/String;` | `formatSaveFileName` | 按模板替换 {aid}/{cid}/{createTime} 等占位符生成下载文件名 | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: {aid} / {cid} / {createTime} / yyyy-MM-dd_HH-mm-ss |
| `yyds.ᛴᛳᛳᛵ` | `ᛵᛱᛲᛴ(Ljava/lang/String;)Ljava/lang/String;` | `sanitizeFileName` | 清理文件名中的非法字符 [/\\:*?"<>/] | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: file_ / /sdcard/Download/{uuid} |
| `yyds.ᛳᛲᲀᲁ` | `onDraw(Landroid/graphics/Canvas;)V` | `onDrawMatrixRain` | Matrix 字符雨特效 View 的 onDraw 绘制循环 | source_decoded/sources/yyds/ᛳᛲᲀᲁ.java；方法内字符串: Array is empty. |
| `yyds.ᛶᛸᛵᛶ` | `ᲁᛱᲀᲈ(Lyyds/ᲁᲁᲁᛷ;)V` | `showDouyinIdInputDialog` | 弹出抖音号输入对话框（支持精确抖音号搜索或直接使用 UID 打开主页） | source_decoded/sources/yyds/ᛶᛸᛵᛶ.java；方法内字符串: 输入抖音号 / 将精确匹配抖音号后打开主页 / 直接使用 UID 打开主页 |
| `yyds.ᛶᛸᛵᛶ` | `ᛵᛸᛵᛴ(Lyyds/ᲁᲁᲁᛷ;Z)V` | `updateLookupLoadingState` | 更新抖音号查找对话框的'查找中…'加载状态 | source_decoded/sources/yyds/ᛶᛸᛵᛶ.java；方法内字符串: 查找中… |
| `yyds.ᲇᲁᲇᲁ` | `ᛸᛳᛱᛷ(Lyyds/ᛱᛴᲀᲁ;Landroid/view/View;Lyyds/ᛷᛵᲇᛴ;)V` | `bindSettingsFeatureTabs` | 绑定设置弹窗中'首页顶部标签/首页底部菜单/首页底栏文字'等功能分类页签 | source_decoded/sources/yyds/ᲇᲁᲇᲁ.java；方法内字符串: dialog / view / binding / owner |
| `yyds.ᛴᛳᛳᛵ` | `ᲈᛴᛸᲀ(Landroid/content/Context;Lyyds/ᛷᲀᛴᛱ;)V` | `showCountDisguiseDialog` | 显示粉丝/获赞/互关等数量伪装配置弹窗（设置 profile 伪装数值） | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: context / inflate(...) / digg / mutual；特征匹配串: '粉丝数量伪装'（按精确签名唯一命中） |
| `yyds.ᛴᛳᛳᛵ` | `ᲁᛵᲀᛵ(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/app/Dialog;Lyyds/ᛸᛶᛶᛳ;)Ljava/lang/Object;` | `resolveAwemeMusicUrl` | 从 Aweme 对象中解析背景音乐 mp3 播放链接，未找到时提示'未找到音乐链接' | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: mp3 / 未找到音乐链接；特征匹配串: '未找到音乐链接'（按精确签名唯一命中） |
| `yyds.ᛴᛳᛳᛵ` | `ᲈᛶᛱᛳ(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/app/Dialog;Lyyds/ᛸᛶᛶᛳ;)Ljava/lang/Object;` | `resolveAwemeVideoUrl` | 从 Aweme 对象中解析无水印视频 mp4 下载地址，未找到时提示'未找到视频链接' | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: mp4 / 未找到视频链接；特征匹配串: '未找到视频链接'（按精确签名唯一命中） |
| `yyds.ᛴᛳᛳᛵ` | `ᛸᲀᲇᛲ(Lyyds/ᛶᛴᛲᲀ;Ljava/util/ArrayList;I)V` | `updateImageSaveSelectionButtons` | 更新批量保存图片弹窗底部按钮文案（'保存选中 (N)'/'保存全部 (N)'/'取消全选'） | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: 保存选中 ( / 保存全部 ( / 取消全选 / 已选择 ；特征匹配串: '保存选中 ('（按精确签名唯一命中） |
| `yyds.ᛴᛳᛳᛵ` | `ᛸᛲᛱᲀ(Landroid/content/Context;Ljava/util/ArrayList;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V` | `showArticleImageViewer` | 打开图文/文章原图浏览弹窗，加载图片列表并处理'没有可展示的图片'空态 | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: 没有可展示的图片 / inflate(...) / Missing required view with ID: ；特征匹配串: '没有可展示的图片'（按精确签名唯一命中） |
| `yyds.ᲇᲁᲇᲁ` | `ᛷᲈᛸᲀ(Lyyds/ᛴᛵᛶᛸ;)V` | `buildThemeModeSelector` | 构建设置界面主题模式选择项（跟随系统 / 跟随抖音） | source_decoded/sources/yyds/ᲇᲁᲇᲁ.java；方法内字符串: 跟随系统；特征匹配串: '跟随系统'（按精确签名唯一命中） |
| `yyds.ᲈᛶᛱᛳ` | `onClick(Landroid/view/View;)V` | `saveWebDavServerConfig` | 保存 WebDAV 配置（校验 serverUrl/username/password 非空，提示'请填写完整信息'或'配置已保存'） | source_decoded/sources/yyds/ᲈᛶᛱᛳ.java；方法内字符串: 请填写完整信息 / context / serverUrl / username；特征匹配串: '请填写完整信息'（按精确签名唯一命中） |
| `yyds.ᲁᲁᛴᛶ` | `ᛲᛲᛸᲈ(Landroid/view/View;)V` | `buildBottomIconCustomizePanel` | 构建底栏图标自定义说明面板（提示选中/未选中状态图标可分别设置并支持沿用） | source_decoded/sources/yyds/ᲁᲁᛴᛶ.java；smali: apktool_out/smali/yyds/ᲁᲁᛴᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4cb270）；方法内字符串: context / <get-keys>(...) / 选中和未选中可以分别设置图片；只设置一个状态时，另一个状态沿用它。 / 发布入口；特征匹配串: '选中和未选中可以分别设置图片'（按精确签名唯一命中） |
| `yyds.ᲁᲁᛴᛶ` | `onClick(Landroid/view/View;)V` | `buildCommentPopupMenuChooser` | 构建评论长按弹窗菜单项自定义勾选列表（'选择需要显示的评论弹窗菜单项'） | source_decoded/sources/yyds/ᲁᲁᛴᛶ.java；smali: apktool_out/smali/yyds/ᲁᲁᛴᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4cab14）；方法内字符串: 评论弹窗菜单项 / 选择需要显示的评论弹窗菜单项 / 全选 / 保存；特征匹配串: '评论弹窗菜单项'（按精确签名唯一命中） |
| `yyds.ᲁᲁᛴᛶ` | `ᛴᛱᛲᛵ(Landroid/view/View;)V` | `buildFollowTipSwitchPanel` | 构建关注/推荐/收藏点击提示开关面板（'主页头像加号关注提示'等） | source_decoded/sources/yyds/ᲁᲁᛴᛶ.java；smali: apktool_out/smali/yyds/ᲁᲁᛴᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4cbcac）；方法内字符串: context / 模块资源加载失败，请重启抖音后重试 / 主页头像加号关注提示 / 点击推荐提示；特征匹配串: '主页头像加号关注提示'（按精确签名唯一命中） |
| `yyds.ᛴᛳᛳᛵ` | `ᛲᛲᛱᲀ(Landroid/content/Context;Ljava/lang/String;Lyyds/ᛱᛴᛱᛱ;Lyyds/ᛸᲁᛷᲀ;Lyyds/ᲀᛸᲁᛱ;I)V` | `buildRecentSessionPickerDialog` | 创建选择聊天会话对话框（context/title/initialTab/onSelected），初始加载提示'正在读取最近会话…' | source_decoded/sources/yyds/ᛴᛳᛳᛵ.java；方法内字符串: context / title / initialTab / onSelected |

## 独立 App 界面与数据（`standalone_app`，类 5 / 方法 9）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `com.ss.android.ugc.awemes.MainApp` | `com/ss/android/ugc/awemes/MainApp` | `ModuleApplication` | 模块独立 App 的 Application：静态块加载 libnative.so，onCreate 调用 ᛷᛳᛲᛴ.ᛶᛴᛵᲁ(this) 绑定 XposedService 并维护前台 Activity 弱集合 | source_decoded/sources/com/ss/android/ugc/awemes/MainApp.java；字符串 'native'/'base'，onCreate 调 XposedServiceConnector，字段含 CopyOnWriteArraySet |
| `com.ss.android.ugc.awemes.MainActivity` | `com/ss/android/ugc/awemes/MainActivity` | `StandaloneMainActivity` | 模块独立设置 App 主界面：支持多主题配色（'翡翠绿'/'深海蓝' 等）、列表/轮播模式（app_list_mode）；onCreate 设 FLAG_SECURE(0x2000)、SDK>=33 禁最近任务截图、SDK>=31 用 SecureSurfaceContainer 替换整页 root；经 XposedService 读写远程配置并触发承诺门禁弹窗 | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；特征字符串: 翡翠绿 / 清新自然 · 默认之选 / 深海蓝；extends android.app.Activity（非 AppCompatActivity）；字符串 'app_theme'、'app_list_mode'、'emerald'/'翡翠绿'；onCreate @18 addFlags(8192) |
| `com.ss.android.ugc.awemes.MainActivity.ᛶᛴᛵᲁ` | `com/ss/android/ugc/awemes/MainActivity$ᛶᛴᛵᲁ` | `AdaptedVersionInfo` | 适配版本信息数据类：记录目标包名 packageName 与适配的抖音 updateVersionCode，对应 assets/versions.json 中的宿主版本适配表 | apktool_out/smali/com/ss/android/ugc/awemes/MainActivity$ᛶᛴᛵᲁ.smali；字符串 'packageName'、'updateVersionCode'、'AdaptedVersion(packageName=' |
| `com.ss.android.ugc.awemes.ᛶᛴᛵᲁ` | `com/ss/android/ugc/awemes/ᛶᛴᛵᲁ` | `InstalledHostScanner` | 独立 App 内扫描设备上已安装的目标宿主应用（抖音及马甲包）并匹配适配版本信息 | apktool_out/smali/com/ss/android/ugc/awemes/ᛶᛴᛵᲁ.smali；字符串 '扫描适配应用失败' |
| `com.ss.android.ugc.awemes.ui.ProgressParticleView` | `com/ss/android/ugc/awemes/ui/ProgressParticleView` | `ProgressParticleView` | 独立 App 自绘粒子加载动画 View：在 Canvas 上绘制进度粒子效果（onDraw/onSizeChanged） | source_decoded/sources/com/ss/android/ugc/awemes/ui/ProgressParticleView.java；extends android/view/View，含 canvas/context 参数，MainActivity 加载动画使用 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `com.ss.android.ugc.awemes.MainActivity` | `onCreate(Landroid/os/Bundle;)V` | `onCreateSecureActivity` | 独立 App Activity onCreate：开启 FLAG_SECURE、禁用最近任务截图(SDK>=33)、SDK>=31 用 SecureSurfaceContainer 接管整页视图树并渲染设置 UI | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: >>> |
| `com.ss.android.ugc.awemes.ui.ProgressParticleView` | `onDraw(Landroid/graphics/Canvas;)V` | `onDrawParticles` | 独立 App 加载界面粒子动画自定义 View 的 onDraw 绘制逻辑 | source_decoded/sources/com/ss/android/ugc/awemes/ui/ProgressParticleView.java；方法内字符串: canvas |
| `com.ss.android.ugc.awemes.MainActivity` | `ᛶᛵ()V` | `renderModuleOverviewCard` | 渲染独立 App 模块概览卡片：版本号 261223130608、激活状态判断（未激活时提示在 LSPosed 启用并配置作用域） | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: moduleVersionValueText / 模块版本  261223130608 / moduleOverviewCard / moduleIconShell |
| `com.ss.android.ugc.awemes.MainActivity` | `ᲁᛳᛵᲀ()V` | `toggleLauncherIconVisibility` | 切换模块桌面图标显示/隐藏状态并更新 launcherIconStatusText 状态文案 | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: launcherIconSwitch / 隐藏桌面图标 / launcherIconStatusText / 桌面图标已显示，可从桌面直接进入 |
| `com.ss.android.ugc.awemes.MainActivity` | `ᛵᲇᛴᲇ()V` | `showInstalledAppsPermissionDialog` | 弹出读取已安装应用列表权限申请说明对话框（含'去授权'跳转） | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: com.android.permission.GET_INSTALLED_APPS |
| `com.ss.android.ugc.awemes.ᛶᛴᛵᲁ` | `run()V` | `scanInstalledHostPackages` | 扫描设备已安装应用并与模块 scope.list / versions.json 适配列表匹配 | apktool_out/smali/com/ss/android/ugc/awemes/ᛶᛴᛵᲁ.smali；smali: apktool_out/smali/com/ss/android/ugc/awemes/ᛶᛴᛵᲁ.smali；方法内字符串: 扫描适配应用失败 |
| `com.ss.android.ugc.awemes.MainActivity` | `ᲁᛵᲀᛵ()Ljava/util/List;` | `readAdaptedVersionsConfig` | 读取模块内置 assets/versions.json 获取适配宿主版本号列表 | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: versions.json / open(...)；特征匹配串: 'versions.json'（按精确签名唯一命中） |
| `com.ss.android.ugc.awemes.MainActivity` | `ᲈᛴᛱᲇ()Lyyds/ᛴᛲᛱ;` | `buildAppScopePageContent` | 构建独立 App“作用域/已安装适配应用”页内容状态并提示正在扫描匹配模块适配列表 | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: 正在读取应用 / 正在扫描已安装应用并匹配模块适配列表。；特征匹配串: '正在扫描已安装应用并匹配模块适配列表'（按精确签名唯一命中） |
| `com.ss.android.ugc.awemes.MainActivity` | `ᛱᛸᛷᛸ()V` | `queryModuleScopeList` | 通过 LibXposed 接口读取模块作用域列表，失败时记录并提示'读取模块作用域失败' | source_decoded/sources/com/ss/android/ugc/awemes/MainActivity.java；方法内字符串: getScope(...) / 读取模块作用域失败；特征匹配串: '读取模块作用域失败'（按精确签名唯一命中） |

## 自动续火与口令自动化（`streak_automation`，类 5 / 方法 11）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲇᛸᛲᲁ` | `yyds/ᲇᛸᛲᲁ` | `AutoStreakScheduler` | 自动续火/定点续火调度器：添加续火任务、等待宿主 IM 初始化（最长 10 秒重试当天消息查询）并按计划批量发送续火消息/图片 | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；特征字符串: 已开启 / 连续  /  天；字符串 '添加自动续火'、'定点续火'、'等待宿主 IM 完成初始化后重试当天消息查询，最长 10 秒'、'定点续火完成，共发送 ' |
| `yyds.ᛵᲇᛱᲀ` | `yyds/ᛵᲇᛱᲀ` | `StreakImQueryBridge` | 续火 IM 查询桥：检测 IM 登录与就绪状态、按好友 uid 查询会话 ID（'好友会话 ID 查询失败，uid='）及最近消息 | source_decoded/sources/yyds/ᛵᲇᛱᲀ.java；特征字符串: 目标 ID 为空 / IM 尚未完成登录 / IM 就绪状态不可用；字符串 '自动续火消息查询调用失败: '、'IM 尚未完成登录'、'好友会话 ID 查询失败，uid='、'好友会话 ID 为空，uid=' |
| `yyds.ᛳᲁᲀᛲ` | `yyds/ᛳᲁᲀᛲ` | `FriendListItemModel` | 好友选择列表数据模型：封装好友昵称、抖音号、互关状态（'互关好友'）与最近新消息标记 | source_decoded/sources/yyds/ᛳᲁᲀᛲ.java；特征字符串: 好友信息暂未加载 / 抖音号： / 昵称：；字符串 '好友信息暂未加载'、'抖音号：'、'互关好友'、'最近有新消息' |
| `yyds.ᲇᛱᲇᛴ` | `yyds/ᲇᛱᲇᛴ` | `YuePanelShareCodeParser` | YuePanel 口令生成与解析器：识别正则 '【(YuePanel(?:评论/视频/主页)口令)】([A-Za-z0-9_+\-/=]+)'，生成评论/主页分享口令文本 | source_decoded/sources/yyds/ᲇᛱᲇᛴ.java；特征字符串: YuePanel视频口令 / YuePanel评论口令 / YuePanel主页口令；字符串 'YuePanel评论口令'、'YuePanel主页口令'、正则 '【(YuePanel(?:评论/视频/主页)口令)】…' |
| `yyds.ᛷᲁᲇᛱ` | `yyds/ᛷᲁᲇᛱ` | `HitokotoQuoteFetcher` | 一言文案获取器：请求 https://v1.hitokoto.cn/ 按分类参数拉取随机文案供续火消息模板使用 | source_decoded/sources/yyds/ᛷᲁᲇᛱ.java；特征字符串: 请求一言API:  / 一言API响应:  / 保存成功；字符串 'https://v1.hitokoto.cn/'、'c='、'请求一言API: ' |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲇᛸᛲᲁ` | `ᛶᛴᛵᲁ(Ljava/lang/String;Ljava/lang/String;)Z` | `isWithinStreakTimeWindow` | 判断当前时间是否处于续火配置的开始/结束时间段内 | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；方法内字符串: startTime / endTime / 时间段判断异常 / message；特征匹配串: '时间段判断异常'（按精确签名唯一命中） |
| `yyds.ᲇᛸᛲᲁ` | `ᲇᛸᛵᛶ(Lyyds/ᲇᲇᛱᛱ;Ljava/lang/String;Lyyds/ᲈᛶᛶᛱ;ZLyyds/ᲀᛶᛲᲀ;)Ljava/lang/Enum;` | `awaitImReadyForStreakQuery` | 挂起等待宿主 IM 初始化完成（最长 10 秒重试）后查询当天会话消息以判断是否已续火 | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine /  等待宿主 IM 完成初始化后重试当天消息查询，最长 10 秒 / message / substring(...)；特征匹配串: '等待宿主 IM 完成初始化后重试当天消息查询'（按精确签名唯一命中） |
| `yyds.ᲇᛸᛲᲁ` | `ᛲᛲᛸᲈ(Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `executeScheduledStreakTask` | 执行定点续火协程：按 HH:mm 计划时间向分组好友发送消息并汇总发送条数 | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / HH:mm / yyyyMMdd / 定点续火；特征匹配串: '定点续火完成，共发送'（按精确签名唯一命中） |
| `yyds.ᲇᛸᛲᲁ` | `ᲁᲈᲁᛶ(Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `executeAutoStreakTask` | 执行自动续火任务：筛选未达标的分组会话并发送续火内容 | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / 自动续火 / 自动续火完成，共发送  /  条消息；特征匹配串: '自动续火完成，共发送'（按精确签名唯一命中） |
| `yyds.ᲇᛸᛲᲁ` | `ᲇᛲᛲᛳ(Lyyds/ᲀᛷᛶᛳ;Lyyds/ᲈᛶᛶᛱ;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `pickStreakContentForGroup` | 为分组挑选续火内容：支持混合模式（图片/收藏表情/每日一言文案），无可用内容时跳过 | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / 分组  /  使用每日一言 / substring(...)；特征匹配串: '使用每日一言'（按精确签名唯一命中） |
| `yyds.ᲇᛸᛲᲁ` | `ᛴᛱᛲᛵ(Lyyds/ᲇᛴᲀᲈ;Landroid/content/Context;Ljava/lang/String;)V` | `bindStreakScheduleStatusView` | 在设置界面绑定定时续火开关与上次执行时间状态文案（'已开启'/'连续 N 天'/'上次: 从未'） | source_decoded/sources/yyds/ᲇᛸᛲᲁ.java；方法内字符串: 已开启 / 连续  /  天 / 上次: 从未；特征匹配串: '上次: 从未'（按精确签名唯一命中） |
| `yyds.ᛵᲇᛱᲀ` | `ᲈᛵᲇᛶ(Ljava/lang/String;Z)Lyyds/ᛳᲈᛶᛸ;` | `queryImReadyState` | 检查宿主 IM 登录态与 ConversationListModel 多实例会话模型是否就绪 | source_decoded/sources/yyds/ᛵᲇᛱᲀ.java；方法内字符串: targetId / 目标 ID 为空 / 自动续火 IM 就绪状态调用失败:  / message；特征匹配串: 'IM 尚未完成登录'（按精确签名唯一命中） |
| `yyds.ᛵᲇᛱᲀ` | `ᛸᛲᛵᲁ(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Lyyds/ᛶᛴᛳᲇ;` | `invokeImMessageQueryBridge` | 通过反射调用宿主 IM 会话模型查询消息，失败时记录并返回空结果 | source_decoded/sources/yyds/ᛵᲇᛱᲀ.java；方法内字符串: 自动续火消息查询调用失败:  / message / throwable；特征匹配串: '自动续火消息查询调用失败'（按精确签名唯一命中） |
| `yyds.ᛳᲁᲀᛲ` | `ᲇᛸᛵᛶ(Lyyds/ᛳᛵᲁᲈ;I)V` | `bindFriendListItemView` | 绑定好友选择列表项 ViewHolder（显示头像/昵称/'抖音号：'/勾选状态） | source_decoded/sources/yyds/ᛳᲁᲀᛲ.java；方法内字符串: holder / getItem(...) / item / 好友信息暂未加载；特征匹配串: '抖音号：'（按精确签名唯一命中） |
| `yyds.ᲇᛱᲇᛴ` | `ᛶᛴᛵᲁ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;` | `generateYueShareCopyText` | 生成悦享面板分享口令文案（'分享一条抖音视频/用户/评论给你，复制后打开抖音即可查看。'） | source_decoded/sources/yyds/ᲇᛱᲇᛴ.java；方法内字符串: type / source / yyds / user；特征匹配串: '分享一条抖音视频给你'（按精确签名唯一命中） |
| `yyds.ᛷᲁᲇᛱ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `fetchHitokotoQuote` | 请求 https://v1.hitokoto.cn/ 获取每日一言文案（带网络错误处理） | source_decoded/sources/yyds/ᛷᲁᲇᛱ.java；方法内字符串: text/xml / ; charset=utf-8 / Depth / PROPFIND；特征匹配串: '请求一言API'（按精确签名唯一命中） |

## 字符串加密与解密（`string_crypto`，类 1 / 方法 0）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲁᛱᛶᛷ` | `yyds/ᲁᛱᛶᛷ` | `ObfuscatedStringDecryptor` | 字符串解密入口（已字节码预替换为明文 const-string）：核心方法 ᛸᛳᛶᲁ(J)Ljava/lang/String; 按 long 种子查字符池；R8 合并类中也混入少量通用工具函数 | source_decoded/sources/yyds/ᲁᛱᛶᛷ.java；方法 ᛸᛳᛶᲁ(J)Ljava/lang/String; 为解密器入口，源码反编译中大量 Lyyds/ᲁᛱᛶᛷ;->ᛸᛳᛶᲁ(J) 调用 |

## 插眼（Ward）功能与备份（`ward_bookmark`，类 7 / 方法 17）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `com.ss.android.ugc.awemes.WardDatabase` | `com/ss/android/ugc/awemes/WardDatabase` | `WardRoomDatabase` | 插眼（Ward）数据 Room 抽象数据库（库名 'ward_database'）：声明插眼条目 DAO 抽象方法，供评论插眼/主页插眼持久化 | source_decoded/sources/com/ss/android/ugc/awemes/WardDatabase.java；字符串 'ward_database'，androidx.room.RoomDatabase 子类 |
| `com.ss.android.ugc.awemes.WardDatabase_Impl` | `com/ss/android/ugc/awemes/WardDatabase_Impl` | `WardRoomDatabaseImpl` | WardRoomDatabase 的 Room 生成实现类：创建表 'ward_items' 及自动迁移规格（autoMigrationSpecs），打开 SQLite 存储插眼记录 | source_decoded/sources/com/ss/android/ugc/awemes/WardDatabase_Impl.java；字符串 'ward_items'、'autoMigrationSpecs' |
| `yyds.ᛷᛱᛱ` | `yyds/ᛷᛱᛱ` | `WardAndVideoQualityHelper` | 插眼标记与视频播放地址/画质解析合并工具类：负责插眼取消确认弹窗（'确认取消插眼'）、地区标记与视频 play_addr/url_list 提取及 H265/原画画质筛选 | source_decoded/sources/yyds/ᛷᛱᛱ.java；特征字符串: 台湾省 / 台湾省-台北市 / 台湾省-高雄市；字符串 '评论插眼'、'主页插眼'、' 条，评论 '、' 条，主页 '、'710000'、'台湾省' |
| `yyds.ᲈᛴ` | `yyds/ᲈᛴ` | `WardAutoBackupManager` | 插眼自动备份与下载限制配置管理：读写自动备份开关/周期（'自动备份插眼: '、'自动备份配置: '）并校验 '下载大小限制必须大于 0' | source_decoded/sources/yyds/ᲈᛴ.java；特征字符串: 恢复前插眼数据备份 / 超过  / 下载大小限制必须大于 0；字符串 '自动备份插眼: '、'自动备份插眼失败: '、'自动备份配置: '、'下载大小限制必须大于 0' |
| `yyds.ᛶᛵᛱᛶ` | `yyds/ᛶᛵᛱᛶ` | `WardBackupJsonCodec` | 插眼数据 JSON 备份/恢复编解码器：序列化/反序列化 'wardItems' 列表为备份 JSON 并写入用户选择的文件（'无法写入选择的文件'、'备份文件'） | source_decoded/sources/yyds/ᛶᛵᛱᛶ.java；特征字符串: 无法写入选择的文件 / 备份文件 / 备份 JSON；字符串 '备份文件'、'备份 JSON'、'wardItems'、'无法写入选择的文件' |
| `yyds.ᛶᛱᛴᛶ` | `yyds/ᛶᛱᛴᛶ` | `SafeZipBackupExtractor` | 备份 ZIP 安全解压器：校验条目白名单、拒绝目录与重复文件名、限制条目数和解压总字节数，防止恶意备份包 Zip Slip/解压炸弹 | source_decoded/sources/yyds/ᛶᛱᛴᛶ.java；特征字符串: 数据备份与恢复 / 关闭 / 配置数据恢复完成；字符串 'ZIP 中包含未知文件'、'ZIP 解压数据总量过大'、'ZIP 中不允许目录'、'ZIP 条目过多' |
| `yyds.ᛲᛱᲁᲈ` | `yyds/ᛲᛱᲁᲈ` | `WardSqliteAndWebdavOps` | 插眼(Ward) SQLite 表增删改与 WebDAV 备份上传协程合并类：按 awemeId+cid 删除 ward_items、批量修改插眼分类、执行 64MB 上限的插眼 JSON 备份上传至 DouyinBackup/ | source_decoded/sources/yyds/ᛲᛱᲁᲈ.java；特征字符串: WebDav未配置 / 成功  / 插眼数据备份超过 64MB，已停止上传；SQL: DELETE/UPDATE ward_items；WebDav未配置 / DouyinBackup/ / 64MB |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛷᛱᛱ` | `ᛷᲈᛸᲀ(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;ZLcom/ss/android/ugc/aweme/profile/model/User;Lyyds/ᛱᛴᛴᛵ;I)V` | `showCancelWardConfirmDialog` | 弹出'确认取消插眼'二次确认对话框，确认后执行插眼删除 | source_decoded/sources/yyds/ᛷᛱᛱ.java；方法内字符串: context / 确认取消插眼 / 确定要取消这个插眼吗？ / 确定 |
| `yyds.ᲈᛴ` | `ᛲᛴᲁᛷ(Lorg/json/JSONObject;)Lyyds/ᲁᲈᲈᛴ;` | `restoreConfigJsonSafely` | 从 JSON 恢复模块配置并在异常时回滚到调用前配置快照（'配置恢复失败，已恢复调用前配置'） | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: json / 配置恢复失败，已恢复调用前配置 / message / substring(...)；特征匹配串: '配置恢复失败，已恢复调用前配置'（按精确签名唯一命中） |
| `yyds.ᲈᛴ` | `ᛴᛱᛲᛵ(Landroid/content/Context;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `backupWardBeforeRestore` | 在执行插眼数据恢复前先把当前插眼库备份为 ward_data_before_restore.json | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / ward_data_before_restore.json / 恢复前插眼数据备份；特征匹配串: 'ward_data_before_restore.json'（按精确签名唯一命中） |
| `yyds.ᲈᛴ` | `ᲇᛸᛵᛶ(Landroid/content/Context;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `uploadWardDataBackupToWebDav` | 把插眼数据打包为 ward_data_backup.json 并上传到 WebDAV（协程执行） | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / ward_data_backup.json / 插眼数据备份；特征匹配串: 'ward_data_backup.json'（按精确签名唯一命中） |
| `yyds.ᲈᛴ` | `ᲇᛲᛲᛳ(Landroid/content/Context;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `runScheduledWardBackup` | 执行定时自动备份插眼数据任务并记录日志（'自动备份插眼: '） | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / 自动备份插眼:  / message / substring(...)；特征匹配串: '自动备份插眼: '（按精确签名唯一命中） |
| `yyds.ᲈᛴ` | `ᲈᛵᲇᛶ(Landroid/content/Context;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `runScheduledConfigBackup` | 执行定时自动备份模块配置任务并记录日志（'自动备份配置: '） | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / 自动备份配置:  / message / substring(...)；特征匹配串: '自动备份配置: '（按精确签名唯一命中） |
| `yyds.ᲈᛴ` | `ᲀᛵᛵᲁ(Lyyds/ᲇᛱᛳᛶ;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lyyds/ᲀᛶᛲᲀ;)Ljava/lang/Object;` | `downloadWebDavFileWithLimit` | 带最大下载体积（MB）限制从 WebDAV 下载备份文件，超限中止 | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / 超过  / MB / 下载大小限制必须大于 0；特征匹配串: '下载大小限制必须大于 0'（按精确签名唯一命中） |
| `yyds.ᲈᛴ` | `ᛶᛲᲁᲀ(Landroid/content/Context;)Lyyds/ᲇᛱᛳᛶ;` | `createWebDavClientSafely` | 根据配置创建 WebDAV 客户端实例，失败时捕获异常返回 null | source_decoded/sources/yyds/ᲈᛴ.java；方法内字符串: 创建WebDav实例失败 / message / throwable；特征匹配串: '创建WebDav实例失败'（按精确签名唯一命中） |
| `yyds.ᛶᛵᛱᛶ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `writeBackupJsonToUri` | 通过 SAF ContentResolver 将备份 JSON 写入用户选择的文档 Uri（'备份 JSON'/'备份文件'） | source_decoded/sources/yyds/ᛶᛵᛱᛶ.java；方法内字符串: toString(...) / getBytes(...) / 无法写入选择的文件 / 备份文件；特征匹配串: '无法写入选择的文件'（按精确签名唯一命中） |
| `yyds.ᛶᛱᛴᛶ` | `ᲇᛲᛲᛳ(Ljava/io/BufferedInputStream;)Lyyds/ᲇᲁᛱᛱ;` | `extractAndValidateBackupZip` | 安全解压备份 ZIP：白名单校验 config.json/ward_data.json、限制单文件与总解压体积防 Zip Slip/炸弹 | source_decoded/sources/yyds/ᛶᛱᛴᛶ.java；方法内字符串: config.json / ward_data.json / ZIP 中包含未知文件 /  解压后过大；特征匹配串: 'ZIP 中包含未知文件'（按精确签名唯一命中） |
| `yyds.ᛶᛱᛴᛶ` | `ᲈᛵᲇᛶ(Ljava/io/FilterInputStream;JLjava/lang/String;)Lyyds/ᛳᛶᲀᛶ;` | `readAndValidateJsonStream` | 读取备份流并剥离 BOM、校验是否为有效 JSON（'不是有效的 JSON 文件'） | source_decoded/sources/yyds/ᛶᛱᛴᛶ.java；方法内字符串: append(...) / toString(...) /  不是有效的 JSON 文件 /  为空；特征匹配串: '不是有效的 JSON 文件'（按精确签名唯一命中） |
| `yyds.ᛶᛱᛴᛶ` | `ᛴᛱᛲᛵ(Lyyds/ᛴᛳᲁᛱ;Landroid/content/Context;)V` | `exportBackupZipViaSaf` | 通过 ACTION_CREATE_DOCUMENT 以 Dyyds_yyyyMMdd_HHmmss.zip 文件名导出备份压缩包 | source_decoded/sources/yyds/ᛶᛱᛴᛶ.java；方法内字符串: yyyyMMdd_HHmmss / Dyyds_ / android.intent.action.CREATE_DOCUMENT / android.intent.extra.TITLE；特征匹配串: 'yyyyMMdd_HHmmss'（按精确签名唯一命中） |
| `yyds.ᛶᛱᛴᛶ` | `ᛲᛲᛸᲈ(Lyyds/ᛴᛳᲁᛱ;)V` | `launchBackupFilePicker` | 通过 ACTION_GET_CONTENT 拉起文件选择器选择 .zip/.json 备份文件（无文件管理器时提示安装） | source_decoded/sources/yyds/ᛶᛱᛴᛶ.java；方法内字符串: android.intent.action.GET_CONTENT / */* / android.intent.extra.MIME_TYPES / application/zip；特征匹配串: 'android.intent.action.GET_CONTENT'（按精确签名唯一命中） |
| `yyds.ᛶᛱᛴᛶ` | `ᛸᛲᛵᲁ(Lorg/json/JSONObject;)Lyyds/ᲁᲈᲈᛴ;` | `applyRestoredConfigJson` | 解析并应用恢复的配置 JSON，返回恢复完成结果对象 | source_decoded/sources/yyds/ᛶᛱᛴᛶ.java；方法内字符串: 配置数据恢复完成 / substring(...)；特征匹配串: '配置数据恢复完成'（按精确签名唯一命中） |
| `yyds.ᛲᛱᲁᲈ` | `ᛵᛷᛶ(Ljava/lang/Object;)Ljava/lang/Object;` | `deleteWardItemByAwemeAndCid` | 在插眼数据库执行 DELETE FROM ward_items WHERE awemeId = ? AND cid = ? 删除指定视频插眼 | source_decoded/sources/yyds/ᛲᛱᲁᲈ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / DELETE FROM ward_items WHERE awemeId = ? AND cid = ? / 执行失败 / message；特征匹配串: 'DELETE FROM ward_items'（按精确签名唯一命中） |
| `yyds.ᛲᛱᲁᲈ` | `ᛸᛳᛶᲁ(Ljava/lang/Object;)Ljava/lang/Object;` | `updateWardCategoryBatch` | 批量修改插眼分类（UPDATE ward_items SET category = ? WHERE category = ?） | source_decoded/sources/yyds/ᛲᛱᲁᲈ.java；方法内字符串: call to 'resume' before 'invoke' with coroutine / UPDATE ward_items SET category = ? WHERE category = ? / 修改插眼分类失败 / message；特征匹配串: 'UPDATE ward_items SET category'（按精确签名唯一命中） |
| `yyds.ᛲᛱᲁᲈ` | `ᛲᛴᲁᛷ(Ljava/lang/Object;)Ljava/lang/Object;` | `uploadWardBackupWithWebDavLimit` | 通过 WebDAV 上传插眼备份至 DouyinBackup/，文件超过 64MB 时中止并提示未上传 | source_decoded/sources/yyds/ᛲᛱᲁᲈ.java；方法内字符串: call to \'resume\' before \'invoke\' with coroutine；特征匹配串: '插眼数据备份超过 64MB'（按精确签名唯一命中） |

## 功能 Hook：主页与 Activity 基础入口（`hook_bootstrap`，类 2 / 方法 2）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛱᲁᛳᛴ` | `yyds/ᛱᲁᛳᛴ` | `MainActivityAttachHook` | Hook 抖音主 Activity attachBaseContext（目标通过 getMainActivityClass 解析，日志标签“主页”），提前挂载主页环境 | source_decoded/sources/yyds/ᛱᲁᛳᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；特征字符串: 主页 |
| `yyds.ᛴᲇᛷᛵ` | `yyds/ᛴᲇᛷᛵ` | `ActivityResultBridgeHook` | Activity onActivityResult 分发桥：Hook handlesActivityResult(I)Z 与 onActivityResult 将宿主页面返回结果转交模块处理 | source_decoded/sources/yyds/ᛴᲇᛷᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛱᲁᛳᛴ` | `ᛴᛱᛲᛵ()V` | `installMainActivityAttachHookHooks` | Hook 抖音主 Activity attachBaseContext（目标通过 getMainActivityClass 解析，日志标签“主页”），提前挂载主页环境（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛱᲁᛳᛴ.java；方法内字符串: getMainActivityClass / 主页 / attachBaseContext；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛴᲇᛷᛵ` | `ᛴᛱᛲᛵ()V` | `installActivityResultBridgeHookHooks` | Activity onActivityResult 分发桥：Hook handlesActivityResult(I)Z 与 onActivityResult 将宿主页面返回结果转交模块处理（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛴᲇᛷᛵ.java；smali: apktool_out/smali/yyds/ᛴᲇᛷᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x506248）；方法内字符串: android.app.Activity / class not found:  / onActivityResult；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：评论区与评论管理（`hook_comment`，类 5 / 方法 7）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛲᛴᛷᛶ` | `yyds/ᛲᛴᛷᛶ` | `CommentRealLikeCountHook` | Hook 评论点赞数格式化器（getCommentDiggCountFormatter/getCommentDiggGlobalCountFormatter/getCommentLegacyDiggCountFormatter），显示评论真实点赞数量 | source_decoded/sources/yyds/ᛲᛴᛷᛶ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；特征字符串: 评论点赞真实数量 |
| `yyds.ᛳᛵᛵᛵ` | `yyds/ᛳᛵᛵᛵ` | `CommentPanelEnhanceHook` | 评论区增强综合 Hook：评论表情弹窗内容（dyyds_comment_emoji_popup_content）、评论语音替换（comment_audio_replace）、浏览记录/点赞用户/商品评价等评论类型入口与 AI 解析/回复树 | source_decoded/sources/yyds/ᛳᛵᛵᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 8 个 native 方法；特征字符串: 浏览记录 / 点赞用户 / 商品评价 |
| `yyds.ᛴᛲᛵᛲ` | `yyds/ᛴᛲᛵᛲ` | `CommentPoiLongPressHook` | Hook 门店评价评论长按事件（getCommentPoiLongPress，标签 '门店评价评论长按'） | source_decoded/sources/yyds/ᛴᛲᛵᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 门店评价评论长按 |
| `yyds.ᛵᛷ` | `yyds/ᛵᛷ` | `CommentArchiveHook` | 我的互动评论档案页（ArchiveInteractiveActivity/CommentArchiveAdapter）批量管理 Hook：支持 '全选已加载'、'取消全选'、批量删除评论 | source_decoded/sources/yyds/ᛵᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 20 个 native 方法；特征字符串: 取消全选 / 全选已加载 / 删除中… |
| `yyds.ᲁᲁᲀᛴ` | `yyds/ᲁᲁᲀᛴ` | `CommentPoiEntranceHook` | 评论位置（POI）入口 Hook：干预评论输入框 POI 图标配置、可见性与服务开关（getCommentPoiServiceDisable/getCommentPoiInputIconConfig/getCommentPoiModuleVisible） | source_decoded/sources/yyds/ᲁᲁᲀᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 评论位置入口 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛵᛵᛵ` | `ᛶᛲᲈᲈ(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;Ljava/io/File;)V` | `ensureCommentAudioAbilityReady` | 检查当前评论面板的录音/语音预览 Ability（IAudioCommentRecordingAnimAbility/IInputAudioPreviewAbility）是否就绪 | source_decoded/sources/yyds/ᛳᛵᛵᛵ.java；smali: apktool_out/smali/yyds/ᛳᛵᛵᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f4ae8）；方法内字符串: forName(...) / fragment / panelLookup / recordingAbility；特征匹配串: '当前评论面板的语音预览模块未就绪'（按精确签名唯一命中） |
| `yyds.ᛳᛵᛵᛵ` | `ᛴᛱᛲᛵ()V` | `installCommentPanelEnhanceHooks` | 安装评论区增强系列 Hook（评论表情长按弹窗、自定义评论面板高度、复制去除艾特等） | source_decoded/sources/yyds/ᛳᛵᛵᛵ.java；smali: apktool_out/smali/yyds/ᛳᛵᛵᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f4bb4）；方法内字符串: getCommentEmojiBubbleSetContent / 评论表情长按弹窗 / getCommentEmojiBubbleShow / getCommentPanelCustomHeightGetter；特征匹配串: '评论表情长按弹窗'（按精确签名唯一命中） |
| `yyds.ᛴᛲᛵᛲ` | `ᛴᛱᛲᛵ()V` | `installCommentPoiLongPressHook` | 安装门店评价/POI 评论长按菜单增强 Hook | source_decoded/sources/yyds/ᛴᛲᛵᛲ.java；smali: apktool_out/smali/yyds/ᛴᛲᛵᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4bd5ac）；方法内字符串: getCommentPoiLongPress / 门店评价评论长按；特征匹配串: 'getCommentPoiLongPress'（按精确签名唯一命中） |
| `yyds.ᛵᛷ` | `ᲀᛱᛶ(Lyyds/ᲇᛶᛱ;Z)V` | `syncArchiveSelectionUiState` | 同步评论档案管理页的批量选择按钮状态（'取消全选'/'全选已加载'/'暂无可管理的评论'/'删除中…'） | source_decoded/sources/yyds/ᛵᛷ.java；smali: apktool_out/smali/yyds/ᛵᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x49ed7c）；方法内字符串: <set-?> / getAdapter / 暂无可管理的评论 / 取消；特征匹配串: '暂无可管理的评论'（按精确签名唯一命中） |
| `yyds.ᛲᛴᛷᛶ` | `ᛴᛱᛲᛵ()V` | `installCommentRealLikeCountHookHooks` | Hook 评论点赞数格式化器（getCommentDiggCountFormatter/getCommentDiggGlobalCountFormatter/getCommentLegacyDiggCountFormatter），显示评论真实点赞数量（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛲᛴᛷᛶ.java；方法内字符串: getCommentDiggCountFormatter / 评论点赞真实数量 / getCommentDiggGlobalCountFormatter / getCommentDiggCountFormatCallers；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛵᛷ` | `ᛴᛱᛲᛵ()V` | `installCommentArchiveHookHooks` | 我的互动评论档案页（ArchiveInteractiveActivity/CommentArchiveAdapter）批量管理 Hook：支持 '全选已加载'、'取消全选'、批量删除评论（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᛷ.java；smali: apktool_out/smali/yyds/ᛵᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x49f25c）；方法内字符串: com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity / 我的互动数量 / throwable / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲁᲁᲀᛴ` | `ᛴᛱᛲᛵ()V` | `installCommentPoiEntranceHookHooks` | 评论位置（POI）入口 Hook：干预评论输入框 POI 图标配置、可见性与服务开关（getCommentPoiServiceDisable/getCommentPoiInputIconConfig/getCommentPoiModuleVisible）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᲁᲀᛴ.java；smali: apktool_out/smali/yyds/ᲁᲁᲀᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4d7f8c）；方法内字符串: getCommentPoiServiceDisable / 评论位置入口 / getCommentPoiInputIconConfig / getCommentPoiModuleVisible；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：弹幕（`hook_danmaku`，类 5 / 方法 6）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᲇᛳᛷ` | `yyds/ᛵᲇᛳᛷ` | `DanmakuBlockLimitHook` | 突破弹幕屏蔽词数量限制 Hook：修改屏蔽词上限渲染（getDanmakuBlockingWordsRender）与 '开启屏蔽词'/'添加屏蔽词（' 开关 UI | source_decoded/sources/yyds/ᛵᲇᛳᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 5 个 native 方法；特征字符串: 开启屏蔽词 / 添加屏蔽词（ / 弹幕屏蔽词数量限制 |
| `yyds.ᛶᲇᲈᛴ` | `yyds/ᛶᲇᲈᛴ` | `DanmakuRandomColorHook` | 弹幕随机颜色 Hook：修改 DDanmakuItem 颜色与描边（setColor/setStrokeColor），兼容 Compose ColorKt 与旧链样式缓存 | source_decoded/sources/yyds/ᛶᲇᲈᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 21 个 native 方法；特征字符串: 弹幕随机颜色  / 弹幕随机颜色 |
| `yyds.ᛷᲈᲁᛳ` | `yyds/ᛷᲈᲁᛳ` | `KeepDanmakuOnCommentHook` | 评论区打开时保留弹幕 Hook：Hook 清屏/弹幕可见性切换方法（getCleanModeDanmakuVisibilitySwitch），防止打开评论面板时弹幕被隐藏 | source_decoded/sources/yyds/ᛷᲈᲁᛳ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 评论区打开时保留弹幕 / 弹幕评论区保留 Hook 未找到可见性切换入口 |
| `yyds.ᲀᛱᛱᛸ` | `yyds/ᲀᛱᛱᛸ` | `DanmakuDedupHook` | 弹幕去重 Hook：读取 DDanmakuItem 去重字段（getDanmakuItemDedupFields）实现重复弹幕过滤 | source_decoded/sources/yyds/ᲀᛱᛱᛸ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 弹幕去重 / 弹幕去重字段缓存缺失，跳过安装 |
| `yyds.ᲀᲈᛶᛵ` | `yyds/ᲀᲈᛶᛵ` | `DanmakuKeywordFilterHook` | 弹幕关键词过滤 Hook：注入并初始化宿主弹幕词过滤器（getDanmakuWordFilterConstructor/getDanmakuWordFilterInstall/getDanmakuWordFilterWordsField），按关键词列表过滤弹幕 | source_decoded/sources/yyds/ᲀᲈᛶᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 弹幕关键词过滤 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᲇᛳᛷ` | `ᛶᲈᛸ(Landroid/view/ViewGroup;)Landroid/widget/TextView;` | `findDanmakuBlockAddButton` | 在弹幕屏蔽词设置面板中查找'添加屏蔽词（N）'按钮 TextView | source_decoded/sources/yyds/ᛵᲇᛳᛷ.java；smali: apktool_out/smali/yyds/ᛵᲇᛳᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4d6098）；方法内字符串: 添加屏蔽词（；特征匹配串: '添加屏蔽词（'（按精确签名唯一命中） |
| `yyds.ᛵᲇᛳᛷ` | `ᛴᛱᛲᛵ()V` | `installDanmakuBlockLimitHookHooks` | 突破弹幕屏蔽词数量限制 Hook：修改屏蔽词上限渲染（getDanmakuBlockingWordsRender）与 '开启屏蔽词'/'添加屏蔽词（' 开关 UI（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᲇᛳᛷ.java；smali: apktool_out/smali/yyds/ᛵᲇᛳᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4d6144）；方法内字符串: getDanmakuBlockingWordsRender / 弹幕屏蔽词数量限制 / 弹幕屏蔽词数量限制 Hook 未找到刷新入口 / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛶᲇᲈᛴ` | `ᛴᛱᛲᛵ()V` | `installDanmakuRandomColorHookHooks` | 弹幕随机颜色 Hook：修改 DDanmakuItem 颜色与描边（setColor/setStrokeColor），兼容 Compose ColorKt 与旧链样式缓存（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛶᲇᲈᛴ.java；smali: apktool_out/smali/yyds/ᛶᲇᲈᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4c224c）；方法内字符串: getDanmakuLegacyItemStyle / 弹幕随机颜色 / getDanmakuKmpItemStyle / getDanmakuRenderItemCreate；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛷᲈᲁᛳ` | `ᛴᛱᛲᛵ()V` | `installKeepDanmakuOnCommentHookHooks` | 评论区打开时保留弹幕 Hook：Hook 清屏/弹幕可见性切换方法（getCleanModeDanmakuVisibilitySwitch），防止打开评论面板时弹幕被隐藏（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛷᲈᲁᛳ.java；smali: apktool_out/smali/yyds/ᛷᲈᲁᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4af354）；方法内字符串: getCleanModeDanmakuVisibilitySwitch / 评论区打开时保留弹幕 / 弹幕评论区保留 Hook 未找到可见性切换入口 / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲀᛱᛱᛸ` | `ᛴᛱᛲᛵ()V` | `installDanmakuDedupHookHooks` | 弹幕去重 Hook：读取 DDanmakuItem 去重字段（getDanmakuItemDedupFields）实现重复弹幕过滤（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲀᛱᛱᛸ.java；smali: apktool_out/smali/yyds/ᲀᛱᛱᛸ.smali；native 方法（JNI/Dex2C 实现 fn=0x4eb324）；方法内字符串: getDanmakuItemDedupFields / 弹幕去重 / 弹幕去重字段缓存缺失，跳过安装 / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲀᲈᛶᛵ` | `ᛴᛱᛲᛵ()V` | `installDanmakuKeywordFilterHookHooks` | 弹幕关键词过滤 Hook：注入并初始化宿主弹幕词过滤器（getDanmakuWordFilterConstructor/getDanmakuWordFilterInstall/getDanmakuWordFilterWordsField），按关键词列表过滤弹幕（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲀᲈᛶᛵ.java；smali: apktool_out/smali/yyds/ᲀᲈᛶᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x4c5fa4）；方法内字符串: getDanmakuWordFilterConstructor / 弹幕关键词过滤 / getDanmakuWordFilterInstall / getDanmakuWordFilterClass；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：离线缓存下载（`hook_download`，类 1 / 方法 3）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᛸᛱᛶ` | `yyds/ᛵᛸᛱᛶ` | `OfflineCacheCountHook` | 离线缓存数量自定义 Hook：在宿主原生 50/100/150/200 档横排面板（LinearLayout）中追加自定义缓存条数档位并接管应用入口 | source_decoded/sources/yyds/ᛵᛸᛱᛶ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 10 个 native 方法；特征字符串: 离线缓存数量面板未找到完整原生档位:  / 离线缓存数量已追加到宿主横排选项:  / 离线缓存数量 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᛸᛱᛶ` | `ᲁᛳᛵᲀ(Ljava/lang/Object;Landroid/view/View;Lyyds/ᛵᲇᲇᛳ;)V` | `injectCustomOfflineCacheOptions` | 向抖音原生离线缓存横排档位面板注入自定义条数选项（50/100/150/200 之外） | source_decoded/sources/yyds/ᛵᛸᛱᛶ.java；smali: apktool_out/smali/yyds/ᛵᛸᛱᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dce7c）；方法内字符串: injectedBindings / substring(...) / message / 离线缓存数量面板未找到完整原生档位: ；特征匹配串: '离线缓存数量已追加到宿主横排选项'（按精确签名唯一命中） |
| `yyds.ᛵᛸᛱᛶ` | `ᲇᛱᲈᛵ(Ljava/lang/Object;Z)V` | `removeCustomOfflineCacheOptions` | 从离线缓存档位面板移除模块注入的自定义档位 View | source_decoded/sources/yyds/ᛵᛸᛱᛶ.java；smali: apktool_out/smali/yyds/ᛵᛸᛱᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dcbf0）；方法内字符串: injectedBindings / throwable / message / 移除离线缓存自定义档位失败；特征匹配串: '移除离线缓存自定义档位失败'（按精确签名唯一命中） |
| `yyds.ᛵᛸᛱᛶ` | `ᛴᛱᛲᛵ()V` | `installOfflineCacheCountHookHooks` | 离线缓存数量自定义 Hook：在宿主原生 50/100/150/200 档横排面板（LinearLayout）中追加自定义缓存条数档位并接管应用入口（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᛸᛱᛶ.java；smali: apktool_out/smali/yyds/ᛵᛸᛱᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4dc98c）；方法内字符串: getOfflineCacheCountGetter / 离线缓存数量 / getOfflineCacheCountSetter / getOfflineCachePanelApply；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：AB 实验（`hook_experiment`，类 1 / 方法 1）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛷᲈᛸᲀ` | `yyds/ᛷᲈᛸᲀ` | `AbExperimentHook` | AB 实验开关 Hook：Hook 抖音 ABManager（com.bytedance.ies.abmock.ABManager）声明方法以干预实验配置读取 | source_decoded/sources/yyds/ᛷᲈᛸᲀ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: getDeclaredMethods(...) |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛷᲈᛸᲀ` | `ᛴᛱᛲᛵ()V` | `installAbExperimentHookHooks` | AB 实验开关 Hook：Hook 抖音 ABManager（com.bytedance.ies.abmock.ABManager）声明方法以干预实验配置读取（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛷᲈᛸᲀ.java；smali: apktool_out/smali/yyds/ᛷᲈᛸᲀ.smali；native 方法（JNI/Dex2C 实现 fn=0x4b5f48）；方法内字符串: com.bytedance.ies.abmock.ABManager / getDeclaredMethods(...)；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：Feed 页面元素显隐（`hook_feed_ui`，类 2 / 方法 5）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᛴᛱᛴ` | `yyds/ᛴᛴᛱᛴ` | `FeedUiVisibilityHook` | Feed 界面元素显隐综合 Hook：控制横屏全屏观看入口（LandscapeEntranceModule）、底部动作按钮、长按昵称保存头像、显示隐藏表情、发起群聊、背景视频等 View 可见性 | source_decoded/sources/yyds/ᛴᛴᛱᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法；特征字符串: 搜索页右下角ai抖音 / 视频相关 / 全屏观看 |
| `yyds.ᛵᲁᛴᛶ` | `yyds/ᛵᲁᛴᛶ` | `HomeFeedAutoplayHook` | 首页播放与隐私召回综合 Hook（标签 DyydsAutoPlay）：返回刷新视频（backRefreshStrategy）、返回面板拦截、忽略首页推荐/缓存/隐私双检非公开内容召回、视频底部显示发布时间与发布地、视频暂停/恢复控制 | source_decoded/sources/yyds/ᛵᲁᛴᛶ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 10 个 native 方法；特征字符串: 点返回刷新视频 / 返回面板拦截 / 忽略首页推荐非公开内容召回 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᛴᛱᛴ` | `ᛴᛱᛲᛵ()V` | `installFeedUiVisibilityHooks` | 安装 Feed 页面元素显隐 Hook（搜索页右下角 AI 抖音、视频相关、全屏观看、发起群聊等入口） | source_decoded/sources/yyds/ᛴᛴᛱᛴ.java；smali: apktool_out/smali/yyds/ᛴᛴᛱᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4b0350）；方法内字符串: voiceSearchShow / 搜索页右下角ai抖音 / com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel / 视频相关；特征匹配串: '搜索页右下角ai抖音'（按精确签名唯一命中） |
| `yyds.ᛴᛴᛱᛴ` | `ᛶᲈᛸ(Landroid/app/Activity;)Z` | `shouldHideFeedButtonInActivity` | 判断指定 Activity 中指定 id（scroll_layout 等）的 Feed 按钮是否需要隐藏 | source_decoded/sources/yyds/ᛴᛴᛱᛴ.java；smali: apktool_out/smali/yyds/ᛴᛴᛱᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4b0290）；方法内字符串: scroll_layout / <this> / name / id；特征匹配串: 'scroll_layout'（按精确签名唯一命中） |
| `yyds.ᛵᲁᛴᛶ` | `ᛷᲀᛴᛱ(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/String;)V` | `autoPlaySkipPageIfPanelShown` | 自动连播翻页前检查：若宿主面板正在展示（type=...）则跳过本次自动翻页 | source_decoded/sources/yyds/ᛵᲁᛴᛶ.java；smali: apktool_out/smali/yyds/ᛵᲁᛴᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ea00c）；方法内字符串: substring(...) / message / 自动连播跳过翻页：宿主面板正在显示 type= /  panel=；特征匹配串: '自动连播跳过翻页'（按精确签名唯一命中） |
| `yyds.ᛵᲁᛴᛶ` | `ᛵᛱᛲᛴ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;` | `formatTimeAndLocationText` | 格式化'{time} 发布地: {location}'样式的时间与地理位置文本 | source_decoded/sources/yyds/ᛵᲁᛴᛶ.java；smali: apktool_out/smali/yyds/ᛵᲁᛴᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e9d74）；方法内字符串: {time} 发布地: {location} / {time}；特征匹配串: '{time} 发布地'（按精确签名唯一命中） |
| `yyds.ᛵᲁᛴᛶ` | `ᛴᛱᛲᛵ()V` | `installHomeFeedAutoplayHookHooks` | 首页播放与隐私召回综合 Hook（标签 DyydsAutoPlay）：返回刷新视频（backRefreshStrategy）、返回面板拦截、忽略首页推荐/缓存/隐私双检非公开内容召回、视频底部显示发布时间与发布地、视频暂停/恢复控制（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᲁᛴᛶ.java；方法内字符串: backRefreshStrategy / 点返回刷新视频 / backPressInterceptor / 返回面板拦截；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：首页顶部/底部菜单与红点（`hook_home_tab`，类 8 / 方法 9）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛲᛷᲇᛸ` | `yyds/ᛲᛷᲇᛸ` | `HomeBottomBadgeHook` | 隐藏首页底栏消息角标（getHomeBottomMessageBadgeRender/SyncRender/FinalRender/Hide），匹配 homepage_notification、message_notice_number | source_decoded/sources/yyds/ᛲᛷᲇᛸ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 5 个 native 方法；特征字符串: 隐藏底栏消息角标 |
| `yyds.ᛲᲈᛶᛷ` | `yyds/ᛲᲈᛶᛷ` | `HomeBottomPlusIconHook` | Hook 底栏发布加号按钮构造与图标绑定（getHomeBottomPublishButton），替换自定义加号图标 | source_decoded/sources/yyds/ᛲᲈᛶᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法；特征字符串: 底栏加号图标 |
| `yyds.ᛳᛱᛸᛲ` | `yyds/ᛳᛱᛸᛲ` | `HomeBottomTabTitleHook` | 解析并修改首页底部菜单 Tab 字段（tabTitle/tabId/tabType 正则，getHomeBottomTabTitleField/getHomeBottomTabIdField），自定义底栏文字 | source_decoded/sources/yyds/ᛳᛱᛸᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 6 个 native 方法；特征字符串: 首页底栏文字 / 首页顶部标签 / 首页底部菜单 |
| `yyds.ᛵᛱᲁᛴ` | `yyds/ᛵᛱᲁᛴ` | `HomeBottomIconReplaceHook` | 首页底栏图标替换 Hook：根据 currentTabId 与 homeBottomIconOverrides 配置绑定自定义图标（日志 '首页底栏图标已绑定: type='） | source_decoded/sources/yyds/ᛵᛱᲁᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 14 个 native 方法；特征字符串: 首页底栏图标已绑定: type= / 底栏图标替换 |
| `yyds.ᛵᛲᲁᛶ` | `yyds/ᛵᛲᲁᛶ` | `BottomMenuSwitchHook` | 底部菜单切换监听 Hook（getMainBottomTabViewNew/getBottomTabComponentTo，HOME tab 背景色与背景资源处理） | source_decoded/sources/yyds/ᛵᛲᲁᛶ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 底部菜单切换 |
| `yyds.ᲀᛸᲁᛷ` | `yyds/ᲀᛸᲁᛷ` | `HomeImmersiveHook` | 主页沉浸与系统栏适配 Hook：处理首页透明底栏控件避让（getFeedAdaptationWidgetContainerField/getMainHeight）与系统导航栏透明（getNavigationBarStyleInner） | source_decoded/sources/yyds/ᲀᛸᲁᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 主页沉浸 / 首页透明底栏控件避让 / 主页 |
| `yyds.ᲈᛲᛱᲈ` | `yyds/ᲈᛲᛱᲈ` | `HomeRightSearchButtonHook` | 首页右上角搜索按钮 Hook：控制 homepage_right_search 入口显隐 | source_decoded/sources/yyds/ᲈᛲᛱᲈ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法；特征字符串: 右上角搜索按钮 |
| `yyds.ᲈᲁᛶᛵ` | `yyds/ᲈᲁᛶᛵ` | `HomeTopRedDotHook` | 隐藏首页顶部红点 Hook：Hook getHomeTopRedPoint 抑制首页顶部 Tab 红点显示 | source_decoded/sources/yyds/ᲈᲁᛶᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 隐藏首页顶部红点 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᛱᲁᛴ` | `ᛶᛵ(Landroid/view/ViewGroup;)V` | `bindCustomHomeBottomIcon` | 将自定义底栏图标绑定到解析出的首页底栏 Tab View（含 PUBLISH 发布按钮类型） | source_decoded/sources/yyds/ᛵᛱᲁᛴ.java；smali: apktool_out/smali/yyds/ᛵᛱᲁᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4fd47c）；方法内字符串: bindings / PUBLISH / 首页底栏图标已绑定: type= / , id=；特征匹配串: '首页底栏图标已绑定'（按精确签名唯一命中） |
| `yyds.ᛵᛲᲁᛶ` | `ᛴᛱᛲᛵ()V` | `installBottomMenuSwitchHook` | 安装底部菜单切换 Hook（hook getMainBottomTabViewNew / getBottomTabComponentTo） | source_decoded/sources/yyds/ᛵᛲᲁᛶ.java；smali: apktool_out/smali/yyds/ᛵᛲᲁᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4cf138）；方法内字符串: getMainBottomTabViewNew / 底部菜单切换 / getBottomTabComponentTo / message；特征匹配串: 'getMainBottomTabViewNew'（按精确签名唯一命中） |
| `yyds.ᛲᛷᲇᛸ` | `ᛴᛱᛲᛵ()V` | `installHomeBottomBadgeHookHooks` | 隐藏首页底栏消息角标（getHomeBottomMessageBadgeRender/SyncRender/FinalRender/Hide），匹配 homepage_notification、message_notice_number（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛲᛷᲇᛸ.java；smali: apktool_out/smali/yyds/ᛲᛷᲇᛸ.smali；native 方法（JNI/Dex2C 实现 fn=0x500dc8）；方法内字符串: getHomeBottomMessageBadgeRender / 隐藏底栏消息角标 / getHomeBottomMessageBadgeSyncRender / getHomeBottomMessageBadgeFinalRender；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛲᲈᛶᛷ` | `ᛴᛱᛲᛵ()V` | `installHomeBottomPlusIconHookHooks` | Hook 底栏发布加号按钮构造与图标绑定（getHomeBottomPublishButton），替换自定义加号图标（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛲᲈᛶᛷ.java；smali: apktool_out/smali/yyds/ᛲᲈᛶᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a1c6c）；方法内字符串: getHomeBottomPublishButton / 底栏加号图标 / throwable / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛳᛱᛸᛲ` | `ᛴᛱᛲᛵ()V` | `installHomeBottomTabTitleHookHooks` | 解析并修改首页底部菜单 Tab 字段（tabTitle/tabId/tabType 正则，getHomeBottomTabTitleField/getHomeBottomTabIdField），自定义底栏文字（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛳᛱᛸᛲ.java；smali: apktool_out/smali/yyds/ᛳᛱᛸᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ea7c0）；方法内字符串: getHomeBottomTabIdField / 首页底栏文字 / getHomeBottomTabTitleField / getHomeTop；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛵᛱᲁᛴ` | `ᛴᛱᛲᛵ()V` | `installHomeBottomIconReplaceHookHooks` | 首页底栏图标替换 Hook：根据 currentTabId 与 homeBottomIconOverrides 配置绑定自定义图标（日志 '首页底栏图标已绑定: type='）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᛱᲁᛴ.java；smali: apktool_out/smali/yyds/ᛵᛱᲁᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4fd6e4）；方法内字符串: getHomeBottomTabClass / 底栏图标替换 / 加载首页底栏图标入口失败 / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲀᛸᲁᛷ` | `ᛴᛱᛲᛵ()V` | `installHomeImmersiveHookHooks` | 主页沉浸与系统栏适配 Hook：处理首页透明底栏控件避让（getFeedAdaptationWidgetContainerField/getMainHeight）与系统导航栏透明（getNavigationBarStyleInner）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲀᛸᲁᛷ.java；smali: apktool_out/smali/yyds/ᲀᛸᲁᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4c3928）；方法内字符串: getMainHeight / 主页沉浸 / getFeedAdaptationWidgetContainerField / 首页透明底栏控件避让；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᛲᛱᲈ` | `ᛴᛱᛲᛵ()V` | `installHomeRightSearchButtonHookHooks` | 首页右上角搜索按钮 Hook：控制 homepage_right_search 入口显隐（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᛲᛱᲈ.java；smali: apktool_out/smali/yyds/ᲈᛲᛱᲈ.smali；native 方法（JNI/Dex2C 实现）；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᲁᛶᛵ` | `ᛴᛱᛲᛵ()V` | `installHomeTopRedDotHookHooks` | 隐藏首页顶部红点 Hook：Hook getHomeTopRedPoint 抑制首页顶部 Tab 红点显示（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᲁᛶᛵ.java；smali: apktool_out/smali/yyds/ᲈᲁᛶᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ad66c）；方法内字符串: getHomeTopRedPoint / 隐藏首页顶部红点 / init / $this$hook；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：私信与聊天（`hook_im`，类 9 / 方法 10）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛲᛱᛳᛴ` | `yyds/ᛲᛱᛳᛴ` | `MessageRecallTagHook` | 检测包含 '已撤回' 文案的 ViewGroup 提示容器（方法 ᛶᲈᛸ(ViewGroup)Z、ᲀᲈᛳᲁ(ViewGroup)ᛴᲇᲀᛱ），用于消息撤回 UI 识别/处理 | source_decoded/sources/yyds/ᛲᛱᛳᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；特征字符串: 已撤回 |
| `yyds.ᛲᛳᲁᛲ` | `yyds/ᛲᛳᲁᛲ` | `GroupStreakDaysHook` | 在群聊资料页销毁/刷新节点维护群聊连续互动标识（字符串 '已开启'、'连续 '、' 天'、'群聊资料页'） | source_decoded/sources/yyds/ᛲᛳᲁᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 已开启 / 连续  /  天 |
| `yyds.ᛳᲇᛴᛲ` | `yyds/ᛳᲇᛴᛲ` | `ImMessageReceiveLogHook` | Hook IM 消息接收日志方法（getImMessageReceiveLog，标签 'IM消息接收日志'），输出或过滤消息接收回调 | source_decoded/sources/yyds/ᛳᲇᛴᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: IM消息接收日志 |
| `yyds.ᛴᛴᲀᛱ` | `yyds/ᛴᛴᲀᛱ` | `ChatMessageTimeHook` | 在聊天消息列表 CellComposeAdapter.onCreateViewHolder 挂载消息发送时间 TextView（tag dy_xposed_chat_message_time，标签 '聊天消息发送时间'） | source_decoded/sources/yyds/ᛴᛴᲀᛱ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法；特征字符串: 聊天消息发送时间 |
| `yyds.ᛵᲇᛱᛲ` | `yyds/ᛵᲇᛱᛲ` | `ChatSwipeReplyHook` | 聊天消息侧滑回复 Hook：在 RecyclerView.OnItemTouchListener 与 CellComposeAdapter 触控链中构造侧滑手势回复指定 Message（BaseContent） | source_decoded/sources/yyds/ᛵᲇᛱᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 4 个 native 方法；特征字符串: 聊天消息侧滑回复 |
| `yyds.ᛷᲀᲇᛳ` | `yyds/ᛷᲀᲇᛳ` | `ImMessageSenderHook` | IM 消息发送能力 Hook：反射定位发送群文本/好友文本/大表情（收藏表情）/图片消息方法（getSendGroupTextMethod/getSendUserTextMethod/getSendBigEmojiMethod/getSendPictureMethod）及收藏表情管理器，供自动续火等模块调用 | source_decoded/sources/yyds/ᛷᲀᲇᛳ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 发送群消息 / 发送好友消息 / 发送收藏表情 |
| `yyds.ᛸᛳᛱᛸ` | `yyds/ᛸᛳᛱᛸ` | `ChatVoiceSelectHook` | 聊天语音选择与替换 Hook：Hook 语音面板创建（getChatPlusPanelWidgetUICreateView）与 .AudioBubbleView/.AudioLogic 回调，通过 Unsafe.allocateInstance 构造语音回调实现自定义语音发送 | source_decoded/sources/yyds/ᛸᛳᛱᛸ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 11 个 native 方法；特征字符串: 聊天语音选择 / 语音发送模块未就绪，请先点一次语音按钮 / 语音发送暂不可用 |
| `yyds.ᲁᛳᛳᲁ` | `yyds/ᲁᛳᛳᲁ` | `AudioForwardMenuHook` | 聊天语音转发 Hook：在消息长按菜单（getLongClickFuncBtn）注入 '语音转发'，将 AudioContent 构建为 SharePackage 转发 | source_decoded/sources/yyds/ᲁᛳᛳᲁ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 消息内容 / 类型  / 语音转发 |
| `yyds.ᲈᲁᛵᲁ` | `yyds/ᲈᲁᛵᲁ` | `ChatRecallHintHook` | 聊天撤回提示处理 Hook：在 CellComposeAdapter.onBindViewHolder 链中 Hook getMessageIsRecalled 干预 '已撤回' 提示显示 | source_decoded/sources/yyds/ᲈᲁᛵᲁ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 消息相关 / 聊天撤回提示 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛲᛳᲁᛲ` | `ᛴᛱᛲᛵ()V` | `hookGroupChatProfileLifecycle` | Hook 群聊资料页销毁生命周期以刷新群聊续火天数展示 | source_decoded/sources/yyds/ᛲᛳᲁᛲ.java；smali: apktool_out/smali/yyds/ᛲᛳᲁᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f31dc）；方法内字符串: getGroupChatProfileActivityOnDestroy / 群聊资料页；特征匹配串: '群聊资料页'（按精确签名唯一命中） |
| `yyds.ᛴᛴᲀᛱ` | `ᲀᲈᛳᲁ(Landroid/view/ViewGroup;)Landroid/widget/TextView;` | `bindChatMessageTimeTextView` | 在聊天 CellComposeAdapter 中定位/创建 dy_xposed_chat_message_time 时间显示 TextView | source_decoded/sources/yyds/ᛴᛴᲀᛱ.java；smali: apktool_out/smali/yyds/ᛴᛴᲀᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x49c7cc）；方法内字符串: dy_xposed_chat_message_time / getContext(...)；特征匹配串: 'dy_xposed_chat_message_time'（按精确签名唯一命中） |
| `yyds.ᛸᛳᛱᛸ` | `ᲁᛳᛵᲀ(Landroid/content/Context;Ljava/io/File;)V` | `sendChatVoiceFileNative` | native 方法：将选定音频文件通过聊天语音发送模块发出（未就绪时提示先点一次语音按钮） | source_decoded/sources/yyds/ᛸᛳᛱᛸ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱᛸ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f120c）；方法内字符串: 语音发送模块未就绪，请先点一次语音按钮 / substring(...) / message / 聊天语音发送参数异常: ；特征匹配串: '语音发送模块未就绪'（按精确签名唯一命中） |
| `yyds.ᛳᲇᛴᛲ` | `ᛴᛱᛲᛵ()V` | `installImMessageReceiveLogHookHooks` | Hook IM 消息接收日志方法（getImMessageReceiveLog，标签 'IM消息接收日志'），输出或过滤消息接收回调（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛳᲇᛴᛲ.java；smali: apktool_out/smali/yyds/ᛳᲇᛴᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4c00f8）；方法内字符串: getImMessageReceiveLog / IM消息接收日志；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛴᛴᲀᛱ` | `ᛴᛱᛲᛵ()V` | `installChatMessageTimeHookHooks` | 在聊天消息列表 CellComposeAdapter.onCreateViewHolder 挂载消息发送时间 TextView（tag dy_xposed_chat_message_time，标签 '聊天消息发送时间'）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛴᛴᲀᛱ.java；smali: apktool_out/smali/yyds/ᛴᛴᲀᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x49ca50）；方法内字符串: 聊天消息发送时间 / class not found:  / onCreateViewHolder / android.view.ViewGroup；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛵᲇᛱᛲ` | `ᛴᛱᛲᛵ()V` | `installChatSwipeReplyHookHooks` | 聊天消息侧滑回复 Hook：在 RecyclerView.OnItemTouchListener 与 CellComposeAdapter 触控链中构造侧滑手势回复指定 Message（BaseContent）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᲇᛱᛲ.java；smali: apktool_out/smali/yyds/ᛵᲇᛱᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e6a28）；方法内字符串: 聊天消息侧滑回复 / class is null / class not found:  / onCreateViewHolder；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛷᲀᲇᛳ` | `ᛴᛱᛲᛵ()V` | `installImMessageSenderHookHooks` | IM 消息发送能力 Hook：反射定位发送群文本/好友文本/大表情（收藏表情）/图片消息方法（getSendGroupTextMethod/getSendUserTextMethod/getSendBigEmojiMethod/getSendPictureMethod）及收藏表情管理器，供自动续火等模块调用（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛷᲀᲇᛳ.java；smali: apktool_out/smali/yyds/ᛷᲀᲇᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4c39d4）；方法内字符串: getSendGroupTextMethod / 发送群消息 / getSendUserTextMethod / 发送好友消息；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛸᛳᛱᛸ` | `ᛴᛱᛲᛵ()V` | `installChatVoiceSelectHookHooks` | 聊天语音选择与替换 Hook：Hook 语音面板创建（getChatPlusPanelWidgetUICreateView）与 .AudioBubbleView/.AudioLogic 回调，通过 Unsafe.allocateInstance 构造语音回调实现自定义语音发送（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛸᛳᛱᛸ.java；smali: apktool_out/smali/yyds/ᛸᛳᛱᛸ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f0a8c）；方法内字符串: 聊天语音回调构造 Hook 失败  / message / throwable / getChatPlusPanelWidgetUICreateView；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲁᛳᛳᲁ` | `ᛴᛱᛲᛵ()V` | `installAudioForwardMenuHookHooks` | 聊天语音转发 Hook：在消息长按菜单（getLongClickFuncBtn）注入 '语音转发'，将 AudioContent 构建为 SharePackage 转发（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᛳᛳᲁ.java；smali: apktool_out/smali/yyds/ᲁᛳᛳᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f58c0）；方法内字符串: getLongClickFuncBtn / 语音转发 / init / $this$hook；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᲁᛵᲁ` | `ᛴᛱᛲᛵ()V` | `installChatRecallHintHookHooks` | 聊天撤回提示处理 Hook：在 CellComposeAdapter.onBindViewHolder 链中 Hook getMessageIsRecalled 干预 '已撤回' 提示显示（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᲁᛵᲁ.java；smali: apktool_out/smali/yyds/ᲈᲁᛵᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4bf888）；方法内字符串: getMessageIsRecalled / 消息相关 / init / $this$hook；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：听抖音（`hook_listen`，类 1 / 方法 1）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᲇᛳᛵ` | `yyds/ᛴᲇᛳᛵ` | `ListenAwemeCopyrightHook` | 听抖音忽略版权限制 Hook：过滤/修改听视频过滤条件与推广音乐、状态字段（getListenAwemeFilter/getListenAwemePromotionalMusicField/getListenAwemeStatusField） | source_decoded/sources/yyds/ᛴᲇᛳᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 听抖音忽略版权限制 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᲇᛳᛵ` | `ᛴᛱᛲᛵ()V` | `installListenCopyrightBypassHook` | 安装'听抖音忽略版权限制' Hook（hook getListenAwemeFilter） | source_decoded/sources/yyds/ᛴᲇᛳᛵ.java；smali: apktool_out/smali/yyds/ᛴᲇᛳᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ebd84）；方法内字符串: getListenAwemeFilter / 听抖音忽略版权限制 / throwable / message；特征匹配串: '听抖音忽略版权限制'（按精确签名唯一命中） |

## 功能 Hook：抖音极速版（`hook_lite`，类 1 / 方法 1）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲁᛲᲇᲁ` | `yyds/ᲁᛲᲇᲁ` | `LiteGoldPendantHook` | 抖音极速版金币挂件隐藏 Hook：针对 com.ss.android.ugc.aweme.lite 隐藏左上角金币挂件（getDyliteLuckyBirdPendantView）与右上角赚钱入口 | source_decoded/sources/yyds/ᲁᛲᲇᲁ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法；特征字符串: 极速版左上角金币挂件 / 极速版右上角赚钱入口 / 极速版金币挂件真实入口: view= |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲁᛲᲇᲁ` | `ᛴᛱᛲᛵ()V` | `installLiteGoldPendantHookHooks` | 抖音极速版金币挂件隐藏 Hook：针对 com.ss.android.ugc.aweme.lite 隐藏左上角金币挂件（getDyliteLuckyBirdPendantView）与右上角赚钱入口（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᛲᲇᲁ.java；smali: apktool_out/smali/yyds/ᲁᛲᲇᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4b0bd0）；方法内字符串: com.ss.android.ugc.aweme.lite / getDyliteLuckyBirdPendantView / 极速版左上角金币挂件 / throwable；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：直播间（`hook_live`，类 5 / 方法 7）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᲇᛳᛳ` | `yyds/ᛴᲇᛳᛳ` | `LiveRealCountHook` | 直播具体人数显示 Hook：同时适配主 ClassLoader 与插件 PluginClassLoader 旧链/新链解析真实在线人数 | source_decoded/sources/yyds/ᛴᲇᛳᛳ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 直播具体人数旧链 Hook 已安装( / 主 ClassLoader / 直播具体人数插件类加载器 |
| `yyds.ᛶᲁᛶᛴ` | `yyds/ᛶᲁᛶᛴ` | `LiveCleanModeHook` | 直播间清爽模式 Hook：在插件 ClassLoader 与主 ClassLoader 中拦截礼物栏（GiftTrayWidget/VSGiftTrayWidget）、粉丝榜动画、榜单入口、电商提示等 Widget 的挂载与显示 | source_decoded/sources/yyds/ᛶᲁᛶᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 6 个 native 方法；特征字符串: 直播间清爽模式已安装  /  占位按钮 Hook( / 主 ClassLoader |
| `yyds.ᲁᛵᛵᲈ` | `yyds/ᲁᛵᛵᲈ` | `LiveSettingKeyHook` | 直播画质与 SettingKey Hook：通过直播插件 ClassLoader 解析 SettingKey/SSettingKey，干预直播画质档位（resolution/bitrate/fps/width/height）与拉流参数 | source_decoded/sources/yyds/ᲁᛵᛵᲈ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 24 个 native 方法；特征字符串: 主 ClassLoader / 直播播放器暂未由  /  提供，等待插件加载 |
| `yyds.ᲁᛵᲀᛶ` | `yyds/ᲁᛵᲀᛶ` | `LiveBackgroundMobilePlayHook` | 流量后台继续播放直播 Hook：Hook getLiveBackgroundMobileStop 阻止移动数据下切后台自动停止直播 | source_decoded/sources/yyds/ᲁᛵᲀᛶ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 流量后台继续播放直播 |
| `yyds.ᲈᛱᛲᛷ` | `yyds/ᲈᛱᛲᛷ` | `LiveListenModeHook` | 直播听播模式 Hook：开启听播配置并控制手动选画质实验开关（getLiveListenConfigEnabled/getManualSelectResolutionExperimentEnabled） | source_decoded/sources/yyds/ᲈᛱᛲᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 直播听播模式 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᲇᛳᛳ` | `ᲀᲈᛳᲁ(Ljava/util/List;Lyyds/ᲁᛷᲁᛳ;Lyyds/ᲁᛷᲁᛳ;Ljava/lang/ClassLoader;Ljava/lang/String;)V` | `installLegacyLiveCountHooks` | 通过旧链 DexKit 方法引用列表安装直播具体人数 Hook 并记录安装数量 | source_decoded/sources/yyds/ᛴᲇᛳᛳ.java；smali: apktool_out/smali/yyds/ᛴᲇᛳᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ebf9c）；方法内字符串: message / substring(...) / 直播具体人数旧链 Hook 已安装( / ): ；特征匹配串: '直播具体人数旧链 Hook 已安装'（按精确签名唯一命中） |
| `yyds.ᛶᲁᛶᛴ` | `ᛵᛸᛵᛴ(Ljava/util/List;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᛵᛴᛶᛲ;Ljava/lang/ClassLoader;Ljava/lang/String;)V` | `installLiveCleanPlaceholderHooks` | 安装直播间清爽模式占位按钮隐藏 Hook（针对多个直播 Widget 占位容器） | source_decoded/sources/yyds/ᛶᲁᛶᛴ.java；smali: apktool_out/smali/yyds/ᛶᲁᛶᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f7e50）；方法内字符串: 直播间清爽模式已安装  /  占位按钮 Hook( / ):  / message；特征匹配串: '直播间清爽模式已安装'（按精确签名唯一命中） |
| `yyds.ᛶᲁᛶᛴ` | `ᛴᛱᛲᛵ()V` | `resolveLivePluginClassLoader` | 定位抖音直播插件 PluginClassLoader 并在插件 ClassLoader 中查找直播 Widget 类 | source_decoded/sources/yyds/ᛶᲁᛶᛴ.java；smali: apktool_out/smali/yyds/ᛶᲁᛶᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f79c0）；方法内字符串: 主 ClassLoader / com.bytedance.mira.core.PluginClassLoader / 直播插件类加载器 / class not found: ；特征匹配串: 'com.bytedance.mira.core.PluginClassLoader'（按精确签名唯一命中） |
| `yyds.ᛴᲇᛳᛳ` | `ᛴᛱᛲᛵ()V` | `installLiveRealCountHookHooks` | 直播具体人数显示 Hook：同时适配主 ClassLoader 与插件 PluginClassLoader 旧链/新链解析真实在线人数（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛴᲇᛳᛳ.java；smali: apktool_out/smali/yyds/ᛴᲇᛳᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ec230）；方法内字符串: 直播具体人数 DexKit 定位失败 / message / substring(...) / 主 ClassLoader；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲁᛵᛵᲈ` | `ᛴᛱᛲᛵ()V` | `installLiveSettingKeyHookHooks` | 直播画质与 SettingKey Hook：通过直播插件 ClassLoader 解析 SettingKey/SSettingKey，干预直播画质档位（resolution/bitrate/fps/width/height）与拉流参数（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᛵᛵᲈ.java；smali: apktool_out/smali/yyds/ᲁᛵᛵᲈ.smali；native 方法（JNI/Dex2C 实现 fn=0x503434）；方法内字符串: 主 ClassLoader / substring(...) / message / 直播画质播放器 DexKit 定位失败；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲁᛵᲀᛶ` | `ᛴᛱᛲᛵ()V` | `installLiveBackgroundMobilePlayHookHooks` | 流量后台继续播放直播 Hook：Hook getLiveBackgroundMobileStop 阻止移动数据下切后台自动停止直播（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᛵᲀᛶ.java；smali: apktool_out/smali/yyds/ᲁᛵᲀᛶ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f44f8）；方法内字符串: getLiveBackgroundMobileStop / 流量后台继续播放直播；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᛱᛲᛷ` | `ᛴᛱᛲᛵ()V` | `installLiveListenModeHookHooks` | 直播听播模式 Hook：开启听播配置并控制手动选画质实验开关（getLiveListenConfigEnabled/getManualSelectResolutionExperimentEnabled）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᛱᛲᛷ.java；smali: apktool_out/smali/yyds/ᲈᛱᛲᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a22ec）；方法内字符串: getLiveListenConfigEnabled / 直播听播模式 / getManualSelectResolutionExperimentEnabled；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：长按面板（`hook_long_press`，类 2 / 方法 2）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲀᛴᛷᲀ` | `yyds/ᲀᛴᛷᲀ` | `CustomLongPressPriorityHook` | 自定义长按优先 Hook：在 LongPressLayout 长按事件中优先分发模块自定义长按动作，接管原生倍速监听/拦截器 | source_decoded/sources/yyds/ᲀᛴᛷᲀ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 自定义长按优先 / 长按事件 |
| `yyds.ᲀᛷᲈᛵ` | `yyds/ᲀᛷᲈᛵ` | `LongPressPanelThemeHook` | 视频长按面板主题 Hook：拦截长按面板 Dialog 字段（getLongPressPanelDialogField）与 StyleMode（LongPressPanelParams$Companion$StyleMode），定制 tools/photo 面板样式 | source_decoded/sources/yyds/ᲀᛷᲈᛵ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 视频长按 / 视频长按主题 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲀᛴᛷᲀ` | `ᛴᛱᛲᛵ()V` | `installCustomLongPressPriorityHookHooks` | 自定义长按优先 Hook：在 LongPressLayout 长按事件中优先分发模块自定义长按动作，接管原生倍速监听/拦截器（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲀᛴᛷᲀ.java；smali: apktool_out/smali/yyds/ᲀᛴᛷᲀ.smali；native 方法（JNI/Dex2C 实现 fn=0x501ca0）；方法内字符串: getCustomLongPressMenuSpeedListener / 自定义长按优先 / getCustomLongPressPlayerSpeedInterceptor / getCustomLongPressMenuPresenterField；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲀᛷᲈᛵ` | `ᛴᛱᛲᛵ()V` | `installLongPressPanelThemeHookHooks` | 视频长按面板主题 Hook：拦截长按面板 Dialog 字段（getLongPressPanelDialogField）与 StyleMode（LongPressPanelParams$Companion$StyleMode），定制 tools/photo 面板样式（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲀᛷᲈᛵ.java；smali: apktool_out/smali/yyds/ᲀᛷᲈᛵ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e67c8）；方法内字符串: getLongPressPanelContextGetter / 视频长按 / getLongPressPanelDialogField / getLongPressPanelStyleModeField；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：网络请求日志（`hook_network`，类 1 / 方法 1）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲈᛶᛲᲇ` | `yyds/ᲈᛶᛲᲇ` | `RetrofitRequestLogHook` | 网络请求日志 Hook：Hook Retrofit CallServerInterceptor.intercept 打印请求与 SsResponse 响应（标签 '请求日志'） | source_decoded/sources/yyds/ᲈᛶᛲᲇ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；特征字符串: 请求日志 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᲈᛶᛲᲇ` | `ᛴᛱᛲᛵ()V` | `installRetrofitRequestLogHookHooks` | 网络请求日志 Hook：Hook Retrofit CallServerInterceptor.intercept 打印请求与 SsResponse 响应（标签 '请求日志'）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᛶᛲᲇ.java；方法内字符串: com.bytedance.retrofit2.CallServerInterceptor / 请求日志 / class not found:  / intercept；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：个人主页（`hook_profile`，类 2 / 方法 4）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛶᲀᛸᲁ` | `yyds/ᛶᲀᛸᲁ` | `ProfileQuickBottomHook` | 个人主页作品快速到底与批量下载 Hook：结合 PandaUserMoles/MoleQuickTop 与作品分页状态实现一键到底和批量下载触发 | source_decoded/sources/yyds/ᛶᲀᛸᲁ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 27 个 native 方法；特征字符串: 主页作品到底: 解析 / 个人主页作品快速到底 / 个人主页批量下载作品 |
| `yyds.ᲈᛴᛸᛸ` | `yyds/ᲈᛴᛸᛸ` | `ProfileCountValueHook` | 个人主页数值 Hook：Hook 返回 Long 的用户统计读取方法（参数 Method, User, String，键 'following'/'fans'/'digg'）以修改关注/粉丝/获赞显示值 | source_decoded/sources/yyds/ᲈᛴᛸᛸ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛶᲀᛸᲁ` | `ᛸᛲᲁᲀ(Ljava/lang/Object;)Lyyds/ᛲᛵᛸᛸ;` | `readProfilePostAwemeModel` | 从主页作品列表 ViewModel/Item 中反射读取当前 Aweme 作品模型与加载状态 | source_decoded/sources/yyds/ᛶᲀᛸᲁ.java；smali: apktool_out/smali/yyds/ᛶᲀᛸᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4fb954）；方法内字符串: throwable / message / 主页作品到底: 读取作品模型失败 / 主页作品到底: 读取加载状态失败；特征匹配串: '主页作品到底: 读取作品模型失败'（按精确签名唯一命中） |
| `yyds.ᛶᲀᛸᲁ` | `ᛶᛱᛸᛲ(Ljava/lang/Object;Z)Lyyds/ᛶᛷᛳᲀ;` | `readProfileBatchDownloadItem` | 为主页批量下载功能读取列表项的作品数据模型 | source_decoded/sources/yyds/ᛶᲀᛸᲁ.java；smali: apktool_out/smali/yyds/ᛶᲀᛸᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4fa4dc）；方法内字符串: throwable / message / 主页批量下载: 读取作品模型失败 / 主页批量下载: 读取作品数据失败；特征匹配串: '主页批量下载: 读取作品模型失败'（按精确签名唯一命中） |
| `yyds.ᛶᲀᛸᲁ` | `ᛴᛱᛲᛵ()V` | `installProfileQuickBottomHookHooks` | 个人主页作品快速到底与批量下载 Hook：结合 PandaUserMoles/MoleQuickTop 与作品分页状态实现一键到底和批量下载触发（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛶᲀᛸᲁ.java；smali: apktool_out/smali/yyds/ᛶᲀᛸᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4fa800）；方法内字符串: getProfilePostListLifecycle / 个人主页作品快速到底 / getProfilePostLoadMore / getProfilePostModelGetter；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᛴᛸᛸ` | `ᛴᛱᛲᛵ()V` | `installProfileCountValueHookHooks` | 个人主页数值 Hook：Hook 返回 Long 的用户统计读取方法（参数 Method, User, String，键 'following'/'fans'/'digg'）以修改关注/粉丝/获赞显示值（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᛴᛸᛸ.java；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：搜索（`hook_search`，类 1 / 方法 2）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛶᲇᛷᛳ` | `yyds/ᛶᲇᛷᛳ` | `SearchResultFilterHook` | 搜索结果过滤 Hook：解析搜索卡片类型（getSearchRenderCardTypeName）、结果树扁平列表与节点编辑事务，移除指定卡片（如附近吃喝玩乐 intermediate.hot），并处理 ProfileMoreFragmentV3 | source_decoded/sources/yyds/ᛶᲇᛷᛳ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 8 个 native 方法；特征字符串: 附近吃喝玩乐 / 搜索卡片类型 / 搜索结果公共处理 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛶᲇᛷᛳ` | `ᲀᲈᛳᲁ(Ljava/lang/Object;)V` | `filterPoiNearbyCard` | 过滤搜索结果中的'附近吃喝玩乐'本地生活推荐卡片 | source_decoded/sources/yyds/ᛶᲇᛷᛳ.java；smali: apktool_out/smali/yyds/ᛶᲇᛷᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4aaabc）；方法内字符串: 附近吃喝玩乐；特征匹配串: '附近吃喝玩乐'（按精确签名唯一命中） |
| `yyds.ᛶᲇᛷᛳ` | `ᛴᛱᛲᛵ()V` | `installSearchResultFilterHookHooks` | 搜索结果过滤 Hook：解析搜索卡片类型（getSearchRenderCardTypeName）、结果树扁平列表与节点编辑事务，移除指定卡片（如附近吃喝玩乐 intermediate.hot），并处理 ProfileMoreFragmentV3（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛶᲇᛷᛳ.java；smali: apktool_out/smali/yyds/ᛶᲇᛷᛳ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ab524）；方法内字符串: getSearchRenderCardTypeName / 搜索卡片类型 / throwable / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：分享与口令（`hook_share`，类 3 / 方法 3）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛱᛸᲀᲇ` | `yyds/ᛱᛸᲀᲇ` | `ShareMessageTipHook` | Hook 分享私信成功提示链与分享弹窗（getShareTipParamsSelector/getShareSuccessTipCallback/getShareHideTipStrategy），实现分享提示控制 | source_decoded/sources/yyds/ᛱᛸᲀᲇ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 分享私信提示 / 分享私信成功提示链未找到 / 分享私信提示最终策略未找到 |
| `yyds.ᛱᛸᛲᲀ` | `yyds/ᛱᛸᛲᲀ` | `MainClipboardClipHook` | 在主界面 MainActivity onResume 监听剪贴板并处理评论分享口令（以 last_handled_comment_share_clip 去重） | source_decoded/sources/yyds/ᛱᛸᛲᲀ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法；特征字符串: com.ss.android.ugc.aweme.main.MainActivity |
| `yyds.ᛷᛲᛵᛱ` | `yyds/ᛷᛲᛵᛱ` | `LifecycleClipboardClipHook` | 在 Activity onCreate/onStart/onResume 全生命周期挂载剪贴板评论分享口令识别（last_handled_comment_share_clip 去重） | source_decoded/sources/yyds/ᛷᛲᛵᛱ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 3 个 native 方法 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛱᛸᲀᲇ` | `ᛴᛱᛲᛵ()V` | `installShareMessageTipHookHooks` | Hook 分享私信成功提示链与分享弹窗（getShareTipParamsSelector/getShareSuccessTipCallback/getShareHideTipStrategy），实现分享提示控制（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛱᛸᲀᲇ.java；smali: apktool_out/smali/yyds/ᛱᛸᲀᲇ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f27bc）；方法内字符串: getShareTipParamsSelector / 分享私信提示 / getShareSuccessTipCallback / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛱᛸᛲᲀ` | `ᛴᛱᛲᛵ()V` | `installMainClipboardClipHookHooks` | 在主界面 MainActivity onResume 监听剪贴板并处理评论分享口令（以 last_handled_comment_share_clip 去重）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛱᛸᛲᲀ.java；smali: apktool_out/smali/yyds/ᛱᛸᛲᲀ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f72fc）；方法内字符串: com.ss.android.ugc.aweme.main.MainActivity / onResume；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛷᛲᛵᛱ` | `ᛴᛱᛲᛵ()V` | `installLifecycleClipboardClipHookHooks` | 在 Activity onCreate/onStart/onResume 全生命周期挂载剪贴板评论分享口令识别（last_handled_comment_share_clip 去重）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛷᛲᛵᛱ.java；smali: apktool_out/smali/yyds/ᛷᛲᛵᛱ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ae988）；方法内字符串: android.app.Activity / class not found:  / onCreate / android.os.Bundle；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：关注/社交/青少年模式（`hook_social`，类 3 / 方法 3）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛸᛳᲈᛷ` | `yyds/ᛸᛳᲈᛷ` | `FollowTipFilterHook` | 关注提示与互动消息按钮过滤 Hook：拦截点击头像关注提示（getFollowCLickMethod）与隐藏互动消息快捷按钮（getSocialNoticeActionFilter） | source_decoded/sources/yyds/ᛸᛳᲈᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 点击头像关注提示 / 隐藏互动消息快捷按钮 |
| `yyds.ᲁᛵᛱᛴ` | `yyds/ᲁᛵᛱᛴ` | `TeenModePopupHook` | 未成年人模式弹窗拦截 Hook：Hook PopViewManager/ForceTrigger 与 TeenBlockUsageTrigger 改变未成年人模式弹窗显示判断 | source_decoded/sources/yyds/ᲁᛵᛱᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 未成年人模式显示判断 |
| `yyds.ᲈᛴᛱᲁ` | `yyds/ᲈᛴᛱᲁ` | `AccountSwitchHook` | 登录账号切换监听 Hook：Hook getCommonUserChangeListener/onUserLogin 捕获 uid 变更（oldUid/newUid） | source_decoded/sources/yyds/ᲈᛴᛱᲁ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 登录用户切换 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛸᛳᲈᛷ` | `ᛴᛱᛲᛵ()V` | `installFollowTipFilterHookHooks` | 关注提示与互动消息按钮过滤 Hook：拦截点击头像关注提示（getFollowCLickMethod）与隐藏互动消息快捷按钮（getSocialNoticeActionFilter）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛸᛳᲈᛷ.java；smali: apktool_out/smali/yyds/ᛸᛳᲈᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4e7c5c）；方法内字符串: getFollowCLickMethod / 点击头像关注提示 / getSocialNoticeActionFilter / 隐藏互动消息快捷按钮；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲁᛵᛱᛴ` | `ᛴᛱᛲᛵ()V` | `installTeenModePopupHookHooks` | 未成年人模式弹窗拦截 Hook：Hook PopViewManager/ForceTrigger 与 TeenBlockUsageTrigger 改变未成年人模式弹窗显示判断（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᛵᛱᛴ.java；smali: apktool_out/smali/yyds/ᲁᛵᛱᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f6864）；方法内字符串: 未成年人模式显示判断 / throwable / message / class not found: ；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᛴᛱᲁ` | `ᛴᛱᛲᛵ()V` | `installAccountSwitchHookHooks` | 登录账号切换监听 Hook：Hook getCommonUserChangeListener/onUserLogin 捕获 uid 变更（oldUid/newUid）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᛴᛱᲁ.java；smali: apktool_out/smali/yyds/ᲈᛴᛱᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f3d68）；方法内字符串: getCommonUserChangeListener / 登录用户切换 / class is null / class not found: ；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：开屏与启动页（`hook_splash`，类 1 / 方法 1）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛱᛱᛸᲈ` | `yyds/ᛱᛱᛸᲈ` | `SplashAdActivityHook` | Hook SplashActivity、开屏广告 SplashAdActivity 与主界面 MainActivity 的 onCreate（日志标签“主页”，开屏/广告页控制入口） | source_decoded/sources/yyds/ᛱᛱᛸᲈ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 主页 |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛱᛱᛸᲈ` | `ᛴᛱᛲᛵ()V` | `installSplashAdActivityHookHooks` | Hook SplashActivity、开屏广告 SplashAdActivity 与主界面 MainActivity 的 onCreate（日志标签“主页”，开屏/广告页控制入口）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛱᛱᛸᲈ.java；smali: apktool_out/smali/yyds/ᛱᛱᛸᲈ.smali；native 方法（JNI/Dex2C 实现 fn=0x4ae408）；方法内字符串: com.ss.android.ugc.aweme.splash.SplashActivity / throwable / message / class not found: ；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：全局 DPI 与系统 UI（`hook_system_ui`，类 1 / 方法 2）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᲈᛸᛲ` | `yyds/ᛵᲈᛸᛲ` | `GlobalDpiHook` | 全局 DPI 缩放 Hook：Hook Resources.getDisplayMetrics 按设置值调整屏幕 densityDpi（配置说明 '输入 0 跟随系统；可输入 160-960'） | source_decoded/sources/yyds/ᛵᲈᛸᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 2 个 native 方法；特征字符串: 全局 DPI |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛵᲈᛸᛲ` | `ᲀᲈᛳᲁ(Ljava/lang/Class;)V` | `installDpiResourcesCallback` | 对指定 Activity/Context 安装 Resources 读取回调以实时应用全局 DPI | source_decoded/sources/yyds/ᛵᲈᛸᛲ.java；smali: apktool_out/smali/yyds/ᛵᲈᛸᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f4298）；方法内字符串: owner / getResources / 资源读取回调安装失败 ；特征匹配串: '资源读取回调安装失败'（按精确签名唯一命中） |
| `yyds.ᛵᲈᛸᛲ` | `ᛴᛱᛲᛵ()V` | `installGlobalDpiHookHooks` | 全局 DPI 缩放 Hook：Hook Resources.getDisplayMetrics 按设置值调整屏幕 densityDpi（配置说明 '输入 0 跟随系统；可输入 160-960'）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᲈᛸᛲ.java；smali: apktool_out/smali/yyds/ᛵᲈᛸᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4f4050）；方法内字符串: android.content.res.Resources / 全局 DPI / class not found:  / getDisplayMetrics；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：视频右侧组件/图标/画质/背景（`hook_video_ui`，类 7 / 方法 7）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᛴᲁᛷ` | `yyds/ᛴᛴᲁᛷ` | `FeedRightFluxRegisterHook` | Hook 视频右侧 Flux 组件注册（FeedDigg/Collect/CommentComponentRegister）与 Kiwi 模块列表（QFeedBackModule/QFeedFrontModule/QFeedLeftAboveModule 的 subModules） | source_decoded/sources/yyds/ᛴᛴᲁᛷ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: com.ss.android.ugc.aweme.feed.pick.QFeedBackModule / com.ss.android.ugc.aweme.feed.pick.QFeedFrontModule / com.ss.android.ugc.aweme.feed.pick.QFeedLeftAboveModule |
| `yyds.ᛵᲈᲁᛴ` | `yyds/ᛵᲈᲁᛴ` | `CustomCollectIconHook` | 视频自定义收藏图标 Hook：在 Flux ICollectView/CollectClient 链中替换收藏图标 View 工厂与动画组合（getFluxComponentCreateView） | source_decoded/sources/yyds/ᛵᲈᲁᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 33 个 native 方法；特征字符串: 视频控件真实 View 工厂 |
| `yyds.ᛸᲀᲇᲁ` | `yyds/ᛸᲀᲇᲁ` | `VideoRightCustomIconHook` | 视频右侧自定义图标 Hook：在 Flux IFluxComponentRegister 中处理分享/评论控件注册（getFeedShareComponentRegisterClass/getFeedCommentComponentRegisterClass）并按 slot 配置替换右侧图标 | source_decoded/sources/yyds/ᛸᲀᲇᲁ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 18 个 native 方法；特征字符串: 视频控件真实 View 工厂 / 评论控件注册 / 分享控件注册 |
| `yyds.ᲀᲀᲀᲇ` | `yyds/ᲀᲀᲀᲇ` | `VideoRightRealCountHook` | 视频右侧真实数量 Hook：Hook 点赞/收藏计数格式化（getFeedRightCountFormatter/getFeedRightCollectCountFormatter，含 FeedCollectView/FeedDowngradeCollectView）显示真实数量 | source_decoded/sources/yyds/ᲀᲀᲀᲇ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；特征字符串: 视频右侧真实数量 |
| `yyds.ᲁᛷᛸᲀ` | `yyds/ᲁᛷᛸᲀ` | `PhotoFeedBackgroundHook` | 图文非全屏背景 Hook：在图文 Feed 中应用封面背景图填充非全屏黑边（getPhotoFeedBackgroundApply/getPhotoFeedDecodedBitmapCallback） | source_decoded/sources/yyds/ᲁᛷᛸᲀ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 33 个 native 方法；特征字符串:  非全屏背景未应用:  / 根容器为空 / 当前 holder 为空 |
| `yyds.ᲈᛲᲀᛸ` | `yyds/ᲈᛲᲀᛸ` | `VideoQualityDecodeHook` | 视频原画与解码方式 Hook：注入最高画质到初始播放请求、替换最终原画直链（yydsoriginal/getFinalVideoUrlProcessor）、强制软硬解切换（force_software_decode/is_use_hardware_decode）与 TTVideoEngine 读取控制 | source_decoded/sources/yyds/ᲈᛲᲀᛸ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 23 个 native 方法；特征字符串: 视频最高画质暂无可用档位: sourceId= / 硬解 / 软解 |
| `yyds.ᲈᲀᛷᛴ` | `yyds/ᲈᲀᛷᛴ` | `PlayerHudDiagnosisHook` | 播放器诊断信息 Hook：Hook getFeedHudVisibility 控制播放器 HUD 诊断信息面板显示 | source_decoded/sources/yyds/ᲈᲀᛷᛴ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 1 个 native 方法；特征字符串: 播放器诊断信息 / 播放器诊断信息入口未找到，跳过 Hook |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛴᛴᲁᛷ` | `ᛴᛱᛲᛵ()V` | `installFeedRightFluxRegisterHookHooks` | Hook 视频右侧 Flux 组件注册（FeedDigg/Collect/CommentComponentRegister）与 Kiwi 模块列表（QFeedBackModule/QFeedFrontModule/QFeedLeftAboveModule 的 subModules）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛴᛴᲁᛷ.java；smali: apktool_out/smali/yyds/ᛴᛴᲁᛷ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a65ec）；方法内字符串: digg / class not found:  / message / throwable；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛵᲈᲁᛴ` | `ᛴᛱᛲᛵ()V` | `installCustomCollectIconHookHooks` | 视频自定义收藏图标 Hook：在 Flux ICollectView/CollectClient 链中替换收藏图标 View 工厂与动画组合（getFluxComponentCreateView）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛵᲈᲁᛴ.java；smali: apktool_out/smali/yyds/ᛵᲈᲁᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4d2d18）；方法内字符串: getFluxComponentCreateView / 视频控件真实 View 工厂 / com.ss.android.ugc.aweme.platform.collect.base.ICollectView / com.ss.android.ugc.aweme.platform.collect.base.CollectClient；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛸᲀᲇᲁ` | `ᛴᛱᛲᛵ()V` | `installVideoRightCustomIconHookHooks` | 视频右侧自定义图标 Hook：在 Flux IFluxComponentRegister 中处理分享/评论控件注册（getFeedShareComponentRegisterClass/getFeedCommentComponentRegisterClass）并按 slot 配置替换右侧图标（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛸᲀᲇᲁ.java；smali: apktool_out/smali/yyds/ᛸᲀᲇᲁ.smali；native 方法（JNI/Dex2C 实现 fn=0x4bd804）；方法内字符串: getFluxComponentCreateView / 视频控件真实 View 工厂 / getFeedCommentComponentRegisterClass / 评论控件注册；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲀᲀᲀᲇ` | `ᛴᛱᛲᛵ()V` | `installVideoRightRealCountHookHooks` | 视频右侧真实数量 Hook：Hook 点赞/收藏计数格式化（getFeedRightCountFormatter/getFeedRightCollectCountFormatter，含 FeedCollectView/FeedDowngradeCollectView）显示真实数量（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲀᲀᲀᲇ.java；方法内字符串: getFeedRightCountFormatter / 视频右侧真实数量 / getFeedRightCountFormatCallers / 加载视频右侧数量作用域失败: ；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲁᛷᛸᲀ` | `ᛴᛱᛲᛵ()V` | `installPhotoFeedBackgroundHookHooks` | 图文非全屏背景 Hook：在图文 Feed 中应用封面背景图填充非全屏黑边（getPhotoFeedBackgroundApply/getPhotoFeedDecodedBitmapCallback）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲁᛷᛸᲀ.java；smali: apktool_out/smali/yyds/ᲁᛷᛸᲀ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a9f80）；方法内字符串: getPhotoFeedBackgroundApply / 图文非全屏背景 / getPhotoFeedBackgroundRootField / getPhotoFeedBackgroundHolderField；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᛲᲀᛸ` | `ᛴᛱᛲᛵ()V` | `installVideoQualityDecodeHookHooks` | 视频原画与解码方式 Hook：注入最高画质到初始播放请求、替换最终原画直链（yydsoriginal/getFinalVideoUrlProcessor）、强制软硬解切换（force_software_decode/is_use_hardware_decode）与 TTVideoEngine 读取控制（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᛲᲀᛸ.java；smali: apktool_out/smali/yyds/ᲈᛲᲀᛸ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a4b74）；方法内字符串: getVideoDecodeDecision / 视频解码方式 / getVideoDecodeOptionSetter / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᲈᲀᛷᛴ` | `ᛴᛱᛲᛵ()V` | `installPlayerHudDiagnosisHookHooks` | 播放器诊断信息 Hook：Hook getFeedHudVisibility 控制播放器 HUD 诊断信息面板显示（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᲈᲀᛷᛴ.java；smali: apktool_out/smali/yyds/ᲈᲀᛷᛴ.smali；native 方法（JNI/Dex2C 实现 fn=0x4fd124）；方法内字符串: getFeedHudVisibility / 播放器诊断信息 / 播放器诊断信息入口未找到，跳过 Hook / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |

## 功能 Hook：插眼相关（`hook_ward`，类 2 / 方法 2）

### 类映射

| 原类名（Java 点分隔） | 原 internal 名（smali 路径） | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛱᲁᲀ` | `yyds/ᛳᛱᲁᲀ` | `WardFeedBatchHook` | 插眼列表 Feed 注入 Hook：在 DetailActivity/BatchDetailModel 中通过反射批量插入插眼作品（日志 'WardFeedManager: reserve batch='） | source_decoded/sources/yyds/ᛳᛱᲁᲀ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 9 个 native 方法；特征字符串: com.ss.android.ugc.aweme.detail.ui.DetailActivity / com.ss.android.ugc.aweme.detail.presenter.BatchDetailModel / getAid |
| `yyds.ᛷᛶᲀᛲ` | `yyds/ᛷᛶᲀᛲ` | `NicknameWardTagHook` | Feed 昵称旁插眼标记 Hook：在 PenetrateTouchRelativeLayout 昵称区域绑定 feed_nickname_ward_tag 自定义标签 View 并处理透明度绑定 | source_decoded/sources/yyds/ᛷᛶᲀᛲ.java；继承 yyds.ᛳᛲᛴᲀ 功能 Hook 基类；含 5 个 native 方法；特征字符串: com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout |

### 关键方法映射

| 所属类 | 原方法名与参数签名 | 建议英文名（alias） | 中文作用 | 源码证据 |
|---|---|---|---|---|
| `yyds.ᛳᛱᲁᲀ` | `ᛴᛱᛲᛵ()V` | `installWardFeedBatchHookHooks` | 插眼列表 Feed 注入 Hook：在 DetailActivity/BatchDetailModel 中通过反射批量插入插眼作品（日志 'WardFeedManager: reserve batch='）（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛳᛱᲁᲀ.java；smali: apktool_out/smali/yyds/ᛳᛱᲁᲀ.smali；native 方法（JNI/Dex2C 实现 fn=0x4a0a8c）；方法内字符串: WardFeedHook: dex methods unavailable, batch= / , add= / , get= / message；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
| `yyds.ᛷᛶᲀᛲ` | `ᛴᛱᛲᛵ()V` | `installNicknameWardTagHookHooks` | Feed 昵称旁插眼标记 Hook：在 PenetrateTouchRelativeLayout 昵称区域绑定 feed_nickname_ward_tag 自定义标签 View 并处理透明度绑定（该方法为本 Hook 子类覆写的 Hook 安装入口） | source_decoded/sources/yyds/ᛷᛶᲀᛲ.java；smali: apktool_out/smali/yyds/ᛷᛶᲀᛲ.smali；native 方法（JNI/Dex2C 实现 fn=0x4bb45c）；方法内字符串: bind / feedControlOpacityBind / <this> / hotReloadKey；子类覆写 Hook 安装入口方法，由基类 ᲇᛵᲀᛷ() 统一调起 |
