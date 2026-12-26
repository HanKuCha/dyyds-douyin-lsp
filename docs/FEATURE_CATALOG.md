# 抖音 LSP 模块（`com.ss.android.ugc.aweme.yyds`）完整功能目录、配置注册表与 Hook 目标清单

> 分析方式：纯本地静态逆向（字符串解密后的 JADX 1.5.7 反编译源码 `source_decoded/sources` + 原版 smali `apktool_out/smali` + 布局资源 `apktool_out/res`）。未运行任何手机命令、Frida 或动态注入。包名：`com.ss.android.ugc.aweme.yyds`，宿主：`com.ss.android.ugc.aweme`。
> 本文所有引用的源码路径均相对于 `source_decoded/sources/`（例如 `yyds/ᛵᲁᛴᛶ.java:370` 即 `source_decoded/sources/yyds/ᛵᲁᛴᛶ.java` 第 370 行）。

## 1. 统计概览与整体架构

### 1.1 真实数字统计

- **注册配置项总数**：**228** 个（全部注册在 `yyds/ᛷᛸᛵᛴ` 的 `<clinit>` 中，每个键同时出现在 `res/layout` 或其他设置绑定中的精确中文标签共 **74** 个，其余键的中文名按英文字段语义命名并明确说明）。
  - 类型分布：boolean **115**、string **58**、int **36**、set **11**、float **5**、long **3**。
  - 默认值已解析 **228/228** 个（含两个动态拼接的 `Set<String>` 默认值，通过读取 `<clinit>` 中具体 `add` 常量精确还原）。
- **Hook 目录条目总数**：**106** 条 = **Java 层显式 Hook 安装调用点 42 个**（`entry_kind=java_hook_call`）+ **Native（Dex2C）Hook 安装单元 64 个**（`entry_kind=native_hook_unit`，对应模块 Hook 桥 `yyds.ᛳᛲᛴᲀ` 的子类中返回类型 `void`、签名为 `ᛴᛱᛲᛵ()` 的 `native` 安装入口，每个单元内部在 `libnative.so` 中批量 Hook 一组目标）。
- **Hook 实现占比（按 106 条 Hook 目录项的 `impl_type`）**：`native` **76 项（71.7%）**，`java` **30 项（28.3%）**。
  - 说明：71 个继承 `yyds.ᛳᛲᛴᲀ` 的 Hook 安装单元中有 64 个的入口方法 `ᛴᛱᛲᛵ()` 为 Dex2C `native`（主体在 `libnative.so`），只有 7 个安装单元在 Java 层显式执行 Hook 逻辑。按 `impl_type` 统计为 native 的 76 条中，额外包含回调/Hooker 实现类本身被 Dex2C 标记为 `native` 的 Java 桥接调用点（`callback_impl_type` 字段单独记录了回调类是否 native）。
- **42 个 Java 层 Hook 安装点模式分布**：after **15**、before **11**、replace **7**、unknown（链式 builder 模式，运行期决定 before/after/replace）**9**。
- **Hook 目标类名/方法解析情况（多种口径如实列出）**：
  - 42 个 Java Hook 点中，有 **30** 个点显式带有模块符号目标键 `symbolic_target_key`（对应符号枚举表 `yyds.ᛴᲈᛵᛷ` 的英文描述键，由 native 映射表解析宿主真实类与方法）。
  - `target_class` 字段直接非空的 Java Hook 安装点共 **8** 个（去重目标类 **6** 个；同时 `target_class` 和 `target_method` 双字段非空的点 **5** 个）。
  - 计入全部 106 条目录项的 `target_class` 与已核实的 `candidate_target_classes`（例如直播挂件组一个 native 单元同时包含 10 个明文目标类），共得到 **19** 个去重目标类（其中 `com.ss.android.*` / `com.bytedance.*` 抖音/字节系类 **18** 个）。
  - 再计入各 Hook 方法字符串常量（`strings_in_method` 与解码补充 `decoded_strings_in_method`）中直接出现的 `com.ss.android.*` / `com.bytedance.*` 类名证据，合计覆盖 **21** 个去重抖音/字节类名（完整清单见第 17.1 节）。其余大量宿主目标类在 Java 中只以「符号键」形式出现，真实类名存于 `libnative.so` 的哈希映射表中，本文一律不编造类名。
- **228 个配置项在 Java 层的业务可读性**：`ᛷᛸᛵᛴ` 的所有 228 个配置项都通过 Dex2C native 访问器或 Kotlin 委托暴露；其中 **81** 个配置在 Java 反编译代码中能直接定位到非设置页的业务读取行（例如 Hook 回调、View 调整），其余 **147** 个配置的业务消费代码位于 `libnative.so`（Java 层只能看到设置页的持久化写入与状态回显）。

### 1.2 模块核心 Hook 架构与真实 Hook API（全限定名）

1. **加载入口链**：
   - `com.ss.android.ugc.awemes.ModuleMain`（继承 `yyds.ModuleMainWrapper`，最终继承 **`io.github.libxposed.api.XposedModule`**）收到 `onPackageLoaded` 回调后调用 `yyds.ᛱᛲᲈᛵ.ᲇᛵᲀᛷ()` 初始化模块。
   - 大量类在 `static {}` 中调用 **`com.android.NativeUtil.classesInit0(int)`**（Dex2C 标记，声明于 `com.android.NativeUtil`），把本类声明的 `native` 方法绑定到 `libnative.so` 中的 JNI 实现。这就是模块大部分业务逻辑和 Hook 安装在 Java 中只有 `native` 声明的原因。
2. **模块自有 Hook 桥（最核心封装层）**：**`yyds.ᛳᛲᛴᲀ`**（源码 `yyds/ᛳᛲᛴᲀ.java`）。
   - 它是所有功能 Hook 安装类的抽象基类（全模块共 **71 个子类**），定义抽象/模板方法 `public void ᛴᛱᛲᛵ()`（64 个子类中为 `public native void ᛴᛱᛲᛵ()`），并提供 21 个 Hook 辅助重载。
   - 实测桥接 Hook 辅助方法名（直接从 `yyds/ᛳᛲᛴᲀ.java` 方法签名提取）：`ᛴᛱᛲᛵ` / `ᲁᛱᲇᛳ` / `ᛲᛴᲁᛷ` / `ᛵᲇᛴᲇ` / `ᛸᛳᛱᛷ` / `ᛸᛴᲈᛳ` / `ᲀᛵᛵᲁ` / `ᲇᲈᛱᛵ` / `ᲈᛴᛱᲇ` / `ᛲᛲᛸᲈ` / `ᛲᲀᛳᛶ` / `ᛵᛷᛶ` / `ᛶᛱᛳᛸ` / `ᛷᲈᛸᲀ` / `ᲁᲈᲁᛶ` 等。它们接受 `java.lang.reflect.Member`/`Method` 或符号枚举 `ᛴᲈᛵᛷ` 或描述符对象 `ᲁᛷᲁᛳ`（`Class->method(...)` 解析结果），以及回调对象（模块回调接口实例或 `XposedInterface.Hooker`）。
3. **底层真实 Hook API（libxposed 现代 API，非传统 XposedHelpers.findAndHookMethod）**：
   - 全限定类名：**`io.github.libxposed.api.XposedModule`**（以及接口 **`io.github.libxposed.api.XposedInterface`**，回调签名 `XposedInterface.Hooker.intercept(XposedInterface.Chain chain)`）。
   - 统一调用形式：`XposedModule.hook(java.lang.reflect.Executable)` 返回 `HookBuilder`，再链式调用 `.intercept(Hooker)`（个别点显式 `HookBuilder.setExceptionMode(...)`），例如：
     - 直接显式调用：`yyds/ᛲᛴᛷᛶ.java:55` `ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook(method5).intercept(new Ჲᲀᛳᲁ((byte) 0))`；
     - `yyds/ᛵᲁᛴᛶ.java:277` 与 `:280` 直接 `hook(...).intercept(...)`（`replace` 模式）；
     - `yyds/ᛳᛲᛴᲀ` 桥内部（如 `yyds/ᛳᛲᛴᲀ.java:85-87`）同样调用 `hook(...)` 与 `getDeclaredMethod(...)` 安装 Hook，并管理 `HookHandle`（`ᛴᲈᲁ.ᛶᛴᛵᲁ(HookHandle)` 用于统一卸载/生命周期管理）。
4. **目标定位双通道（这是大量 `target_class` 为 null 的根因）**：
   - **明文/DexKit 描述符解析器 `yyds.ᲁᛷᲁᛳ`**：解析类似 `"com.xxx.Class->methodName(int,java.lang.String):void"` 的描述符并包装类/方法查找。
   - **模块自有符号目标枚举 `yyds.ᛴᲈᛵᛷ`（571 个枚举项）**：每项包含 `(symbolic_key, 中文标签, 类型/时机)`。例如 `ᛴᲈᛵᛷ.ᛳᛵᲇᲈ` → `getInterceptResumeDefaultState`（「进度条时间」）、`ᛴᲈᛵᛷ.ᛷᛴᛱᲀ` → `FeedAllScreenHelper_resizeView`（「视频缩放」）。
   - **运行时符号解析器 `yyds.ᛸᛳᛱ` 与 `yyds.ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(key, label, ...)`**：符号键经 MD5 哈希后去查询由 `libnative.so` 在初始化时填充的 `HashMap`（`yyds.ᛳᛱᛷᲁ.ᛶᛴᛵᲁ` / `yyds/ᛶᲀᲇᛶ.java:506-522` 等），从 native 侧取回真实的抖音类名、方法名、参数类型和返回类型。因此仅凭 Java 静态代码无法拿到这些目标的宿主全限定类名（必须从 `libnative.so` 提取哈希映射表才能完全还原），本目录保留精确的 `symbolic_target_key` 与中文标签。
5. **配置注册中心 `yyds.ᛷᛸᛵᛴ`**：
   - 在 `<clinit>` 中用 228 次 `new ᲇᛶᛲᛵ(Class类型, key字符串, getter签名, 默认值编码)` 构造配置元数据并注册到 `ᲁᲇᛸᲁ`。
   - 读写分三种形态（本报告均已严格区分业务读取与设置持久化写入）：
     - Kotlin 委托读：`ᛷᛸᛵᛴ.<delegateField>.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[idx])`（写入为 `.ᲇᛲᛲᛳ(`，后者只是设置值保存，**不算**业务功能实现，本文将其单独放在 `settings_binding_location` 字段）；
     - Dex2C native 属性 getter：`ᛷᛸᛵᛴ.<getterMethodName>()`（共 94 个零参 native getter，绝大多数业务逻辑在 native 层调它们）；
     - Java Hook 回调读取：传入 `new ᛳᛳᲀᲀ((byte) N)` 等回调对象，逻辑位于该类的 `case N:` 分支（部分再嵌套一层回调，本报告已展开内层 `case M:` 并逐行核对 `[property_index]` 或 native getter）。

## 2. 首页顶栏与顶部标签定制（共 5 个配置项）

#### 配置 1：首页顶部标签筛选与定制 —— 配置键 `homeTopKeyWord`

- **功能作用**：按 `|` 分隔的关键词列表匹配抖音首页顶部频道标签（默认含热点、中视频、同城、直播、经验、关注、团购、朋友等），控制首页顶部哪些频道标签展示或重排。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"热点|中视频|同城|直播|经验|关注|团购|朋友|商城|精选"` | getter 签名 `getHomeTopKeyWord()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[0]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛲᛲᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:246`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛲᲇᛶ.java:22`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`return ((Boolean) ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(ᲈᛵᲇᛶ[0])).booleanValue();`
  - `yyds/ᲈᛷᛵᛷ.java:461`（方法 `lambda/case代码块`，标记 `config_read`）：`List list = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[0]), new String[]{"\|"}, 6);`

#### 配置 2：隐藏首页顶部红点 —— 配置键 `hideHomeTopRedDot`

- **功能作用**：拦截首页顶部标签/入口上的小红点与未读提醒气泡显示（XML 中文标签「隐藏首页顶部红点」）。
- **标签来源**：（XML 中文标签：`隐藏首页顶部红点`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideHomeTopRedDot()Z` | 索引 `ᲈᛵᲇᛶ[1]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛲᛵᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:248`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛴᲁ.java:521`（方法 `ᲁᲈᲁᛶ`，标记 `config_read`）：`if (((Boolean) ᛷᛸᛵᛴ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[1])).booleanValue()) {`
  - `yyds/ᛳᛴᲁ.java:528`（方法 `ᲁᲈᲁᛶ`，标记 `config_read`）：`if (((Boolean) ᛷᛸᛵᛴ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[1])).booleanValue()) {`

#### 配置 26：首页顶栏不透明度 —— 配置键 `topNavAlpha`

- **功能作用**：设置首页顶部导航栏在播放状态下的背景/整体透明度百分比（0–100，默认 100 不透明）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getTopNavAlpha()I` | 索引 `ᲈᛵᲇᛶ[25]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛵᛵᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:296`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲈᛷᛵᛷ.java:581`（方法 `lambda/case代码块`）：`ᛷᛸᛵᛴ.ᲁᛵᛵᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[25], num3);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 30：暂停时首页顶栏不透明度 —— 配置键 `topNavPauseAlpha`

- **功能作用**：设置视频暂停时首页顶部导航栏的透明度百分比（默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getTopNavPauseAlpha()I` | 索引 `ᲈᛵᲇᛶ[29]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᲈᛳᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:304`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲇᛷᛱᛷ.java:120`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(seekBar3, textView3, ((Number) ᛷᛸᛵᛴ.ᲀᲈᛳᲁ.ᛶᛴᛵᲁ(r6[29])).intValue(), new ᛳᛴᲁ((byte) 2));`

#### 配置 69：主页点击刷新添加提示 —— 配置键 `homeRefreshTips`

- **功能作用**：点击主页顶部「首页/推荐」标签触发刷新时弹出或附加自定义提示文案（XML 标签「主页点击刷新添加提示」）。
- **标签来源**：（XML 中文标签：`主页点击刷新添加提示`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getHomeRefreshTips()Z` | 索引 `ᲈᛵᲇᛶ[68]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲀᛵᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:382`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1515`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲇᲀᛵᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[68], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

## 3. 首页底部栏、底栏图标与侧栏入口定制（共 10 个配置项）

#### 配置 3：首页底部菜单标签匹配列表 —— 配置键 `homeBottomKeyWord`

- **功能作用**：用 `|` 分隔的关键词列表（默认「经验|探索|商城|拍摄|朋友」）识别首页底部导航项，配合底栏文本/图标覆盖配置生效。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"经验|探索|商城|拍摄|朋友"` | getter 签名 `getHomeBottomKeyWord()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[2]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛸᛵᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:250`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲈᛷᛵᛷ.java:496`（方法 `lambda/case代码块`，标记 `config_read`）：`List list3 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[2]), new String[]{"\|"}, 6);`

#### 配置 4：首页底部菜单文案覆盖 —— 配置键 `homeBottomTextOverrides`

- **功能作用**：自定义替换首页底部菜单项显示的文字（JSON 或分隔符映射格式，默认空表示不覆盖）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getHomeBottomTextOverrides()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[3]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛱᛲᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:252`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛲᲈᲇ.java:89`（方法 `ᲈᛵᲇᛶ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[3]);`

#### 配置 5：首页底部菜单图标覆盖 —— 配置键 `homeBottomIconOverrides`

- **功能作用**：自定义替换首页底部菜单图标资源映射（JSON/Base64 配置，默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getHomeBottomIconOverrides()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[4]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛲᛸᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:254`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 6：隐藏底栏消息角标 —— 配置键 `hideHomeBottomMessageBadge`

- **功能作用**：隐藏首页底部「消息」Tab 上的未读消息数角标或红点（XML 标签「隐藏底栏消息角标」）。
- **标签来源**：（XML 中文标签：`隐藏底栏消息角标`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideHomeBottomMessageBadge()Z` | 索引 `ᲈᛵᲇᛶ[5]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲈᲁᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:256`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:50`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[5], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 14：首页底部发布按钮自定义图标 —— 配置键 `homeBottomPublishIconBase64`

- **功能作用**：使用 Base64 编码的 PNG 图片替换首页底部「+」发布按钮图标（默认空使用宿主默认图标）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getHomeBottomPublishIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[13]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲈᛱᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:272`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:291`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲇᲈᛱᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[13]);`

#### 配置 21：首页底部发布图标刷新版本号 —— 配置键 `homeBottomPublishIconRevision`

- **功能作用**：内部缓存版本标记，当自定义底栏发布图标 Base64 更新时改变此值触发资源缓存刷新。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getHomeBottomPublishIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[20]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛴᛱᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:286`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:362`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲈᛴᛱᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[20]);`

#### 配置 25：底栏不透明度 —— 配置键 `bottomNavAlpha`

- **功能作用**：设置首页底部导航栏播放时的透明度百分比（默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getBottomNavAlpha()I` | 索引 `ᲈᛵᲇᛶ[24]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲀᛳᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:294`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲇᛷᛱᛷ.java:116`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(seekBar2, textView2, ((Number) ᛷᛸᛵᛴ.ᛲᲀᛳᛶ.ᛶᛴᛵᲁ(r6[24])).intValue(), new ᛳᛴᲁ((byte) 1));`

#### 配置 29：底栏暂停时不透明度 —— 配置键 `bottomNavPauseAlpha`

- **功能作用**：设置视频暂停时底部导航栏的透明度百分比（默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getBottomNavPauseAlpha()I` | 索引 `ᲈᛵᲇᛶ[28]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛵᲀᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:302`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲇᛷᛱᛷ.java:123`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(r1.ᲇᲈᛱᛵ, r1.ᛷᲈᛸᲀ, ((Number) ᛷᛸᛵᛴ.ᲇᛵᲀᛷ.ᛶᛴᛵᲁ(r6[28])).intValue(), new ᲈᛷᛵᛷ((byte) 27));`

#### 配置 136：侧边栏添加模块功能 —— 配置键 `sidebarAddTool`

- **功能作用**：在抖音首页侧边栏（抽屉菜单）中注入模块自身的工具入口项（XML 标签「侧边栏添加模块功能」，默认开启）。
- **标签来源**：（XML 中文标签：`侧边栏添加模块功能`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getSidebarAddTool()Z` | 索引 `ᲈᛵᲇᛶ[135]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛶᛱᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:516`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1547`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛴᛶᛱᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[135], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 164：隐藏首页底部皮肤 —— 配置键 `hideBottomSkin`

- **功能作用**：隐藏首页底部导航栏的装扮皮肤背景与特效图层（XML 标签「隐藏首页底部皮肤」）。
- **标签来源**：（XML 中文标签：`隐藏首页底部皮肤`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideBottomSkin()Z` | 索引 `ᲈᛵᲇᛶ[163]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛸᛱᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:572`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᛲᛸᛳ.java:75`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`Boolean bool4 = (Boolean) ᛷᛸᛵᛴ.ᲁᛸᛱᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[163]);`

## 4. 信息流内容过滤、非公开策略与刷新/退出控制（共 13 个配置项）

#### 配置 22：信息流卡片类型过滤关键词 —— 配置键 `videoFilter`

- **功能作用**：按 `|` 分隔的关键词列表（默认「广告|推荐卡片|推荐商家|AI互动|音乐|直播」）在信息流列表数据层过滤指定类型或文案的卡片。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"广告|推荐卡片|推荐商家|AI互动|音乐|直播"` | getter 签名 `getVideoFilter()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[21]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛱᛳᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:288`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛱᲁᲁᛸ.java:153`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛶᛱᛳᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[21], str3);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 23：退出确认/防误触时间间隔 —— 配置键 `exitTime`

- **功能作用**：控制退出抖音或连续返回手势的时间窗口阈值（单位毫秒/秒级时间戳差，long 默认 0，0 通常表示关闭；由 native 读取）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `long` | 默认值 `0` | getter 签名 `getExitTime()J` | 索引 `ᲈᛵᲇᛶ[22]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲈᛷᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:290`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛴᛳᛳᛵ.java:1983`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᲇᲈᛷᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[22], Long.valueOf(j3));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 95：离线/无网缓存视频数量 —— 配置键 `offlineCacheCount`

- **功能作用**：配置离线缓存或预加载保留的视频条数（int 默认 0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getOfflineCacheCount()I` | 索引 `ᲈᛵᲇᛶ[94]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛱᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:434`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 103：按文案/描述关键词过滤视频 —— 配置键 `filterDesc`

- **功能作用**：自定义关键词过滤表达式或规则，按视频文案描述过滤不想看到的信息流作品（在保存路径模板/过滤配置页 `yyds/ᛳᛲᛵᲁ.java` 编辑）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFilterDesc()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[102]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲈᛷᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:450`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛸᛶᛸᛷ.java:43`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`editText.setText((String) ᛷᛸᛵᛴ.ᛲᲈᛷᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[102]));`

#### 配置 104：低点赞数视频过滤阈值 —— 配置键 `filterLowLikes`

- **功能作用**：过滤掉点赞数低于指定数值的视频（int 默认 0 表示不启用阈值过滤）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getFilterLowLikes()I` | 索引 `ᲈᛵᲇᛶ[103]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲀᲈᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:452`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 105：按发布天数过滤视频 —— 配置键 `filterPublishDays`

- **功能作用**：过滤掉发布时间距今超过指定天数的视频（int 默认 0 表示不限制）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getFilterPublishDays()I` | 索引 `ᲈᛵᲇᛶ[104]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᲇᛲᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:454`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 106：低评论数视频过滤阈值 —— 配置键 `filterLowComments`

- **功能作用**：过滤掉评论数低于指定阈值的视频（int 默认 0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getFilterLowComments()I` | 索引 `ᲈᛵᲇᛶ[105]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛶᲀᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:456`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 107：低收藏数视频过滤阈值 —— 配置键 `filterLowFavorites`

- **功能作用**：过滤掉收藏数低于指定阈值的视频（int 默认 0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getFilterLowFavorites()I` | 索引 `ᲈᛵᲇᛶ[106]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛳᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:458`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 108：低分享数视频过滤阈值 —— 配置键 `filterLowShares`

- **功能作用**：过滤掉分享数低于指定阈值的视频（int 默认 0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getFilterLowShares()I` | 索引 `ᲈᛵᲇᛶ[107]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛳᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:460`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 120：空闲超时自动退出/杀进程 —— 配置键 `idleKillTime`

- **功能作用**：设置抖音无操作空闲多久后自动退出或结束进程的时间（long 毫秒，默认 0 表示不启用）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `long` | 默认值 `0` | getter 签名 `getIdleKillTime()J` | 索引 `ᲈᛵᲇᛶ[119]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛵᛵᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:484`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛴᛳᛳᛵ.java:1989`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛵᛵᛵᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[119], Long.valueOf(j4));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 121：特殊刷新/启动模式 —— 配置键 `refreshingMode`

- **功能作用**：布尔开关（默认 false），改变首页或模块触发刷新的行为模式（业务判定在 libnative.so 中）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getRefreshingMode()Z` | 索引 `ᲈᛵᲇᛶ[120]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᲁᛸᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:486`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 172：禁用按返回时自动刷新视频 —— 配置键 `disableBackRefresh`

- **功能作用**：拦截点击返回键/返回手势触发的首页刷新策略与返回面板刷新回调，避免按返回时视频流自动刷新跳走（XML 标签「禁用按返回时自动刷新视频」）。已在 Java 层完全核实回调链。
- **标签来源**：（XML 中文标签：`禁用按返回时自动刷新视频`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDisableBackRefresh()Z` | 索引 `ᲈᛵᲇᛶ[171]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲁᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:588`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：已核实的抖音 Hook 目标与逻辑：
- Hook 1（before）：符号键 `backRefreshStrategy`（标签「点返回刷新视频」，native 映射表解析宿主方法），安装于 `yyds/ᛵᲁᛴᛶ.java:97`。回调 `yyds.ᛳᛳᲀᲀ` case 17（`yyds/ᛳᛳᲀᲀ.java:483-484`）执行 `if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ()) r15.ᛶᛴᛵᲁ(null)`，开启时直接短路跳过原刷新方法。
- Hook 2（after）：符号键 `backPressInterceptor`（标签「返回面板拦截」），安装于 `yyds/ᛵᲁᛴᛶ.java:116`。回调 case 8（`yyds/ᛳᛳᲀᲀ.java:254-256`）在原返回值 `FALSE` 时改为 `Boolean.TRUE` 拦截刷新。
- **关联的 Hook 安装点（共 2 处，列出前 2 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:97`（mode `before`）：符号键 `backRefreshStrategy`
  - `yyds/ᛵᲁᛴᛶ.java:116`（mode `after`）：符号键 `backPressInterceptor`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:483`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ()) {` — case 17（来自 Hook 安装点 yyds/ᛵᲁᛴᛶ.java:97 backRefreshStrategy）：if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ()) r15.ᛶᛴᛵᲁ(null)
  - `yyds/ᛳᛳᲀᲀ.java:254`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ, Boolean.FALSE)) {` — case 8（来自 Hook 安装点 yyds/ᛵᲁᛴᛶ.java:116 backPressInterceptor）：开启时把原 FALSE 改为 TRUE 拦截返回刷新

#### 配置 173：忽略首页非公开判定 —— 配置键 `keepUnavailableFollowFeed`

- **功能作用**：Hook 首页推荐安全召回、缓存修正、隐私双检、错误卡自动跳过与关注流冷缓存清理，使「非公开/朋友可见/已删除判定」内容保留在列表中不被自动移除（XML 标签「忽略首页非公开判定」，默认 true）。已在 Java 层完全核实回调链。
- **标签来源**：（XML 中文标签：`忽略首页非公开判定`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getKeepUnavailableFollowFeed()Z` | 索引 `ᲈᛵᲇᛶ[172]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛷᛱᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:590`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：已核实的 6 个 Hook 安装点与目标（均在 `yyds/ᛵᲁᛴᛶ.java`，before 模式）：
- `:119` `getHomeFeedSafetyRecallResult`（忽略首页推荐非公开内容召回）→ 回调 `yyds/ᛳᛳᲀᲀ.java:347` 读取开关，L357 清空非公开召回列表，L358 输出日志「已忽略首页推荐非公开召回: count=」。
- `:120` `getHomeFeedCacheReviseStrategy` → `yyds/ᛳᛳᲀᲀ.java:383` 忽略缓存修正策略。
- `:121` `getHomeFeedPrivacyRecall` → `yyds/ᛳᛳᲀᲀ.java:408` 忽略隐私双检召回。
- `:122` `getHomeFeedErrorAutoSkip` → `yyds/ᛳᛳᲀᲀ.java:430`（L433/L436 明文宿主类 `com.ss.android.ugc.aweme.feed.adapter.VideoErrorViewHolder` 与 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel`）阻止非公开错误卡自动切换。
- `:178` `getFollowAidCheckToastHandler`、`:181` `getFollowColdCacheAidRemove` → 共用回调 `yyds/ᛳᛳᲀᲀ.java:490-491`（L491 `r16.ᛶᛴᛵᲁ(null)`），忽略关注流非公开提示与冷启动缓存清理。
注：以上目标的具体宿主类名由 native 符号映射表解析（对应键名 `getHomeFeedSafetyRecallResult` 等）；`VideoErrorViewHolder` 和 `BaseListFragmentPanel` 类名则在回调源码中明文出现。
- **关联的 Hook 安装点（共 6 处，列出前 6 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:119`（mode `before`）：符号键 `getHomeFeedSafetyRecallResult`
  - `yyds/ᛵᲁᛴᛶ.java:120`（mode `before`）：符号键 `getHomeFeedCacheReviseStrategy`
  - `yyds/ᛵᲁᛴᛶ.java:121`（mode `before`）：符号键 `getHomeFeedPrivacyRecall`
  - `yyds/ᛵᲁᛴᛶ.java:122`（mode `before`）：符号键 `getHomeFeedErrorAutoSkip`
  - `yyds/ᛵᲁᛴᛶ.java:178`（mode `before`）：符号键 `getFollowAidCheckToastHandler`
  - `yyds/ᛵᲁᛴᛶ.java:181`（mode `before`）：符号键 `getFollowColdCacheAidRemove`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:347`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {` — case 13（安装点 yyds/ᛵᲁᛴᛶ.java:119 getHomeFeedSafetyRecallResult）：开启后清空首页非公开召回列表
  - `yyds/ᛳᛳᲀᲀ.java:383`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {` — case 14（安装点 :120 getHomeFeedCacheReviseStrategy）：忽略缓存修正策略
  - `yyds/ᛳᛳᲀᲀ.java:408`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {` — case 15（安装点 :121 getHomeFeedPrivacyRecall）：忽略隐私双检召回
  - `yyds/ᛳᛳᲀᲀ.java:430`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()) {` — case 16（安装点 :122 getHomeFeedErrorAutoSkip）：阻止 VideoErrorViewHolder 非公开自动切换

## 5. 视频右侧栏图标、间距、透明度与反馈图标定制（共 20 个配置项）

#### 配置 7：右侧反馈图标替换配置 —— 配置键 `rightWord`

- **功能作用**：字符串匹配配置（默认「反馈图标（测试版才有）」）。通过 Hook `getFeedbackIcon` 目标，在匹配关键词时反射查找 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel` 内部字段替换反馈图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"反馈图标（测试版才有）"` | getter 签名 `getRightWord()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[6]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛳᛱᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:258`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标：符号键 `getFeedbackIcon`（反馈图标，replace 安装于 `yyds/ᛵᲁᛴᛶ.java:223`）。回调 `yyds/ᛳᛳᲀᲀ.java:687` 读取 `rightWord`（native getter `ᛲᛵᛱᛲ()`）并匹配 `'反馈图标'`，随后通过反射遍历找到 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel` 实例并替换其图标字段。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:223`（mode `replace`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:687`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), "反馈图标", false)) {` — case 28（安装点 yyds/ᛵᲁᛴᛶ.java:223 getFeedbackIcon replace）：读 ᛲᛵᛱᛲ() 判断「反馈图标」关键词后反射替换 BaseListFragmentPanel 字段
  - `yyds/ᛱᛵᲀᛸ.java:267`（方法 `ᛵᛸᛵᛴ`，标记 `config_read`）：`if ((ᛴᲀᛷᛱ.ᲇᛸᛵᛶ \|\| ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), "视频进度条", false)) && z) {`
  - `yyds/ᛳᛵᛳᛳ.java:80`（方法 `ᲁᲈᲁᛶ`，标记 `config_read`）：`List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{"\|"}, 6);`
  - `yyds/ᛴᲀᛷᛱ.java:82`（方法 `ᲇᛲᛲᛳ`，标记 `config_read`）：`return ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), "详情页顶部搜索", false);`

#### 配置 8：右侧未点赞图标自定义（Base64） —— 配置键 `feedRightDiggOffIconBase64`

- **功能作用**：Base64 图片替换视频右侧未点赞（空心）图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightDiggOffIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[7]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛵᛵᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:260`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:273`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[7]);`

