package io.xr.harness.i18n

/**
 * 界面语言枚举（六语：zh-CN / zh-TW / en / ja / de / es）。
 *
 * 2026-12-26 多语言镜像波（方案 A：只翻译 UI chrome，测试/演示数据保持中文）。 默认 zh-CN，既有测试断言与界面不变。
 */
enum class Locale(val code: String, val displayName: String) {
  ZH_CN("zh-CN", "简体中文"),
  ZH_TW("zh-TW", "繁體中文"),
  EN("en", "English"),
  JA("ja", "日本語"),
  DE("de", "Deutsch"),
  ES("es", "Español"),
}

val DEFAULT_LOCALE: Locale = Locale.ZH_CN

/** 代码反查语言（非法/空返回 null，由 LocaleStore 自愈）。 */
fun localeForCode(code: String): Locale? = Locale.entries.firstOrNull { it.code == code }
