# SaaS 多租戶多應用身份平臺 Android 端

[English](README.md) | [简体中文](README.zh-CN.md) | 繁體中文 | [日本語](README.ja.md)

SaaS 多租戶多應用身份平臺 Android 端（`saas-identity-platform-android`）——一句話系統定位（待補）。

本倉為《（書稿資訊待補）》案例（待補）的可執行配套工程，是書稿程式碼塊的 **source of truth**。

## 快速開始

```bash
export PATH="/d/qiand-life/3-resources/8-ego/software/gradle-9.8.1/bin:$PATH"
export ANDROID_HOME="D:\qiand-life\3-resources\8-ego\software\android-sdk"
gradle test            # JVM 单测（无设备依赖）
gradle assembleDebug   # 构建 APK
```

> 依賴映象與 wrapper 紀律見 CLAUDE.md；禁倉內 gradlew 入門（全域性 gradle PATH）。

## 執行設定（應用內設定頁）

後端基址與 clientId 不走 env，應用首啟進**設定頁**手填（swift 倉 ConfigView 同構；
缺失即攔，禁止預設值兜底，suite-hard-rules §1）：

| 項 | dev 值 | 說明 |
| :--- | :--- | :--- |
| API 地址 | `http://10.0.2.2:5104`（模擬器內訪問宿主機）/ `http://localhost:5104`（宿主機直跑） | X04 aspnetcore 槽，後端切換歸 backend-config 切換器 |
| clientId | IdP 側已註冊的 client 標識 | 必填業務身份欄位（suite-hard-rules §3），android client 註冊歸 live 接線刀 |

## 功能特性

按特性分點描述核心功能（見 `docs/functions/function-tree.md`）。

## 技術棧

| 技術 | 版本 |
| :--- | :--- |
| Kotlin（AGP 9.4.1 內建）+ Jetpack Compose（BOM）+ Ktor Client（ktor-bom，生成區傳輸棧）+ kotlinx-serialization-json | 2.2.10 / 2026.09.00 / 3.6.0 / 1.11.0 |

> 依賴版本與 `version-lock.json` 的 `version_lock` 一致，不引入 lock 外的庫。

## 配套書籍及章節對映

| 章 | 主題 | 對應原始檔 |
| :--- | :--- | :--- |
| （待補） | | |

### 書一《Android 從入門到專案實踐》（卷4）

- 書稿定位：xr-know-021，第 25、30、31、32、33、34 章正文程式碼塊掛本倉 `source=` 錨點
- 配套版本：`v0.1.0-20261031`（registry 凍結 tag，程式碼以此為準）

