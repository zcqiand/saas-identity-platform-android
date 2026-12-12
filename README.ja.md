# SaaS マルチテナント マルチアプリケーション認証プラットフォーム · Android クライアント

[English](README.md) | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-TW.md) | 日本語

SaaS マルチテナント マルチアプリケーション認証プラットフォームの Android クライアント（`saas-identity-platform-android`）—— システム位置づけの一言（未記入）。

本リポジトリは『（書籍情報未定）』のケース（未記入）の実行可能な関連プロジェクトであり、原稿コードブロックの **source of truth** です。

## クイックスタート

```bash
export PATH="/d/qiand-life/3-resources/8-ego/software/gradle-9.8.1/bin:$PATH"
export ANDROID_HOME="D:\qiand-life\3-resources\8-ego\software\android-sdk"
gradle test            # JVM 単体テスト（デバイス依存なし）
gradle assembleDebug   # APK のビルド
```

> 依存ミラーと wrapper の規律は CLAUDE.md を参照。リポジトリ内 gradlew での入門は禁止（グローバル gradle PATH を使用）。

## 実行設定（アプリ内設定ページ）

バックエンドのベース URL と clientId は env から取得せず、アプリ初回起動時に**設定ページ**で手入力します（swift リポジトリの ConfigView と同構造。
欠落時は即ブロック、デフォルト値でのフォールバック禁止、suite-hard-rules §1）:

| 項目 | dev 値 | 説明 |
| :--- | :--- | :--- |
| API アドレス | `http://10.0.2.2:5104`（エミュレータ内からホストマシンへアクセス）/ `http://localhost:5104`（ホストマシンで直接実行） | X04 aspnetcore スロット。バックエンド切替は backend-config スイッチャーが担当 |
| clientId | IdP 側に登録済みの client 識別子 | 必須のビジネス識別フィールド（suite-hard-rules §3）。android client の登録は live 配線担当が処理 |

## 機能

コア機能を項目ごとに記述します（`docs/functions/function-tree.md` 参照）。

## 技術スタック

| 技術 | バージョン |
| :--- | :--- |
| Kotlin（AGP 9.4.1 に内蔵）+ Jetpack Compose（BOM）+ Ktor Client（ktor-bom、生成エリアのトランスポートスタック）+ kotlinx-serialization-json | 2.2.10 / 2026.09.00 / 3.6.0 / 1.11.0 |

> 依存バージョンは `version-lock.json` の `version_lock` と一致させており、lock 外のライブラリは導入しません。

## 関連書籍と章マッピング

| 章 | トピック | 対応ソースファイル |
| :--- | :--- | :--- |
| （未記入） | | |

### 書籍 1『Android 基礎から実プロジェクトまで』（第 4 巻）

- 原稿の位置づけ: xr-know-021、第 25・30・31・32・33・34 章の本文コードブロックが `source=` アンカーで本リポジトリに紐付く
- 対応バージョン: `v0.1.0-20261031`（registry 凍結タグ、コードはこれに準拠）

