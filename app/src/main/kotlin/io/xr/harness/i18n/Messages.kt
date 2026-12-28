package io.xr.harness.i18n

/**
 * 界面文案目录（六语：zh-CN / zh-TW / en / ja / de / es）。
 *
 * 2026-12-26 多语言镜像波（方案 A：只翻译 UI chrome，测试/演示数据保持中文）。 默认 zh-CN，既有测试断言与界面不变；键集合与占位符集合由 I18nTest
 * 钉住（六语逐键齐）。
 */
private val ZH_CN: Map<String, String> =
    mapOf(
        "language.switch" to "界面语言",
        "login.title" to "登录",
        "login.username" to "用户名",
        "login.password" to "密码",
        "login.submit" to "登录",
        "login.submitting" to "登录中…",
        "login.reconfigure" to "重新配置",
        "backend.switch" to "切换后端",
        "backend.switch.current" to "切换后端：{label} ▾",
        "config.title" to "配置",
        "config.baseUrl" to "API 地址",
        "config.clientId" to "clientId",
        "config.save" to "保存",
    )

private val ZH_TW: Map<String, String> =
    mapOf(
        "language.switch" to "介面語言",
        "login.title" to "登入",
        "login.username" to "使用者名稱",
        "login.password" to "密碼",
        "login.submit" to "登入",
        "login.submitting" to "登入中…",
        "login.reconfigure" to "重新設定",
        "backend.switch" to "切換後端",
        "backend.switch.current" to "切換後端：{label} ▾",
        "config.title" to "設定",
        "config.baseUrl" to "API 位址",
        "config.clientId" to "clientId",
        "config.save" to "儲存",
    )

private val EN: Map<String, String> =
    mapOf(
        "language.switch" to "Language",
        "login.title" to "Sign in",
        "login.username" to "Username",
        "login.password" to "Password",
        "login.submit" to "Sign in",
        "login.submitting" to "Signing in…",
        "login.reconfigure" to "Reconfigure",
        "backend.switch" to "Switch backend",
        "backend.switch.current" to "Switch backend: {label} ▾",
        "config.title" to "Setup",
        "config.baseUrl" to "API URL",
        "config.clientId" to "clientId",
        "config.save" to "Save",
    )

private val JA: Map<String, String> =
    mapOf(
        "language.switch" to "表示言語",
        "login.title" to "ログイン",
        "login.username" to "ユーザー名",
        "login.password" to "パスワード",
        "login.submit" to "ログイン",
        "login.submitting" to "ログイン中…",
        "login.reconfigure" to "再設定",
        "backend.switch" to "バックエンドを切り替え",
        "backend.switch.current" to "バックエンドを切り替え：{label} ▾",
        "config.title" to "設定",
        "config.baseUrl" to "API アドレス",
        "config.clientId" to "clientId",
        "config.save" to "保存",
    )

private val DE: Map<String, String> =
    mapOf(
        "language.switch" to "Sprache",
        "login.title" to "Anmelden",
        "login.username" to "Benutzername",
        "login.password" to "Passwort",
        "login.submit" to "Anmelden",
        "login.submitting" to "Anmeldung läuft…",
        "login.reconfigure" to "Neu konfigurieren",
        "backend.switch" to "Backend wechseln",
        "backend.switch.current" to "Backend wechseln: {label} ▾",
        "config.title" to "Konfiguration",
        "config.baseUrl" to "API-Adresse",
        "config.clientId" to "clientId",
        "config.save" to "Speichern",
    )

private val ES: Map<String, String> =
    mapOf(
        "language.switch" to "Idioma",
        "login.title" to "Iniciar sesión",
        "login.username" to "Usuario",
        "login.password" to "Contraseña",
        "login.submit" to "Iniciar sesión",
        "login.submitting" to "Iniciando sesión…",
        "login.reconfigure" to "Reconfigurar",
        "backend.switch" to "Cambiar backend",
        "backend.switch.current" to "Cambiar backend: {label} ▾",
        "config.title" to "Configuración",
        "config.baseUrl" to "Dirección de API",
        "config.clientId" to "clientId",
        "config.save" to "Guardar",
    )

val MESSAGES: Map<Locale, Map<String, String>> =
    mapOf(
        Locale.ZH_CN to ZH_CN,
        Locale.ZH_TW to ZH_TW,
        Locale.EN to EN,
        Locale.JA to JA,
        Locale.DE to DE,
        Locale.ES to ES,
    )

/** 取文案并替换 `{param}` 占位符；缺失键退回 zh-CN 再退回键名（fail-visible）。 */
fun translate(locale: Locale, key: String, params: Map<String, String> = emptyMap()): String {
  val fallback = MESSAGES.getValue(DEFAULT_LOCALE)
  val template = MESSAGES.getValue(locale)[key] ?: fallback[key] ?: key
  return params.entries.fold(template) { acc, entry -> acc.replace("{${entry.key}}", entry.value) }
}
