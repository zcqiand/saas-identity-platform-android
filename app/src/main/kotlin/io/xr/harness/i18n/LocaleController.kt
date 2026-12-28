package io.xr.harness.i18n

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** 语言可观察状态（Compose 根持有一份；登录页与选择器共用，切换同屏刷新并落盘）。 */
class LocaleController(private val store: LocaleStore) {

  var locale: Locale by mutableStateOf(store.hydrate())
    private set

  fun select(next: Locale) {
    store.select(next)
    locale = next
  }
}