| 章 | 章題 | 対応ソースファイル |
| :--- | :--- | :--- |
| 25 | バックエンドとの結合テスト実践 | `app/src/main/kotlin/saas/identity/shared/api/AuthApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/OauthApi.kt` + `app/src/main/kotlin/saas/identity/shared/infrastructure/ApiClient.kt` + `app/src/main/kotlin/saas/identity/shared/infrastructure/RequestConfig.kt` + `app/src/main/kotlin/io/xr/harness/core/ApiGlue.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenRequest.kt` |
| 30 | ケース 2: SaaS アーキテクチャとマルチテナント | `app/src/main/kotlin/saas/identity/shared/api/AdminTenantsApi.kt` + `app/src/main/kotlin/io/xr/harness/app/AdminTenantsWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AdminTenantsViewModel.kt` + `app/src/main/kotlin/io/xr/harness/TenantScreens.kt` + `app/src/main/kotlin/saas/identity/shared/models/Tenant.kt` + `app/src/main/kotlin/saas/identity/shared/models/CreateTenantRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/AdminTenantsListTenants200Response.kt` + `app/src/main/kotlin/io/xr/harness/app/LoginWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AuthViewModel.kt` + `app/src/main/kotlin/io/xr/harness/MainActivity.kt` + `app/src/main/kotlin/io/xr/harness/core/SessionStore.kt` + `app/src/main/kotlin/saas/identity/shared/models/SwitchTenantResponse.kt` + `app/src/main/kotlin/saas/identity/shared/api/MeApi.kt` + `app/src/test/kotlin/io/xr/harness/ui/AdminTenantsViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` |
| 31 | ケース 2: ログイン認証と SSO | `app/src/main/kotlin/saas/identity/shared/api/AuthApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/OauthApi.kt` + `app/src/main/kotlin/io/xr/harness/app/LoginWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/AuthViewModel.kt` + `app/src/main/kotlin/io/xr/harness/app/EncryptedTokenStore.kt` + `app/src/main/kotlin/io/xr/harness/core/SessionStore.kt` + `app/src/main/kotlin/saas/identity/shared/models/LoginRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/LoginResponse.kt` + `app/src/main/kotlin/saas/identity/shared/models/AuthorizeCodeRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/OAuthAuthorize200Response.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/TokenResponse.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/OAuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/app/EncryptedTokenStoreTest.kt` + `app/src/test/kotlin/io/xr/harness/core/SessionStoreTest.kt` |
| 32 | ケース 2: ロールとメニューの認可（RBAC） | `app/src/main/kotlin/saas/identity/shared/api/TenantRolesApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/TenantRoleMenusApi.kt` + `app/src/main/kotlin/saas/identity/shared/api/ClientMenusApi.kt` + `app/src/main/kotlin/io/xr/harness/app/RolesWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/RolesViewModel.kt` + `app/src/main/kotlin/io/xr/harness/RolesScreens.kt` + `app/src/main/kotlin/io/xr/harness/RolesDialogs.kt` + `app/src/main/kotlin/saas/identity/shared/models/SysRole.kt` + `app/src/main/kotlin/saas/identity/shared/models/CreateSysRoleRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/UpdateSysRoleRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/RoleMenuGrant.kt` + `app/src/main/kotlin/saas/identity/shared/models/SetSysRoleMenusRequest.kt` + `app/src/main/kotlin/io/xr/harness/core/MenuTree.kt` + `app/src/main/kotlin/saas/identity/shared/models/EffectiveMenuNode.kt` + `app/src/test/kotlin/io/xr/harness/ui/RolesViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/core/MenuTreeTest.kt` |
| 33 | ケース 2: メンバー管理とアプリケーション統合 | `app/src/main/kotlin/saas/identity/shared/api/TenantMembersApi.kt` + `app/src/main/kotlin/io/xr/harness/app/MembersWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/MembersViewModel.kt` + `app/src/main/kotlin/io/xr/harness/MembersScreens.kt` + `app/src/main/kotlin/io/xr/harness/MembersDialogs.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMember.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMemberView.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersListTenantUsers200Response.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersInviteTenantUserRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembersChangeTenantUserStatusRequest.kt` + `app/src/main/kotlin/saas/identity/shared/models/SetTenantMemberRolesRequest.kt` + `app/src/main/kotlin/saas/identity/shared/api/TenantApplicationsApi.kt` + `app/src/main/kotlin/io/xr/harness/app/ApplicationsWire.kt` + `app/src/main/kotlin/io/xr/harness/ui/TenantApplicationsViewModel.kt` + `app/src/main/kotlin/io/xr/harness/ApplicationsScreens.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantApplication.kt` + `app/src/main/kotlin/saas/identity/shared/models/SubscribeTenantApplicationRequest.kt` + `app/src/main/kotlin/saas/identity/shared/api/MeApi.kt` + `app/src/main/kotlin/saas/identity/shared/models/TenantMembership.kt` + `app/src/test/kotlin/io/xr/harness/ui/MembersViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/TenantApplicationsViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` |
| 34 | ケース 2: 結合検収と本番リリース | `app/build.gradle.kts` + `gradle/libs.versions.toml` + `app/src/test/kotlin/io/xr/harness/Fn.kt` + `app/src/test/kotlin/io/xr/harness/FnAnnotationSmokeTest.kt` + `app/src/test/kotlin/io/xr/harness/HarnessTraceListener.kt` + `app/src/test/kotlin/io/xr/harness/core/SessionStoreTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AuthViewModelTest.kt` + `app/src/test/kotlin/io/xr/harness/ui/AdminTenantsViewModelTest.kt` |
## クイックリンク

- [CLAUDE.md](CLAUDE.md) — 開発規約とコーディング規範
- [システムアーキテクチャ](docs/ARCHITECTURE.md) — 構造 / 境界 / データフロー / 意思決定
- [機能仕様](docs/functions/function-tree.md) — 機能名・説明・受入基準
- [今後の開発計画](PLAN.md) — TODO とイテレーション方針
- [更新履歴](CHANGELOG.md) — バージョン変更履歴
