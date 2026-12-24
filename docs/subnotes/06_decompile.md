# 06 · 全量反编译（DEX → Java）

日期：2026-12-24
输入：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\classes.dex`（6,692,300 字节，SHA-256 `e446378b63bf4dad6f6b6f0ffa0ca0f8b94cf102445361e87453bd72feba9302`，未修改）
产出：`D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\source\`

## 结果

- 工具：**JADX 1.5.7 CLI**（`jadx.cli.JadxCLI`）。官方 release 包解压在 `tools\jadx-1.5.7\`，只从该目录运行，未做系统安装；主 jar 为 `tools\jadx-1.5.7\lib\jadx-1.5.7-all.jar`。
- 输出：**4,522 个 .java 文件，104 个目录，28,601,807 字节（27.28 MiB），24,937,626 字符，489,373 行**。全部为 UTF-8，0 个空文件。
- 类：JADX 读入 **4,775** 个类，最终树可定位 **4,775 / 4,775（100%）**（4,522 个独立 .java 文件 + 253 个内联的嵌套/匿名类）；方法：JADX 装入 **24,776** 个方法（其中 22,405 个有代码、2,371 个无代码）、1,298,701 条指令，**24,733 / 24,776（99.83%）** 无反编译错误，**43 个方法（0.17%）** 为 `Method not decompiled` 异常桩。
- JADX 退出码 3（`ERROR - finished with errors, count: 80`，其中 43 个 Method 节点，分布 39 个文件），另有 192 条 warning（51 个节点）。
- 最大文件 `source\sources\yyds\ᛸᛶᲈᛳ.java`，5,467,692 字节。

## 目录结构

```
source\
├─ sources\
│  ├─ android\        4 个 .java
│  ├─ androidx\      51
│  ├─ com\          108
│  ├─ io\             1
│  ├─ okhttp3\        1
│  ├─ org\          321
│  ├─ readme\         1
│  └─ yyds\        4035
└─ resources\      （空）
```

每个包按原 DEX 包路径建目录，文件名 = DEX 原始类名（Unicode 混淆名，**未重命名**）。顶层包计数合计 4,522。

## 所用命令

在 `D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp` 下：

```
java -Xmx12g -Dfile.encoding=UTF-8 -cp tools\jadx-1.5.7\lib\jadx-1.5.7-all.jar jadx.cli.JadxCLI -d source -r --show-bad-code --comments-level info --rename-flags none --log-level debug -j 8 classes.dex
```

退出码 3，20 秒。完整日志：`subnotes\06_jadx_run2.log`（275,944 字节）。`--rename-flags none` 是必须的：默认策略会把 Unicode 类名改成 `AbstractC####` 之类；`-r` 跳过资源，`--show-bad-code` 保留失败桩与原始代码。该 all.jar 的 Main-Class 是 `jadx.gui.JadxGUI`，必须用 `-cp ... jadx.cli.JadxCLI`，不能 `java -jar`。清理过 `loaded from:` 注释中的本机绝对路径（4,519 个文件各 1 处，只改注释，改后为 `classes.dex`）。

## 覆盖补全（3 个漏类）

JADX 默认整树产出 4,519 个 .java；逐名对账 4,775 个 DEX 类：4,519 个有独立文件，253 个无独立文件但类名可在源码文本命中（77 个 `$` 内部类在父类文件中、174 个 `// from class:` 内联注释等），3 个完全缺席：`yyds.ᛱᛳᛳᛳ`、`yyds.ᲇᛲᛱᛶ`、`yyds.ᲈᛸᛸᛳ`。这三个已补齐，最终 4,522 文件、4,775/4,775 类名可定位：

- `yyds.ᲇᛲᛱᛶ.java`、`yyds.ᲈᛸᛸᛳ.java`：从同版本 JADX 的 `--no-inline-anonymous --no-move-inner-classes` 辅助输出（`source_stats_noinline`，已清理）原样拷入；默认树缺而辅助树有。
- `yyds.ᛱᛳᛳᛳ.java`：仅 76 字节元数据的空壳类（`public abstract synthetic`，0 字段，0 方法，implements `yyds.ᛲᲈᛶᲁ`），JADX 不输出；按 DEX 类定义手工重建为合法 Java 空类，文件内注释标明「Reconstructed from DEX class metadata (JADX 1.5.7 omitted this class)」。

## 失败与验证

- 失败：43 个方法体反编译失败，散在 39 个文件，源内是 `JADX ERROR: JadxRuntimeException` + `throw new UnsupportedOperationException("Method not decompiled: ...")` 桩；`JADX ERROR` 出现 43 次。日志汇总 `ERROR - finished with errors, count: 80`（冗余错误记录），`WARN - 192 warnings in 51 nodes`。其余 24,733 个方法无错误。
- 验证：按类名末段（去掉 `$` 外部类前缀）对全树文本检索，4,775/4,775 个 DEX 类可命中（253 个无独立文件者是父类内嵌或 `// from class:` 内联）；JADX JSON 输出的 `mapping.json` 同样为 4,775 类、24,776 方法，与 DEX 的 androguard 统计一致。最终树清单指纹 `tree_manifest_sha256 = 5ec25e848542c20466287f1a5decfe619e97b3b06eadda4263fe377a182437e1`（排序后 相对路径+size+文件SHA256 的 SHA256）。
- 未运行全树 javac（缺 Android SDK 依赖，JADX 输出也非为可编译设计）；覆盖率是类名/方法条目口径，不是编译通过率。
- 机器可读统计：`subnotes\06_decompile_stats.json`。