| 章 | 章題 | 對應原始檔 |
| :--- | :--- | :--- |
| 25 | 與後端聯調實戰 | `app/src/main/kotlin/saas/identity/shared/api/AuthApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/OauthApi.kt` + `app/src/main/kotlin/saas/identity/shared/infrastructure/ApiClient.kt` + `app/src/main/kotlin/saas/identity/shared/infrastructure/RequestConfig.kt` + `app/src/main/kotlin/io/xr/harness/core/ApiGlue.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenRequest.kt` |
| 30 | 案例二：SaaS 架構與多租戶 | `app/src/main/kotlin/saas/identity/shared/api/AdminTenantsApi.kt` + `app/src/main/kotlin/io/xr/harness/app/AdminTenantsWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AdminTenantsViewModel.kt` + `app/src/main/kotlin/io/xr/harness/TenantScreens.kt` + `app/src/main/kotlin/saas/identity/shared/models/Tenant.kt` + `app/src/main/kotlin/saas/identity/shared/models/CreateTenantRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/AdminTenantsListTenants200Response.kt` + `app/src/main/kotlin/io/xr/harness/app/LoginWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AuthViewModel.kt` + `app/src/main/kotlin/io/xr/harness/MainActivity.kt` + `app/src/main/kotlin/io/xr/harness/core/SessionStore.kt` + `app/src/main/kotlin/saas/identity/shared/models/SwitchTenantResponse.kt` + `app/src/main/kotlin/saas/identity/shared/api/MeApi.kt` + `app/src/test/kotlin/io/xr/harness/ui/AdminTenantsViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` |
| 31 | 案例二：登入認證與 SSO | `app/src/main/kotlin/saas/identity/shared/api/AuthApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/OauthApi.kt` + `app/src/main/kotlin/io/xr/harness/app/LoginWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AuthViewModel.kt` + `app/src/main/kotlin/io/xr/harness/app/EncryptedTokenStore.kt` + `app/src/main/kotlin/io/xr/harness/core/SessionStore.kt` + `app/src/main/kotlin/saas/identity/shared/models/LoginRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/LoginResponse.kt` + `app/src/main/kotlin/saas/identity/shared/models/AuthorizeCodeRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/OAuthAuthorize200Response.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenResponse.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/OAuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/app/EncryptedTokenStoreTest.kt` + `app/src/test/kotlin/io/xr/harness/core/SessionStoreTest.kt` |
| 32 | 案例二：角色與選單授權（RBAC） | `app/src/main/kotlin/saas/identity/shared/api/TenantRolesApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/TenantRoleMenusApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/ClientMenusApi.kt` + `app/src/main/kotlin/io/xr/harness/app/RolesWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/RolesViewModel.kt` + `app/src/main/kotlin/io/xr/harness/RolesScreens.kt` + `app/src/main/kotlin/io/xr/harness/RolesDialogs.kt` + `app/src/main/kotlin/saas/identity/shared/models/SysRole.kt` + `app/src/main/kotlin/saas/identity/shared/models/CreateSysRoleRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/UpdateSysRoleRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/RoleMenuGrant.kt` + `app/src/main/kotlin/saas/identity/shared/models/SetSysRoleMenusRequest.kt` + `app/src/main/kotlin/io/xr/harness/core/MenuTree.kt` + `app/src/main/kotlin/saas/identity/shared/models/EffectiveMenuNode.kt` + `app/src/test/kotlin/io/xr/harness/ui/RolesViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/core/MenuTreeTest.kt` |
| 33 | 案例二：成員管理與應用整合 | `app/src/main/kotlin/saas/identity/shared/api/TenantMembersApi.kt` + `app/src/main/kotlin/io/xr/harness/app/MembersWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/MembersViewModel.kt` + `app/src/main/kotlin/io/xr/harness/MembersScreens.kt` + `app/src/main/kotlin/io/xr/harness/MembersDialogs.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMember.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMemberView.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersListTenantUsers200Response.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersInviteTenantUserRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersChangeTenantUserStatusRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/SetTenantMemberRolesRequest.kt` + `app/src/main/kotlin/saas/identity/shared/api/TenantApplicationsApi.kt` + `app/src/main/kotlin/io/xr/harness/app/ApplicationsWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/TenantApplicationsViewModel.kt` + `app/src/main/kotlin/io/xr/harness/ApplicationsScreens.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantApplication.kt` + `app/src/main/kotlin/saas/identity/shared/models/SubscribeTenantApplicationRequest.kt` + `app/src/main/kotlin/saas/identity/shared/api/MeApi.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembership.kt` + `app/src/test/kotlin/io/xr/harness/ui/MembersViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/TenantApplicationsViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` |
| 34 | 案例二：聯調驗收與生產釋出 | `app/build.gradle.kts` + `gradle/libs.versions.toml` + `app/src/test/kotlin/io/xr/harness/Fn.kt` + `app/src/test/kotlin/io/xr/harness/FnAnnotationSmokeTest.kt` + `app/src/test/kotlin/io/xr/harness/HarnessTraceListener.kt` + `app/src/test/kotlin/io/xr/harness/core/SessionStoreTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AdminTenantsViewModelTest.kt` |
## 快速連結

- [CLAUDE.md](CLAUDE.md) — 開發約定與編碼規範
- [系統架構.md](docs/ARCHITECTURE.md) — 結構 / 邊界 / 資料流 / 決策
- [功能規格.md](docs/functions/function-tree.md) — 功能名稱、描述與驗收標準
- [未來開發計劃](PLAN.md) — 待辦與迭代方向
- [更新日誌](CHANGELOG.md) — 版本變更記錄