#### 配置 9：右侧已点赞图标自定义（Base64） —— 配置键 `feedRightDiggOnIconBase64`

- **功能作用**：Base64 图片替换视频右侧已点赞（实心红）图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightDiggOnIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[8]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᲈᛸᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:262`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:276`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[8]);`

#### 配置 10：右侧评论图标自定义（Base64） —— 配置键 `feedRightCommentIconBase64`

- **功能作用**：Base64 图片替换视频右侧评论入口图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightCommentIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[9]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲈᛳᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:264`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:279`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[9]);`

#### 配置 11：右侧未收藏图标自定义（Base64） —— 配置键 `feedRightCollectOffIconBase64`

- **功能作用**：Base64 图片替换视频右侧未收藏图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightCollectOffIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[10]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛲᲁᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:266`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:282`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[10]);`

#### 配置 12：右侧已收藏图标自定义（Base64） —— 配置键 `feedRightCollectOnIconBase64`

- **功能作用**：Base64 图片替换视频右侧已收藏图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightCollectOnIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[11]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛱᲇᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:268`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:285`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲁᛱᲇᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[11]);`

#### 配置 13：右侧分享图标自定义（Base64） —— 配置键 `feedRightShareIconBase64`

- **功能作用**：Base64 图片替换视频右侧分享箭头图标。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightShareIconBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[12]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛴᲁᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:270`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:288`（方法 `ᛸᛳᛶᲁ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛲᛴᲁᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[12]);`

#### 配置 15：未点赞自定义图标缓存版本 —— 配置键 `feedRightDiggOffIconRevision`

- **功能作用**：配合 `feedRightDiggOffIconBase64` 变更而递增/更新的资源版本标记，使新图标立即重载。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightDiggOffIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[14]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:274`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:344`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛵᛷᛶ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[14]);`

#### 配置 16：已点赞自定义图标缓存版本 —— 配置键 `feedRightDiggOnIconRevision`

- **功能作用**：配合 `feedRightDiggOnIconBase64` 变更的资源版本标记。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightDiggOnIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[15]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛳᛶᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:276`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:347`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[15]);`

#### 配置 17：评论自定义图标缓存版本 —— 配置键 `feedRightCommentIconRevision`

- **功能作用**：配合 `feedRightCommentIconBase64` 变更的资源版本标记。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightCommentIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[16]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛵᲀᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:278`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:350`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲁᛵᲀᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[16]);`

#### 配置 18：未收藏自定义图标缓存版本 —— 配置键 `feedRightCollectOffIconRevision`

- **功能作用**：配合 `feedRightCollectOffIconBase64` 变更的资源版本标记。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightCollectOffIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[17]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛶᛱᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:280`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:353`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᲈᛶᛱᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[17]);`

#### 配置 19：已收藏自定义图标缓存版本 —— 配置键 `feedRightCollectOnIconRevision`

- **功能作用**：配合 `feedRightCollectOnIconBase64` 变更的资源版本标记。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightCollectOnIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[18]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᲇᛴᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:282`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:356`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛵᲇᛴᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[18]);`

#### 配置 20：分享自定义图标缓存版本 —— 配置键 `feedRightShareIconRevision`

- **功能作用**：配合 `feedRightShareIconBase64` 变更的资源版本标记。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFeedRightShareIconRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[19]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛴᲈᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:284`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᛵᛶ.java:359`（方法 `ᲁᛵᲀᛵ`，标记 `config_read`）：`return (String) ᛷᛸᛵᛴ.ᛸᛴᲈᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[19]);`

#### 配置 28：右侧按钮栏透明度 —— 配置键 `videoRightAlpha`

- **功能作用**：设置右侧点赞/评论/收藏/分享操作栏整体透明度（int 0–100，默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getVideoRightAlpha()I` | 索引 `ᲈᛵᲇᛶ[27]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛸᛷᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:300`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᲀᲇᛸ.java:89`（方法 `onPreDraw`，标记 `config_read`）：`int iIntValue2 = z ? ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31])).intValue();`
  - `yyds/ᲇᛷᛱᛷ.java:76`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`int iIntValue = z ? ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31])).intValue();`
  - `yyds/ᲇᛷᛱᛷ.java:112`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(r1.ᛵᲇᛴᲇ, r1.ᲇᲈᛷᲈ, ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(r6[27])).intValue(), new ᛳᛴᲁ((byte) 0));`

#### 配置 32：暂停时右侧按钮栏透明度 —— 配置键 `videoRightPauseAlpha`

- **功能作用**：视频暂停时右侧操作栏的透明度百分比（默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getVideoRightPauseAlpha()I` | 索引 `ᲈᛵᲇᛶ[31]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛸᛵᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:308`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᲀᲇᛸ.java:89`（方法 `onPreDraw`，标记 `config_read`）：`int iIntValue2 = z ? ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31])).intValue();`
  - `yyds/ᲇᛷᛱᛷ.java:76`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`int iIntValue = z ? ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31])).intValue();`
  - `yyds/ᲇᛷᛱᛷ.java:122`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(r1.ᲁᛵᲀᛵ, r1.ᛶᛲᲁᲀ, ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(r6[31])).intValue(), new ᲈᛷᛵᛷ((byte) 26));`

#### 配置 211：音乐转盘/控制组件跟随右边距 —— 配置键 `musicControlFollowMargin`

- **功能作用**：布尔开关（默认 true），使底部音乐盘或相关控制组件边距跟随右侧栏位置调整（避免遮挡）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getMusicControlFollowMargin()Z` | 索引 `ᲈᛵᲇᛶ[210]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛱᲈᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:666`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 212：右侧按钮栏水平位移 —— 配置键 `videoRightTranslationX`

- **功能作用**：右侧操作栏容器 `translationX` 像素偏移（float，默认 0.0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `float` | 默认值 `0.0` | getter 签名 `getVideoRightTranslationX()F` | 索引 `ᲈᛵᲇᛶ[211]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛸᲀᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:668`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 213：右侧按钮栏垂直位移 —— 配置键 `videoRightTranslationY`

- **功能作用**：右侧操作栏容器 `translationY` 像素偏移（float，默认 0.0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `float` | 默认值 `0.0` | getter 签名 `getVideoRightTranslationY()F` | 索引 `ᲈᛵᲇᛶ[212]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛳᲈᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:670`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 214：右侧按钮栏缩放比例 —— 配置键 `videoRightScale`

- **功能作用**：右侧操作栏缩放倍数 `scaleX/scaleY`（float，默认 1.0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `float` | 默认值 `1.0` | getter 签名 `getVideoRightScale()F` | 索引 `ᲈᛵᲇᛶ[213]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛵᲁᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:672`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛶᛴᛲᲀ.java:342`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`float f = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((Number) ᛷᛸᛵᛴ.ᛶᛵᲁᛶ.ᛶᛴᛵᲁ(r20[213])).floatValue(), 0.1f, 3.0f);`

#### 配置 215：视频右侧显示真实数量 —— 配置键 `showFeedRightRealCount`

- **功能作用**：拦截右侧点赞、评论、收藏、分享计数的格式化方法及其调用点（如 `getFeedRightCountFormatter`、`getFeedRightCollectCountFormatter`），开启后显示未经「万/w」缩略的真实整数（XML 标签「视频右侧显示真实数量」）。
- **标签来源**：（XML 中文标签：`视频右侧显示真实数量`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowFeedRightRealCount()Z` | 索引 `ᲈᛵᲇᛶ[214]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛸᲁᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:674`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标（符号键，中文标签「视频右侧真实数量」）：`getFeedRightCountFormatter`（安装 `yyds/ᲀᲀᲀᲇ.java:50` replace 与 `:55` after）以及 `getFeedRightCollectCountFormatter`（收藏数量，`:58` after），另拦截调用方 `getFeedRightCountFormatCallers`。回调读取 native getter `ᲈᛳᲇᛸ()` 于 `yyds/ᛲᲀᛳᲁ.java`（`if (!ᛷᛸᛵᛴ.ᲈᛳᲇᛸ()) return chain.proceed(...)` 否则拦截替换返回值）。
- **关联的 Hook 安装点（共 3 处，列出前 3 处）**：
  - `yyds/ᲀᲀᲀᲇ.java:50`（mode `replace`）：符号键 `getFeedRightCountFormatter`
  - `yyds/ᲀᲀᲀᲇ.java:55`（mode `after`）：符号键 `getFeedRightCountFormatter`
  - `yyds/ᲀᲀᲀᲇ.java:58`（mode `after`）：符号键 `getFeedRightCollectCountFormatter`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᲀᛳᲁ.java:34`（方法 `intercept`，标记 `config_read_callback`）：`if (!ᛷᛸᛵᛴ.ᲈᛳᲇᛸ()) {` — Hooker 链回调（安装点 yyds/ᲀᲀᲀᲇ.java:50）：if (!ᛷᛸᛵᛴ.ᲈᛳᲇᛸ()) return chain.proceed(...)

## 6. 视频播放控制、自动连播、画质解码与手势/长按映射（共 24 个配置项）

#### 配置 24：视频时长提醒阈值 —— 配置键 `longVideoTime`

- **功能作用**：长视频观看/时长提醒的分钟数阈值（long，默认 10 分钟，XML 标签「视频时长提醒(分钟)」）。
- **标签来源**：（XML 中文标签：`视频时长提醒(分钟)`）
- **配置规格**：类型 `long` | 默认值 `10` | getter 签名 `getLongVideoTime()J` | 索引 `ᲈᛵᲇᛶ[23]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᲈᲁᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:292`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛴᛳᛳᛵ.java:1977`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛳᲈᲁᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[23], Long.valueOf(j2));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 45：自动连播 —— 配置键 `autoPlay`

- **功能作用**：开启视频播放完毕后自动播放下一个视频（拦截/驱动宿主原生自动连播 ViewModel `getAutoPlayComponentViewModel` 与播放完成回调，XML 标签「自动连播」）。
- **标签来源**：（XML 中文标签：`自动连播`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getAutoPlay()Z` | 索引 `ᲈᛵᲇᛶ[44]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛱᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:334`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:133`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲀᛱᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[44], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 53：自动连播方式 —— 配置键 `autoPlayMode`

- **功能作用**：选择自动连播的模式档位（int 默认 1，对应不同触发策略如完播后自动下滑、循环当前或定时切换，具体枚举在 native 中）。
- **标签来源**：（XML 中文标签：`自动连播方式`）
- **配置规格**：类型 `int` | 默认值 `1` | getter 签名 `getAutoPlayMode()I` | 索引 `ᲈᛵᲇᛶ[52]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛴᛸᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:350`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 54：自动连播方向 —— 配置键 `autoPlayDirection`

- **功能作用**：设置自动连播时的切换方向（int 默认 1，如向下一条或向上一条）。
- **标签来源**：（XML 中文标签：`自动连播方向`）
- **配置规格**：类型 `int` | 默认值 `1` | getter 签名 `getAutoPlayDirection()I` | 索引 `ᲈᛵᲇᛶ[53]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛲᛱᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:352`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 55：阻止合集自动播放下一集 —— 配置键 `preventCollectionAutoPlayNext`

- **功能作用**：在合集/连续剧播放场景中禁止自动连播跳到下一集（XML 标签「阻止合集自动播放下一集」）。
- **标签来源**：（XML 中文标签：`阻止合集自动播放下一集`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getPreventCollectionAutoPlayNext()Z` | 索引 `ᲈᛵᲇᛶ[54]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᲀᲇᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:354`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:174`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛸᲀᲇᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[54], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 94：视频播放完成后自动暂停 —— 配置键 `pauseOnCompleteSwitch`

- **功能作用**：单条视频播放到末尾时自动暂停而不继续循环（XML 标签「视频播放完成后自动暂停」）。Hook 点 `getFeedUIPlayListener`、`getPhotoPlayFinishCallback` 涉及播放完成处理链。
- **标签来源**：（XML 中文标签：`视频播放完成后自动暂停`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getPauseOnCompleteSwitch()Z` | 索引 `ᲈᛵᲇᛶ[93]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᲈᛱᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:432`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:74`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛴᲈᛱᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[93], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 96：听抖音忽略版权限制 —— 配置键 `forceListenAwemeCopyright`

- **功能作用**：强制绕过「听抖音」模式的版权试听限制，使无版权音乐作品也可使用听视频/听抖音播放（XML 标签「听抖音忽略版权限制」）。
- **标签来源**：（XML 中文标签：`听抖音忽略版权限制`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getForceListenAwemeCopyright()Z` | 索引 `ᲈᛵᲇᛶ[95]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛴᛴᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:436`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛸᲀᲈᛷ.java:643`（方法 `ᛸᛲᛵᲁ`，标记 `config_read`）：`if (!((Boolean) ᛷᛸᛵᛴ.ᛳᛴᛴᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[95])).booleanValue() \|\| (obj = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList)) == null) {`

#### 配置 99：屏幕分区双击动作映射 —— 配置键 `doubleTapAction`

- **功能作用**：按手势宫格分区指定双击屏幕触发的动作序列（字符串默认 `4,4,4,4`，数值编码不同功能如点赞/暂停/无操作等，由 native 手势分发器解析）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"4,4,4,4"` | getter 签名 `getDoubleTapAction()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[98]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛸᛱᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:442`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:622`（方法 `lambda/case代码块`，标记 `config_read`）：`List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[98]), new String[]{","}, 6);`
  - `yyds/ᲈᲈᲁᲀ.java:280`（方法 `lambda/case代码块`，标记 `config_read`）：`ArrayList arrayList6 = new ArrayList(ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲀ.ᛶᛴᛵᲁ(r14[98]), new String[]{","}, 6));`

#### 配置 100：屏幕分区长按动作映射 —— 配置键 `longPressAction`

- **功能作用**：按分区指定长按屏幕的动作编码（字符串默认 `0,0,0,0`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"0,0,0,0"` | getter 签名 `getLongPressAction()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[99]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛴᲀᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:444`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 101：优先执行自定义长按 —— 配置键 `prioritizeCustomLongPress`

- **功能作用**：开启后优先响应模块自定义的长按动作而跳过抖音原生长按面板（boolean 默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getPrioritizeCustomLongPress()Z` | 索引 `ᲈᛵᲇᛶ[100]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛲᲈᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:446`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:179`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲁᛲᲈᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[100], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 102：手势触控分区宫格类型 —— 配置键 `gestureGridType`

- **功能作用**：设置屏幕手势划分的宫格布局类型（int 默认 4，如 2x2、3x3 等网格模式，供双击/长按映射使用）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `4` | getter 签名 `getGestureGridType()I` | 索引 `ᲈᛵᲇᛶ[101]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᲈᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:448`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲈᛶᛱᛳ.java:489`（方法 `onClick`）：`ᛷᛸᛵᛴ.ᛶᲈᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[101], Integer.valueOf(b3));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 127：长按菜单显示清晰度切换 —— 配置键 `enableLongPressResolution`

- **功能作用**：长按视频弹出的面板中加入或启用清晰度（分辨率）切换项（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getEnableLongPressResolution()Z` | 索引 `ᲈᛵᲇᛶ[126]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᲇᛷᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:498`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 128：禁用新版长按播放控制模式 —— 配置键 `disableNewLongPressPlayControlMode`

- **功能作用**：拦截 `com.bytedance.ies.abmock.ABManager.getIntValue`，当读取实验键 `long_press_play_control_modal_switch` 时强制返回 0，回退宿主旧版长按控制面板（XML 标签「禁用新版长按播放控制模式」，Java 与 Hook 回调完全核实）。
- **标签来源**：（XML 中文标签：`禁用新版长按播放控制模式`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDisableNewLongPressPlayControlMode()Z` | 索引 `ᲈᛵᲇᛶ[127]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛳᛳᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:500`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：精确目标类与方法（Java 明文双确认）：**`com.bytedance.ies.abmock.ABManager.getIntValue`**（安装类引用 `yyds/ᛵᲁᛴᛶ.java:354`，方法名 `getIntValue` 由 L365 字符串种子 `-1074322189324288L` 解码确认，安装调用 `:370`，参数签名 `(int, String, int, int)`）。回调链：byte 7（`yyds/ᛳᛳᲀᲀ.java:249`）→ 内层 byte 20（`:497-503`）：当实验参数名等于 `"long_press_play_control_modal_switch"` 时强制将返回值改为 `0`。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:370`（mode `unknown`）：类 `com.bytedance.ies.abmock.ABManager`，方法 `getIntValue`，符号键 `ABManager.getIntValue`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:500`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`if (((Boolean) ᛷᛸᛵᛴ.ᲀᛳᛳᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[127])).booleanValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r17.ᲈᛵᲇᛶ.get(1), "long_press_play_control_modal_switch")) {` — case 20（内层回调，安装点 yyds/ᛵᲁᛴᛶ.java:370 ABManager.getIntValue → byte 7 → byte 20）：当参数 key 为 "long_press_play_control_modal_switch" 时强制返回 0

#### 配置 145：记忆上次播放倍速 —— 配置键 `memorySpeed`

- **功能作用**：记住并沿用上次设置的播放倍速，而不是每次重置为 1.0（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getMemorySpeed()Z` | 索引 `ᲈᛵᲇᛶ[144]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᲇᛳᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:534`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:183`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛶᲇᛳᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[144], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 149：默认视频播放倍速 —— 配置键 `playSpeed`

- **功能作用**：设置播放器全局默认倍速（float，默认 1.0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `float` | 默认值 `1.0` | getter 签名 `getPlaySpeed()F` | 索引 `ᲈᛵᲇᛶ[148]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛷᛸᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:542`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 150：视频播放画质模式 —— 配置键 `videoPlaybackQualityMode`

- **功能作用**：配置视频默认播放清晰度档位策略（int 默认 0，对应自动/最高画质/原画等模式；原画直链播放逻辑关联 native 清晰度码率拦截）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getVideoPlaybackQualityMode()I` | 索引 `ᲈᛵᲇᛶ[149]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲇᛳᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:544`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲁᛸᛶ.java:37`（方法 `ᲈᛵᲇᛶ`）：`ᛷᛸᛵᛴ.ᲇᲇᛳᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[149], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 151：视频解码模式 —— 配置键 `videoDecodeMode`

- **功能作用**：选择播放器解码方式（int 默认 0，如硬解/软解或指定解码器策略，由 native 设置到底层播放器配置）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getVideoDecodeMode()I` | 索引 `ᲈᛵᲇᛶ[150]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᲇᛱᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:546`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:438`（方法 `ᲈᛵᲇᛶ`）：`ᛷᛸᛵᛴ.ᛶᲇᛱᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[150], Integer.valueOf(i11));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 153：原画仅 Wi-Fi 下加载 —— 配置键 `videoOriginalWifiOnly`

- **功能作用**：限制原画/高码率画质仅在 Wi-Fi 网络下加载，移动数据网络自动降级以节省流量（XML 标签「原画仅 Wi-Fi」，默认 true）。
- **标签来源**：（XML 中文标签：`原画仅 Wi-Fi`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getVideoOriginalWifiOnly()Z` | 索引 `ᲈᛵᲇᛶ[152]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛳᛴᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:550`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᛲᛸᛳ.java:83`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`Boolean bool5 = (Boolean) ᛷᛸᛵᛴ.ᲈᛳᛴᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[152]);`

#### 配置 154：长按倍速数值 —— 配置键 `longPressFastSpeed`

- **功能作用**：自定义长按屏幕时的快进倍速（float，默认 2.0 倍）。
- **标签来源**：（XML 中文标签：`长按倍速`）
- **配置规格**：类型 `float` | 默认值 `2.0` | getter 签名 `getLongPressFastSpeed()F` | 索引 `ᲈᛵᲇᛶ[153]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛲᛳᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:552`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 155：两侧长按倍速 —— 配置键 `enableLongPressFastSpeed`

- **功能作用**：开启屏幕左侧/右侧长按触发自定义倍速快进（XML 标签「两侧长按倍速」，默认 true）。
- **标签来源**：（XML 中文标签：`两侧长按倍速`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getEnableLongPressFastSpeed()Z` | 索引 `ᲈᛵᲇᛶ[154]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛸᲈᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:554`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛲᲀᛴᛷ.java:117`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛴᛸᲈᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[154], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 156：作品发布/展示样式模式 —— 配置键 `postShowStyle`

- **功能作用**：int 默认 0，调整作品展示或发布入口的样式模式（具体枚举在 native 侧解析）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getPostShowStyle()I` | 索引 `ᲈᛵᲇᛶ[155]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛲᲇᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:556`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛱᛶᛸᛷ.java:49`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛸᛲᲇᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[155], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 157：视频页附加显示元素集合 —— 配置键 `videoShowOther`

- **功能作用**：字符串集合（Set<String>，默认空），控制视频播放界面额外展示的自定义信息项。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getVideoShowOther()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[156]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛲᛵᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:558`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛱᛶᛸᛷ.java:31`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᲀᛲᛵᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[156], linkedHashSet);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 158：点击动作提示文案/开关集合 —— 配置键 `clickTips`

- **功能作用**：字符串集合（Set<String>，默认空），配置执行特定点击/手势操作时显示的 Toast 提示项。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getClickTips()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[157]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛳᛷᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:560`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛱᛶᛸᛷ.java:58`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛸᛳᛷᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[157], linkedHashSet2);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 159：手势震动反馈 —— 配置键 `shakeFeedback`

- **功能作用**：执行模块手势或功能触发时给予震动反馈（XML 标签「震动反馈」，默认 true）。
- **标签来源**：（XML 中文标签：`震动反馈`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getShakeFeedback()Z` | 索引 `ᲈᛵᲇᛶ[158]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛵᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:562`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:70`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲈᛵᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[158], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

## 7. 视频进度条、画面背景、透明度、防溢出与底部时间/信息面板（共 27 个配置项）

#### 配置 27：视频画面透明度 —— 配置键 `videoAlpha`

- **功能作用**：设置视频播放画面本身的透明度百分比（int 默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getVideoAlpha()I` | 索引 `ᲈᛵᲇᛶ[26]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲀᛴᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:298`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᲀᲇᛸ.java:37`（方法 `onPreDraw`，标记 `config_read`）：`int iIntValue = z ? ((Number) ᛷᛸᛵᛴ.ᲇᲀᛴᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[26])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛶᲈᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[30])).intValue();`
  - `yyds/ᲇᛷᛱᛷ.java:111`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(r1.ᛳᲈᲁᛲ, r1.ᛲᲀᛳᛶ, ((Number) ᛷᛸᛵᛴ.ᲇᲀᛴᛸ.ᛶᛴᛵᲁ(r6[26])).intValue(), new ᲈᛷᛵᛷ((byte) 29));`

#### 配置 31：视频暂停时画面透明度 —— 配置键 `videoPauseAlpha`

- **功能作用**：视频暂停状态下的画面透明度百分比（int 默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getVideoPauseAlpha()I` | 索引 `ᲈᛵᲇᛶ[30]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᲈᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:306`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᲀᲇᛸ.java:37`（方法 `onPreDraw`，标记 `config_read`）：`int iIntValue = z ? ((Number) ᛷᛸᛵᛴ.ᲇᲀᛴᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[26])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛶᲈᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[30])).intValue();`
  - `yyds/ᲇᛷᛱᛷ.java:121`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᲈᛵᲇᛶ(r1.ᛸᛳᛶᲁ, r1.ᲁᛱᲇᛳ, ((Number) ᛷᛸᛵᛴ.ᛶᲈᛸ.ᛶᛴᛵᲁ(r6[30])).intValue(), new ᛳᛴᲁ((byte) 3));`

#### 配置 33：非全屏画面背景模式 —— 配置键 `videoBackgroundMode`

- **功能作用**：选择视频/图文画面未铺满屏幕时的背景样式模式（int 默认 0：关闭/纯色/自定义图片/模糊背景等，UI 字符串证据「非全屏画面背景」「选择视频或图文画面未铺满时的背景样式」）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getVideoBackgroundMode()I` | 索引 `ᲈᛵᲇᛶ[32]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛱᲀᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:310`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲈᛶᛱᛳ.java:703`（方法 `lambda/case代码块`）：`ᛷᛸᛵᛴ.ᲁᛱᲀᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[32], 0);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 34：非全屏背景颜色 —— 配置键 `videoBackgroundColor`

- **功能作用**：自定义视频留白区域背景色（默认 `#FF000000` 黑色）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"#FF000000"` | getter 签名 `getVideoBackgroundColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[33]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᲀᛴᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:312`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 35：非全屏自定义背景图片 —— 配置键 `videoBackgroundImageBase64`

- **功能作用**：Base64 编码的自定义视频背景图（仅调整自定义背景图，不影响视频封面背景）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getVideoBackgroundImageBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[34]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛱᛲᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:314`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 36：背景图缓存版本标记 —— 配置键 `videoBackgroundImageRevision`

- **功能作用**：用于在更换自定义背景图 Base64 时刷新缓存的内部版本字符串。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getVideoBackgroundImageRevision()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[35]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛲᲈᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:316`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᛱᲈᲁ.java:169`（方法 `ᲇᛲᛲᛳ`，标记 `config_read`）：`if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) ᛷᛸᛵᛴ.ᛶᛲᲈᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[35]), (String) r4.ᲇᛲᛲᛳ)) {`
  - `yyds/ᲀᛸᲈᲁ.java:53`（方法 `ᛲᛴᲁᛷ`，标记 `config_read`）：`if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) ᛷᛸᛵᛴ.ᛶᛲᲈᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[35]), str2) \|\| !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᛲᛱᛴᛸ(), str)) {`
  - `yyds/ᛲᛱᲈᲁ.java:246`（方法 `ᲇᛸᛵᛶ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛶᛲᲈᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[35]);`

#### 配置 37：自定义背景图缩放方式 —— 配置键 `videoBackgroundImageScaleMode`

- **功能作用**：设置自定义背景图的 ImageView 缩放裁剪模式（int 默认 0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getVideoBackgroundImageScaleMode()I` | 索引 `ᲈᛵᲇᛶ[36]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛱᲈᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:318`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 38：显示进度条剩余时间 —— 配置键 `showProgressLeftTime`

- **功能作用**：开启在视频进度条旁显示当前剩余播放时间的文本标签（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowProgressLeftTime()Z` | 索引 `ᲈᛵᲇᛶ[37]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛳᛵᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:320`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲁᛴᛱᛵ.java:604`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲁᛳᛵᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[37], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 39：剩余时间文字大小 —— 配置键 `progressLeftTimeSize`

- **功能作用**：进度条剩余时间 TextView 字号（int，默认 8 sp）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `8` | getter 签名 `getProgressLeftTimeSize()I` | 索引 `ᲈᛵᲇᛶ[38]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:322`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛶᲈᲇᲀ.java:28`（方法 `onProgressChanged`）：`ᛷᛸᛵᛴ.ᛶᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[38], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 40：剩余时间文字颜色 —— 配置键 `progressLeftTimeColor`

- **功能作用**：剩余时间文字颜色（字符串色值，默认 `#FFFFFF`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"#FFFFFF"` | getter 签名 `getProgressLeftTimeColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[39]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛸᲁᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:324`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛳᲈᲁᛲ.java:275`（方法 `lambda/case代码块`）：`ᛷᛸᛵᛴ.ᛴᛸᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[39], str10);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 41：剩余时间文字透明度 —— 配置键 `progressLeftTimeAlpha`

- **功能作用**：剩余时间文字透明度百分比（int 默认 100）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `100` | getter 签名 `getProgressLeftTimeAlpha()I` | 索引 `ᲈᛵᲇᛶ[40]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᲁᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:326`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛶᲈᲇᲀ.java:34`（方法 `onProgressChanged`）：`ᛷᛸᛵᛴ.ᛳᲁᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[40], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 42：剩余时间跟随进度条显隐 —— 配置键 `progressLeftTimeFollowVisibility`

- **功能作用**：布尔开关（默认 true），使剩余时间标签跟随宿主进度条的显示/隐藏一起变化。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getProgressLeftTimeFollowVisibility()Z` | 索引 `ᲈᛵᲇᛶ[41]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛱᛸᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:328`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲁᛴᛱᛵ.java:609`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛶᛱᛸᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[41], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 43：剩余时间左边距 —— 配置键 `progressLeftTimeMarginStart`

- **功能作用**：剩余时间标签相对起点边距（int dp，默认 12，源码 `layoutParams.setMarginStart` 读取）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `12` | getter 签名 `getProgressLeftTimeMarginStart()I` | 索引 `ᲈᛵᲇᛶ[42]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛲᲁᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:330`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛶᲈᲇᲀ.java:40`（方法 `onProgressChanged`）：`ᛷᛸᛵᛴ.ᛸᛲᲁᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[42], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 44：剩余时间底部边距 —— 配置键 `progressLeftTimeMarginBottom`

- **功能作用**：剩余时间标签相对底部边距（int dp，默认 30）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `30` | getter 签名 `getProgressLeftTimeMarginBottom()I` | 索引 `ᲈᛵᲇᛶ[43]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛷᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:332`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛶᲈᲇᲀ.java:46`（方法 `onProgressChanged`）：`ᛷᛸᛵᛴ.ᛶᛷᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[43], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 70：底部时间组件显示模式 —— 配置键 `timeText`

