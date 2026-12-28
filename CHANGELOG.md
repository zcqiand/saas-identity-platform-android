# 更新日志

格式照 `v<MAJOR>.<MINOR>.<PATCH>-<YYYYMMDD>`（tag 即放行：全量回归绿后打 tag）。

尚无 tag。

## [Unreleased]

- test(clients): erp/crm 剔除消费端回放（2026-12-28 人裁，shared cc7e9a4；git grep 全仓扫描）——`AdminClientsViewModelTest.kt` fake-seam 桩 erp(…112)/crm(…113)→lab-management(…111)/saas-console(…114)，修改目标（update/setStatus/delete 用例）与「其他行不动」对照随之换锚，改名串与状态断言同步；ViewModel 实现零改动。目标测试 BUILD SUCCESSFUL + 全门 L0-L5 exit 0（首跑 L1 ktfmt 挑改名后行宽，ktfmtFormat 后全绿）。saas-swift 同构测试随「swift 先放放」挂账。

- feat(i18n): 六语 UI 界面语言（zh-CN / zh-TW / en / ja / de / es，2026-12-27 多语言镜像波）——新增零依赖 `io.xr.harness.i18n` 包：`Locale.kt`（Locale 枚举六语/原生名/DEFAULT_LOCALE/localeForCode）、`Messages.kt`（六语文案目录 + translate 缺失回退 zh-CN 再回键名 + `{param}` 占位符替换）、`LocaleStore.kt`（SharedPreferences 键 `saas.locale`，非法存量值自愈删除、空值回退默认不写入）、`LocaleController.kt`（Compose 状态 + 持久化）、`LanguageSwitcher.kt`（紧凑 Row：标签 ellipsis + TextButton 下拉 DropdownMenu 六语，不挤压既有表单布局）；MainActivity 登录/配置面全量翻译，登录页 reconfigure 下方挂语言选择；新增 `I18nTest` 10 测（顺序/键集齐/占位符一致/参数替换/持久化自愈/Controller）。无新增依赖，gate L0-L5 全绿。
- chore(rename): 系统显示名统一（suite 全家族批）——「实验室管理系统」→「建筑工程实验室管理系统」；「身份平台」名称位（标题/品牌/包描述/UI 标签）→「SaaS 多租户多应用身份平台」，行文短称保留。同批兄弟仓同节奏提交。
