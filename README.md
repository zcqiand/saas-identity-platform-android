# SaaS Multi-Tenant Multi-Application Identity Platform · Android Client

English | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-TW.md) | [日本語](README.ja.md)

Android client of the SaaS multi-tenant multi-application identity platform (`saas-identity-platform-android`) — one-line system positioning (to be filled in).

This repo is the runnable companion project of the case of "(book info TBD)" (to be filled in), and serves as the **source of truth** for the manuscript's code blocks.

## Quick Start

```bash
export PATH="/d/qiand-life/3-resources/8-ego/software/gradle-9.8.1/bin:$PATH"
export ANDROID_HOME="D:\qiand-life\3-resources\8-ego\software\android-sdk"
gradle test            # JVM unit tests (no device dependency)
gradle assembleDebug   # build the APK
```

> Dependency mirror and wrapper discipline are covered in CLAUDE.md; no in-repo gradlew onboarding (global gradle PATH).

## Run Configuration (In-App Configuration Page)

The backend base URL and clientId do not come from env; on first launch the app enters the **configuration page** for manual entry (isomorphic to the swift repo's ConfigView;
missing values block immediately, no default-value fallback, suite-hard-rules §1):

| Item | dev value | Notes |
| :--- | :--- | :--- |
| API address | `http://10.0.2.2:5104` (reaching the host from inside the emulator) / `http://localhost:5104` (running on the host itself) | X04 aspnetcore slot; backend switching is handled by the backend-config switcher |
| clientId | client identifier registered on the IdP side | Required business identity field (suite-hard-rules §3); android client registration is handled by the live wiring pass |

## Features

Describe the core features point by point (see `docs/functions/function-tree.md`).

## Tech Stack

| Technology | Version |
| :--- | :--- |
| Kotlin (built into AGP 9.4.1) + Jetpack Compose (BOM) + Ktor Client (ktor-bom, generated-area transport stack) + kotlinx-serialization-json | 2.2.10 / 2026.09.00 / 3.6.0 / 1.11.0 |

> Dependency versions match the `version_lock` in `version-lock.json`; do not introduce libraries outside the lock.

## Companion Books and Chapter Mapping

| Chapter | Topic | Corresponding Source Files |
| :--- | :--- | :--- |
| (to be filled in) | | |

### Book 1: "Android: From Basics to Real-World Projects" (Volume 4)

- Manuscript location: xr-know-021; code blocks in chapters 25, 30, 31, 32, 33, and 34 anchor to this repo via `source=`
- Companion version: `v0.1.0-20261031` (registry frozen tag; the code follows this)