- **功能作用**：字符串开关模式（默认空）。Hook Flux 左下时间组件注册类 `FeedBellowDescTimeComponentRegister` 及 `getVideoTimeText`：值为 `"0"` 或 `"1"` 时强制显示时间组件，也可作模板模式标识。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getTimeText()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[69]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛵᲈᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:384`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标：`com.ss.android.ugc.aweme.flux.register.leftbottom.FeedBellowDescTimeComponentRegister`（Flux 左下时间组件注册类，类名字符串明文见 `yyds/ᛵᲁᛴᛶ.java:182`，安装 `:194`，参数 `QModel`）。内层回调 `yyds/ᛳᛳᲀᲀ.java:678` 读取 `timeText`。
- **关联的 Hook 安装点（共 2 处，列出前 2 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:194`（mode `unknown`）：类 `com.ss.android.ugc.aweme.flux.register.leftbottom.FeedBellowDescTimeComponentRegister`
  - `yyds/ᛵᲁᛴᛶ.java:208`（mode `replace`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:678`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`String str8 = (String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]);` — case 27（内层回调，安装点 yyds/ᛵᲁᛴᛶ.java:194 FeedBellowDescTimeComponentRegister → byte 19 → byte 27）：读 [69] timeText 决定组件显示
  - `yyds/ᛳᛳᲀᲀ.java:45`（方法 `ᛶᛴᛵᲁ`，标记 `config_read_callback`）：`String str2 = (String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]);` — 时间文本构建入口读 [69] timeText 配置模式
  - `yyds/ᲈᲀᛸᛱ.java:91`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`List list = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395657227014144L)}, 6);`

#### 配置 71：底部时间日期格式 —— 配置键 `timePattern`

- **功能作用**：Java `SimpleDateFormat` 格式模板（默认 `yyyy-MM-dd HH:mm:ss`），用于格式化 Aweme 发布时间。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"yyyy-MM-dd HH:mm:ss"` | getter 签名 `getTimePattern()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[70]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᲇᛱᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:386`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:208`（mode `replace`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:149`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`str = ᛷᛱᛱ.ᲈᛵᲇᛶ(aweme, (String) ᛷᛸᛵᛴ.ᲈᲇᛱᲀ.ᛶᛴᛵᲁ(r12[70]));` — 读 [70] timePattern 格式化 Aweme 发布时间

#### 配置 72：底部时间文本模板 —— 配置键 `timeTextTemplate`

- **功能作用**：自定义底部时间显示模板（默认 `{time} 发布地: {location}`，支持 `{time}` 与 `{location}` 占位符）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"{time} 发布地: {location}"` | getter 签名 `getTimeTextTemplate()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[71]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛸᲇᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:388`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标：符号键对应视频底部时间文本生成方法（本安装点提示「视频底部显示发布时间和发布地」，builder 在 `yyds/ᛵᲁᛴᛶ.java:208` replace 安装；精确宿主类由 native 符号表解析）。实现逻辑 `yyds/ᛳᛳᲀᲀ.java:143` 取模板（空则用 `'{time} 发布地: {location}'`），L149 按 `timePattern` 格式化时间，L155-156 设置字号颜色，L163 `textView.setTextColor(Color.parseColor(string))` 上色。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:208`（mode `replace`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:143`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`String str3 = (String) r11.ᛶᛴᛵᲁ(r12[71]);` — 读 [71] timeTextTemplate（默认 '{time} 发布地: {location}'）
  - `yyds/ᲈᲀᛸᛱ.java:107`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᲈᛸᲇᛴ.ᛶᛴᛵᲁ(r5[71]);`

#### 配置 73：底部时间文字大小 —— 配置键 `timeTextSize`

- **功能作用**：底部发布时间文字字号（int，默认 12）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `12` | getter 签名 `getTimeTextSize()I` | 索引 `ᲈᛵᲇᛶ[72]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᲈᛲᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:390`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:208`（mode `replace`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:155`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`textView.setTextSize(((Number) ᛷᛸᛵᛴ.ᛵᲈᛲᛴ.ᛶᛴᛵᲁ(r12[72])).intValue());` — 读 [72] timeTextSize 调 textView.setTextSize
  - `yyds/ᲈᲀᛸᛱ.java:112`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`editText4.setText(String.valueOf(((Number) ᛷᛸᛵᛴ.ᛵᲈᛲᛴ.ᛶᛴᛵᲁ(r5[72])).intValue()));`

#### 配置 74：底部时间文字颜色 —— 配置键 `timeTextColor`

- **功能作用**：底部发布时间颜色色值（字符串如 `#FFFFFF`；支持特殊彩虹色动画分支，默认空跟随默认色）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getTimeTextColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[73]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛲᛵᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:392`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:208`（mode `replace`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:156`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᲈᛲᛵᛶ.ᛶᛴᛵᲁ(r12[73])).toString();` — 读 [73] timeTextColor 并于 L163 textView.setTextColor(Color.parseColor(string))

#### 配置 152：播放器诊断信息悬浮层 —— 配置键 `showPlayerDebugHud`

- **功能作用**：显示播放器内核调试 HUD（解码器、帧率、码率、缓冲状态等实时诊断信息，XML 标签「播放器诊断信息」）。
- **标签来源**：（XML 中文标签：`播放器诊断信息`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowPlayerDebugHud()Z` | 索引 `ᲈᛵᲇᛶ[151]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲈᛱᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:548`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᛲᛸᛳ.java:88`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`Boolean bool6 = (Boolean) ᛷᛸᛵᛴ.ᲁᲈᛱᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[151]);`

#### 配置 174：防止视频左右溢出 —— 配置键 `preventVideoOverflow`

- **功能作用**：Hook `FeedAllScreenHelper_resizeView`（视频缩放辅助），当视频画面宽度超出屏幕时收缩修正（XML 标签「防止视频左右溢出」，Java 回调精确核实于 `yyds/ᛳᛳᲀᲀ.java:283`）。
- **标签来源**：（XML 中文标签：`防止视频左右溢出`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getPreventVideoOverflow()Z` | 索引 `ᲈᛵᲇᛶ[173]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛱᛳᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:592`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标：符号键 `FeedAllScreenHelper_resizeView`（中文标签「视频缩放」，对应宿主全屏缩放辅助 `FeedAllScreenHelper` 的 `resizeView` 逻辑，安装 `yyds/ᛵᲁᛴᛶ.java:387`）。回调 case 10 `yyds/ᛳᛳᲀᲀ.java:283` 读取 `[173] preventVideoOverflow` 修正宽度溢出。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:387`（mode `unknown`）：符号键 `FeedAllScreenHelper_resizeView`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:283`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`boolean zBooleanValue = ((Boolean) r3.ᛶᛴᛵᲁ(r4[173])).booleanValue();` — case 10（安装点 yyds/ᛵᲁᛴᛶ.java:387 FeedAllScreenHelper_resizeView）：读 r4[173] 防视频左右溢出

#### 配置 175：防止视频上下溢出 —— 配置键 `preventVideoVerticalOverflow`

- **功能作用**：在同一 `FeedAllScreenHelper_resizeView` Hook 中检查并防止视频高度超出屏幕上下边界（XML 标签「防止视频上下溢出」，读取行 `yyds/ᛳᛳᲀᲀ.java:284`）。
- **标签来源**：（XML 中文标签：`防止视频上下溢出`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getPreventVideoVerticalOverflow()Z` | 索引 `ᲈᛵᲇᛶ[174]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛷᲁᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:594`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标：同 `FeedAllScreenHelper_resizeView`（`yyds/ᛵᲁᛴᛶ.java:387`）。回调 case 10 `yyds/ᛳᛳᲀᲀ.java:284` 读取 `[174] preventVideoVerticalOverflow` 修正高度溢出。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:387`（mode `unknown`）：符号键 `FeedAllScreenHelper_resizeView`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:284`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`boolean zBooleanValue2 = ((Boolean) ᛷᛸᛵᛴ.ᲇᛷᲁᛶ.ᛶᛴᛵᲁ(r4[174])).booleanValue();` — case 10（安装点 yyds/ᛵᲁᛴᛶ.java:387 FeedAllScreenHelper_resizeView）：读 r4[174] 防视频上下溢出

#### 配置 176：防止图片左右溢出 —— 配置键 `preventPhotoOverflow`

- **功能作用**：Hook `getPhotoFeedResizeView`（图文 Feed 尺寸计算），限制图文显示宽度不超过屏幕宽度（XML 标签「防止图片左右溢出」，读取行 `yyds/ᛳᛳᲀᲀ.java:310`）。
- **标签来源**：（XML 中文标签：`防止图片左右溢出`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getPreventPhotoOverflow()Z` | 索引 `ᲈᛵᲇᛶ[175]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᲁᛴᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:596`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标：符号键 `getPhotoFeedResizeView`（中文标签「图片左右防溢出」，after 安装 `yyds/ᛵᲁᛴᛶ.java:388`）。回调 case 11 `yyds/ᛳᛳᲀᲀ.java:310` 读取 `[175] preventPhotoOverflow`，为 true 时将计算出的图片宽度限制为屏幕宽度 `Math.min(width)`。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛵᲁᛴᛶ.java:388`（mode `after`）：符号键 `getPhotoFeedResizeView`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:310`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`if (((Boolean) ᛷᛸᛵᛴ.ᲀᲁᛴᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[175])).booleanValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲇᛲᛲᛳ, Boolean.TRUE)) {` — case 11（安装点 yyds/ᛵᲁᛴᛶ.java:388 getPhotoFeedResizeView）：读 [175] 限制图片显示宽度不超出屏幕

#### 配置 222：始终显示播放进度条 —— 配置键 `alwaysShowSeekBar`

- **功能作用**：控制播放进度条在隐藏态时仍保持显示（对应 Hook `getInterceptResumeDefaultState` 强制 `SeekBar.setVisibility(0)`、`setAlpha(1.0f)`，见 `yyds/ᛳᛳᲀᲀ.java:260-275`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getAlwaysShowSeekBar()Z` | 索引 `ᲈᛵᲇᛶ[221]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛴᛷᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:688`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲁᛲᛸᛳ.java:37`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᛴᛷᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[221], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 223：视频信息面板可见项集合 —— 配置键 `videoInfoVisibleItems`

- **功能作用**：配置点击「视频信息」时展示哪些详情条目（Set<String>，默认含 location、publish_time、duration、statistics、video、cover、current_image、music、description、copy_description 共 10 项）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `["location", "publish_time", "duration", "statistics", "video", "cover", "current_image", "music", "description", "copy_description"]` | getter 签名 `getVideoInfoVisibleItems()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[222]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲀᲁᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:690`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᲈᛴᛵ.java:652`（方法 `ᲇᛲᛲᛳ`，标记 `config_read`）：`Set set = (Set) ᛷᛸᛵᛴ.ᛲᲀᲁᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[222]);`
  - `yyds/ᲇᛵᛴᛸ.java:363`（方法 `onClick`，标记 `config_read`）：`Set set = (Set) ᛷᛸᛵᛴ.ᛲᲀᲁᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[222]);`

#### 配置 224：视频信息弹窗样式类型 —— 配置键 `videoInfoDialogType`

- **功能作用**：选择视频信息弹窗的 UI 展示类型（int 默认 1）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `1` | getter 签名 `getVideoInfoDialogType()I` | 索引 `ᲈᛵᲇᛶ[223]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᲁᛲᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:692`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᲈᛴᛵ.java:354`（方法 `ᛵᲇᛴᲇ`，标记 `config_read`）：`if (((Number) ᛷᛸᛵᛴ.ᛱᲁᛲᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[223])).intValue() == 0) {`
  - `yyds/ᲇᛵᛴᛸ.java:369`（方法 `onClick`，标记 `config_read`）：`radioGroup.check(((Number) ᛷᛸᛵᛴ.ᛱᲁᛲᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[223])).intValue() == 0 ? 1711867385 : 1711867383);`

#### 配置 225：始终显示视频进度条 —— 配置键 `alwaysShowProgressBar`

- **功能作用**：强制显示底部视频进度条（XML 标签「始终显示视频进度条」，boolean 默认 false）。
- **标签来源**：（XML 中文标签：`始终显示视频进度条`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getAlwaysShowProgressBar()Z` | 索引 `ᲈᛵᲇᛶ[224]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᲈᛷᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:694`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲁᛴᛱᛵ.java:600`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛱᲈᛷᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[224], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

## 8. 评论区外观交互、点赞数量显示与弹幕增强（共 40 个配置项）

#### 配置 46：弹幕随机颜色 —— 配置键 `randomDanmakuColor`

- **功能作用**：让新发送的弹幕使用随机颜色（XML 标签「弹幕随机颜色」，源码 Toast「保存成功，新弹幕开始使用随机颜色」）。
- **标签来源**：（XML 中文标签：`弹幕随机颜色`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getRandomDanmakuColor()Z` | 索引 `ᲈᛵᲇᛶ[45]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛱᲈᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:336`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:138`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛳᛱᲈᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[45], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 47：弹幕屏蔽词数量不限 —— 配置键 `unlimitedDanmakuBlockingWords`

- **功能作用**：解除抖音默认 30 条弹幕屏蔽词上限（XML 标签「弹幕屏蔽词不限制」，源码 Toast「保存成功，弹幕屏蔽词可超过30条」）。
- **标签来源**：（XML 中文标签：`弹幕屏蔽词不限制`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getUnlimitedDanmakuBlockingWords()Z` | 索引 `ᲈᛵᲇᛶ[46]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᲀᛸᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:338`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:164`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛷᲀᛸᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[46], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 48：弹幕关键词过滤集合 —— 配置键 `danmakuKeywordFilter`

- **功能作用**：Set<String> 自定义弹幕屏蔽关键词（默认空集合）。
- **标签来源**：（XML 中文标签：`弹幕关键词过滤`）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getDanmakuKeywordFilter()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[47]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛳᛸᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:340`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛵᲇᛴᲇ.java:901`（方法 `onClick`，标记 `config_read`）：`ᛸᲁᲇᛱ.ᛳᲈᲁᛲ(context4, "弹幕关键词过滤", "包含这些关键词的弹幕将被隐藏，一行一个关键词", (Set) ᛷᛸᛵᛴ.ᲇᛳᛸᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[47]), new ᛴᲈᛶᲈ((TextView) obj5, (byte) 1));`

#### 配置 49：弹幕去重 —— 配置键 `danmakuDedup`

- **功能作用**：合并或过滤重复内容的弹幕（XML 标签「弹幕去重」）。
- **标签来源**：（XML 中文标签：`弹幕去重`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDanmakuDedup()Z` | 索引 `ᲈᛵᲇᛶ[48]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᲇᛲᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:342`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᛱᲀᲈ.java:538`（方法 `ᲁᲈᲁᛶ`，标记 `config_read`）：`boolean zBooleanValue2 = ((Boolean) ᛷᛸᛵᛴ.ᛷᲇᛲᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[48])).booleanValue();`
  - `yyds/ᲁᛲᛸᛳ.java:62`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`Boolean bool2 = (Boolean) ᛷᛸᛵᛴ.ᛷᲇᛲᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[48]);`

#### 配置 50：评论区打开时保留弹幕 —— 配置键 `keepDanmakuOnCommentPanel`

- **功能作用**：打开评论面板时弹幕继续正常滚动而不被宿主隐藏（XML 标签「评论区打开时保留弹幕」，源码 Toast「保存成功，打开评论区时保留弹幕」）。
- **标签来源**：（XML 中文标签：`评论区打开时保留弹幕`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getKeepDanmakuOnCommentPanel()Z` | 索引 `ᲈᛵᲇᛶ[49]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲁᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:344`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:169`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛲᲁᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[49], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 51：评论定位 POI 入口常显 —— 配置键 `alwaysShowCommentPoiEntrance`

- **功能作用**：在评论输入区域始终显示 POI 地理位置入口（boolean 默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getAlwaysShowCommentPoiEntrance()Z` | 索引 `ᲈᛵᲇᛶ[50]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛷᛲᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:346`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:57`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲀᛷᛲᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[50], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 52：插入评论 POI 前允许编辑文案 —— 配置键 `editCommentPoiTextBeforeInsert`

- **功能作用**：向评论中插入地理位置 POI 时先允许用户编辑显示文案（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getEditCommentPoiTextBeforeInsert()Z` | 索引 `ᲈᛵᲇᛶ[51]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᲁᲈᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:348`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:61`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛸᲁᲈᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[51], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 79：评论文字颜色 —— 配置键 `commentTextColor`

- **功能作用**：自定义评论区文字颜色（字符串色值，空表示跟随宿主主题）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getCommentTextColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[78]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲈᛳᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:402`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛳᲈᲁᛲ.java:118`（方法 `ᲁᲈᲁᛶ`）：`ᛷᛸᛵᛴ.ᛲᲈᛳᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[78], str3);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 80：评论区背景颜色 —— 配置键 `commentBgColor`

- **功能作用**：评论区面板自定义背景纯色（默认 `#F5F5F5`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"#F5F5F5"` | getter 签名 `getCommentBgColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[79]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛳᛲᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:404`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛴᛷᲇᲈ.java:56`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛵᛳᛲᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[79], str2);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 81：评论区背景不透明度 —— 配置键 `commentBgAlpha`

- **功能作用**：评论区背景不透明度百分比（int 默认 90）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `90` | getter 签名 `getCommentBgAlpha()I` | 索引 `ᲈᛵᲇᛶ[80]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᲀᛵᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:406`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛳᛲᲁᛵ.java:41`（方法 `onProgressChanged`）：`ᛷᛸᛵᛴ.ᛴᲀᛵᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[80], Integer.valueOf(i));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 82：启用评论区自定义背景 —— 配置键 `commentBgEnabled`

- **功能作用**：总开关，开启后对评论区面板应用自定义颜色/图片/模糊背景（默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getCommentBgEnabled()Z` | 索引 `ᲈᛵᲇᛶ[81]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛳᲇᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:408`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:20`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲈᛳᲇᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[81], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 83：评论区背景图片 —— 配置键 `commentBgImageBase64`

- **功能作用**：Base64 编码的评论区自定义背景图片。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getCommentBgImageBase64()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[82]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛸᛶᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:410`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛷᲇᲈ.java:64`（方法 `ᛸᛲᛵᲁ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᲇᛸᛶᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[82]);`

#### 配置 84：评论区背景图缩放模式 —— 配置键 `commentBgScaleType`

- **功能作用**：评论背景图片显示缩放方式（int 默认 0）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getCommentBgScaleType()I` | 索引 `ᲈᛵᲇᛶ[83]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛴᛷᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:412`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛷᲇᲈ.java:128`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`ᛴᛱᛲᛵ(((Number) ᛷᛸᛵᛴ.ᛴᛴᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[83])).intValue(), list);`

#### 配置 85：评论区背景模糊 —— 配置键 `commentBgBlurEnabled`

- **功能作用**：开启评论区背景毛玻璃/高斯模糊效果（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getCommentBgBlurEnabled()Z` | 索引 `ᲈᛵᲇᛶ[84]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛸᲈᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:414`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛲᲀᛴᛷ.java:37`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛵᛸᲈᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[84], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 86：评论文字关键词过滤 —— 配置键 `commentFilter`

- **功能作用**：Set<String> 关键词集合（默认空）。UI 明文「评论文字过滤」「包含这些关键词的评论将被隐藏，一行一个关键词」（`yyds/ᛲᛲᛸᲈ.java:156`），在评论列表数据层过滤命中的评论。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getCommentFilter()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[85]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛴᛵᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:416`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᛲᛸᲈ.java:156`（方法 `onClick`，标记 `config_read`）：`ᛸᲁᲇᛱ.ᛳᲈᲁᛲ(context2, "评论文字过滤", "包含这些关键词的评论将被隐藏，一行一个关键词", (Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85]), new ᛴᲈᛶᲈ(textView2, (byte) 0));`
  - `yyds/ᛴᛲᲁᛳ.java:257`（方法 `ᲇᛲᛲᛳ`，标记 `config_read`）：`return new ᛳᲀᲈᲀ(ᲇᛸᛴᲇ.ᲀᛷᛲᲈ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛶᲁᛵᛷ(new ᛵᛴᛲᛷ((Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85]), (byte) 1), ᛶᛸᛳᲀ.ᛶᛲᲁᲀ), ᛸᛳᲈᲇ.ᛶᛲᲁᲀ)), ᛷᛸᛵᛴ.ᲁᛳᛵᲀ());`
  - `yyds/ᛴᛵᛵᛶ.java:37`（方法 `ᛶᛲᲁᲀ`，标记 `config_read`）：`int size = ((Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85])).size();`

#### 配置 87：隐藏评论点赞按钮 —— 配置键 `hideDigg`

- **功能作用**：隐藏评论列表中每条评论的点赞图标按钮（关联 `yyds/ᛵᛸᲁ.java` 开关持久化与设置页绑定）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideDigg()Z` | 索引 `ᲈᛵᲇᛶ[86]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛱᛴᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:418`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:69`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛲᛱᛴᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[86], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 88：评论点赞真实数量 —— 配置键 `showCommentDiggRealCount`

- **功能作用**：Hook 评论点赞数格式化方法（符号键 `getCommentDiggGlobalCountFormatter` 与 `getCommentLegacyDiggCountFormatter`，及调用者拦截 `getCommentDiggCountFormatCallers`），将「x万」格式化结果替换为真实点赞数。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowCommentDiggRealCount()Z` | 索引 `ᲈᛵᲇᛶ[87]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛶᛴᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:420`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：Hook 目标（符号键，中文标签均「评论点赞真实数量」）：`getCommentDiggGlobalCountFormatter`（after，安装 `yyds/ᛲᛴᛷᛶ.java:59`）、`getCommentLegacyDiggCountFormatter`（after，`:69`）及 `getCommentDiggCountFormatCallers` 调用者拦截（`:55`）。已核实回调读取 native getter `ᛴᲀᛵᲈ()`（即 `showCommentDiggRealCount`）于 `yyds/ᛲᛲᛲᛳ.java:646` 与 `:664`：开启时 L654 / L670 将格式化字符串替换为 `String.valueOf(真实点赞数)`。
- **关联的 Hook 安装点（共 2 处，列出前 2 处）**：
  - `yyds/ᛲᛴᛷᛶ.java:59`（mode `after`）：符号键 `getCommentDiggGlobalCountFormatter`
  - `yyds/ᛲᛴᛷᛶ.java:69`（mode `after`）：符号键 `getCommentLegacyDiggCountFormatter`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᛲᛲᛳ.java:646`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {` — case 12（安装点 yyds/ᛲᛴᛷᛶ.java:59 getCommentDiggGlobalCountFormatter after）：将格式化结果替换为真实点赞数
  - `yyds/ᛲᛲᛲᛳ.java:664`（方法 `lambda/case代码块`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {` — case 13（安装点 yyds/ᛲᛴᛷᛶ.java:69 getCommentLegacyDiggCountFormatter after）：旧版点赞格式化同样替换
  - `yyds/ᛲᲀᛳᲁ.java:15`（方法 `intercept`，标记 `config_read`）：`if (!ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {`

#### 配置 89：隐藏评论点踩按钮 —— 配置键 `hideBury`

- **功能作用**：隐藏评论旁边的「踩」（Bury）按钮（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideBury()Z` | 索引 `ᲈᛵᲇᛶ[88]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛲᲈᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:422`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:109`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛴᛲᲈᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[88], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 90：评论点赞确认提示 —— 配置键 `diggAlert`

- **功能作用**：点击评论点赞时弹出确认提示，防止误触点赞（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDiggAlert()Z` | 索引 `ᲈᛵᲇᛶ[89]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛴᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:424`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:41`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛱᛴᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[89], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 91：评论点踩确认提示 —— 配置键 `buryAlert`

- **功能作用**：点击评论点踩（不喜欢）时弹出确认提示（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getBuryAlert()Z` | 索引 `ᲈᛵᲇᛶ[90]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲇᛸᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:426`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:45`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲇᲇᛸᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[90], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 92：禁用评论复制@ —— 配置键 `disableCopyAt`

- **功能作用**：长按/点击评论时禁止连带复制 `@用户名` 内容（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDisableCopyAt()Z` | 索引 `ᲈᛵᲇᛶ[91]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛷᛸᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:428`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:77`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲇᛷᛸᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[91], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 93：显示评论精确时间 —— 配置键 `showTime`

- **功能作用**：在评论区域额外显示精确评论时间（boolean 默认 false，与 `showTimePattern`、`showTimeTemplate` 配合）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowTime()Z` | 索引 `ᲈᛵᲇᛶ[92]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛳᛴᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:430`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛲᲀᛴᛷ.java:53`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲈᛳᛴᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[92], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 97：评论时间日期格式 —— 配置键 `showTimePattern`

- **功能作用**：评论时间格式化的 `SimpleDateFormat` 模板（默认 `yyyy-MM-dd HH:mm:ss`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"yyyy-MM-dd HH:mm:ss"` | getter 签名 `getShowTimePattern()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[96]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛵᛷᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:438`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛵᛵᛶ.java:164`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`editText.setText((String) ᛷᛸᛵᛴ.ᲁᛵᛷᛳ.ᛶᛴᛵᲁ(r18[96]));`

#### 配置 98：评论时间显示模板 —— 配置键 `showTimeTemplate`

- **功能作用**：评论时间拼接模板（默认 `${time}`，可自定义前缀/后缀）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"${time}"` | getter 签名 `getShowTimeTemplate()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[97]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᲇᛳᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:440`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛵᛵᛶ.java:167`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`editText2.setText((String) ᛷᛸᛵᛴ.ᲈᲇᛳᛴ.ᛶᛴᛵᲁ(r18[97]));`

#### 配置 122：显示所有隐藏表情 —— 配置键 `showHideEmoji`

- **功能作用**：解除抖音表情面板对隐藏表情的隐藏限制，展示全部可用表情（XML 标签「显示所有隐藏表情」，默认 true）。
- **标签来源**：（XML 中文标签：`显示所有隐藏表情`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getShowHideEmoji()Z` | 索引 `ᲈᛵᲇᛶ[121]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛲᲀᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:488`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1519`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛷᛲᲀᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[121], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 123：隐藏评论回复入口/展开 —— 配置键 `hideReply`

- **功能作用**：隐藏评论列表中的「回复」字样或部分回复提示（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideReply()Z` | 索引 `ᲈᛵᲇᛶ[122]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛸᛸᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:490`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:49`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛵᛸᛸᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[122], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 124：隐藏评论底部输入栏 —— 配置键 `hideBottomInputBar`

- **功能作用**：隐藏评论区底部的快捷输入框与工具栏（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideBottomInputBar()Z` | 索引 `ᲈᛵᲇᛶ[123]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᲇᲇᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:492`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:53`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛱᲇᲇᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[123], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 125：禁用评论项点击 —— 配置键 `disableItemClick`

- **功能作用**：禁用评论条目的默认点击事件（防止误触跳转/展开，boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDisableItemClick()Z` | 索引 `ᲈᛵᲇᛶ[124]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛵᲈᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:494`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:65`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲀᛵᲈᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[124], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 126：长按菜单添加模块功能 —— 配置键 `longClickAddTool`

- **功能作用**：在评论或视频长按菜单中注入模块工具项（XML 标签「长按菜单添加模块功能」，默认 true）。
- **标签来源**：（XML 中文标签：`长按菜单添加模块功能`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getLongClickAddTool()Z` | 索引 `ᲈᛵᲇᛶ[125]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᲀᲀᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:496`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1523`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᲀᲀᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[125], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 135：评论长按弹窗功能项可见集合 —— 配置键 `commentDialogVisibleItems`

- **功能作用**：控制评论弹窗中显示哪些模块功能按钮（Set<String>，默认 `time`、`share_comment`、`save_audio`、`save_image`、`image_info`、`decorated_emoji`、`ward`、`ward_list` 共 8 项）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `["time", "share_comment", "save_audio", "save_image", "image_info", "decorated_emoji", "ward", "ward_list"]` | getter 签名 `getCommentDialogVisibleItems()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[134]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛸᛳᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:514`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 137：隐藏评论区狗头/表情元素 —— 配置键 `hideCommentDog`

- **功能作用**：隐藏评论区特定装饰图标（按 key 命名 hideCommentDog，具体目标视图在 native Hook 中）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideCommentDog()Z` | 索引 `ᲈᛵᲇᛶ[136]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛵᲇᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:518`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 138：打开评论区时暂停视频 —— 配置键 `commentPauseVideo`

- **功能作用**：打开评论面板时自动暂停当前视频播放（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getCommentPauseVideo()Z` | 索引 `ᲈᛵᲇᛶ[137]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛶᲀᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:520`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:89`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲀᛶᲀᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[137], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 139：评论区面板高度百分比 —— 配置键 `commentPanelHeightPercent`

- **功能作用**：自定义评论区面板占屏幕高度的百分比（int 默认 0 表示使用宿主默认高度）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getCommentPanelHeightPercent()I` | 索引 `ᲈᛵᲇᛶ[138]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛳᛶᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:522`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 140：禁用打开评论区时视频缩放 —— 配置键 `disableCommentScaleVideo`

- **功能作用**：禁止宿主在打开评论区时自动缩小/上移视频画面（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDisableCommentScaleVideo()Z` | 索引 `ᲈᛵᲇᛶ[139]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛴᛶᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:524`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:93`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲀᛴᛶᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[139], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 141：隐藏评论区顶部广告 —— 配置键 `hideCommentHeaderAd`

- **功能作用**：过滤评论区顶部横幅或置顶广告卡片（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideCommentHeaderAd()Z` | 索引 `ᲈᛵᲇᛶ[140]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛷᲇᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:526`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:97`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲀᛷᲇᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[140], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 142：隐藏广告类评论 —— 配置键 `hideCommentAdComment`

- **功能作用**：过滤评论区中标记为广告/推广的评论内容（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideCommentAdComment()Z` | 索引 `ᲈᛵᲇᛶ[141]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛵᲇᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:528`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:101`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛸᛵᲇᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[141], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 143：评论长按菜单隐藏项集合 —— 配置键 `hiddenCommentMenuItems`

- **功能作用**：Set<String>（默认空），指定在评论长按弹出的菜单中隐藏哪些操作项。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getHiddenCommentMenuItems()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[142]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛳᲀᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:530`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᲈᲁᛷ.java:127`（方法 `onClick`，标记 `config_read`）：`if (!((Set) ᛷᛸᛵᛴ.ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[142])).contains(String.valueOf(((Number) ((ᲇᲀᛶᛲ) obj5).ᛴᛱᛲᛵ).intValue()))) {`
  - `yyds/ᛴᛵᛵᛶ.java:103`（方法 `ᲁᲈᛳᛸ`，标记 `config_read`）：`int size = ((Set) ᛷᛸᛵᛴ.ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[142])).size();`

#### 配置 144：禁止发送空评论 —— 配置键 `disableCommentEmptyInput`

- **功能作用**：拦截评论发布接口/点击发送逻辑，阻止内容为空或纯空白字符的评论提交（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDisableCommentEmptyInput()Z` | 索引 `ᲈᛵᲇᛶ[143]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᲇᲈᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:532`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:105`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛳᲇᲈᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[143], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 146：替换评论语音资源 —— 配置键 `replaceAudioComment`

- **功能作用**：开启后可替换评论语音为本地选择的音频文件（默认 true，配合语音替换入口 Hook；相关字符串「评论语音替换入口未注入：未找到语音预览同行容器」）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getReplaceAudioComment()Z` | 索引 `ᲈᛵᲇᛶ[145]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᲇᛳᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:536`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᛲᛲᛳ.java:804`（方法 `lambda/case代码块`，标记 `config_read`）：`if (((Boolean) ᛷᛸᛵᛴ.ᛵᲇᛳᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[145])).booleanValue()) {`

#### 配置 147：评论加号长按打开语音面板 —— 配置键 `enableCommentVoicePanelLongPress`

- **功能作用**：长按评论区加号按钮直接弹出语音录制/选择面板（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getEnableCommentVoicePanelLongPress()Z` | 索引 `ᲈᛵᲇᛶ[146]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛱᛷᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:538`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:85`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛳᛱᛷᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[146], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

## 9. 下载保存、路径模板与分享面板定制（共 18 个配置项）

#### 配置 109：分享功能定制集合 —— 配置键 `shareFunction`

- **功能作用**：Set<String>（默认空），配置分享流程中启用或附加的自定义处理项。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getShareFunction()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[108]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛴᛴᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:462`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛱᲁᲁᛸ.java:143`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᲀᛴᛴᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[108], set);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 110：长按菜单隐藏项 —— 配置键 `longPressHideItems`

