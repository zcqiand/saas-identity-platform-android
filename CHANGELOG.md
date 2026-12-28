# 更新日志

格式照 `v<MAJOR>.<MINOR>.<PATCH>-<YYYYMMDD>`（tag 即放行：全量回归绿后打 tag）。

尚无 tag。

## [Unreleased]

- refactor(members): **邀请成员 M00.F02.I06 代码退役（2026-12-08 人裁① invitations 链全家族退役的代码面收口，2026-12-28 批 C 挂账清偿）**——`scripts/gen-shared.sh` regen 生成区（invitations op / TenantMember / TenantMemberView / TenantMembersInviteTenantUserRequest 四件消失；shared 契约推进随批进：AdminUsers 新面（GET /api/v1/admin/users）、CreateSysUserRequest.password 转可空、AuthorizeCodeRequest 字段序）→ 手写面拆除：`MembersScreens.kt` 邀请行 UI + onInvite 回调、`MembersViewModel.kt` inviteMember 缝 + invite() + flatRow（嵌套视图扁平化纯函数随邀响应消亡）、`MembersWire.kt` inviteCall（9 缝→8 缝）、`MembersViewModelTest.kt` 两条 I06 测试 + allMarkedSeams 桩 + nestedStub（11→9 缝面用例随减）。树 I06/I07 翻已废弃同批（批 C）。全门 L0-L5 exit 0。兄弟仓同步：saas-miniprogram（手写调用面同构拆除）、saas-angular（生成物 stale regen 即净）同批收官。

- test(clients): erp/crm 剔除消费端回放（2026-12-28 人裁，shared cc7e9a4；git grep 全仓扫描）——`AdminClientsViewModelTest.kt` fake-seam 桩 erp(…112)/crm(…113)→lab-management(…111)/saas-console(…114)，修改目标（update/setStatus/delete 用例）与「其他行不动」对照随之换锚，改名串与状态断言同步；ViewModel 实现零改动。目标测试 BUILD SUCCESSFUL + 全门 L0-L5 exit 0（首跑 L1 ktfmt 挑改名后行宽，ktfmtFormat 后全绿）。saas-swift 同构测试随「swift 先放放」挂账。

- feat(i18n): 六语 UI 界面语言（zh-CN / zh-TW / en / ja / de / es，2026-12-27 多语言镜像波）——新增零依赖 `io.xr.harness.i18n` 包：`Locale.kt`（Locale 枚举六语/原生名/DEFAULT_LOCALE/localeForCode）、`Messages.kt`（六语文案目录 + translate 缺失回退 zh-CN 再回键名 + `{param}` 占位符替换）、`LocaleStore.kt`（SharedPreferences 键 `saas.locale`，非法存量值自愈删除、空值回退默认不写入）、`LocaleController.kt`（Compose 状态 + 持久化）、`LanguageSwitcher.kt`（紧凑 Row：标签 ellipsis + TextButton 下拉 DropdownMenu 六语，不挤压既有表单布局）；MainActivity 登录/配置面全量翻译，登录页 reconfigure 下方挂语言选择；新增 `I18nTest` 10 测（顺序/键集齐/占位符一致/参数替换/持久化自愈/Controller）。无新增依赖，gate L0-L5 全绿。
- chore(rename): 系统显示名统一（suite 全家族批）——「实验室管理系统」→「建筑工程实验室管理系统」；「身份平台」名称位（标题/品牌/包描述/UI 标签）→「SaaS 多租户多应用身份平台」，行文短称保留。同批兄弟仓同节奏提交。