| Chapter | Chapter Title | Corresponding Source Files |
| :--- | :--- | :--- |
| 25 | Integration debugging with the backend in practice | `app/src/main/kotlin/saas/identity/shared/api/AuthApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/OauthApi.kt` + `app/src/main/kotlin/saas/identity/shared/infrastructure/ApiClient.kt` + `app/src/main/kotlin/saas/identity/shared/infrastructure/RequestConfig.kt` + `app/src/main/kotlin/io/xr/harness/core/ApiGlue.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenRequest.kt` |
| 30 | Case 2: SaaS architecture and multi-tenancy | `app/src/main/kotlin/saas/identity/shared/api/AdminTenantsApi.kt` + `app/src/main/kotlin/io/xr/harness/app/AdminTenantsWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AdminTenantsViewModel.kt` + `app/src/main/kotlin/io/xr/harness/TenantScreens.kt` + `app/src/main/kotlin/saas/identity/shared/models/Tenant.kt` + `app/src/main/kotlin/saas/identity/shared/models/CreateTenantRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/AdminTenantsListTenants200Response.kt` + `app/src/main/kotlin/io/xr/harness/app/LoginWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AuthViewModel.kt` + `app/src/main/kotlin/io/xr/harness/MainActivity.kt` + `app/src/main/kotlin/io/xr/harness/core/SessionStore.kt` + `app/src/main/kotlin/saas/identity/shared/models/SwitchTenantResponse.kt` + `app/src/main/kotlin/saas/identity/shared/api/MeApi.kt` + `app/src/test/kotlin/io/xr/harness/ui/AdminTenantsViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` |
| 31 | Case 2: login authentication and SSO | `app/src/main/kotlin/saas/identity/shared/api/AuthApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/OauthApi.kt` + `app/src/main/kotlin/io/xr/harness/app/LoginWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AuthViewModel.kt` + `app/src/main/kotlin/io/xr/harness/app/EncryptedTokenStore.kt` + `app/src/main/kotlin/io/xr/harness/core/SessionStore.kt` + `app/src/main/kotlin/saas/identity/shared/models/LoginRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/LoginResponse.kt` + `app/src/main/kotlin/saas/identity/shared/models/AuthorizeCodeRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/OAuthAuthorize200Response.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenResponse.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/OAuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/app/EncryptedTokenStoreTest.kt` + `app/src/test/kotlin/io/xr/harness/core/SessionStoreTest.kt` |
| 32 | Case 2: role and menu authorization (RBAC) | `app/src/main/kotlin/saas/identity/shared/api/TenantRolesApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/TenantRoleMenusApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/ClientMenusApi.kt` + `app/src/main/kotlin/io/xr/harness/app/RolesWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/RolesViewModel.kt` + `app/src/main/kotlin/io/xr/harness/RolesScreens.kt` + `app/src/main/kotlin/io/xr/harness/RolesDialogs.kt` + `app/src/main/kotlin/saas/identity/shared/models/SysRole.kt` + `app/src/main/kotlin/saas/identity/shared/models/CreateSysRoleRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/UpdateSysRoleRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/RoleMenuGrant.kt` + `app/src/main/kotlin/saas/identity/shared/models/SetSysRoleMenusRequest.kt` + `app/src/main/kotlin/io/xr/harness/core/MenuTree.kt` + `app/src/main/kotlin/saas/identity/shared/models/EffectiveMenuNode.kt` + `app/src/test/kotlin/io/xr/harness/ui/RolesViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/core/MenuTreeTest.kt` |
| 33 | Case 2: member management and application integration | `app/src/main/kotlin/saas/identity/shared/api/TenantMembersApi.kt` + `app/src/main/kotlin/io/xr/harness/app/MembersWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/MembersViewModel.kt` + `app/src/main/kotlin/io/xr/harness/MembersScreens.kt` + `app/src/main/kotlin/io/xr/harness/MembersDialogs.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMember.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMemberView.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersListTenantUsers200Response.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersInviteTenantUserRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersChangeTenantUserStatusRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/SetTenantMemberRolesRequest.kt` + `app/src/main/kotlin/saas/identity/shared/api/TenantApplicationsApi.kt` + `app/src/main/kotlin/io/xr/harness/app/ApplicationsWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/TenantApplicationsViewModel.kt` + `app/src/main/kotlin/io/xr/harness/ApplicationsScreens.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantApplication.kt` + `app/src/main/kotlin/saas/identity/shared/models/SubscribeTenantApplicationRequest.kt` + `app/src/main/kotlin/saas/identity/shared/api/MeApi.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembership.kt` + `app/src/test/kotlin/io/xr/harness/ui/MembersViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/TenantApplicationsViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` |
| 34 | Case 2: integration acceptance and production release | `app/build.gradle.kts` + `gradle/libs.versions.toml` + `app/src/test/kotlin/io/xr/harness/Fn.kt` + `app/src/test/kotlin/io/xr/harness/FnAnnotationSmokeTest.kt` + `app/src/test/kotlin/io/xr/harness/HarnessTraceListener.kt` + `app/src/test/kotlin/io/xr/harness/core/SessionStoreTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AdminTenantsViewModelTest.kt` |
## Quick Links

- [CLAUDE.md](CLAUDE.md) — development conventions and coding standards
- [System Architecture](docs/ARCHITECTURE.md) — structure / boundaries / data flow / decisions
- [Function Spec](docs/functions/function-tree.md) — function names, descriptions, and acceptance criteria
- [Future Development Plan](PLAN.md) — todos and iteration direction
- [Changelog](CHANGELOG.md) — version change history