- **功能作用**：Set<String>（默认空），隐藏原生长按菜单中指定的项目（XML 标签「长按菜单隐藏项」）。
- **标签来源**：（XML 中文标签：`长按菜单隐藏项`）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getLongPressHideItems()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[109]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲀᛱᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:464`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛱᲁᲁᛸ.java:179`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᛲᲀᛱᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[109], set2);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 111：文件保存根目录 —— 配置键 `saveBasePath`

- **功能作用**：模块下载视频/图片/音频的基础目录路径（默认 `/sdcard/Download/`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"/sdcard/Download/"` | getter 签名 `getSaveBasePath()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[110]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛴᛱᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:466`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᲁᲀᛱ.java:271`（方法 `ᛷᲈᛸᲀ`，标记 `config_read`）：`String str2 = (String) ᛷᛸᛵᛴ.ᲀᛴᛱᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[110]);`

#### 配置 112：保存子路径命名模板 —— 配置键 `savePathTemplate`

- **功能作用**：按模板自定义保存子目录与文件名结构（支持日期、作者、作品 ID 等占位符，默认空表示仅使用根目录）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getSavePathTemplate()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[111]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛳᲀᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:468`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛳᛳᛵ.java:90`（方法 `ᛱᛸᛷᛸ`，标记 `config_read`）：`String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᛱᛳᲀᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[111])).toString();`

#### 配置 113：SAF 目录树 URI —— 配置键 `savePathTreeUri`

- **功能作用**：Android Storage Access Framework 持久化目录 Uri 字符串（用于 Android 11+ 免 root 写入自定义路径，默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getSavePathTreeUri()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[112]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᲀᛸᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:470`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛸᛸᲁᲀ.java:113`（方法 `ᲀᛵᛵᲁ`，标记 `config_read`）：`String str5 = (String) ᛷᛸᛵᛴ.ᲈᲀᛸᛲ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[112]);`

#### 配置 114：SAF 对应实际路径 —— 配置键 `savePathTreePath`

- **功能作用**：与 `savePathTreeUri` 对应的文件系统实际路径记录（默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getSavePathTreePath()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[113]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛵᲀᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:472`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛸᛸᲁᲀ.java:129`（方法 `ᲀᛵᛵᲁ`，标记 `config_read`）：`String str6 = (String) ᛷᛸᛵᛴ.ᲇᛵᲀᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[113]);`

#### 配置 115：保存文件名日期格式 —— 配置键 `saveDateFormat`

- **功能作用**：文件命名中 `{date}` 等日期占位符的格式化模板（默认 `yyyy-MM-dd_HH-mm-ss`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"yyyy-MM-dd_HH-mm-ss"` | getter 签名 `getSaveDateFormat()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[114]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᲁᛳᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:474`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛳᛳᛵ.java:4053`（方法 `ᛵᛸᛵᛴ`，标记 `config_read`）：`String str19 = (String) ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[114]);`
  - `yyds/ᛸᲀᛱᛳ.java:194`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[114]);`
  - `yyds/ᛴᛳᛳᛵ.java:4070`（方法 `ᛵᛸᛵᛴ`，标记 `config_read`）：`String str21 = (String) ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[114]);`

#### 配置 116：下载时发送系统通知 —— 配置键 `notificationDownload`

- **功能作用**：文件下载开始/完成时在系统通知栏显示下载通知（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getNotificationDownload()Z` | 索引 `ᲈᛵᲇᛶ[115]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛲᛳᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:476`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 117：保存前确认文件名 —— 配置键 `confirmFileNameBeforeSave`

- **功能作用**：每次保存文件前弹出输入框让用户确认或修改文件名（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getConfirmFileNameBeforeSave()Z` | 索引 `ᲈᛵᲇᛶ[116]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛶᛴᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:478`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 118：下载弹窗最小化状态 —— 配置键 `downloadDialogMinimized`

- **功能作用**：记住模块下载进度弹窗是否处于最小化悬浮状态（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDownloadDialogMinimized()Z` | 索引 `ᲈᛵᲇᛶ[117]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᲁᲈᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:480`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛷᲇᲈ.java:50`（方法 `ᛷᛷᲇᲈ`，标记 `config_read`）：`this.ᛸᛳᛱᛷ = ((Boolean) ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117])).booleanValue();`

#### 配置 119：下载悬浮窗位置记忆 —— 配置键 `downloadDialogLocation`

- **功能作用**：保存下载进度悬浮窗上次拖动后的屏幕坐标位置（默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getDownloadDialogLocation()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[118]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛳᛶᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:482`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲀᛱᛶ.java:289`（方法 `run`，标记 `config_read`）：`String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᛴᛳᛶᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[118])).toString();`

#### 配置 129：分享菜单添加模块功能 —— 配置键 `shareAddTool`

- **功能作用**：在抖音原生分享面板中加入模块自定义工具按钮（如无水印下载、解析、画质选择、插眼等；XML 标签「分享菜单添加模块功能」，默认 true）。
- **标签来源**：（XML 中文标签：`分享菜单添加模块功能`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getShareAddTool()Z` | 索引 `ᲈᛵᲇᛶ[128]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛶᛴᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:502`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1531`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᛶᛴᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[128], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 130：隐藏分享给好友列表 —— 配置键 `hideShareFriendList`

- **功能作用**：隐藏分享面板顶部的最近聊天好友横向列表（XML 标签「隐藏分享给好友列表」）。
- **标签来源**：（XML 中文标签：`隐藏分享给好友列表`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideShareFriendList()Z` | 索引 `ᲈᛵᲇᛶ[129]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛴᛴᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:504`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1535`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲀᛴᛴᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[129], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 131：隐藏分享私信提示 —— 配置键 `hideSharePrivateMessageTip`

- **功能作用**：隐藏分享面板中的私信提示条（XML 标签「隐藏分享私信提示」）。
- **标签来源**：（XML 中文标签：`隐藏分享私信提示`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideSharePrivateMessageTip()Z` | 索引 `ᲈᛵᲇᛶ[130]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲁᛴᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:506`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1539`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛲᲁᛴᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[130], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 132：隐藏建群并发送按钮 —— 配置键 `hideShareCreateGroupSendButton`

- **功能作用**：隐藏分享面板中的「建群并发送」按钮（XML 标签「隐藏建群并发送」）。
- **标签来源**：（XML 中文标签：`隐藏建群并发送`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideShareCreateGroupSendButton()Z` | 索引 `ᲈᛵᲇᛶ[131]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛵᛵᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:508`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1543`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛵᛵᛵᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[131], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 133：分享面板模块工具排序 —— 配置键 `shareToolOrder`

- **功能作用**：以 `|` 分隔的工具 ID 顺序控制模块注入分享面板的按钮排列（默认 `music|music_link|video|video_parse|info|quality|image|article_image|setting|ward|ward_list|video_play|share`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"music|music_link|video|video_parse|info|quality|image|article_image|setting|ward|ward_list|video_play|share"` | getter 签名 `getShareToolOrder()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[132]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛸᲇᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:510`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᲇᲇᛴ.java:25`（方法 `ᛶᛴᛵᲁ`，标记 `config_read`）：`List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᲇᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[132]), new String[]{"\|"}, 6);`

#### 配置 134：分享面板隐藏工具集合 —— 配置键 `shareToolHidden`

- **功能作用**：Set<String>（默认空），指定隐藏分享面板中的哪些工具按钮（ID 对应 `shareToolOrder`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getShareToolHidden()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[133]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲈᲁᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:512`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛲᛲᛸᲈ.java:495`（方法 `lambda/case代码块`）：`ᛷᛸᛵᛴ.ᛲᲈᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[133], set2);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 160：视频下载封装格式 —— 配置键 `videoFileType`

- **功能作用**：指定下载/转存视频的文件封装格式（字符串默认 `'默认'`，如 mp4 或原始流格式）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"默认"` | getter 签名 `getVideoFileType()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[159]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛸᛷᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:564`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛷᛱᛱ.java:360`（方法 `ᲁᲈᲁᛶ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛵᛸᛷᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[159]);`
  - `yyds/ᛷᛱᛱ.java:389`（方法 `ᲇᛸᛵᛶ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛵᛸᛷᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[159]);`

## 10. 社交聊天、消息隐私、插眼互动与个人主页增强（共 38 个配置项）

#### 配置 56：消息防撤回 —— 配置键 `recallSwitch`

- **功能作用**：拦截私信/群聊消息撤回指令，使对方撤回的消息依然保留可见（XML 标签「消息防撤回」，默认 true）。
- **标签来源**：（XML 中文标签：`消息防撤回`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getRecallSwitch()Z` | 索引 `ᲈᛵᲇᛶ[55]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛴᲈᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:356`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:46`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲇᛴᲈᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[55], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 57：禁用已读上报 —— 配置键 `disableReadSwitch`

- **功能作用**：阻止向 IM 服务器上报「消息已读」回执，让发消息方看不到你已读状态（XML 标签「禁用已读」，默认 true）。
- **标签来源**：（XML 中文标签：`禁用已读`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getDisableReadSwitch()Z` | 索引 `ᲈᛵᲇᛶ[56]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛲᛱᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:358`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:118`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛲᛲᛱᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[56], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 58：禁用输入状态上报 —— 配置键 `disableTypingSwitch`

- **功能作用**：阻止向对方发送「正在输入…」状态提示（XML 标签「禁用输入状态上报」，默认 true）。
- **标签来源**：（XML 中文标签：`禁用输入状态上报`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getDisableTypingSwitch()Z` | 索引 `ᲈᛵᲇᛶ[57]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛵᛵᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:360`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:122`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛶᛵᛵᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[57], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 59：阻止仅看一次自动销毁 —— 配置键 `blockViewOnceBurn`

- **功能作用**：拦截「仅看一次」图片/视频在查看后自动销毁的逻辑，使其可重复查看（XML 标签「阻止仅看一次自动销毁」）。
- **标签来源**：（XML 中文标签：`阻止仅看一次自动销毁`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getBlockViewOnceBurn()Z` | 索引 `ᲈᛵᲇᛶ[58]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛵᲀᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:362`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:126`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛳᛵᲀᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[58], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 60：强制开启仅看一次 —— 配置键 `forceEnableOnceView`

- **功能作用**：强制为消息开启「仅看一次」功能（可用于突破该功能在部分场景或版本中的灰度限制，XML 标签「强制开启仅看一次」）。
- **标签来源**：（XML 中文标签：`强制开启仅看一次`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getForceEnableOnceView()Z` | 索引 `ᲈᛵᲇᛶ[59]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᲀᛲᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:364`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:130`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛱᲀᛲᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[59], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 66：聊天页语音转发 —— 配置键 `audioForward`

- **功能作用**：解除聊天中语音消息不可转发的限制，支持转发语音（XML 标签「聊天页语音转发」）。
- **标签来源**：（XML 中文标签：`聊天页语音转发`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getAudioForward()Z` | 索引 `ᲈᛵᲇᛶ[65]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛸᛶᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:376`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1511`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᛸᛶᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[65], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 148：查看主页作品可见范围/状态 —— 配置键 `viewVisibility`

- **功能作用**：按 key 语义用于查看或调整主页内容可见性相关功能（boolean 默认 false，具体业务分支在 native Hook 中实现）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getViewVisibility()Z` | 索引 `ᲈᛵᲇᛶ[147]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛴᛷᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:540`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:113`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛳᛴᛷᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[147], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 163：隐藏聊天操作栏 —— 配置键 `hideChatActionBar`

- **功能作用**：隐藏聊天会话页底部或顶部指定的操作工具栏（XML 标签「隐藏聊天操作栏」）。
- **标签来源**：（XML 中文标签：`隐藏聊天操作栏`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideChatActionBar()Z` | 索引 `ᲈᛵᲇᛶ[162]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛳᲈᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:570`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:58`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛴᛳᲈᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[162], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 165：自定义摇骰子点数 —— 配置键 `customDice`

- **功能作用**：聊天发送骰子表情时弹出「选择骰子点数」对话框（含「随机」「发送」「取消」选项），可指定掷出的点数（默认 true；已核实读取于 `yyds/ᛳᛴᲁ.java:756` 字符串「摇骰子」「选择骰子点数」同方法）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getCustomDice()Z` | 索引 `ᲈᛵᲇᛶ[164]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛸᛷᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:574`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛴᲁ.java:756`（方法 `lambda/case代码块`，标记 `config_read`）：`if (((Boolean) ᛷᛸᛵᛴ.ᛸᛸᛷᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[164])).booleanValue()) {`

#### 配置 166：聊天消息始终显示时间 —— 配置键 `alwaysShowChatTime`

- **功能作用**：让聊天列表每条消息旁都直接显示时间而不按时间间隔折叠（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getAlwaysShowChatTime()Z` | 索引 `ᲈᛵᲇᛶ[165]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲁᛸᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:576`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᛱᛳ.java:281`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᲁᲁᛸᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[165], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 167：显示聊天消息具体时间 —— 配置键 `showChatMessageTime`

- **功能作用**：在聊天气泡上显示完整日期时间（配合 `chatMessageTimeTextSize`、`chatMessageTimeTextColor` 与 `chatTimeFormat`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowChatMessageTime()Z` | 索引 `ᲈᛵᲇᛶ[166]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛲᲁᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:578`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᛱᛳ.java:287`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛷᛲᲁᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[166], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 168：聊天时间字号 —— 配置键 `chatMessageTimeTextSize`

- **功能作用**：聊天消息时间文本大小（int，默认 12）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `12` | getter 签名 `getChatMessageTimeTextSize()I` | 索引 `ᲈᛵᲇᛶ[167]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᲇᛶᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:580`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᛱᛳ.java:73`（方法 `ᛶᛲᲁᲀ`）：`ᛷᛸᛵᛴ.ᛱᲇᛶᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[167], Integer.valueOf(i2));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 169：聊天时间颜色 —— 配置键 `chatMessageTimeTextColor`

- **功能作用**：聊天消息时间文本颜色色值（默认空跟随主题）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getChatMessageTimeTextColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[168]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛲᛸᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:582`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 170：聊天滑动回复手势 —— 配置键 `chatSwipeReply`

- **功能作用**：支持在聊天消息气泡上横向滑动触发回复（引用）操作（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getChatSwipeReply()Z` | 索引 `ᲈᛵᲇᛶ[169]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛷᲈᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:584`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:128`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛵᛷᲈᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[169], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 171：拦截聊天截屏通知上报 —— 配置键 `blockChatScreenshotReport`

- **功能作用**：拦截私信聊天截屏事件的上报或「对方截屏了聊天」提醒（boolean 默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getBlockChatScreenshotReport()Z` | 索引 `ᲈᛵᲇᛶ[170]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛳᛲᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:586`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛵᛸᲁ.java:123`（方法 `onCheckedChanged`）：`ᛷᛸᛵᛴ.ᛸᛳᛲᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[170], Boolean.valueOf(z));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 178：聊天时间格式模板 —— 配置键 `chatTimeFormat`

- **功能作用**：聊天时间格式化模板（默认 `yyyy-MM-dd HH:mm:ss`）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"yyyy-MM-dd HH:mm:ss"` | getter 签名 `getChatTimeFormat()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[177]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛲᛵᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:600`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᛱᛳ.java:353`（方法 `onFocusChange`）：`ᛷᛸᛵᛴ.ᲈᛲᛵᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[177], str3);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 179：隐藏消息页顶部头像状态栏 —— 配置键 `hideMessageTopAvatarStatusBar`

- **功能作用**：隐藏「消息」页顶部的在线状态/心情设置与头像横向栏（XML 标签「隐藏消息页顶部的头像/状态设置栏」）。
- **标签来源**：（XML 中文标签：`隐藏消息页顶部的头像/状态设置栏`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideMessageTopAvatarStatusBar()Z` | 索引 `ᲈᛵᲇᛶ[178]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛵᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:602`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:62`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲁᛵᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[178], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 180：隐藏互动消息快捷按钮 —— 配置键 `hideInteractionNoticeActionButtons`

- **功能作用**：隐藏「互动消息」（赞、评论、关注通知）条目右侧的快捷操作按钮（XML 标签「隐藏互动消息快捷按钮」）。
- **标签来源**：（XML 中文标签：`隐藏互动消息快捷按钮`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideInteractionNoticeActionButtons()Z` | 索引 `ᲈᛵᲇᛶ[179]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛵᛷᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:604`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:66`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲁᛵᛷᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[179], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 181：自动续火对象列表 —— 配置键 `keepFireItems`

- **功能作用**：字符串配置（默认空），指定自动发送续火消息的好友/对象列表（源码含「获取续火列表失败」「续火内容类型」「好友」「群聊」等证据）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getKeepFireItems()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[180]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲇᛸᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:606`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛵᛷᛳᛵ.java:74`（方法 `ᲈᛵᲇᛶ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᲁᲇᛸᛲ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[180]);`

#### 配置 182：自动续火群聊列表 —— 配置键 `keepFireGroups`

- **功能作用**：字符串配置（默认空），指定参与自动续火的群聊目标列表。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getKeepFireGroups()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[181]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲁᲇᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:608`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛵᛷᛳᛵ.java:44`（方法 `ᲇᛲᛲᛳ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛲᲁᲇᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[181]);`

#### 配置 186：隐藏个人主页贡献指南横幅 —— 配置键 `hideProfileContributeBanner`

- **功能作用**：隐藏个人主页出现的贡献指南标题横幅（XML 标签「隐藏个人主页贡献指南标题横幅」，默认 true）。
- **标签来源**：（XML 中文标签：`隐藏个人主页贡献指南标题横幅`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getHideProfileContributeBanner()Z` | 索引 `ᲈᛵᲇᛶ[185]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᲇᛷᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:616`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1564`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛵᲇᛷᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[185], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 187：隐藏个人主页空帖指南 —— 配置键 `hideProfileEmptyPostGuide`

- **功能作用**：隐藏个人主页无作品时显示的新手发布引导卡片（XML 标签「隐藏个人主页显示空帖子指南」，默认 true）。
- **标签来源**：（XML 中文标签：`隐藏个人主页显示空帖子指南`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getHideProfileEmptyPostGuide()Z` | 索引 `ᲈᛵᲇᛶ[186]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛲᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:618`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1568`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲇᛲᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[186], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 188：屏蔽个人主页默认打开橱窗 —— 配置键 `blockProfileDefaultShowcaseTab`

- **功能作用**：阻止进入他人/自己主页时自动选中「橱窗/商品」Tab 页（XML 标签「屏蔽个人主页默认打开橱窗」，默认 false）。
- **标签来源**：（XML 中文标签：`屏蔽个人主页默认打开橱窗`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getBlockProfileDefaultShowcaseTab()Z` | 索引 `ᲈᛵᲇᛶ[187]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲁᛳᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:620`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1572`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛲᲁᛳᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[187], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 189：隐身访问他人主页 —— 配置键 `mockProfileVisitorEnabled`

- **功能作用**：访问他人抖音主页时不留下访客记录（XML 标签「隐身访问」，默认 false）。
- **标签来源**：（XML 中文标签：`隐身访问`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getMockProfileVisitorEnabled()Z` | 索引 `ᲈᛵᲇᛶ[188]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛱᲇᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:622`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1576`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᛱᲇᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[188], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 190：主页「更多」面板增强总开关 —— 配置键 `enableProfileMorePanel`

- **功能作用**：启用个人主页右上角「更多」弹出菜单增强，注入复制 UID、口令、插眼、批量下载、回到底部等功能（XML 标签「主页『更多』面板增强」，默认 true）。
- **标签来源**：（XML 中文标签：`主页「更多」面板增强`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getEnableProfileMorePanel()Z` | 索引 `ᲈᛵᲇᛶ[189]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᛴᛸᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:624`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1560`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲀᛴᛸᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[189], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 191：主页更多面板添加复制 UID —— 配置键 `profileMorePanelUid`

- **功能作用**：在「更多」面板中加入获取/复制目标用户 UID 功能（默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getProfileMorePanelUid()Z` | 索引 `ᲈᛵᲇᛶ[190]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛵᛸᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:626`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:17`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛴᛵᛸᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[190], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 192：主页更多面板添加复制口令 —— 配置键 `profileMorePanelCommand`

- **功能作用**：在「更多」面板中加入生成/复制分享口令功能（默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getProfileMorePanelCommand()Z` | 索引 `ᲈᛵᲇᛶ[191]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛱᛱᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:628`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:21`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛶᛱᛱᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[191], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 193：主页更多面板添加插眼 —— 配置键 `profileMorePanelWard`

- **功能作用**：在「更多」面板中加入插眼（标记收藏）功能（默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getProfileMorePanelWard()Z` | 索引 `ᲈᛵᲇᛶ[192]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᲇᛷᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:630`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:25`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲈᲇᛷᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[192], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 194：主页更多面板添加批量下载 —— 配置键 `profileMorePanelBatchDownload`

- **功能作用**：在「更多」面板中加入批量下载该用户作品功能（默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getProfileMorePanelBatchDownload()Z` | 索引 `ᲈᛵᲇᛶ[193]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛳᛶᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:632`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:29`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲁᛳᛶᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[193], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 195：主页更多面板添加回到底部 —— 配置键 `profileMorePanelScrollToBottom`

- **功能作用**：在「更多」面板中加入一键滚动到作品列表底部功能（默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getProfileMorePanelScrollToBottom()Z` | 索引 `ᲈᛵᲇᛶ[194]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᲈᲁᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:634`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:33`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲈᲈᲁᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[194], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 197：显示具体粉丝数量 —— 配置键 `showFansCount`

- **功能作用**：将个人主页被「万」缩略的粉丝数显示为具体精确数字（XML 标签「显示具体粉丝数量」）。
- **标签来源**：（XML 中文标签：`显示具体粉丝数量`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getShowFansCount()Z` | 索引 `ᲈᛵᲇᛶ[196]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛷᛸᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:638`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1580`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲈᛷᛸᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[196], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 210：粉丝数量显示自定义配置 —— 配置键 `fansCountMockConfig`

- **功能作用**：自定义主页粉丝数量的显示/模拟配置字符串（默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getFansCountMockConfig()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[209]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛷᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:664`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲈᛶᛱᛳ.java:428`（方法 `lambda/case代码块`）：`ᛷᛸᛵᛴ.ᛷᛷᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[209], string6);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 216：启用聊天语音替换 —— 配置键 `enableChatVoiceReplace`

- **功能作用**：允许将聊天语音消息替换为本地音频或 TTS 合成语音发送（XML 标签「启用聊天语音替换」，默认 false）。
- **标签来源**：（XML 中文标签：`启用聊天语音替换`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getEnableChatVoiceReplace()Z` | 索引 `ᲈᛵᲇᛶ[215]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛸᛳᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:676`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᛲᛸᛳ.java:67`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`Boolean bool3 = (Boolean) ᛷᛸᛵᛴ.ᛴᛸᛳᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[215]);`

#### 配置 217：聊天加号长按打开语音面板 —— 配置键 `enableChatVoicePanelLongPress`

- **功能作用**：在聊天输入区长按「+」按钮直接打开语音替换面板（XML 标签「聊天加号长按打开语音面板」）。
- **标签来源**：（XML 中文标签：`聊天加号长按打开语音面板`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getEnableChatVoicePanelLongPress()Z` | 索引 `ᲈᛵᲇᛶ[216]` | delegate 字段 `ᛷᛸᛵᛴ.ᲀᲇᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:678`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲁᛲᛸᛳ.java:29`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲀᲇᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[216], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 218：TTS 接口密钥 —— 配置键 `ttsApiKey`

- **功能作用**：第三方语音合成（TTS）API 的密钥字符串（默认空，用于生成自定义语音消息）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getTtsApiKey()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[217]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛸᛱᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:680`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛵᛶᛴ.java:166`（方法 `compare`，标记 `config_read`）：`editText3.setText((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[217]));`

#### 配置 219：TTS 发音人/音色 —— 配置键 `ttsVoice`

- **功能作用**：TTS 合成音色名称或音色 ID（默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getTtsVoice()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[218]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛴᲈᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:682`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲈᛲᛷᛵ.java:67`（方法 `ᛲᛴᲁᛷ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛸᛴᲈᛶ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[218]);`

#### 配置 220：TTS 服务接口类型 —— 配置键 `ttsApiType`

- **功能作用**：选择使用的 TTS 接口提供方类型（int 默认 1）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `1` | getter 签名 `getTtsApiType()I` | 索引 `ᲈᛵᲇᛶ[219]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᛳᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:684`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 221：音频选择器当前路径 —— 配置键 `audioPickerPath`

- **功能作用**：记录模块内音频文件选择器上次浏览的目录路径（默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getAudioPickerPath()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[220]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᲁᲁᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:686`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᛳᛳᛵ.java:864`（方法 `ᲇᛲᛲᛳ`，标记 `config_read`）：`String str3 = (String) ᛷᛸᛵᛴ.ᲁᲁᲁᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[220]);`

## 11. 插眼（Ward）标签与昵称标签模板定制（共 4 个配置项）

> 补充 native 目标证据：Hook 单元 `yyds.ᛷᛶᲀᛲ`（`yyds/ᛷᛶᲀᛲ.java:27`）`<clinit>` 中包含明文字符串 `feed_nickname_ward_tag`，对应在视频/昵称区域注入 Ward 标签的抖音组件标识。此外 Flux 右侧/组件 Hook `yyds/ᛳᛵᛳᛳ.java:127,177` 直接 Hook `com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister` 等注册器并在回调中读取 `wardLabelTemplate` 等模板配置。

#### 配置 75：插眼/Ward 标签文本模板 —— 配置键 `wardLabelTemplate`

- **功能作用**：自定义在视频昵称旁或组件上显示的 Ward 标签文案模板（默认 `${category}`，使用 `${category}` 变量代入分类名；在 Flux 组件 Hook `yyds/ᛳᛵᛳᛳ.java:127,177` 附近读取）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"${category}"` | getter 签名 `getWardLabelTemplate()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[74]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛵᛱᛲ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:394`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 2 处，列出前 2 处）**：
  - `yyds/ᛳᛵᛳᛳ.java:127`（mode `after`）：类 `com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister`
  - `yyds/ᛳᛵᛳᛳ.java:177`（mode `after`）：类 `com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲈᲀᛸᛱ.java:116`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`editText6.setText((String) ᛷᛸᛵᛴ.ᛲᛵᛱᛲ.ᛶᛴᛵᲁ(r5[74]));`

#### 配置 76：启用 Ward 标签 —— 配置键 `wardLabelEnabled`

- **功能作用**：开启 Ward（插眼分类标签）在昵称栏/标签栏上的显示（boolean 默认 false）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getWardLabelEnabled()Z` | 索引 `ᲈᛵᲇᛶ[75]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛷᲀᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:396`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 77：Ward 标签文字颜色 —— 配置键 `wardLabelTextColor`

- **功能作用**：自定义 Ward 标签文字颜色（默认 `#FFFFFFFF` 白色）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"#FFFFFFFF"` | getter 签名 `getWardLabelTextColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[76]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛷᛵᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:398`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 78：Ward 标签背景颜色 —— 配置键 `wardLabelBackgroundColor`

- **功能作用**：自定义 Ward 标签背景底色（默认 `#33FFFFFF` 半透明白色）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `"#33FFFFFF"` | getter 签名 `getWardLabelBackgroundColor()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[77]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛸᛷᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:400`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

## 12. 搜索、设置页入口与小游戏/广告拦截（共 7 个配置项）

> 补充 Java 层已明文核实的内置拦截（不单独占用 228 开关键）：在 `yyds/ᛵᲁᛴᛶ.java:404` Hook 了抖音短剧内插广告组件 **`com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent.checkCanInsert`**（类名 `:390`、方法名 `:401` 明文）。回调链 byte 12（`yyds/ᛳᛳᲀᲀ.java:342`）→ byte 25（`:671`）将 `checkCanInsert` 的返回值强制设置为 `Boolean.FALSE`，直接阻止短剧内插广告插入。

#### 配置 177：隐藏搜索页右下角 AI 抖音 —— 配置键 `hideSearchWithAi`

- **功能作用**：隐藏搜索页右下角的「AI 抖音」悬浮入口按钮（XML 标签「隐藏搜索页右下角AI抖音」）。
- **标签来源**：（XML 中文标签：`隐藏搜索页右下角AI抖音`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideSearchWithAi()Z` | 索引 `ᲈᛵᲇᛶ[176]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᲈᛸᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:598`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:106`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛵᲈᛸᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[176], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 183：自动跳过章节广告 —— 配置键 `autoSkipChapterAd`

