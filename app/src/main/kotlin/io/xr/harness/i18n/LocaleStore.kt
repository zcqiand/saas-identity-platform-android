package io.xr.harness.i18n

import io.xr.harness.core.PreferencesStore

/** 语言持久化键（与 web/RN/flutter/miniprogram 同源约定）。 */
const val LOCALE_STORAGE_KEY = "saas.locale"

/** 语言持久化存储（PreferencesStore 注入，JVM 单测无 Android 依赖）。 */
class LocaleStore(private val prefs: PreferencesStore) {

  /** 读取持久化语言；空或非法值自愈回默认并清坏值。 */
  fun hydrate(): Locale {
    val raw = prefs.getString(LOCALE_STORAGE_KEY)
    val parsed = raw?.let(::localeForCode)
    if (parsed != null) {
      return parsed
    }
    if (raw != null) {
      prefs.remove(LOCALE_STORAGE_KEY)
    }
    return DEFAULT_LOCALE
  }

  /** 选定语言落盘。 */
  fun select(locale: Locale) {
    prefs.putString(LOCALE_STORAGE_KEY, locale.code)
  }
}