- **功能作用**：看视频章节/章节推广内容时自动跳转到下一章或跳过章节广告段（XML 标签「自动跳过章节广告」，默认 true）。
- **标签来源**：（XML 中文标签：`自动跳过章节广告`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getAutoSkipChapterAd()Z` | 索引 `ᲈᛵᲇᛶ[182]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛱᲈᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:610`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1551`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲈᛱᲈᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[182], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 184：拦截小程序广告 —— 配置键 `blockMiniappAd`

- **功能作用**：拦截小程序/小游戏推广广告卡片或弹窗（boolean 默认 true）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getBlockMiniappAd()Z` | 索引 `ᲈᛵᲇᛶ[183]` | delegate 字段 `ᛷᛸᛵᛴ.None`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:612`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 185：小游戏免广告直接领奖励 —— 配置键 `miniGameAdFreeReward`

- **功能作用**：在小游戏激励广告场景实现免看广告直接获取奖励并过滤广告弹窗（XML 标签「广告过滤与免广告奖励」，默认 true）。
- **标签来源**：（XML 中文标签：`广告过滤与免广告奖励`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getMiniGameAdFreeReward()Z` | 索引 `ᲈᛵᲇᛶ[184]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᲇᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:614`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 196：搜索页内容过滤集合 —— 配置键 `searchPageFilter`

- **功能作用**：Set<String>（默认空），按配置的关键词/类型过滤搜索结果页中的特定条目。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `set` | 默认值 `[]` | getter 签名 `getSearchPageFilter()Ljava/util/Set;` | 索引 `ᲈᛵᲇᛶ[195]` | delegate 字段 `ᛷᛸᛵᛴ.ᲇᲇᛲᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:636`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1153`（方法 `ᛶᛴᛵᲁ`）：`ᛷᛸᛵᛴ.ᲇᲇᛲᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[195], linkedHashSet4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 226：隐藏设置页面 AI 搜索 —— 配置键 `hideSettingPageAiSearch`

- **功能作用**：隐藏抖音设置页面中的「AI 搜索」入口（XML 标签「隐藏设置页面AI搜索」）。
- **标签来源**：（XML 中文标签：`隐藏设置页面AI搜索`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideSettingPageAiSearch()Z` | 索引 `ᲈᛵᲇᛶ[225]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᲀᛵᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:696`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:110`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛶᲀᛵᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[225], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 227：模块设置页分组折叠状态 —— 配置键 `settingCollapsedGroups`

- **功能作用**：保存模块自身设置界面中用户折叠了哪些功能分组（分隔字符串，默认空）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getSettingCollapsedGroups()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[226]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲁᲈᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:698`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛱᛶᲀᲁ.java:968`（方法 `ᲁᛵᛵᛶ`，标记 `config_read`）：`List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᲁᲈᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[226]), new String[]{"\|"}, 6);`

## 13. 直播间界面、画质、后台播放与挂件隐藏（共 12 个配置项）

#### 配置 198：直播间显示具体人数 —— 配置键 `liveRealCount`

- **功能作用**：将直播间人气值/在线人数的缩写显示替换为精确在线人数（XML 标签「直播间显示具体人数」）。
- **标签来源**：（XML 中文标签：`直播间显示具体人数`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveRealCount()Z` | 索引 `ᲈᛵᲇᛶ[197]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛳᛸᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:640`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1584`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛶᛳᛸᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[197], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 199：显示直播间详细信息 —— 配置键 `showLiveRoomInfo`

- **功能作用**：在直播间展示房间扩展信息面板（XML 标签「直播间信息」，默认 true）。
- **标签来源**：（XML 中文标签：`直播间信息`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getShowLiveRoomInfo()Z` | 索引 `ᲈᛵᲇᛶ[198]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛸᲁᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:642`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1592`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛴᛸᲁᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[198], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 200：移动数据后台继续播放直播 —— 配置键 `keepLivePlayingOnMobileBackground`

- **功能作用**：解除宿主在非 Wi-Fi（移动流量）环境下切后台自动暂停直播的限制（XML 标签「流量后台继续播放直播」）。
- **标签来源**：（XML 中文标签：`流量后台继续播放直播`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getKeepLivePlayingOnMobileBackground()Z` | 索引 `ᲈᛵᲇᛶ[199]` | delegate 字段 `ᛷᛸᛵᛴ.ᲁᛲᛲᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:644`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1600`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲁᛲᛲᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[199], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 201：直播听播模式 —— 配置键 `enableLiveListenMode`

- **功能作用**：开启直播纯音频/听播模式增强（类似后台听视频，关闭画面渲染只保留声音，XML 标签「直播听播模式」）。
- **标签来源**：（XML 中文标签：`直播听播模式`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getEnableLiveListenMode()Z` | 索引 `ᲈᛵᲇᛶ[200]` | delegate 字段 `ᛷᛸᛵᛴ.ᛱᛷᛳᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:646`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1596`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛱᛷᛳᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[200], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 202：直播默认画质模式 —— 配置键 `liveQualityMode`

- **功能作用**：配置直播间默认清晰度档位（int 默认 0，对应自动/蓝光/超清/原画等）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getLiveQualityMode()I` | 索引 `ᲈᛵᲇᛶ[201]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛴᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:648`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:461`（方法 `ᲈᛵᲇᛶ`）：`ᛷᛸᛵᛴ.ᛴᛴᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[201], Integer.valueOf(i11));`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 203：上次选择的直播画质名称 —— 配置键 `liveLastQualityName`

- **功能作用**：持久化记录上次选择的直播间画质档位名称（默认空，用于下次进直播间自动恢复）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getLiveLastQualityName()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[202]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛴᲇᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:650`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛳᛴᲁ.java:1060`（方法 `lambda/case代码块`）：`ᛷᛸᛵᛴ.ᛲᛴᲇᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[202], str7);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 204：隐藏直播礼物横幅 —— 配置键 `liveHideGiftTray`

- **功能作用**：Hook `com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget` 及 `...vs.tray.view.VSGiftTrayWidget`，隐藏直播间礼物横幅托盘（XML 标签「隐藏礼物横幅」）。
- **标签来源**：（XML 中文标签：`隐藏礼物横幅`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveHideGiftTray()Z` | 索引 `ᲈᛵᲇᛶ[203]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᲀᛳᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:652`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛶᲁᛶᛴ.java:34`（mode `unknown`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1604`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛲᲀᛳᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[203], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 205：隐藏直播礼物特效 —— 配置键 `liveHideGiftEffect`

- **功能作用**：Hook `com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget` 等礼物特效组件，屏蔽全屏/连击礼物动画（XML 标签「隐藏礼物特效」）。
- **标签来源**：（XML 中文标签：`隐藏礼物特效`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveHideGiftEffect()Z` | 索引 `ᲈᛵᲇᛶ[204]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛴᲈᲁ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:654`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛶᲁᛶᛴ.java:34`（mode `unknown`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1608`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛷᛴᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[204], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 206：隐藏直播公屏弹幕 —— 配置键 `liveHidePublicScreen`

- **功能作用**：Hook `com.bytedance.android.livesdk.interactivity.publicscreen.framework.PublicScreenBaseWidget`，隐藏直播间公屏聊天消息流（XML 标签「隐藏公屏弹幕」）。
- **标签来源**：（XML 中文标签：`隐藏公屏弹幕`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveHidePublicScreen()Z` | 索引 `ᲈᛵᲇᛶ[205]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛳᛲᛸ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:656`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛶᲁᛶᛴ.java:34`（mode `unknown`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1612`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᛳᛲᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[205], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 207：隐藏直播榜单与粉丝团 —— 配置键 `liveHideRank`

- **功能作用**：Hook `FansRankListAnimationWidget` 与 `LynxRankEntrancePlaceholderWidget`，隐藏小时榜/粉丝团榜单入口与动画（XML 标签「隐藏榜单与粉丝团」）。
- **标签来源**：（XML 中文标签：`隐藏榜单与粉丝团`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveHideRank()Z` | 索引 `ᲈᛵᲇᛶ[206]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᲀᲀᛱ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:658`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛶᲁᛶᛴ.java:34`（mode `unknown`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1616`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛴᲀᲀᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[206], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 208：隐藏直播购物袋与带货提示 —— 配置键 `liveHideCommerce`

- **功能作用**：Hook `LiveCommerceTipsWidget`、`AudienceCommerceWrapper`、`AnchorCommerceWrapper`，屏蔽直播间购物袋、商品讲解卡与带货横幅（XML 标签「隐藏购物袋与带货提示」）。
- **标签来源**：（XML 中文标签：`隐藏购物袋与带货提示`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveHideCommerce()Z` | 索引 `ᲈᛵᲇᛶ[207]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛸᛶᲇ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:660`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛶᲁᛶᛴ.java:34`（mode `unknown`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1620`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛷᛸᛶᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[207], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 209：隐藏直播推广入口 —— 配置键 `liveHideAd`

- **功能作用**：Hook `com.bytedance.android.livesdk.room.placeholder.behavior.AudienceLiveAdWrapper`，隐藏直播间广告与商业化推广浮层（XML 标签「隐藏直播推广入口」）。
- **标签来源**：（XML 中文标签：`隐藏直播推广入口`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getLiveHideAd()Z` | 索引 `ᲈᛵᲇᛶ[208]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᛷᛲᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:662`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᛶᲁᛶᛴ.java:34`（mode `unknown`）：目标在 native/描述符参数中解析
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᲁᛲᛸᛳ.java:57`（方法 `ᛸᛳᛱᛷ`，标记 `config_read`）：`Boolean bool = (Boolean) ᛷᛸᛵᛴ.ᛷᛷᛲᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[208]);`

## 14. 全局主题、DPI 缩放、系统状态栏/导航栏与透明效果（共 7 个配置项）

#### 配置 61：顶部状态栏透明 —— 配置键 `mainTopTransparentSwitch`

- **功能作用**：将首页/主页面系统状态栏背景设为透明，实现沉浸式画面（XML 标签「状态栏透明」，默认 true）。
- **标签来源**：（XML 中文标签：`状态栏透明`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getMainTopTransparentSwitch()Z` | 索引 `ᲈᛵᲇᛶ[60]` | delegate 字段 `ᛷᛸᛵᛴ.ᛵᛵᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:366`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:82`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛵᛵᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[60], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 62：底部区域透明 —— 配置键 `mainBottomTransparentSwitch`

- **功能作用**：将底部导航区域背景设为透明（XML 标签「底部透明」，默认 true）。
- **标签来源**：（XML 中文标签：`底部透明`）
- **配置规格**：类型 `boolean` | 默认值 `true` | getter 签名 `getMainBottomTransparentSwitch()Z` | 索引 `ᲈᛵᲇᛶ[61]` | delegate 字段 `ᛷᛸᛵᛴ.ᲈᛵᛷᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:368`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:114`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᲈᛵᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[61], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 63：系统导航栏透明 —— 配置键 `navigationTransparentSwitch`

- **功能作用**：将 Android 底部三大金刚/手势导航栏设为透明（XML 标签「导航栏透明」，默认 false）。
- **标签来源**：（XML 中文标签：`导航栏透明`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getNavigationTransparentSwitch()Z` | 索引 `ᲈᛵᲇᛶ[62]` | delegate 字段 `ᛷᛸᛵᛴ.ᛶᛱᲇᛶ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:370`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᛸᲀᲀᲁ.java:134`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛶᛱᲇᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[62], (Boolean) obj);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 64：隐藏系统导航栏 —— 配置键 `hideNavigationSwitch`

- **功能作用**：隐藏 Android 系统底部导航栏（沉浸式全屏，XML 标签「隐藏导航栏」）。
- **标签来源**：（XML 中文标签：`隐藏导航栏`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideNavigationSwitch()Z` | 索引 `ᲈᛵᲇᛶ[63]` | delegate 字段 `ᛷᛸᛵᛴ.ᛸᛷᛶᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:372`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1503`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛸᛷᛶᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[63], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 65：隐藏系统状态栏 —— 配置键 `hideStatusBarSwitch`

- **功能作用**：隐藏 Android 顶部系统状态栏（时间、电量、信号栏，XML 标签「隐藏状态栏」）。
- **标签来源**：（XML 中文标签：`隐藏状态栏`）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getHideStatusBarSwitch()Z` | 索引 `ᲈᛵᲇᛶ[64]` | delegate 字段 `ᛷᛸᛵᛴ.ᛳᛶᲇᛵ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:374`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - 设置持久化写入位置（非业务读取，供跳转核对）：`yyds/ᲇᲁᲇᲁ.java:1507`（方法 `ᛷᲈᛸᲀ`）：`ᛷᛸᛵᛴ.ᛳᛶᲇᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[64], (Boolean) obj4);`
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

#### 配置 161：主题/夜间模式模式值 —— 配置键 `themeMode`

- **功能作用**：控制模块强制应用的界面主题模式（int 默认 0 跟随系统/默认，1/2 对应浅色/深色等，由 native 在 Activity 创建时注入）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getThemeMode()I` | 索引 `ᲈᛵᲇᛶ[160]` | delegate 字段 `ᛷᛸᛵᛴ.ᛷᲈᲈᛳ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:566`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛲᲈᲁᛷ.java:482`（方法 `onClick`，标记 `config_read`）：`int iIntValue = ((Number) ᛷᛸᛵᛴ.ᛷᲈᲈᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[160])).intValue();`

#### 配置 162：全局 DPI 缩放比例 —— 配置键 `globalDpi`

- **功能作用**：修改宿主 `Resources` 密度 DPI，全局放大或缩小抖音界面元素尺寸（int 默认 0 不修改，XML 标签「全局 DPI」。Hook 符号 `getDensityModifyDispatcher` 与主页 Activity `attachBaseContext`，Java 安装点 `yyds/ᛱᲁᛳᛴ.java:18,24`，配置读取在 native DPI 工具类中）。
- **标签来源**：（XML 中文标签：`全局 DPI`）
- **配置规格**：类型 `int` | 默认值 `0` | getter 签名 `getGlobalDpi()I` | 索引 `ᲈᛵᲇᛶ[161]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛴᛶᛴ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:568`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **关联的 Hook 安装点（共 2 处，列出前 2 处）**：
  - `yyds/ᛱᲁᛳᛴ.java:18`（mode `after`）：符号键 `getDensityModifyDispatcher`
  - `yyds/ᛱᲁᛳᛴ.java:24`（mode `before`）：方法 `attachBaseContext`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - **Native 实现说明**：业务 Hook 逻辑在 `libnative.so` 的 Dex2C 方法体内执行（`implementation="native"`），Java 反编译源码中不存在该开关的非设置业务读取语句。

## 15. 模块自身调试、网络日志与 AB 实验参数覆盖（共 3 个配置项）

#### 配置 67：模块调试日志开关 —— 配置键 `debug`

- **功能作用**：开启模块内部诊断与跳过策略日志输出（例如 `keepUnavailableFollowFeed` 触发时输出「已忽略首页推荐非公开召回/缓存修正策略」详细日志；已核实 native getter `ᛶᛱᛳᛸ()` 于 `yyds/ᛳᛳᲀᲀ.java:385` 门控日志打印）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getDebug()Z` | 索引 `ᲈᛵᲇᛶ[66]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛸᛱᛷ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:378`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **已核实 native getter**：`ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()`（在 `yyds/ᛷᛸᛵᛴ.java:1488` 声明为 `native`）
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛳᛳᲀᲀ.java:385`（方法 `ᲁᲈᲁᛶ`，标记 `config_read_callback`）：`if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {` — 日志开关 ᛷᛸᛵᛴ.ᛶᛱᛳᛸ() 为 true 时输出调试日志
  - `yyds/ᛴᲀᲈᲀ.java:58`（方法 `onLongClick`，标记 `config_read`）：`linearLayout.addView(ᲁᛲᲇᛳ.ᲇᲀᛴᛸ(context, "启用调试日志", ᛷᛸᛵᛴ.ᛶᛱᛳᛸ(), new ᛴᲈᛶᛱ((byte) 4)));`
  - `yyds/ᛴᛲᛴᛲ.java:53`（方法 `ᲀᛵᛵᲁ`，标记 `config_read`）：`if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ() && strConcat.length() != 0) {`
  - `yyds/ᛴᛳᛳᛵ.java:3978`（方法 `ᛲᲀᛳᛶ`，标记 `config_read`）：`if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ() && str3.length() != 0) {`

#### 配置 68：网络请求日志 —— 配置键 `networkRequestLog`

- **功能作用**：Hook `com.bytedance.retrofit2.CallServerInterceptor.intercept`（Retrofit2 网络拦截器链入口），抓取抖音接口请求 URL、参数与响应信息输出日志。已核实读取行 `yyds/ᛳᛴᲁ.java:672`。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `boolean` | 默认值 `false` | getter 签名 `getNetworkRequestLog()Z` | 索引 `ᲈᛵᲇᛶ[67]` | delegate 字段 `ᛷᛸᛵᛴ.ᛲᛶᲀᲀ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:380`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制（已核实）**：精确目标类与方法（Java 明文双确认）：**`com.bytedance.retrofit2.CallServerInterceptor.intercept`**（类名字符串 `yyds/ᲈᛶᛲᲇ.java:11`，方法名 `:27`，参数类型 `Interceptor$Chain` `:28`，返回类型 `SsResponse` `:29`，Hook 安装 `:30`）。在 Hook 回调 `yyds/ᛳᛴᲁ.java:672` 读取本配置决定是否打印网络请求日志。
- **关联的 Hook 安装点（共 1 处，列出前 1 处）**：
  - `yyds/ᲈᛶᛲᲇ.java:30`（mode `unknown`）：类 `com.bytedance.retrofit2.CallServerInterceptor`，方法 `intercept`
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛴᲀᲈᲀ.java:59`（方法 `onLongClick`，标记 `config_read`）：`linearLayout.addView(ᲁᛲᲇᛳ.ᲇᲀᛴᛸ(context, "启用网络请求日志", ((Boolean) ᛷᛸᛵᛴ.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[67])).booleanValue(), new ᛴᲈᛶᛱ((byte) 5)));`
  - `yyds/ᛳᛴᲁ.java:672`（方法 `ᲁᲈᲁᛶ`，标记 `config_read`）：`if (((Boolean) ᛷᛸᛵᛴ.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[67])).booleanValue() && (obj2 = r25.ᲈᛵᲇᛶ.get(0)) != null) {`

#### 配置 228：AB 实验参数覆盖规则 —— 配置键 `abTestOverrides`

- **功能作用**：字符串规则配置（默认空），用于对抖音 AB 实验/设置中心参数进行自定义覆盖（与 `disableNewLongPressPlayControlMode` 一样走实验参数拦截机制，规则解析在 native）。
- **标签来源**：（`ui_label`: `null`；中文名按 key 语义命名）
- **配置规格**：类型 `string` | 默认值 `""`（空字符串） | getter 签名 `getAbTestOverrides()Ljava/lang/String;` | 索引 `ᲈᛵᲇᛶ[227]` | delegate 字段 `ᛷᛸᛵᛴ.ᛴᛶᛳᲈ`
- **注册声明位置**：`yyds/ᛷᛸᛵᛴ.java:700`（`implementation` 标记为 `native`：业务 Hook/回调或配置访问器经 Dex2C 编译进 libnative.so（implementation=native）；Java 层可见配置注册、设置绑定以及部分读取/回调）
- **Hook 目标与实现机制**：业务 Hook 目标在 native 侧注册与执行（`implementation=native`）；具体目标可对照第 17 章的 64 个 native Hook 安装单元与第 18 章的符号目标键中文标签表。
- **具体实现 Java 源码位置**（相对于 `source_decoded/sources/`）：
  - `yyds/ᛸᛳᛶᲁ.java:174`（方法 `ᲈᛵᲇᛶ`，标记 `config_read`）：`String str = (String) ᛷᛸᛵᛴ.ᛴᛶᛳᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[227]);`

## 16. Java 层 Hook 安装点全表（42 个 `java_hook_call`）

| # | 源码位置 (`source_decoded/sources/`) | 调用的 Hook API | 模式 | 目标类 / 符号键 / 目标方法 | 关联配置键或中文提示 | impl_type（回调实现） |
|---|---|---|---|---|---|---|
| 1 | `yyds/ᛱᲁᛳᛴ.java:18` | `yyds.ᛳᛲᛴᲀ.ᲁᛱᲇᛳ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)Lyyds/ᛲᛱᛴᲀ;` | `after` | sym:`getDensityModifyDispatcher` | `globalDpi` | `java`（java） |
| 2 | `yyds/ᛱᲁᛳᛴ.java:24` | `yyds.ᛳᛲᛴᲀ.ᛵᲇᛴᲇ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | `.` `attachBaseContext` | `globalDpi` | `java`（java） |
| 3 | `yyds/ᛲᛴᛷᛶ.java:55` | `io.github.libxposed.api.XposedModule.hook(Executable)` | `replace` | sym:`getCommentDiggCountFormatCallers` | 评论点赞真实数量（拦截格式化及调用者方法） | `java`（unknown） |
| 4 | `yyds/ᛲᛴᛷᛶ.java:59` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getCommentDiggGlobalCountFormatter` | `showCommentDiggRealCount` | `java`（java） |
| 5 | `yyds/ᛲᛴᛷᛶ.java:69` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getCommentLegacyDiggCountFormatter` | `showCommentDiggRealCount` | `java`（java） |
| 6 | `yyds/ᛳᛲᛴᲀ.java:85` | `yyds.ᛳᛲᛴᲀ.ᲁᲈᲁᛶ(Ljava/lang/reflect/Method;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;Lyyds/ᲀ…` | `replace` | `android.view.ViewGroup` `.` `onMeasure` | 聊天消息底部提示尺寸刷新/布局测量（ViewGroup onMeasure） | `native`（native） |
| 7 | `yyds/ᛳᛲᛴᲀ.java:86` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | `android.view.ViewGroup` `.` `dispatchDraw` | 宿主 ViewGroup.draw/dispatchDraw 绘制拦截 | `native`（native） |
| 8 | `yyds/ᛳᛲᛴᲀ.java:87` | `yyds.ᛳᛲᛴᲀ.ᛵᲇᛴᲇ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getFlareChatHostRefresh` | 聊天消息底部提示尺寸刷新 \| 符号键:getFlareChatHostRefresh | `native`（native） |
| 9 | `yyds/ᛳᛵᛳᛳ.java:127` | `yyds.ᛳᛲᛴᲀ.ᛸᛳᛶᲁ(Lyyds/ᛴᛳᲁᛳ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | `com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister` | `wardLabelTemplate` | `native`（native） |
| 10 | `yyds/ᛳᛵᛳᛳ.java:177` | `yyds.ᛳᛲᛴᲀ.ᛸᛳᛶᲁ(Lyyds/ᛴᛳᲁᛳ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | `com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister` | `wardLabelTemplate` | `native`（native） |
| 11 | `yyds/ᛵᲁᛴᛶ.java:97` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`backRefreshStrategy` | `disableBackRefresh` | `java`（java） |
| 12 | `yyds/ᛵᲁᛴᛶ.java:116` | `yyds.ᛳᛲᛴᲀ.ᲁᛱᲇᛳ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)Lyyds/ᛲᛱᛴᲀ;` | `after` | sym:`backPressInterceptor` | `disableBackRefresh` | `java`（java） |
| 13 | `yyds/ᛵᲁᛴᛶ.java:119` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getHomeFeedSafetyRecallResult` | `keepUnavailableFollowFeed` | `java`（java） |
| 14 | `yyds/ᛵᲁᛴᛶ.java:120` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getHomeFeedCacheReviseStrategy` | `keepUnavailableFollowFeed` | `java`（java） |
| 15 | `yyds/ᛵᲁᛴᛶ.java:121` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getHomeFeedPrivacyRecall` | `keepUnavailableFollowFeed` | `java`（java） |
| 16 | `yyds/ᛵᲁᛴᛶ.java:122` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getHomeFeedErrorAutoSkip` | `keepUnavailableFollowFeed` | `java`（java） |
| 17 | `yyds/ᛵᲁᛴᛶ.java:178` | `yyds.ᛳᛲᛴᲀ.ᛵᲇᛴᲇ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getFollowAidCheckToastHandler` | `keepUnavailableFollowFeed` | `java`（java） |
| 18 | `yyds/ᛵᲁᛴᛶ.java:181` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getFollowColdCacheAidRemove` | `keepUnavailableFollowFeed` | `java`（java） |
| 19 | `yyds/ᛵᲁᛴᛶ.java:194` | `yyds.ᛳᛲᛴᲀ.ᲁᲈᛳᛸ(Lyyds/ᛳᲁᛲᲁ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | `com.ss.android.ugc.aweme.flux.register.leftbottom.FeedBellowDescTimeComponentRegister` | `timeText` | `java`（java） |
| 20 | `yyds/ᛵᲁᛴᛶ.java:208` | `yyds.ᛳᛲᛴᲀ.ᛲᛲᛸᲈ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᛵᲀᛷᛸ;)V` | `replace` | 见同方法字符串证据 | `timeText`, `timePattern`, `timeTextTemplate`, `timeTextSize`, `timeTextColor` | `java`（unknown） |
| 21 | `yyds/ᛵᲁᛴᛶ.java:223` | `yyds.ᛳᛲᛴᲀ.ᛲᛲᛸᲈ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᛵᲀᛷᛸ;)V` | `replace` | 见同方法字符串证据 | `rightWord` | `java`（unknown） |
| 22 | `yyds/ᛵᲁᛴᛶ.java:225` | `yyds.ᛳᛲᛴᲀ.ᛷᲈᛸᲀ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | sym:`getBaseListFragmentPanelHandleDoubleClick` | 视频双击 \| 视频暂停 \| 符号键:getBaseListFragmentPanelH… | `java`（java） |
| 23 | `yyds/ᛵᲁᛴᛶ.java:226` | `yyds.ᛳᛲᛴᲀ.ᛷᲈᛸᲀ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | sym:`getFamiliarRecommendShow` | 隐藏点击推荐 \| 视频暂停 \| 符号键:getFamiliarRecommendSho… | `java`（java） |
| 24 | `yyds/ᛵᲁᛴᛶ.java:227` | `yyds.ᛳᛲᛴᲀ.ᛷᲈᛸᲀ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | sym:`getFamiliarRecommend` | 点击推荐 \| 视频暂停 \| 符号键:getFamiliarRecommend | `native`（native） |
| 25 | `yyds/ᛵᲁᛴᛶ.java:230` | `yyds.ᛳᛲᛴᲀ.ᛵᛷᛶ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getHomeStartRecordAbility` | 拍摄 \| 视频暂停 \| 符号键:getHomeStartRecordAbility | `native`（native） |
| 26 | `yyds/ᛵᲁᛴᛶ.java:246` | `yyds.ᛳᛲᛴᲀ.ᛵᛷᛶ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getAutoPlayComponentViewModel` | 宿主原生自动连播 \| 恢复播放 \| 符号键:getAutoPlayComponentV… | `native`（native） |
| 27 | `yyds/ᛵᲁᛴᛶ.java:266` | `yyds.ᛳᛲᛴᲀ.ᲀᛵᛵᲁ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | sym:`getFeedUIPlayListener` | 播放完成处理 \| 符号键:getFeedUIPlayListener | `native`（native） |
| 28 | `yyds/ᛵᲁᛴᛶ.java:277` | `io.github.libxposed.api.XposedModule.hook(Executable)` | `replace` | sym:`getPhotoPlayFinishCallback` | 图文播放完成处理 \| 播放完成处理 \| 符号键:getPhotoPlayFinishC… | `java`（unknown） |
| 29 | `yyds/ᛵᲁᛴᛶ.java:280` | `io.github.libxposed.api.XposedModule.hook(Executable)` | `replace` | 见同方法字符串证据 | 播放完成处理 \| 点返回刷新视频 \| 返回面板拦截 | `java`（unknown） |
| 30 | `yyds/ᛵᲁᛴᛶ.java:342` | `yyds.ᛳᛲᛴᲀ.ᲈᛴᛱᲇ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | sym:`getFeedLongPressHelper` | 长按 \| 长按手势 \| 符号键:getFeedLongPressHelper | `native`（native） |
| 31 | `yyds/ᛵᲁᛴᛶ.java:370` | `yyds.ᛳᛲᛴᲀ.ᲁᲈᛳᛸ(Lyyds/ᛳᲁᛲᲁ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | `com.bytedance.ies.abmock.ABManager` `.` `getIntValue` | `disableNewLongPressPlayControlMode` | `java`（java） |
| 32 | `yyds/ᛵᲁᛴᛶ.java:386` | `yyds.ᛳᛲᛴᲀ.ᛵᛷᛶ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getInterceptResumeDefaultState` | 符号键:getInterceptResumeDefaultState（播放/进度恢复拦截） | `java`（java） |
| 33 | `yyds/ᛵᲁᛴᛶ.java:387` | `yyds.ᛳᛲᛴᲀ.ᛶᛱᛳᛸ(Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | sym:`FeedAllScreenHelper_resizeView` | `preventVideoOverflow`, `preventVideoVerticalOverflow` | `java`（java） |
| 34 | `yyds/ᛵᲁᛴᛶ.java:388` | `yyds.ᛳᛲᛴᲀ.ᲁᛱᲇᛳ(Lyyds/ᲁᛷᲁᛳ;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)Lyyds/ᛲᛱᛴᲀ;` | `after` | sym:`getPhotoFeedResizeView` | `preventPhotoOverflow` | `java`（java） |
| 35 | `yyds/ᛵᲁᛴᛶ.java:404` | `yyds.ᛳᛲᛴᲀ.ᲁᲈᛳᛸ(Lyyds/ᛳᲁᛲᲁ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | `com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent` `.` `checkCanInsert` | 短剧内插广告拦截（PlayletInnerInsertAdComponent.checkC… | `java`（java） |
| 36 | `yyds/ᲀᲀᲀᲇ.java:50` | `io.github.libxposed.api.XposedModule.hook(Executable)` | `replace` | sym:`getFeedRightCountFormatter` | `showFeedRightRealCount` | `java`（unknown） |
| 37 | `yyds/ᲀᲀᲀᲇ.java:55` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getFeedRightCountFormatter` | `showFeedRightRealCount` | `native`（native） |
| 38 | `yyds/ᲀᲀᲀᲇ.java:58` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getFeedRightCollectCountFormatter` | `showFeedRightRealCount` | `native`（native） |
| 39 | `yyds/ᲈᛴᛸᛸ.java:69` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getUserMockMutual` | 互关数量 \| 符号键:getUserMockMutual | `java`（java） |
| 40 | `yyds/ᲈᛴᛸᛸ.java:70` | `yyds.ᛳᛲᛴᲀ.ᛵᲇᛴᲇ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `before` | 见同方法字符串证据 | （内置/无单一开关键） | `java`（java） |
| 41 | `yyds/ᲈᛴᛸᛸ.java:80` | `yyds.ᛳᛲᛴᲀ.ᛲᛴᲁᛷ(Ljava/lang/reflect/Member;Lyyds/ᛴᲈᛵᛷ;Lyyds/ᲀᛸᲁᛱ;)V` | `after` | sym:`getUserMockMutual` | 互关数量 \| 符号键:getUserMockMutual | `java`（java） |
| 42 | `yyds/ᲈᛶᛲᲇ.java:30` | `yyds.ᛳᛲᛴᲀ.ᲁᲈᛳᛸ(Lyyds/ᛳᲁᛲᲁ;Lyyds/ᲀᛸᲁᛱ;)V` | `unknown` | `com.bytedance.retrofit2.CallServerInterceptor` `.` `intercept` | `networkRequestLog` | `java`（java） |

注：42 个 Java Hook 安装点中有 42 个已验证 `line` 对应行均包含模块 Hook 桥调用（`yyds.ᛳᛲᛴᲀ` 的重载、`XposedModule.hook` 等）。对于 `sym:xxx` 形式的目标，具体宿主类由 `yyds.ᛸᛳᛱ` 通过 native 哈希映射表在运行时解析。第 1、2、30、41 行等处的精确目标说明见前文对应功能条目及第 19 章抽查深读。

## 17. Native（Dex2C）Hook 安装单元全表（64 个 `native_hook_unit`）与已查明目标

### 17.1 字符串证据中明确出现的抖音/字节类名全清单

综合 `hooks_catalog.json` 中的 `target_class`、`candidate_target_classes` 以及方法字符串常量，共提取到 **21 个**去重 `com.ss.android.*` / `com.bytedance.*` 类名（不含纯接口签名泛型或内部匿名后缀，其中包含少量 Hook 参数/返回值类型如 `SsResponse`、`Interceptor$Chain`、`IFluxComponentRegister`，均如实保留）：

- `com.bytedance.android.livesdk.chatroom.viewmodule.LiveCommerceTipsWidget`
- `com.bytedance.android.livesdk.chatroom.widget.FansRankListAnimationWidget`
- `com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget`
- `com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget`
- `com.bytedance.android.livesdk.gift.vs.tray.view.VSGiftTrayWidget`
- `com.bytedance.android.livesdk.interactivity.publicscreen.framework.PublicScreenBaseWidget`
- `com.bytedance.android.livesdk.rank.widget.LynxRankEntrancePlaceholderWidget`
- `com.bytedance.android.livesdk.room.placeholder.behavior.AnchorCommerceWrapper`
- `com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper`
- `com.bytedance.android.livesdk.room.placeholder.behavior.AudienceLiveAdWrapper`
- `com.bytedance.ies.abmock.ABManager`
- `com.bytedance.retrofit2.CallServerInterceptor`
- `com.bytedance.retrofit2.SsResponse`
- `com.bytedance.retrofit2.intercept.Interceptor$Chain`
- `com.ss.android.ugc.aweme.feed.pioneer.component.FollowAidCheckUIOptComponent`
- `com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister`
- `com.ss.android.ugc.aweme.flux.register.leftbottom.FeedBellowDescTimeComponentRegister`
- `com.ss.android.ugc.aweme.flux.register.right.FeedCollectComponentRegister`
- `com.ss.android.ugc.aweme.flux.register.right.FeedCommentComponentRegister`
- `com.ss.android.ugc.aweme.flux.register.right.FeedDiggComponentRegister`
- `com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent`

### 17.2 Native 安装单元中已查明的具体功能目标证据（重点）

虽然这 64 个单元的安装入口 `ᛴᛱᛲᛵ()` 在 Java 层只有 `native` 声明，但它们的 `<clinit>` 和类常量池保留了大量目标类名与方法/字段特征，部分关键单元已查明如下：

- **直播挂件/公屏/电商/礼物/榜单隐藏组 `yyds.ᛶᲁᛶᛴ`**（`yyds/ᛶᲁᛶᛴ.java:34`，`<clinit>` 位于 L38-55，目标类字符串在 L42-48）：
  - `com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget` → `liveHideGiftTray`（隐藏礼物横幅）
  - `com.bytedance.android.livesdk.gift.vs.tray.view.VSGiftTrayWidget` → `liveHideGiftTray`（隐藏视频流礼物横幅）
  - `com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget` → `liveHideGiftEffect`（隐藏礼物特效）
  - `com.bytedance.android.livesdk.interactivity.publicscreen.framework.PublicScreenBaseWidget` → `liveHidePublicScreen`（隐藏公屏弹幕）
  - `com.bytedance.android.livesdk.chatroom.widget.FansRankListAnimationWidget`、`com.bytedance.android.livesdk.rank.widget.LynxRankEntrancePlaceholderWidget` → `liveHideRank`（隐藏榜单与粉丝团）
  - `com.bytedance.android.livesdk.chatroom.viewmodule.LiveCommerceTipsWidget`、`com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper`、`com.bytedance.android.livesdk.room.placeholder.behavior.AnchorCommerceWrapper` → `liveHideCommerce`（隐藏购物袋与带货提示）
  - `com.bytedance.android.livesdk.room.placeholder.behavior.AudienceLiveAdWrapper` → `liveHideAd`（隐藏直播推广入口）
- **视频清晰度/码率 Hook `yyds.ᲈᛲᲀᛸ`**（`yyds/ᲈᛲᲀᛸ.java:67`）：`<clinit>` 含 `'hitBitrate'`、`'hitDashVideoBitrate'`、`'hitDashAudioBitrate'`、`'bitRate'` 等字符串，对应强制命中指定码率/清晰度（关联 `videoPlaybackQualityMode`、`liveQualityMode` 及播放设置）。
- **昵称 Ward 标签 Hook `yyds.ᛷᛶᲀᛲ`**（`yyds/ᛷᛶᲀᛲ.java:27`）：`<clinit>` 含 `'feed_nickname_ward_tag'`，对应在 Feed 昵称标签位注入插眼分类标签（关联 `wardLabel*` 4 个键）。
- **个人主页菜单/隐私项 Hook `yyds.ᛳᛵᛵᛵ`**（`yyds/ᛳᛵᛵᛵ.java:40`）：`<clinit>` 含 `'浏览记录'`、`'点赞用户'`、`'商品评价'`、`'本地生活评价'`、`'广告评论'`、`'收藏信息'`、`'服务评价'`、`'游戏评价/玩家讨论'`、`'送火苗'`、`'AI 解析'`，用于处理个人主页/菜单列表中这些入口项（模块主页定制功能）。
- **评论条数选项 Hook `yyds.ᛵᛸᛱᛶ`**（`yyds/ᛵᛸᛱᛶ.java:48`）：含正则 `'^(50|100|150|200)条(?:视频)?$'`，用于匹配并修改评论「一次加载 50/100/150/200 条」选项（评论加载增强）。
- **底部/顶部 Tab 解析 Hook `yyds.ᛳᛱᛸᛲ`**（`yyds/ᛳᛱᛸᛲ.java:41`）：含 `'tabTitle=([^,]+)'`、`'tabId=([^,]+)'`、`'tabType=([^,]+)'` 正则，用于从宿主 Tab 描述对象 `toString()` 解析标签标题/ID/类型（支撑首页顶/底栏定制）。
- **Activity 结果拦截 Hook `yyds.ᛴᲇᛷᛵ`**（`yyds/ᛴᲇᛷᛵ.java:36`）：含 `'handlesActivityResult'`、`'handlesActivityResult(I)Z'`、`'onActivityResult'` 等明文字符串，用于 Hook 页面 Activity 回调以支持文件选择/图片选择/返回结果注入（如自定义背景、语音替换音频选择）。
### 17.3 64 个 native Hook 安装单元完整清单

| # | 声明类（Java） | 入口声明位置 | `<clinit>` 字符串证据（节选） | 关联配置键 |
|---|---|---|---|---|
| 1 | `yyds.ᛱᛱᛸᲈ` | `yyds/ᛱᛱᛸᲈ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 2 | `yyds.ᛱᛲᲈᛵ` | `yyds/ᛱᛲᲈᛵ.java:9` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 3 | `yyds.ᛱᛲᲈᛷ` | `yyds/ᛱᛲᲈᛷ.java:13` | show / hide / destroy | （native 侧按功能注册读取） |
| 4 | `yyds.ᛱᛸᛲᲀ` | `yyds/ᛱᛸᛲᲀ.java:16` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 5 | `yyds.ᛱᛸᲀᲇ` | `yyds/ᛱᛸᲀᲇ.java:17` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 6 | `yyds.ᛲᛳᲁᛲ` | `yyds/ᛲᛳᲁᛲ.java:18` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 7 | `yyds.ᛲᛷᲇᛸ` | `yyds/ᛲᛷᲇᛸ.java:28` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 8 | `yyds.ᛲᲈᛶᛷ` | `yyds/ᛲᲈᛶᛷ.java:25` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 9 | `yyds.ᛳᛱᛸᛲ` | `yyds/ᛳᛱᛸᛲ.java:41` | tabTitle=([^,]+) / tabId=([^,]+) / tabType=([^,]+) | （native 侧按功能注册读取） |
| 10 | `yyds.ᛳᛱᲁᲀ` | `yyds/ᛳᛱᲁᲀ.java:29` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 11 | `yyds.ᛳᛳᛵᲀ` | `yyds/ᛳᛳᛵᲀ.java:20` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 12 | `yyds.ᛳᛵᛵᛵ` | `yyds/ᛳᛵᛵᛵ.java:40` | 浏览记录 / 点赞用户 / 商品评价 / 本地生活评价 / 广告评论 | （native 侧按功能注册读取） |
| 13 | `yyds.ᛳᲇᛴᛲ` | `yyds/ᛳᲇᛴᛲ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 14 | `yyds.ᛴᛲᛵᛲ` | `yyds/ᛴᛲᛵᛲ.java:17` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 15 | `yyds.ᛴᛴᛱᛴ` | `yyds/ᛴᛴᛱᛴ.java:19` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 16 | `yyds.ᛴᛴᲀᛱ` | `yyds/ᛴᛴᲀᛱ.java:19` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 17 | `yyds.ᛴᛴᲁᛷ` | `yyds/ᛴᛴᲁᛷ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 18 | `yyds.ᛴᛶᛱᲈ` | `yyds/ᛴᛶᛱᲈ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 19 | `yyds.ᛴᲇᛳᛳ` | `yyds/ᛴᲇᛳᛳ.java:34` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 20 | `yyds.ᛴᲇᛳᛵ` | `yyds/ᛴᲇᛳᛵ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 21 | `yyds.ᛴᲇᛷᛵ` | `yyds/ᛴᲇᛷᛵ.java:36` | handlesActivityResult / handlesActivityResult(I)Z / onActivityResult | （native 侧按功能注册读取） |
| 22 | `yyds.ᛵᛱᲁᛴ` | `yyds/ᛵᛱᲁᛴ.java:52` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 23 | `yyds.ᛵᛲᲁᛶ` | `yyds/ᛵᛲᲁᛶ.java:17` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 24 | `yyds.ᛵᛵᛳᛵ` | `yyds/ᛵᛵᛳᛵ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 25 | `yyds.ᛵᛷ` | `yyds/ᛵᛷ.java:65` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 26 | `yyds.ᛵᛸᛱᛶ` | `yyds/ᛵᛸᛱᛶ.java:48` | ^(50\|100\|150\|200)条(?:视频)?$ | （native 侧按功能注册读取） |
| 27 | `yyds.ᛵᲇᛱᛲ` | `yyds/ᛵᲇᛱᛲ.java:32` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 28 | `yyds.ᛵᲇᛳᛷ` | `yyds/ᛵᲇᛳᛷ.java:26` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 29 | `yyds.ᛵᲈᛸᛲ` | `yyds/ᛵᲈᛸᛲ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 30 | `yyds.ᛵᲈᲁᛴ` | `yyds/ᛵᲈᲁᛴ.java:95` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 31 | `yyds.ᛶᲀᛸᲁ` | `yyds/ᛶᲀᛸᲁ.java:131` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 32 | `yyds.ᛶᲁᛶᛴ` | `yyds/ᛶᲁᛶᛴ.java:34` | （目标键由 native 哈希映射表解析） | `liveHideGiftTray`, `liveHideGiftEffect`, `liveHidePublicScreen`, `liveHideRank`, `liveHideCommerce`, `liveHideAd` |
| 33 | `yyds.ᛶᲇᛷᛳ` | `yyds/ᛶᲇᛷᛳ.java:23` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 34 | `yyds.ᛶᲇᲈᛴ` | `yyds/ᛶᲇᲈᛴ.java:85` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 35 | `yyds.ᛷᛲᛵᛱ` | `yyds/ᛷᛲᛵᛱ.java:17` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 36 | `yyds.ᛷᛴᲈᛵ` | `yyds/ᛷᛴᲈᛵ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 37 | `yyds.ᛷᛶᲀᛲ` | `yyds/ᛷᛶᲀᛲ.java:27` | feed_nickname_ward_tag | （native 侧按功能注册读取） |
| 38 | `yyds.ᛷᲀᲇᛳ` | `yyds/ᛷᲀᲇᛳ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 39 | `yyds.ᛷᲁᲀᲁ` | `yyds/ᛷᲁᲀᲁ.java:8` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 40 | `yyds.ᛷᲈᛸᲀ` | `yyds/ᛷᲈᛸᲀ.java:10` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 41 | `yyds.ᛷᲈᲁᛳ` | `yyds/ᛷᲈᲁᛳ.java:18` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 42 | `yyds.ᛸᛳᛱᛸ` | `yyds/ᛸᛳᛱᛸ.java:43` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 43 | `yyds.ᛸᛳᲈᛷ` | `yyds/ᛸᛳᲈᛷ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 44 | `yyds.ᛸᲀᲇᲁ` | `yyds/ᛸᲀᲇᲁ.java:54` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 45 | `yyds.ᲀᛱᛱᛸ` | `yyds/ᲀᛱᛱᛸ.java:11` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 46 | `yyds.ᲀᛴᛷᲀ` | `yyds/ᲀᛴᛷᲀ.java:20` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 47 | `yyds.ᲀᛷᲈᛵ` | `yyds/ᲀᛷᲈᛵ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 48 | `yyds.ᲀᛸᲁᛷ` | `yyds/ᲀᛸᲁᛷ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 49 | `yyds.ᲀᲈᛶᛵ` | `yyds/ᲀᲈᛶᛵ.java:20` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 50 | `yyds.ᲁᛲᲇᲁ` | `yyds/ᲁᛲᲇᲁ.java:23` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 51 | `yyds.ᲁᛳᛳᲁ` | `yyds/ᲁᛳᛳᲁ.java:19` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 52 | `yyds.ᲁᛵᛱᛴ` | `yyds/ᲁᛵᛱᛴ.java:12` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 53 | `yyds.ᲁᛵᛵᲈ` | `yyds/ᲁᛵᛵᲈ.java:69` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 54 | `yyds.ᲁᛵᲀᛶ` | `yyds/ᲁᛵᲀᛶ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 55 | `yyds.ᲁᛷᛸᲀ` | `yyds/ᲁᛷᛸᲀ.java:111` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 56 | `yyds.ᲁᲁᲀᛴ` | `yyds/ᲁᲁᲀᛴ.java:21` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 57 | `yyds.ᲇᛱᛳᛷ` | `yyds/ᲇᛱᛳᛷ.java:18` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 58 | `yyds.ᲈᛱᛲᛷ` | `yyds/ᲈᛱᛲᛷ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 59 | `yyds.ᲈᛲᛱᲈ` | `yyds/ᲈᛲᛱᲈ.java:17` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 60 | `yyds.ᲈᛲᲀᛸ` | `yyds/ᲈᛲᲀᛸ.java:67` | hitBitrate / hitDashVideoBitrate / hitDashAudioBitrate / bitRate / audioBitrate | （native 侧按功能注册读取） |
| 61 | `yyds.ᲈᛴᛱᲁ` | `yyds/ᲈᛴᛱᲁ.java:17` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 62 | `yyds.ᲈᲀᛷᛴ` | `yyds/ᲈᲀᛷᛴ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 63 | `yyds.ᲈᲁᛵᲁ` | `yyds/ᲈᲁᛵᲁ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |
| 64 | `yyds.ᲈᲁᛶᛵ` | `yyds/ᲈᲁᛶᛵ.java:15` | （目标键由 native 哈希映射表解析） | （native 侧按功能注册读取） |

## 18. 模块符号目标枚举 `yyds.ᛴᲈᛵᛷ` 全表（571 项符号目标键）

这张枚举表是模块定位抖音宿主方法的核心「语义地图」。每个枚举项包含 `(symbolic_key, 中文标签, 标志位)`，运行时由 `yyds.ᛸᛳᛱ` 用其哈希去 `libnative.so` 填充的映射表中取出真实的宿主类与方法签名。以下列出全部符号键与中文标签，方便与第 2–15 章的 native 功能一一对应：

| 枚举字段（`yyds.ᛴᲈᛵᛷ.*`） | 符号目标键 `symbolic_key` | 中文功能标签 |
|---|---|---|
| `ᛸᛳᛱᛷ` | `getEncodeLivePhoto` | 实况 |
| `ᲀᛵᛵᲁ` | `getHomeTabDataSourceServer` | 首页标签 |
| `ᛷᲈᛸᲀ` | `getDragTypeValue` | 首页顶部标签 |
| `ᲁᲈᛳᛸ` | `getHomeBottomTabItem` | 首页底部菜单 |
| `ᛶᛲᲁᲀ` | `getHomeBottomTabIdField` | 首页底栏文字 |
| `ᲁᛱᲇᛳ` | `getHomeBottomTabTitleField` | 首页底栏文字 |
| `ᛲᛴᲁᛷ` | `getHomeBottomTabContextIdField` | 首页底栏文字 |
| `ᲇᲈᛱᛵ` | `getHomeBottomTabContextTitleField` | 首页底栏文字 |
| `ᛵᛷᛶ` | `getHomeBottomBindTitle` | 首页底栏文字 |
| `ᛸᛳᛶᲁ` | `getHomeBottomUpdateTitle` | 首页底栏文字 |
| `ᲁᛵᲀᛵ` | `getHomeBottomMessageBadgeRender` | 隐藏底栏消息角标 |
| `ᲈᛶᛱᛳ` | `getHomeBottomMessageBadgeSyncRender` | 隐藏底栏消息角标 |
| `ᛵᲇᛴᲇ` | `getHomeBottomMessageBadgeFinalRender` | 隐藏底栏消息角标 |
| `ᛸᛴᲈᛳ` | `getHomeBottomMessageBadgeHide` | 隐藏底栏消息角标 |
| `ᲈᛴᛱᲇ` | `getHomeBottomPublishButton` | 底栏加号图标 |
| `ᛶᛱᛳᛸ` | `getHomeBottomPublishAlpha` | 底栏加号图标 |
| `ᲇᲈᛷᲈ` | `getHomeBottomTabClass` | 底栏图标替换 |
| `ᛳᲈᲁᛲ` | `getHomeTop` | 首页顶部标签 |
| `ᛲᲀᛳᛶ` | `getHomeTopRedPoint` | 隐藏首页顶部红点 |
| `ᲁᛵᛵᛶ` | `getHomeTopRedPointV2` | 隐藏首页顶部红点 |
| `ᲇᲀᛴᛸ` | `getHomePage` | 首页底部菜单 |
| `ᛱᛸᛷᛸ` | `getFollowCLickMethod` | 点击头像关注提示 |
| `ᲇᛵᲀᛷ` | `getFollowCLickMethod2` | 点击头像关注提示 |
| `ᲀᲈᛳᲁ` | `getMarkConversationReadDoRequest` | 已读状态 |
| `ᛶᲈᛸ` | `getMarkConversationReadDoMark` | 已读状态 |
| `ᛵᛸᛵᛴ` | `getTypingPresenter` | 输入状态上报 |
| `ᲁᛱᲀᲈ` | `getMainHeight` | 主页沉浸 |
| `ᛷᲀᛴᛱ` | `getDensityModifyDispatcher` | 宿主资源密度分发 |
| `ᛵᛱᛲᛴ` | `getFeedAdaptationUpdateFullScreen` | 首页透明底栏控件避让 |
| `ᛶᛲᲈᲈ` | `getFeedAdaptationWidgetContainerField` | 首页透明底栏控件避让 |
| `ᲇᛱᲈᛵ` | `getNavigationBarStyleInner` | 系统导航栏透明 |
| `ᲁᛳᛵᲀ` | `getLongClickFuncBtn` | 语音转发 |
| `ᛶᛵ` | `getSharePackageBuild` | 语音转发 |
| `ᛴᛸᲁᛷ` | `getLongClickWindowManager` | 聊天页面 消息长按 |
| `ᛳᲁᲇ` | `getImAutoLayerTabLayout` | 聊天页面 消息长按 |
| `ᛶᛱᛸᛲ` | `getRecallTips` | 撤回提示 |
| `ᛸᛲᲁᲀ` | `getShareFunctionViewHolder` | 分享控件 |
| `ᛶᛷᛷᛶ` | `getVideoTimeText` | 视频底部显示发布时间和发布地 |
| `ᲀᛱᛶ` | `getShareHeight` | 分享面板高度 |
| `ᛳᛱᲈᛳ` | `getFeedbackIcon` | 反馈图标 |
| `ᛷᲀᛸᛶ` | `getCommentDigg` | 评论点赞提示 |
| `ᲇᛳᛸᛱ` | `getCommentDiggCountFormatter` | 评论点赞真实数量 |
| `ᛷᲇᛲᛷ` | `getCommentDiggCountFormatCallers` | 评论点赞真实数量 |
| `ᛲᲁᛷᛶ` | `getCommentDiggGlobalCountFormatter` | 评论点赞真实数量 |
| `ᲀᛷᛲᲈ` | `getCommentLegacyDiggCountFormatter` | 评论点赞真实数量 |
| `ᛸᲁᲈᲀ` | `getCommentTopActionButtonsImageView` | 评论区狗头 |
| `ᲈᛴᛸᲀ` | `getDiggComponentState` | 点赞按钮 |
| `ᛸᛲᛱᲀ` | `getCollectStateGetter` | 收藏按钮状态 |
| `ᛸᲀᲇᛲ` | `getTimeComponent` | 评论显示时间 |
| `ᲇᛴᲈᲈ` | `getFluxComponentRootView` | 视频控件 |
| `ᛲᛲᛱᲀ` | `getFluxComponentCreateView` | 视频控件真实 View 工厂 |
| `ᛶᛵᛵᛷ` | `getFluxComponentIdClass` | 视频控件完整枚举 |
| `ᛳᛵᲀᛶ` | `getFluxComponentIdTextFields` | 视频控件枚举描述 |
| `ᛱᲀᛲᲀ` | `getFeedDiggComponentRegisterClass` | 点赞控件注册 |
| `ᛵᛵᛴ` | `getFeedCommentComponentRegisterClass` | 评论控件注册 |
| `ᲈᛵᛷᛶ` | `getFeedCollectComponentRegisterClass` | 收藏控件注册 |
| `ᛶᛱᲇᛶ` | `getFeedShareComponentRegisterClass` | 分享控件注册 |
| `ᛸᛷᛶᛳ` | `getFeedRightCountFormatter` | 视频右侧真实数量 |
| `ᛳᛶᲇᛵ` | `getFeedRightCountFormatCallers` | 视频右侧真实数量 |
| `ᛸᛸᛶᲈ` | `getFeedRightCollectCountFormatter` | 视频右侧真实数量 |
| `ᛲᛸᛱᛷ` | `getOfflineCacheCountGetter` | 离线缓存数量 |
| `ᛲᛶᲀᲀ` | `getOfflineCacheCountSetter` | 离线缓存数量 |
| `ᲇᲀᛵᛴ` | `getOfflineCachePanelApply` | 离线缓存数量面板 |
| `ᛷᛵᲈᛱ` | `getOfflineCachePanelOnViewCreated` | 离线缓存数量面板 |
| `ᲈᲇᛱᲀ` | `getOfflineCachePanelSelection` | 离线缓存数量面板 |
| `ᲈᛸᲇᛴ` | `getOfflineCacheFeedFetch` | 离线缓存分页拉取 |
| `ᛵᲈᛲᛴ` | `getFeedUIPlayListener` | 播放完成处理 |
| `ᲈᛲᛵᛶ` | `getFeedUIPlayListenerPanel` | 播放完成处理 |
| `ᛲᛵᛱᛲ` | `getFeedUIPlayListenerActive` | 播放完成处理 |
| `ᛳᛷᲀᛵ` | `getFeedUIPlayListenerViewHolderByAid` | 播放完成处理 |
| `ᲈᛷᛵᛱ` | `getAutoPlayViewModel` | 宿主原生自动连播 |
| `ᛱᛸᛷᲁ` | `getAutoPlayLiveData` | 宿主原生自动连播 |
| `ᛲᲈᛳᲀ` | `getAutoPlayComponentViewModel` | 宿主原生自动连播 |
| `ᛵᛳᛲᛴ` | `getDanmakuLegacyItemStyle` | 弹幕随机颜色 |
| `ᛴᲀᛵᲈ` | `getDanmakuKmpItemStyle` | 弹幕随机颜色 |
| `ᲈᛳᲇᛸ` | `getDanmakuTextRgbFields` | 弹幕正文填充色和描边色 |
| `ᲇᛸᛶᲈ` | `getDanmakuRenderItemCreate` | 弹幕随机颜色 |
| `ᛴᛴᛷᛸ` | `getDanmakuKmpRendererField` | 弹幕逐条渲染对象 |
| `ᛵᛸᲈᲀ` | `getDanmakuStyleCache` | 弹幕随机颜色 |
| `ᛶᛴᛵᛷ` | `getDanmakuBlockingWordsRender` | 弹幕屏蔽词数量限制 |
| `ᛲᛱᛴᛸ` | `getDanmakuWordFilterConstructor` | 弹幕关键词过滤 |
| `ᛶᛶᛴᛶ` | `getDanmakuWordFilterGate` | 弹幕关键词过滤 |
| `ᛴᛲᲈᲇ` | `getDanmakuWordFilterEligibleField` | 弹幕允许按关键词过滤 |
| `ᛱᛴᛸ` | `getDanmakuWordFilterClass` | 弹幕关键词过滤 |
| `ᲇᲇᛸᲁ` | `getDanmakuWordFilterWordsField` | 弹幕关键词过滤 |
| `ᲇᛷᛸᛴ` | `getDanmakuWordFilterInstall` | 弹幕关键词过滤 |
| `ᲈᛳᛴᲁ` | `getDanmakuFilterChainCheck` | 弹幕去重 |
| `ᛴᲈᛱᲇ` | `getDanmakuItemDedupFields` | 弹幕去重 |
| `ᛸᛱᛲ` | `getCleanModeDanmakuVisibilitySwitch` | 评论区打开时保留弹幕 |
| `ᛳᛴᛴᛴ` | `getCleanModeDanmakuContainerField` | 评论区打开时保留弹幕 |
| `ᲁᛵᛷᛳ` | `getPhotoPlayFinishCallback` | 图文播放完成处理 |
| `ᲈᲇᛳᛴ` | `getPhotoPlayFinishDispatch` | 图文播放完成处理 |
| `ᛲᛸᛱᲀ` | `getPhotoComponentCurrentAweme` | 图文自动连播 |
| `ᛷᛴᲀᲈ` | `getPhotoComponentCurrentViewHolder` | 图文自动连播 |
| `ᲁᛲᲈᛶ` | `getPhotoComponentFeedContext` | 图文自动连播 |
| `ᛶᲈᛴ` | `getPhotoComponentVisible` | 图文自动连播 |
| `ᛲᲈᛷᛳ` | `getPhotoFeedActivity` | 图文自动连播 |
| `ᲁᲀᲈᛳ` | `getPhotoFeedViewPagerContext` | 图文自动连播 |
| `ᲀᲇᛲᛱ` | `getFeedViewPagerContext` | 自动连播 |
| `ᲇᛶᲀᛶ` | `getFeedViewPagerIdle` | 自动连播 |
| `ᛸᛳᛶ` | `getDialogShowingManagerInstance` | 自动连播面板状态 |
| `ᛱᛳᛷᛶ` | `getDialogShowingManagerCurrentDialog` | 自动连播面板状态 |
| `ᲀᛴᛴᲀ` | `moveFeedViewPagerToNext` | 自动连播 |
| `ᛲᲀᛱᲁ` | `moveFeedViewPagerToPrevious` | 自动连播 |
| `ᲀᛴᛱᲀ` | `getBaseListFragmentPanel` | 长按手势 |
| `ᛱᛳᲀᛳ` | `getShareFunctionItem` | 分享控件 |
| `ᲈᲀᛸᛲ` | `getBottomTabComponentTo` | 底部菜单切换 |
| `ᲇᛵᲀᛸ` | `getShareFunctionItemFunNameMethod` | 分享控件 |
| `ᛳᲁᛳᲇ` | `getPandaNickNameMethod` | 长按昵称保存头像 |
| `ᲇᛲᛳᲀ` | `getTopCornerLocationPosition` | 侧边栏和搜索 |
| `ᛸᛶᛴᛴ` | `getTopCornerComponent` | 侧边栏和搜索 |
| `ᛵᲁᲈᲁ` | `getHomeSearchEntranceBind` | 首页搜索入口绑定 |
| `ᛴᛳᛶᲇ` | `getHomeSearchEntranceKeyField` | 首页顶角入口业务键 |
| `ᛵᛵᛵᛱ` | `getFeedBottomVideoGroup` | 底部动作按钮 |
| `ᛶᲁᛸᛵ` | `getMainBottomTabViewNew` | 底部菜单切换 |
| `ᛷᛲᲀᛶ` | `getSettingNestedScrollView` | 模块设置 |
| `ᛵᛸᛸᲀ` | `getDrawableDexMethod` |  |
| `ᛱᲇᲇᲀ` | `getSplashDeprecatedNetOpt` |  |
| `ᲀᛵᲈᛱ` | `getSplashAdStatusString` |  |
| `ᛸᲀᲀᲈ` | `getOnPlaySpeedClick` | 切换倍速 |
| `ᛴᲇᛷᛵ` | `getDiggNewView2` | 点赞按钮 |
| `ᲀᛳᛳᛳ` | `getCommentTopActionButtonsImageViewClass` | 评论区狗头 |
| `ᛸᛶᛴᛲ` | `getSendGroupTextMethod` | 发送群消息 |
| `ᲀᛴᛴᛷ` | `getSendUserTextMethod` | 发送好友消息 |
| `ᛲᲁᛴᲁ` | `moduleAddCondition` | 视频控件 |
| `ᛵᛵᛵᛲ` | `getCopyActionItemCopy` | 复制去除艾特 |
| `ᛲᛸᲇᲇ` | `getCommonUserChangeListener` | 登录用户切换 |
| `ᛲᲈᲁᛷ` | `getCustomizedUISeekBar` | 进度条 |
| `ᲈᲁᲀᛶ` | `backRefreshStrategy` | 点返回刷新视频 |
| `ᛴᛸᛳᛵ` | `backPressInterceptor` | 返回面板拦截 |
| `ᛴᛶᛱᲁ` | `getHomeFeedSafetyRecallResult` | 忽略首页推荐非公开内容召回 |
| `ᲈᛵᲇᛸ` | `getHomeFeedCacheReviseStrategy` | 忽略首页缓存非公开修正策略 |
| `ᲀᛶᲀᛶ` | `getHomeFeedPrivacyRecall` | 忽略首页隐私双检召回 |
| `ᛱᛳᛶᛳ` | `getHomeFeedErrorAutoSkip` | 阻止首页非公开错误卡自动切换 |
| `ᲀᛴᛶᛶ` | `getFollowAidCheckToastHandler` | 忽略关注流非公开提示与刷新 |
| `ᲀᛷᲇᛷ` | `getFollowColdCacheAidRemove` | 忽略关注冷启动缓存非公开清理 |
| `ᛸᛵᲇᛸ` | `getViewWithAi` |  |
| `ᛱᛳᲀᲀ` | `getLPPBlurBackgroundExp` |  |
| `ᛳᲇᲈᛲ` | `getAutoSkipMarketingChapter` | 自动跳过章节广告 |
| `ᛶᲇᛳᲀ` | `getFeedParamMethod` |  |
| `ᛵᲇᛳᛸ` | `getHideTopBar` | 详情页顶部搜索 |
| `ᛳᛱᛷᛴ` | `getDyliteLuckyBirdPendantView` | 极速版左上角金币挂件 |
| `ᛳᛴᛷᛲ` | `getDyliteLuckyBagEntranceClass` | 极速版右上角赚钱入口 |
| `ᲁᛷᛸᲇ` | `getDyliteTopCornerInit` | 极速版右上角赚钱入口 |
| `ᲇᲇᛳᛳ` | `getHidePandaComponentKey` | 个人主页 贡献指南标题横幅 |
| `ᛶᲇᛱᛲ` | `getShowPostEmptyGuide` | 个人主页空帖子指南 |
| `ᲁᲈᛱᛷ` | `getProfilePostListLifecycle` | 个人主页作品快速到底 |
| `ᲈᛳᛴᛵ` | `getProfilePostLoadMore` | 个人主页作品快速到底 |
| `ᛴᛲᛳᛲ` | `getProfilePostModelGetter` | 个人主页作品快速到底 |
| `ᛴᛸᲈᲀ` | `getProfilePostModelHasMore` | 个人主页作品快速到底 |
| `ᛸᛲᲇᛵ` | `getProfilePostModelIsLoading` | 个人主页作品快速到底 |
| `ᲀᛲᛵᲁ` | `getProfilePostModelItems` | 个人主页批量下载作品 |
| `ᛸᛳᛷᛳ` | `getProfilePostRecyclerField` | 个人主页作品快速到底 |
| `ᲈᛵᛲ` | `getProfileNavComponentDisabled` | 个人主页导航项隐藏判断 |
| `ᛵᛸᛷᲈ` | `getProfileNavQuickTopClick` | 个人主页回顶点击 |
| `ᛷᲈᲈᛳ` | `getProfileSearchHidePredicate` | 个人主页搜索作品 |
| `ᛴᛴᛶᛴ` | `getProfilePostSortEligibility` | 个人主页作品排序 |
| `ᛴᛳᲈᛷ` | `getProfilePostSortAwemeCountField` | 个人主页作品排序 |
| `ᲁᛸᛱᲇ` | `getProfilePostSortRestrictedUser` | 个人主页作品排序 |
| `ᛸᛸᛷᛱ` | `getProfileQuickTopCreate` | 个人主页作品快速到底 |
| `ᲁᲁᛸᛳ` | `getProfileQuickTopTabSelect` | 个人主页作品快速到底 |
| `ᛷᛲᲁᛳ` | `getProfileQuickTopUserMolesGetter` | 个人主页作品快速到底 |
| `ᛱᲇᛶᛶ` | `getProfileQuickTopMoleGetter` | 个人主页作品快速到底 |
| `ᛳᛲᛸᛶ` | `getProfileQuickTopHide` | 个人主页作品快速到底 |
| `ᛵᛷᲈᲇ` | `getProfileQuickTopShow` | 个人主页作品快速到底 |
| `ᛸᛳᛲᛶ` | `getProfileQuickTopViewField` | 个人主页作品快速到底 |
| `ᲁᲁᛷᛶ` | `getProfileMoleIconContainerField` | 个人主页作品快速到底 |
| `ᲀᛷᛱᲁ` | `getProfileMoleUpIconField` | 个人主页作品快速到底 |
| `ᲇᛱᛳᛳ` | `getProfileOuterScrollDistance` | 个人主页作品快速到底 |
| `ᲇᛷᲁᛶ` | `getProfileOuterSmoothScroll` | 个人主页作品快速到底 |
| `ᲀᲁᛴᛴ` | `getColorRingInterceptTurnProfile` | 禁用点击日常圆环跳日常 |
| `ᛵᲈᛸᛱ` | `getStory25ColorRingExp` | 禁用头像日常圆环 |
| `ᲈᛲᛵᛷ` | `getFeedAvatarColorRingGuard` | 禁用头像日常圆环 |
| `ᲁᛵᲁ` | `getHomeTopShowTabId` | 首页顶部标签 |
| `ᲁᛵᛷᛱ` | `getHomeBottomShowTabId` | 首页底部菜单 |
| `ᲁᲇᛸᛲ` | `getCommentTextSetTextColor` | 评论区文字颜色 |
| `ᛲᲁᲇᛸ` | `forcePlayFinished` |  |
| `ᲈᛱᲈᛳ` | `commentClickBind` | 点开评论的右上角搜索 |
| `ᛸᲇᛷᛶ` | `topNavigationSetVisibility` | 详情页顶部搜索 |
| `ᛵᲇᛷᲁ` | `profileMoreBind` | 主页插眼 |
| `ᲇᛲᲁ` | `voiceSearchShow` | 搜索页右下角ai抖音 |
| `ᛲᲁᛳᛸ` | `liveShowCapsule` | 直播发现 |
| `ᛸᛱᲇᛶ` | `getLiveBackgroundMobileStop` | 流量后台继续播放直播 |
| `ᲀᛴᛸᛲ` | `getLiveResolutionManagerInit` | 直播默认画质 |
| `ᛴᛵᛸᛸ` | `getLiveResolutionSwitch` | 直播画质记忆 |
| `ᛶᛱᛱᛸ` | `getLivePlayerClientClass` | 直播画质播放器兼容链 |
| `ᲈᲇᛷᛱ` | `getLivePlayerStreamStart` | 直播间开始拉流 |
| `ᲁᛳᛶᲀ` | `getLivePlayerCdnInfoCallback` | 直播间实际播放地址 |
| `ᲈᲈᲁᲀ` | `getLiveMorePanelElementRender` | 直播间更多面板 Element 渲染入口 |
| `ᲇᲇᛲᛱ` | `getLiveMorePanelElementController` | 直播间更多面板 Element 控制器 |
| `ᲈᛷᛸᛸ` | `getLiveCommercePlaceholderBind` | 直播间清爽模式 |
| `ᛶᛳᛸᛱ` | `getLiveAdPlaceholderBind` | 直播间清爽模式 |
| `ᛴᛸᲁᛵ` | `getLiveListenConfigEnabled` | 直播听播模式 |
| `ᲁᛲᛲᛷ` | `getListenAwemeFilter` | 听抖音忽略版权限制 |
| `ᛱᛷᛳᛸ` | `getListenAwemePromotionalMusicField` | 听抖音忽略版权限制 |
| `ᛴᛴᛴ` | `getListenAwemeStatusField` | 听抖音忽略版权限制 |
| `ᛲᛴᲇᲇ` | `getListenAwemeManualAudioModeEnabled` | 听抖音纯音频切换 |
| `ᛲᲀᛳᛷ` | `nearbyFeedDistanceShow` | 附近吃喝玩乐 |
| `ᛷᛴᲈᲁ` | `nearbyFeedDistanceRender` | 附近吃喝玩乐 |
| `ᛸᛳᛲᛸ` | `nearbySkyLightEnterShow` | 附近吃喝玩乐 |
| `ᛴᲀᲀᛱ` | `audioComment` | 评论区语音替换 |
| `ᛷᛸᛶᲇ` | `commentAudioFileMethod` | 评论区语音替换 |
| `ᛷᛷᛲᲈ` | `getBaseListFragmentPanelMethod` | 获取当前视频信息 |
| `ᛷᛷᛷᛶ` | `chatAudioFile` | 聊天语音替换文件 |
| `ᲀᛱᲈᛶ` | `getChatAudio` | 聊天语音替换 |
| `ᲁᛸᲀᲁ` | `commentAudioView` | 评论语音狗头 |
| `ᛱᛳᲈᲀ` | `commentAudioEntranceView` | 评论区语音替换 |
| `ᛶᛵᲁᛶ` | `commentAudioPublishRefresh` | 评论区语音替换 |
| `ᛶᛸᲁᲁ` | `commentAudioPreviewEventConstructor` | 评论语音预览事件 |
| `ᛴᛸᛳᛸ` | `commentAudioPreviewDispatch` | 评论语音预览分发 |
| `ᲀᲇᲈ` | `commentAudioPublishAbility` | 评论语音发送能力 |
| `ᛲᛸᛱᲇ` | `commentAudioNativePreviewConstructor` | 评论原生录音完成任务 |
| `ᛸᛴᲈᛶ` | `commentAudioPanelLookup` | 当前评论面板能力查找 |
| `ᲇᛳᛷ` | `commentAudioPanelFragment` | 评论输入面板所属 Fragment |
| `ᲁᲁᲁᛷ` | `commentAudioPreviewFile` | 评论预览事件音频文件 |
| `ᛸᛴᛷᲇ` | `animateSmallEmojiResource` | 表情动态图 |
| `ᛲᲀᲁᲇ` | `gifSmallEmojiInfoUrl` | 表情动态图url |
| `ᛱᲁᛲᛱ` | `onRenderFirstFrame` | 倍速相关 |
| `ᛱᲈᛷᛸ` | `getSpeedPlayProviderField` | 倍速相关 |
| `ᛶᲀᛵᛸ` | `getApplyPlaySpeed` | 倍速相关 |
| `ᛲᲁᲈᛵ` | `getPlaySpeedRequestConstructor` | 倍速相关 |
| `ᛴᛶᛳᲈ` | `getLongPressFastSpeed` | 长按倍速 |
| `ᲀᛱᛳᛷ` | `getLongPressFastSpeedGesture` | 长按倍速 |
| `ᛷᛲᛳᛷ` | `getLongPressFastSpeedRuntimeField` | 长按倍速运行时值 |
| `ᛴᲇᛱᛱ` | `getCustomLongPressMenuSpeedListener` | 自定义长按优先 |
| `ᲀᲈᲁᲁ` | `getCustomLongPressPlayerSpeedInterceptor` | 自定义长按优先 |
| `ᛸᲈᛸᲁ` | `getCustomLongPressMenuPresenterField` | 自定义长按优先 |
| `ᛴᛳᲇᛱ` | `getCustomLongPressMenuAwemeField` | 自定义长按优先 |
| `ᛷᲁᲁᛱ` | `getLongPressFastSpeedHotArea` | 长按倍速热区 |
| `ᲈᛸᲀᛲ` | `getLongPressFastSpeedFullAreaEnabled` | 长按倍速热区 |
| `ᛵᲁᛵᲈ` | `getLongPressFastSpeedConfigHolderField` | 长按倍速 |
| `ᛴᲇᛱ` | `getLongPressFastSpeedConfigGetter` | 长按倍速 |
| `ᛱᲀᛲᛸ` | `getLongPressFastSpeedConfigSpeedField` | 长按倍速 |
| `ᲁᛶᛸ` | `getLegacyLongPressFastSpeedEnter` | 长按倍速 |
| `ᛳᛱᛴᛱ` | `getLegacyLongPressFastSpeedGesture` | 长按倍速 |
| `ᛳᛵᲈᲁ` | `setLegacyLongPressFastSpeedText` | 长按倍速 |
| `ᛵᛸᛶᲁ` | `updateLongPressFastSpeedHint` | 长按倍速 |
| `ᛷᛱᛲᛷ` | `homepageBottomSkin` | 首页底部皮肤 |
| `ᛸᛴᛲᛱ` | `shareProfileLink` | 保存头像后弹出分享 |
| `ᛱᲇᛸᛶ` | `getFamiliarRecommend` | 点击推荐 |
| `ᲀᛵᛵᛳ` | `getFamiliarRecommendShow` | 隐藏点击推荐 |
| `ᲈᛵᛶᛷ` | `showCommentList` | 显示评论框 |
| `ᛸᛵᛳᛳ` | `hideCommentList` | 关闭评论框 |
| `ᲀᲈᛳᛴ` | `getCommentNestedLayoutAnimateVisibility` | 评论面板显隐动画 |
| `ᲁᲈᛷᲈ` | `getAvatarFollow` | 头像关注按钮 |
| `ᛵᛱᲈᛵ` | `getVideoAdCallRewardComplete` | 视频广告完成 |
| `ᲀᲁᲈᲇ` | `getVideoAdCreate` | 视频广告 |
| `ᛴᲁᛲᛸ` | `getCallServerInterceptorIntercept` | 请求日志 |
| `ᛳᲈᲀ` | `getMainActivityClass` | 主页 |
| `ᛳᛶᛸᛵ` | `getChatAudioUIInitAudioASR` | 聊天语音替换 |
| `ᛱᛵᛷᲇ` | `getChatInputPanelUIOnViewCreated` | 聊天语音选择 |
| `ᲀᛶᲀᛵ` | `getChatPlusPanelWidgetUICreateView` | 聊天语音选择 |
| `ᛷᛴᛸᛳ` | `getChatPlusPanelWidgetUIOnCreateView` | 聊天语音选择 |
| `ᛸᛵᛵᲀ` | `getEmojiContentRandomResultOf` | 表情替换 |
| `ᛲᛱᛴᛶ` | `getInputPanelUISendEmoji` | 自定义猜拳 |
| `ᲁᛸᛵᛴ` | `getRecentGifEmojiList` | 最近使用的收藏表情 |
| `ᲇᛵᛵᛷ` | `getRecentGifEmojiStoreInstance` | 最近使用的收藏表情 |
| `ᛸᲈᛳᛴ` | `getSelfEmojiList` | 当前账号的全部收藏表情 |
| `ᛲᲈᲇᛷ` | `getSelfEmojiLoadPage` | 当前账号的全部收藏表情 |
| `ᛲᛲᛱᛲ` | `getSelfEmojiObserverRegister` | 当前账号的全部收藏表情 |
| `ᲇᛷᲈᛳ` | `getSelfEmojiObserverUnregister` | 当前账号的全部收藏表情 |
| `ᛵᛴᛶᲇ` | `getSelfEmojiManagerInstanceField` | 当前账号的全部收藏表情 |
| `ᲈᛸᛱᛵ` | `getSelfEmojiDelete` | 表情管理 |
| `ᛴᛸᲁᛴ` | `getSendBigEmojiMethod` | 发送收藏表情 |
| `ᲇᛴᛱᲇ` | `getSendBigEmojiRequestConstructor` | 发送收藏表情 |
| `ᛴᛵᛲᛶ` | `getSendBigEmojiRequestTargetTypeField` | 发送收藏表情 |
| `ᛵᛸᛳᛵ` | `getSendBigEmojiRequestTargetIdFields` | 发送收藏表情 |
| `ᲇᛶᛷᛵ` | `getSendBigEmojiRequestEmojiField` | 发送收藏表情 |
| `ᛶᛶᛳᛳ` | `getSendPictureMethod` | 发送图片消息 |
| `ᛷᲁᛵᛲ` | `getLongPressPanelRootModuleSubModules` | 长按 |
| `ᛷᲀᛶᛳ` | `getLongPressPanelConfigHomepageModuleCreateView` | 视频长按 |
| `ᛸᲁᛲᲁ` | `getLongPressPanelModuleVisibility` | 视频长按菜单隐藏 |
| `ᛶᲁᛴᲁ` | `getManualSelectResolutionExperimentEnabled` | 长按面板清晰度 |
| `ᛴᛴᛷᲁ` | `getManualSelectResolutionLongPressSceneEligible` | 长按面板清晰度场景 |
| `ᲀᲀᛷᛱ` | `getVideoUrlModelToSimModel` | 视频默认播放画质 |
| `ᲇᛴᲁᛸ` | `getDirectVideoUrlModelBuilder` | 视频原画直链 |
| `ᛱᛴᛴᛵ` | `getFinalVideoUrlProcessor` | 视频原画最终地址 |
| `ᛳᛴᛴᛸ` | `getFinalVideoUrlModelField` | 视频原画最终地址 |
| `ᛷᲁᛷᛷ` | `getFinalVideoUrlOutputField` | 视频原画最终地址 |
| `ᛳᲁᛱᲀ` | `getFinalVideoUrlCandidatesField` | 视频原画最终地址 |
| `ᛶᲁᛵᛳ` | `getFeedPlayPrepare` | 视频宿主最高画质准备入口 |
| `ᛴᲁᛳᛴ` | `getFeedPlayFirstFrame` | 视频宿主最高画质首帧入口 |
| `ᲇᲀᛷᛴ` | `getFeedViewHolderBySource` | 视频宿主最高画质 ViewHolder |
| `ᛵᛲᛱᛸ` | `getFeedViewHolderPlayAbility` | 视频宿主最高画质播放能力 |
| `ᛶᛱᲁᛸ` | `getFeedPlaySupportedResolutions` | 视频宿主最高画质可用档位 |
| `ᛱᛶᛷᛳ` | `getFeedPlayCurrentResolution` | 视频宿主最高画质当前档位 |
| `ᲇᲀᲇᛱ` | `getFeedPlaySwitchResolution` | 视频宿主最高画质切换入口 |
| `ᲀᛴᛱᛳ` | `getFeedHudVisibility` | 播放器诊断信息 |
| `ᛷᛸᛶᲀ` | `getFeedInitialManualResolutionSetter` | 视频宿主最高画质初始请求 |
| `ᛸᲈᛷ` | `getFeedInitialRequestVideoGetter` | 视频宿主最高画质初始请求 |
| `ᲁᛵᛲᛳ` | `getFeedInitialVideoModelGetter` | 视频宿主最高画质初始请求 |
| `ᛴᛶᛲᲁ` | `getFeedInitialVideoBitrateField` | 视频宿主最高画质初始请求 |
| `ᛴᛲᲁ` | `getFeedInitialBitrateDimensionGetters` | 视频宿主最高画质初始请求 |
| `ᛶᛷ` | `getFeedInitialBitrateQualityGetter` | 视频宿主最高画质初始请求 |
| `ᛲᛸᛲ` | `getFeedInitialBitrateGearGetter` | 视频宿主最高画质初始请求 |
| `ᛳᲈᛱᛴ` | `getFeedInitialBitrateHdrGetter` | 视频宿主最高画质初始请求 |
| `ᛸᛶᛲᛴ` | `getFeedInitialResolutionNormalizer` | 视频宿主最高画质初始请求 |
| `ᛶᲈᲀᲁ` | `getFeedInitialResolutionMapper` | 视频宿主最高画质初始请求 |
| `ᛸᛴᛶᛱ` | `getFeedInitialPrepareEntries` | 视频宿主最高画质初始消费入口 |
| `ᛶᛸᲇᛵ` | `getFeedInitialPrepareResolutionFields` | 视频宿主最高画质初始消费入口 |
| `ᲁᛷᛳᛳ` | `getFeedInitialPrepareResolutionWriters` | 视频宿主最高画质初始消费入口 |
| `ᛳᛳᛲᲈ` | `getFeedInitialPrepareVideoGetters` | 视频宿主最高画质初始消费入口 |
| `ᲇᛷᲀᛳ` | `getFeedInitialPrepareVideoModelGetters` | 视频宿主最高画质初始消费入口 |
| `ᛴᛸᲀᲇ` | `getVideoDecodeDecision` | 视频解码方式 |
| `ᲈᲇᛱᲁ` | `getVideoDecodeOptionSetter` | 视频解码方式 |
| `ᛲᲈᛲᲇ` | `getLongPressPanelStyleModeField` | 视频长按主题 |
| `ᲈᲁᛶᲀ` | `getLongPressPanelStyleModeIsDark` | 视频长按主题 |
| `ᲇᛶᛵᛴ` | `getBigEmojiPopHelperHeight` | 分享高度 |
| `ᛷᲇᛱᛲ` | `getBigEmojiPopHelperItemHeight` | emoji |
| `ᲀᛱᛷᛵ` | `getBaseListFragmentPanelHandleDoubleClick` | 视频双击 |
| `ᛲᲀᛸᲇ` | `getMPFStartRecordComponentClass` | 拍摄 |
| `ᛴᛲᛵᲇ` | `getLongPressLayoutOnTouchEvent` | 长按事件 |
| `ᛱᲀᛵᛵ` | `getCommentListPanelConfigConstructor` | 评论相关 |
| `ᛸᛴᲇ` | `getCommentLongPressDialogFragmentOnCreateDialog` | 评论长按弹窗 |
| `ᲈᛳ` | `getCommentPoiLongPress` | 门店评价评论长按 |
| `ᛳᛷᲈᛲ` | `getCommentPoiFusionCheck` | 门店评价评论长按 |
| `ᲈᛸᛷᛵ` | `getCommentEmojiBubbleShow` | 评论表情长按弹窗 |
| `ᲁᛴᲈᛶ` | `getCommentEmojiBubbleSetContent` | 评论表情长按弹窗 |
| `ᛳᛶᛵᛵ` | `getCommentArchiveDeleteWrapper` | 我的评论批量删除 |
| `ᛶᛲᛸᛱ` | `getCommentArchiveAwemeConverter` | 我的评论批量删除 |
| `ᛱᲈᛶ` | `getCommentPoiServiceDisable` | 评论位置入口 |
| `ᲁᲇᲁᛱ` | `getCommentPoiInputIconConfig` | 评论位置入口 |
| `ᛷᛳᛵᛳ` | `getCommentPoiModuleVisible` | 评论位置入口 |
| `ᲀᛷᛶ` | `getCommentPoiIconEligible` | 评论位置入口 |
| `ᛳᛳᛴᛶ` | `getCommentPoiInsert` | 评论位置文字编辑 |
| `ᛶᛲᲁᛲ` | `getBaseAdapterClass` | 评论过滤 |
| `ᛷᛳᛷᛲ` | `getCommentTreeFlatten` | 评论树过滤 |
| `ᛲᛲᲀᛳ` | `getCommentTreeRootField` | 评论树过滤 |
| `ᛸᛳᲈᛵ` | `getCommentTreeRepliesField` | 评论树过滤 |
| `ᛷᲇᛷᛱ` | `getCommentRowWrapperClass` | 评论树过滤 |
| `ᲈᛳᛲᛲ` | `getCommentRowCommentGetter` | 评论树过滤 |
| `ᛱᛵᲈᛵ` | `getCommentRowTypeGetter` | 评论树过滤 |
| `ᲈᲀᲇᲀ` | `getCommentAdViewClass` | 过滤评论区广告评论 |
| `ᛳᛸᲀᛷ` | `getCommentReplyButtonClass` | 评论树过滤 |
| `ᛳᲀᛲᲈ` | `getCommentReplyButtonRootField` | 评论树过滤 |
| `ᛸᛵᛷᛲ` | `getCommentReplyItemsReady` | 评论回复过滤 |
| `ᲈᛴᲇᲇ` | `getCommentListStateConstructor` | 评论动态列表过滤 |
| `ᛷᛵᲈᛲ` | `getCommentListStateItemsField` | 评论动态列表过滤 |
| `ᛴᛴᛵᛳ` | `getCommentListStateOperationField` | 评论动态列表过滤 |
| `ᛱᲁᲀᲀ` | `getCommentListStateConsumer` | 评论回复过滤 |
| `ᛴᛷᛲᛲ` | `getCommentReplyLoadMore` | 评论回复过滤 |
| `ᛳᲀᲈ` | `getCommentReplyRequestField` | 评论回复过滤 |
| `ᛴᛱᲇ` | `getCommentReplyRequestRootField` | 评论回复过滤 |
| `ᛲᛱᲁᛶ` | `getCommentReplyItemListField` | 评论回复过滤 |
| `ᛷᛲᲈᲇ` | `getCommentReplyItemsField` | 评论回复过滤 |
| `ᛴᛷᛶᛲ` | `getCommentReplyHasMoreGetter` | 评论回复过滤 |
| `ᲈᛵᛳᛷ` | `getCommentReplyButtonStateGetter` | 评论回复过滤 |
| `ᛸᛷᲁᛲ` | `getCommentReplyButtonStateSetter` | 评论回复过滤 |
| `ᛱᲈᛳᛸ` | `getCommentReplyButtonStateField` | 评论回复过滤 |
| `ᛶᛷᛵᛴ` | `getABManagerGetIntValue` | 评论语音 |
| `ᛱᛲᲈᛵ` | `getEmojiDetailDialogNewInitView` | emoji |
| `ᛸᲀᲈᛷ` | `getMessageIsRecalled` | 消息相关 |
| `ᛸᲁᲁᛷ` | `getChatRecallCommitted` | 聊天撤回成功提示 |
| `ᲀᲈᲇᛴ` | `getOnceViewCount` | 仅看一次 |
| `ᛴᛸᛲᛶ` | `onceViewBurn` | 仅看一次 |
| `ᲇᛵᛲᛴ` | `getOnceViewFeatureGate` | 仅看一次强开 |
| `ᛲᛸᛸᲁ` | `getOnceViewShowGate` | 仅看一次强开 |
| `ᲇᲀᛷ` | `getPhoneWindowClass` | 状态栏 导航栏 |
| `ᲁᲈᛶᛸ` | `getIMMobEventReport` | 事件 |
| `ᛷᛷᲈᛲ` | `getChatScreenshotReport` | 聊天截屏上报 |
| `ᛵᛵᛴᛳ` | `getChatSwipeReply` | 聊天消息侧滑回复 |
| `ᛶᛵᛲᛳ` | `getChatSwipeReplyConstructor` | 聊天引用回调构造 |
| `ᛸᛸᛶᛸ` | `getChatReplyContext` | 聊天引用会话上下文 |
| `ᛱᛶᛴᛳ` | `getChatReplyContextField` | 聊天引用会话作用域字段 |
| `ᛸᲁᛴᛵ` | `getChatReplyInteractFields` | 聊天引用消息绑定 |
| `ᛷᛳᲈᲇ` | `getChatReplyBoundMessage` | 聊天引用当前绑定消息 |
| `ᛷᛲᲈᛲ` | `getChatCellComposeAdapter` | 聊天消息侧滑回复 |
| `ᛸᛴᛶᲀ` | `getChatAdapterGetMessage` | 聊天消息侧滑回复 |
| `ᛴᛱᛴᲇ` | `getChatFixWidthLayout` | 聊天消息侧滑回复 |
| `ᛶᛷᲇᛸ` | `getChatSlideToProfile` | 聊天左滑进主页 |
| `ᛱᛶᲁᛸ` | `getFlareChatCellBind` | 聊天消息时间和撤回提示 |
| `ᛴᛳᛷᛶ` | `getFlareChatCellMessage` | 聊天消息时间和撤回提示 |
| `ᛳᲁᛶᛴ` | `getFlareChatHostRefresh` | 聊天消息底部提示尺寸刷新 |
| `ᲈᛳᛵᛱ` | `getSocialNoticeActionFilter` | 隐藏互动消息快捷按钮 |
| `ᲁᲁᲇᛶ` | `getSocialNoticeLegacyActionBind` | 隐藏互动消息旧版快捷按钮 |
| `ᛳᲇᛶᛵ` | `getLongClickWindowManagerNewShowMenu` | 聊天消息长按 |
| `ᛸᲇᛲᲀ` | `getVideoViewHolderClass` | 视频相关 |
| `ᛳᛵᛲᛱ` | `getFeedPlayingEvent` | 视频播放 |
| `ᛴᛳᛸᛶ` | `getFeedPausePlayEvent` | 视频暂停 |
| `ᲈᛶᛲᛴ` | `getFeedPlayingParamConstructor` | 视频播放 |
| `ᛴᛵᲀ` | `getFeedPausePlayParamConstructor` | 视频暂停 |
| `ᲀᛴᛴᛲ` | `getFeedPlayProgressParamConstructor` | 视频进度 |
| `ᛲᛵᲇᛵ` | `getGroupChatProfileActivity2OnCreate` | 群聊资料页 |
| `ᛲᛶᛵᲇ` | `getFluxComponentGlobalRegisterRegister` | 视频控件注册 |
| `ᛲᛴᛵ` | `getFeedPauseModeCircleSearchModuleFactoryIsMeetCondition` | 画圈搜索 |
| `ᛳᛶᛱᛸ` | `getBaseBottomActionDelegateIsVisible` | 底栏按钮 |
| `ᛷᛲᛴᛲ` | `getALogI` | 日志 |
| `ᲈᛳᛲᛸ` | `getCachalotCardParseData` | 搜索页过滤 |
| `ᛷᲇᛷᲇ` | `getSearchCachalotNetworkHandleData` | 搜索结果发布前处理 |
| `ᲇᛵᲇᛳ` | `getSearchNetworkFeedModelField` | 搜索结果响应模型 |
| `ᛴᛲᛲ` | `getSearchFeedModelFlatList` | 搜索结果树列表 |
| `ᛲᛶᛷᲁ` | `getSearchFeedModelFlatListHelperField` | 搜索结果树编辑器 |
| `ᲈᛲᲁᲁ` | `getSearchFeedModelEditNode` | 搜索结果节点事务 |
| `ᲀᛱᲈᛵ` | `getSearchNodeEditRemove` | 搜索结果节点移除 |
| `ᲁᲇᲁᲈ` | `getSearchFeedStructBusinessData` | 搜索结果业务数据 |
| `ᛵᛴᛲᛷ` | `getSearchBusinessDataCardId` | 搜索结果卡片标识 |
| `ᲈᛱᛳᲇ` | `getSearchDataProcessData` | 搜索结果公共处理 |
| `ᛲᛷᲁᛷ` | `getSearchPredictionDataMerge` | 搜索预测结果合并 |
| `ᛱᛸᛶᛷ` | `getSearchRenderCardTypeName` | 搜索卡片类型 |
| `ᛵᲀᲀᲀ` | `getSearchMiddlePageRankCloseProvider` | 搜索中间页热榜开关 |
| `ᲀᛸᛴᛶ` | `getSearchMiddleNaTabView` | 搜索中间页原生榜单视图 |
| `ᛲᛷᲀᛷ` | `getSearchTemplateDataFiller` | 搜索中间页最终数据填充 |
| `ᛳᛶᲁᛷ` | `getSearchIntermediateGlobalProps` | 搜索中间页数据 |
| `ᛸᛶᛷᲈ` | `getSearchHistoryDataMethods` | 搜索历史数据 |
| `ᲇᛲᛲᛷ` | `getSearchAnnieXMergeGlobalProps` | 搜索中间页最终数据合并 |
| `ᛵᛳᛱᛷ` | `getSearchFinalLynxModel` | 搜索中间页最终模型 |
| `ᛲᛳᛴᛲ` | `getSearchFinalModelGlobalProps` | 搜索中间页模型数据 |
| `ᛸᛲᲇᛲ` | `getSearchFinalModelUri` | 搜索中间页模型地址 |
| `ᛶᛸᛷᲇ` | `getSearchFinalLynxView` | 搜索中间页最终视图 |
| `ᲈᛸᛱᛷ` | `getSearchLynxViewUpdateGlobalProps` | 搜索中间页视图数据更新 |
| `ᛴᛲᛶᲈ` | `getSearchTemplateDataToMap` | 搜索中间页数据读取 |
| `ᛳᛱᛷᲁ` | `getSearchTemplateDataUpdateMap` | 搜索中间页数据更新 |
| `ᲁᲈᛷᛶ` | `getSearchTemplateDataFlush` | 搜索中间页数据提交 |
| `ᛶᛳᛶᛶ` | `getSearchAiBottomEntranceControllerSetShowEntrance` | ai搜索 |
| `ᛱᛵᛴᛶ` | `getFansManagerServiceImplGetDisplayFansCount` | 个人资料主页粉丝数 |
| `ᲁᲁᛳᛳ` | `getTopNavigationManagerClass` | 详情页顶部搜索 |
| `ᛷᛸᛷᲈ` | `getBottomNavigationManagerGetView` | 详情页底部评论 |
| `ᲁᛳᛸᛷ` | `getLiveRoomAudienceWidgetClass` | 直播显示具体人数 |
| `ᲀᲇᛶ` | `getTabBarSkinServiceImplClass` | 首页底部皮肤 |
| `ᛷᛳᛱᛷ` | `getExcitingVideoFragmentCreateAdFragment` | 视频广告 |
| `ᛳᛴᛸ` | `getRewardAdNativeFragmentOnCreate` | 视频广告 |
| `ᛳᛴᛵᛴ` | `getRewardAdNativeComplete` | 原生激励广告完成 |
| `ᛶᲇᛸᲇ` | `getInterstitialAdShows` | 阻止插屏广告 |
| `ᛵᛷᛲᛸ` | `getGameBannerOperate` | 阻止小游戏横幅广告 |
| `ᛲᛴᛱ` | `getInterstitialAdDialogShow` | 视频广告 |
| `ᛷᲁᲁᲁ` | `getFastInterstitialAdDialogShow` | 视频广告 |
| `ᛳᛵᛶᛴ` | `getExcitingVideoActivityOnCreate` | 视频广告 |
| `ᛷᛳᛸᛲ` | `getRewardedAdLiveServiceImplClass` | 视频广告 |
| `ᛴᲀᲈᲀ` | `getAbsMiniAppLiveServiceImplIsLiveAvailable` | 视频广告 |
| `ᛳᛳᲁᛸ` | `getBaseListFragmentPanelClass` | 视频相关 |
| `ᛷᛶᛲᛲ` | `getTimeUtilsNewCreateTimeDescription` | 聊天时间 |
| `ᛳᛵᲁᲇ` | `getTimeStateGetVisible` | 聊天时间 |
| `ᛳᛳᛵ` | `getTimeStateVisibleField` | 聊天时间状态字段 |
| `ᲈᛱᲇᛲ` | `getTimeStateCopy` | 聊天时间状态复制 |
| `ᛱᲇᛱᲈ` | `getEmojiContentSendRoute` | 收藏表情内容发送 |
| `ᛵᛶᛷᲁ` | `getCommentInputFragmentOnViewCreated` | 详情页底部评论 |
| `ᛶᛱᛷᛱ` | `getIncentiveChatMessageTabTopUIV2OnViewCreated` | 消息页左上角红包 |
| `ᲇᲈᛳᛲ` | `getOtherVideoCoverPreviewPresenterOnBind` | 背景视频 |
| `ᛲᲇᛸᛵ` | `getDouYinSettingActivityViewBindingConstructor` | 模块设置 |
| `ᛵᛲᛷᛴ` | `getJxPostTabLayoutStyleExpMethod` | 主页 作品视图 |
| `ᲈᛲᛴᛷ` | `getPostTabRefreshLayout` | 主页 作品视图 |
| `ᛱᛲᛵᲀ` | `getCombineCellComponentMethod` | 左侧面板 侧边栏添加模块功能 |
| `ᛲᛱᲁᲈ` | `getActionBarLogicShouldShow` | 隐藏聊天页操作栏 |
| `ᛷᲁᲇᛱ` | `getSingleChatProfileActivity2OnCreate` | 好友资料页 |
| `ᲈᛲᛷᛵ` | `getCommentBottomAreaMethod` | 评论隐藏底部评论输入框 |
| `ᛶᛲᲁᛵ` | `getCommentInitColorMode` | 评论区背景 |
| `ᛲᛱᲀᛱ` | `getCommentInitColorModeBar` | 评论区底部输入背景 |
| `ᲇᛸᛲᛳ` | `getScaleVideo` | 打开评论视频缩放 |
| `ᲁᛸᛲᛶ` | `getOnPlayProgressChange` | 视频进度 |
| `ᛶᲁᛸᲀ` | `getProSeekBarViewUpdate` | 视频进度条 |
| `ᲁᛴᛷᛴ` | `getCommentTimeFormat` | 评论时间 |
| `ᛵᲇᛴᛴ` | `getCommentHeaderConfig` | 评论左上角相关搜索，广告等信息 |
| `ᛳᲀᲇ` | `getCommentForceHideKeyboard` | 没有评论时弹出输入框 |
| `ᛳᛵᲇᲈ` | `getInterceptResumeDefaultState` | 进度条时间 |
| `ᛱᲈᲈᛶ` | `getClickCollectView` | 收藏按钮点击 |
| `ᛷᛵᛲᛶ` | `getDiggClick` | 点赞按钮点击 |
| `ᛱᲁᛶᛸ` | `getUserMockMutual` | 互关数量 |
| `ᛶᛲᛴᲈ` | `getProfileCountUpdate` | 个人主页计数刷新 |
| `ᛵᛴᛳᛶ` | `getProfileCountUpdateEnabledField` | 个人主页计数刷新开关 |
| `ᛳᲁᛶᲁ` | `getProfileCountNumberField` | 个人主页计数文本控件 |
| `ᲇᛸᛲᛴ` | `getProfileCountId` | 个人主页计数项类型 |
| `ᛸᛲᛷᛳ` | `getProfileCountSource` | 个人主页计数来源 |
| `ᛸᛱᲀᛵ` | `getProfileCountValue` | 个人主页计数原值 |
| `ᛴᲈᲁᛸ` | `getProfileFansCount` | 个人主页多来源粉丝数 |
| `ᛲᛱᲇᛵ` | `getSettingPageAiSearchConfig` | 设置页面ai搜索 |
| `ᛸᛱᲀᛴ` | `getPandaProfileUserPagerChangeDefaultShowTab` | 个人主页默认页 |
| `ᛴᲈᲁᲁ` | `getConversationListModel` | 消息 |
| `ᛴᲇᛵᛵ` | `getChatImService` | 会话选择 |
| `ᲈᲈᛱᲀ` | `getChatContactService` | 会话选择 |
| `ᲇᛳᲈᛵ` | `getChatContactUser` | 会话选择 |
| `ᛳᛲᛶᛶ` | `getChatContactAllFriends` | 会话选择 |
| `ᲀᲁᛷᲈ` | `getChatConversationListSorted` | 会话选择 |
| `ᲁᛱᛶᛸ` | `getChatConversationListNoSort` | 会话选择 |
| `ᛲᛷᛷᲈ` | `getChatConversationLoadRemain` | 会话选择 |
| `ᛲᛵᛵᛶ` | `getChatConversationByIdDb` | 聊天记录导出 |
| `ᛶᛸᲁᛴ` | `getMarkAllConversationRead` | 一键已读 |
| `ᛶᲇᲁᲇ` | `getNoticeCountService` | 一键已读 |
| `ᛵᛱᲀ` | `getNoticeUnreadBottomMap` | 一键已读 |
| `ᲈᛱᛶᛳ` | `getNoticeNumberUnreadMap` | 一键已读 |
| `ᛱᛸᲁᛷ` | `getNoticeMarkAsRead` | 一键已读 |
| `ᛶᛵᛱᛶ` | `getClearNoticeUnreadCount` | 一键已读 |
| `ᲇᛶᛳᛳ` | `getMessageNoticeGroups` | 一键已读 |
| `ᲈᛳᲀᲀ` | `getNoticeIncludeMessageTab` | 一键已读 |
| `ᛷᛱᛱ` | `getIsIMSdkReady` | 自动续火消息去重 |
| `ᛴᲁᛴᲀ` | `getConversationModelMultiInstanceExt` | 自动续火消息去重 |
| `ᲁᲁᛵᛶ` | `getFindConversationIdByUid` | 自动续火消息去重 |
| `ᲀᛶᛱᲀ` | `getIMMsgDaoDelegate` | 自动续火消息去重 |
| `ᛵᛷᛲᛱ` | `getLastSelfSuccessSendMsg` | 自动续火消息去重 |
| `ᲀᛶᛸᛶ` | `getQueryMessagesAfterTime` | 自动续火消息去重 |
| `ᲇᲁᛳᲇ` | `getQueryOlderMessages` | 自动续火消息去重 |
| `ᲈᛴᛷᛵ` | `getChatStorageScanInit` | 聊天记录导出 |
| `ᛲᛲᛷᛲ` | `getChatStorageConversationIdField` | 聊天记录导出 |
| `ᛷᛴᲈᛷ` | `getUserSearchByDouyinId` | 根据抖音号打开用户主页 |
| `ᲇᛸᛳᛵ` | `getUserSearchRetrofitFactory` | 根据抖音号打开用户主页 |
| `ᛱᛴᲀᲁ` | `getUserSearchSingleBlockingGet` | 根据抖音号打开用户主页 |
| `ᛸᛸᛷᛶ` | `getMessagePopupWindowLayout` | 消息打开弹窗 |
| `ᲀᛶᛵᲈ` | `getShowPush` | 打开拍摄 |
| `ᛵᛲᛱ` | `getHomeStartRecordAbility` | 拍摄 |
| `ᛳᛲᛴᲀ` | `getFeedLongPressHelper` | 长按 |
| `ᛲᛴᛵᲀ` | `getIMSharePostscriptPanel` | 分享多选 |
| `ᛲᲀᛶᛵ` | `getIMSharePostscriptPanelContacts` | 分享多选 |
| `ᲇᛶᲀᲈ` | `getSharePostscriptPanelBind` | 分享附言面板绑定 |
| `ᲈᛷᲀᛵ` | `getShareCreateGroupButtonField` | 分享建群并发送按钮 |
| `ᲇᛳᲀᛸ` | `getShareTipParamsSelector` | 分享私信提示 |
| `ᛱᲇᲇᲁ` | `getShareSuccessTipCallback` | 分享私信提示 |
| `ᛷᛴᛳᛵ` | `getShareHideTipStrategy` | 分享私信提示 |
| `ᛷᛸᲀ` | `getProfileVisitorEnable` | 开启访客 |
| `ᛵᛳᲀᲇ` | `getProfileVisitor` | 主页访客列表强制解锁 |
| `ᛵᲇᛵᛷ` | `getInitKeva` | initKeva |
| `ᛲᛷᛳᛸ` | `getFeedPanelDispatchSelection` | 信息流卡片选中分发 |
| `ᛴᛲᲁᲈ` | `getOnViewHolderSelected` | 切换视频 |
| `ᛳᛶᛱᛱ` | `getOnViewHolderUnSelected` | 切换视频 |
| `ᲁᛴᲈᲁ` | `getLiveRoomNumberSetting` | 直播显示具体人数设置 |
| `ᛲᲁᲀᛳ` | `getLiveRoomNumber` | 直播显示具体人数 |
| `ᛲᲁᛱᛷ` | `getLiveRoomAudienceCountUpdates` | 直播显示具体人数 |
| `ᛴᛳᛲᲇ` | `getLiveRoomAudienceCountStateConstructor` | 直播显示具体人数 |
| `ᛷᲇᲇᛶ` | `getLiveRoomAudienceCountComposeRender` | 直播显示具体人数 |
| `ᛲᛵᲇᛴ` | `getHomeRefreshTips` | 首页刷新提示 |
| `ᛶᲁᛱᛷ` | `getFeedItemList` | 视频过滤 |
| `ᲀᛲᲁᛸ` | `getCurrentViewHolder` | getCurrentViewHolder |
| `ᲈᛳᛷᛴ` | `getLongPressPanelContext` | 长按弹出 |
| `ᛵᛳᛵ` | `getLongPressPanelContextGetter` | 长按弹出 |
| `ᛳᛸᛷᛴ` | `getLongPressPanelDialogField` | 长按弹出 |
| `ᛳᛵᛱᛲ` | `getContactListContainer` | 分享 |
| `ᛶᲁᛲᛸ` | `getFirstLineFunctionRv` | 分享 |
| `ᛵᛱᛴᛲ` | `getCommentActionParams` | 评论长按 |
| `ᛳᛷᲇᲁ` | `getScaleVideoPanelType` | 禁止打开评论缩放 |
| `ᛱᲀᲀᛸ` | `getShowShareDialogInner` | 打开分享 |
| `ᲇᛷᛴᛴ` | `getCurViewHolder` | getCurViewHolder |
| `ᛷᛸᲇᲇ` | `getFluxComponentRootList` | 视频控件列表 |
| `ᛳᛸᛴᲀ` | `getFluxComponentGraph` | 视频控件列表 |
| `ᲀᛸᛴᛳ` | `getBaseListFragmentPanelCurrentAweme` | 获取当前播放视频 |
| `ᲇᲇᛸ` | `getBaseListFragmentPanelHandlePause` | 视频暂停 |
| `ᛲᲇᛱᛵ` | `getIMInternalService` | im消息 |
| `ᲁᛴᲀ` | `getImMessageReceiveLog` | IM消息接收日志 |
| `ᲁᛳᲁᛳ` | `getPanelHandlePlay` | 恢复播放 |
| `ᛸᛴᛵᛵ` | `getDetailApiFetchBatch` | 插眼详情页批量获取视频 |
| `ᲇᛶᲁᛸ` | `getDetailFragmentPanelAddItems` | 插眼详情页追加视频 |
| `ᛳᛱᛶᛸ` | `getDetailFragmentPanelGetItems` | 插眼详情页获取视频列表 |
| `ᲇᛶᛶᛱ` | `getCommentHeaderConfigEnum` | 隐藏评论区左上角广告，相关搜索 |
| `ᛷᛸᛸᲈ` | `getCommentAiAnalysisTabShow` | 评论AI 解析 |
| `ᲀᛱᛲᲀ` | `getCommentTabShow` | 评论tab |
| `ᛳᛳᛸᛳ` | `getCommentPages` | 评论tab |
| `ᛱᛷᲇᛸ` | `getCommentWatermark` | 评论区水印 |
| `ᛸᛵᛴᛶ` | `getMainTitleBarContainer` | 首页 |
| `ᛷᛵᲀᲀ` | `getCommentPanelCustomHeightGetter` | 自定义评论面板高度 |
| `ᲇᛸᲇᲇ` | `COMMENT_KMP_PANEL_EXP_KEY` | 使用旧版评论区 |
| `ᛶᛱᲁ` | `getFeedFreeSpaceColouringPresenter` | 视频非全屏背景 |
| `ᛱᛵᛴᛴ` | `getFeedColouringConfigGetter` | 视频非全屏背景宿主着色配置 |
| `ᛱᲈᛱᲁ` | `getPhotoFeedBackgroundApply` | 图文非全屏背景 |
| `ᲇᛷᛷᲈ` | `getPhotoFeedBackgroundRootField` | 图文非全屏背景 |
| `ᛴᲈᲁᛷ` | `getPhotoFeedBackgroundHolderField` | 图文非全屏背景 |
| `ᲁᲁᲁᛴ` | `getPhotoFeedBackgroundImageGetter` | 图文非全屏背景 |
| `ᛷᲁᛳᛳ` | `getLivePhotoFeedBackgroundBind` | 实况图非全屏背景 |
| `ᛱᛴᛴᲁ` | `getPhotoFeedDecodedBitmapCallback` | 图文宿主解码位图回调 |
| `ᛸᛴᛸᲀ` | `getPhotoFeedResizeView` | 图片左右防溢出 |
| `ᛷᛴᛱᲀ` | `FeedAllScreenHelper_resizeView` | 视频缩放 |
| `ᛸᲀᛷ` | `FeedAllScreenHelperScreenWidth` | 视频缩放 |
| `ᲈᲁᲈᲁ` | `getCollectionAutoPlayNext` | 合集自动播放下一集 |
| `ᛱᛳᲀ` | `getGoToNextEpisode` | 合集自动播放下一集 |
| `ᲁᲀᛵᛷ` | `getCollectionAutoPlayNextTips` | 合集自动播放下一集提示信息 |
| `ᛵᲀᲇᲇ` | `getFeedNicknameWardTagView` | 昵称后面的插眼信息 |
| `ᛶᛷᛲᲁ` | `getMiniappAdParserParse` | 小程序广告解析 |
| `ᲁᛵᲇᛳ` | `getMiniappAdLynxDataMethod` | 小程序广告Lynx数据 |
| `ᛱᛴᛳᛱ` | `getMiniappAdTimerConstructor` | 小程序广告倒计时器 |
| `ᛳᲁᛸᛳ` | `getMiniappAdManagerShowMiniapp` | 小程序广告激励入口 |
| `ᛸᲇᲈᛶ` | `getMiniappAdManagerShowGame` | 小游戏广告激励入口 |
| `ᲈᲀᲀᛵ` | `getGroupChatProfileActivityOnDestroy` | 群聊资料页 |
| `ᲈᛲᛸᲇ` | `getVideoViewHolderCleanMode` | 视频相关 |
| `ᛵᲁᲀᛲ` | `getVideoViewHolderOnResume` | 视频相关 |
| `ᲇᛷᛴᛶ` | `getVideoViewHolderOnPause` | 视频相关 |

## 19. 抽查验证的功能实现深读（附精确源码行号证据）

以下 8 组功能均由分析人员逐行阅读 Java 反编译源码核实了「Hook 安装 → 回调类与 case 分支 → 配置键/native getter 读取 → 对宿主返回值/视图的操作」完整链路，无任何推测成分。

### 抽查 1：禁用新版长按播放控制模式（配置键 `disableNewLongPressPlayControlMode`）

- **目标**：目标抖音/字节方法：**`com.bytedance.ies.abmock.ABManager.getIntValue`**
- 安装代码：`yyds/ᛵᲁᛴᛶ.java:370`（L354 出现目标类名 `"com.bytedance.ies.abmock.ABManager"`，L365 种子 `-1074322189324288L` 经离线解码为 `"getIntValue"`，L368 指定参数 `(int, String, int, int)` 与返回 `int`）。
- 回调挂载：安装时传入 `new ᛳᛳᲀᲀ((byte) 7)`，在 `yyds/ᛳᛳᲀᲀ.java:249` 转而注册内层回调 `new ᛳᛳᲀᲀ((byte) 20)`。
- 业务拦截逻辑：`yyds/ᛳᛳᲀᲀ.java:500` 读取配置 `[127]`（`disableNewLongPressPlayControlMode`）并判断 `r17.ᲈᛵᲇᛶ.get(1)` 等于 `"long_press_play_control_modal_switch"`，满足时第 501 行执行 `r17.ᲇᛲᛲᛳ = 0;`，把宿主 AB 实验开关值改为 0。

### 抽查 2：网络请求日志（配置键 `networkRequestLog`）

- **目标**：目标抖音/字节方法：**`com.bytedance.retrofit2.CallServerInterceptor.intercept`**
- 目标加载与构造：`yyds/ᲈᛶᛲᲇ.java:11` 明文字符串 `"com.bytedance.retrofit2.CallServerInterceptor"`；L27 `r4.ᲈᛵᲇᛶ = "intercept"`；L28 参数类型 `com.bytedance.retrofit2.intercept.Interceptor$Chain`；L29 返回类型 `com.bytedance.retrofit2.SsResponse`。
- 安装代码：`yyds/ᲈᛶᛲᲇ.java:30` 调用模块桥 builder Hook（`ᲁᲈᛳᛸ`）。
- 配置读取与日志逻辑：Hook 回调 `yyds/ᛳᛴᲁ.java:665` 挂载内层回调，在 **`yyds/ᛳᛴᲁ.java:672`** 明确执行 `if (((Boolean) ᛷᛸᛵᛴ.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[67])).booleanValue() ...)` 判断 `networkRequestLog`（索引 67）是否开启。

### 抽查 3：禁用按返回自动刷新视频（配置键 `disableBackRefresh`）

- **目标**：目标抖音方法：模块符号键 **`backRefreshStrategy`**（「点返回刷新视频」）与 **`backPressInterceptor`**（「返回面板拦截」，具体宿主类由 native 哈希映射表解析）
- Hook 1（before）安装：`yyds/ᛵᲁᛴᛶ.java:97`，回调 `new ᛳᛳᲀᲀ((byte) 17)` → **`yyds/ᛳᛳᲀᲀ.java:483`** `if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ())`（`ᲇᲈᛷᲈ()` 即 `disableBackRefresh` 的 native getter）→ L484 `r15.ᛶᛴᛵᲁ(null)` 替换原方法返回结果，阻止刷新执行。
- Hook 2（after）安装：`yyds/ᛵᲁᛴᛶ.java:116`，回调 byte 8 → **`yyds/ᛳᛳᲀᲀ.java:254`** `if (ᛷᛸᛵᛴ.ᲇᲈᛷᲈ() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᲇᲇᛳ, Boolean.FALSE))` → 将其改为 `Boolean.TRUE`，拦截返回面板触发的刷新状态。

### 抽查 4：忽略首页非公开判定（配置键 `keepUnavailableFollowFeed`）

- **目标**：目标抖音方法：模块符号键 `getHomeFeedSafetyRecallResult`、`getHomeFeedCacheReviseStrategy`、`getHomeFeedPrivacyRecall`、`getHomeFeedErrorAutoSkip` 等；回调内直接关联抖音类 `com.ss.android.ugc.aweme.feed.adapter.VideoErrorViewHolder` 与 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel`
- 6 处 Hook 安装均在 `yyds/ᛵᲁᛴᛶ.java:119-122` 以及 `:178`、`:181`（before 模式）。
- 非公开召回拦截：`yyds/ᛳᛳᲀᲀ.java:347`（case 13）读取 native getter `ᛷᛸᛵᛴ.ᲀᛷᛲᲈ()`（即 `keepUnavailableFollowFeed`），开启时过滤清空非公开召回列表（日志字符串「已忽略首页推荐非公开召回: count=」在 L358）。
- 缓存与隐私拦截：`yyds/ᛳᛳᲀᲀ.java:383`（case 14，日志「已忽略首页缓存修正策略: type=」L384）与 `:408`（case 15「已忽略首页隐私双检非公开召回」L409）。
- 错误卡防自动切换：`yyds/ᛳᛳᲀᲀ.java:430`（case 16），L433/L436 使用明文类名 `com.ss.android.ugc.aweme.feed.adapter.VideoErrorViewHolder` 和 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel` 检查并阻止非公开内容自动跳走。

### 抽查 5：评论点赞真实数量（配置键 `showCommentDiggRealCount`）

- **目标**：目标抖音方法：模块符号键 **`getCommentDiggGlobalCountFormatter`**、**`getCommentLegacyDiggCountFormatter`**（中文标签均为「评论点赞真实数量」，具体宿主格式化类由 native 映射表解析）
- 安装代码：`yyds/ᛲᛴᛷᛶ.java:59`（`getCommentDiggGlobalCountFormatter`，after）和 `:69`（`getCommentLegacyDiggCountFormatter`，after），另 `:55` 用 `hook(method5).intercept(...)` 拦截调用者列表。
- 回调实现 1（case 12）：`yyds/ᛲᛲᛲᛳ.java:646` 读取 `ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()`（已核实为 `showCommentDiggRealCount` 的 native getter），true 时第 654 行 `r12.ᲇᛲᛲᛳ = String.valueOf(jLongValue)` 将格式化后的点赞文本替换为未缩略的真实数值。
- 回调实现 2（case 13）：`yyds/ᛲᛲᛲᛳ.java:664` 同样读取 `ᛴᲀᛵᲈ()` 并在 L670 替换返回值。

### 抽查 6：视频底部显示发布时间和发布地（配置组 `timeText` / `timePattern` / `timeTextTemplate` / `timeTextSize` / `timeTextColor`）

- **目标**：目标抖音类/方法：类 **`com.ss.android.ugc.aweme.flux.register.leftbottom.FeedBellowDescTimeComponentRegister`**（Flux 左下时间组件注册类，明文）；时间文本生成方法符号 `getVideoTimeText`（提示「视频底部显示发布时间和发布地」）
- Hook 1（组件启用控制）：`yyds/ᛵᲁᛴᛶ.java:194`（L182 明文字符串类名），回调 byte 19（`yyds/ᛳᛳᲀᲀ.java:495`）→ 内层 byte 27 → **`yyds/ᛳᛳᲀᲀ.java:678`** 读取 `[69]` `timeText`：包含 `"0"` 或 `"1"` 时 L681 令 `r31.ᲇᛲᛲᛳ = Boolean.TRUE` 强制显示该组件。
- Hook 2（时间文本重写）：`yyds/ᛵᲁᛴᛶ.java:208`（replace），回调在 **`yyds/ᛳᛳᲀᲀ.java:143`** 读取 `[71]` `timeTextTemplate`（空则用默认模板 `'{time} 发布地: {location}'`），`:149` 读取 `[70]` `timePattern` 格式化时间，`:155` 读取 `[72]` `timeTextSize` 设置 `textView.setTextSize`，`:156` 读取 `[73]` `timeTextColor` 并在 L163 调 `textView.setTextColor(Color.parseColor(string))` 上色（后接彩虹渐变动画分支）。

### 抽查 7：防视频/图文溢出（配置键 `preventVideoOverflow`、`preventVideoVerticalOverflow`、`preventPhotoOverflow`）

- **目标**：目标抖音方法：模块符号键 `FeedAllScreenHelper_resizeView`（视频缩放辅助 `FeedAllScreenHelper` 尺寸计算，对应标签「视频缩放」）与 `getPhotoFeedResizeView`（标签「图片左右防溢出」）
- 安装代码：`yyds/ᛵᲁᛴᛶ.java:387`（枚举 `ᛴᲈᛵᛷ.ᛷᛴᛱᲀ` 即 `FeedAllScreenHelper_resizeView`，标签「视频缩放」）与 `:388`（`getPhotoFeedResizeView`，after，标签「图片左右防溢出」）。
- 防视频左右/上下溢出：`yyds/ᛳᛳᲀᲀ.java:283` 和 `:284`（L282 局部数组别名 `r4 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ`），读取 `r4[173]`（`preventVideoOverflow`）与 `r4[174]`（`preventVideoVerticalOverflow`）后计算缩放尺寸。
- 防图片左右溢出：`yyds/ᛳᛳᲀᲀ.java:310` 读取 `[175]`（`preventPhotoOverflow`）为 true 时把图片宽度 `iIntValue3` 限制在屏幕宽度内（`Math.min`），保证图片完整显示不被裁切。

### 抽查 8：短剧内插广告拦截（模块内置策略，无独立布尔开关键）与右侧反馈图标替换（配置键 `rightWord`）

- **目标**：目标抖音方法 1（类与方法均明文）：**`com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent.checkCanInsert`**；目标 2：符号键 `getFeedbackIcon` 及面板类 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel`
- 短剧内插广告拦截：`yyds/ᛵᲁᛴᛶ.java:390` 明文加载类名 `"com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent"`，`:401` 指定方法名 `"checkCanInsert"`（返回 boolean），`:404` 执行 Hook。回调 byte 12（`yyds/ᛳᛳᲀᲀ.java:342`）→ 内层 byte 25 → **`yyds/ᛳᛳᲀᲀ.java:671`** 执行 `r30.ᲇᛲᛲᛳ = Boolean.FALSE;` 强制让 `checkCanInsert` 返回 false。
- 反馈图标替换：`yyds/ᛵᲁᛴᛶ.java:223`（replace，符号键 `getFeedbackIcon`）。回调 case 28 **`yyds/ᛳᛳᲀᲀ.java:687`** 读取 `ᛷᛸᛵᛴ.ᛲᛵᛱᛲ()`（即 `rightWord`）并与 `'反馈图标'` 匹配，随后反射遍历对象字段，在 L712 匹配 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel` 面板实例进行自定义图标替换。

