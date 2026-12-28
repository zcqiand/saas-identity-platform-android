package io.xr.harness.i18n

import io.xr.harness.core.PreferencesStore
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/** 六语内核 + LocaleStore JVM 单测（2026-12-26 六语登录镜像波；工程设施测试不挂 @Fn）。 */
class I18nTest {

  class MemPrefs : PreferencesStore {
    val map = mutableMapOf<String, String>()

    override fun getString(key: String): String? = map[key]

    override fun putString(key: String, value: String) {
      map[key] = value
    }

    override fun remove(key: String) {
      map.remove(key)
    }
  }

  private val prefs = MemPrefs()
  private val store = LocaleStore(prefs)

  @Test
  fun `six locales in canonical order with native names`() {
    assertEquals(listOf("zh-CN", "zh-TW", "en", "ja", "de", "es"), Locale.entries.map { it.code })
    assertEquals(
        listOf("简体中文", "繁體中文", "English", "日本語", "Deutsch", "Español"),
        Locale.entries.map { it.displayName },
    )
    assertEquals(Locale.ZH_CN, DEFAULT_LOCALE)
    assertNull(localeForCode("fr"))
    assertEquals(Locale.JA, localeForCode("ja"))
  }

  @Test
  fun `every locale carries the same key set as zh-CN`() {
    val baseline = MESSAGES.getValue(Locale.ZH_CN).keys
    Locale.entries.forEach { locale ->
      assertEquals(baseline, MESSAGES.getValue(locale).keys, "key set mismatch: ${locale.code}")
    }
  }

  @Test
  fun `every locale preserves placeholder set per key`() {
    val placeholder = Regex("\\{([A-Za-z]+)\\}")
    val baseline = MESSAGES.getValue(Locale.ZH_CN)
    Locale.entries.forEach { locale ->
      val table = MESSAGES.getValue(locale)
      baseline.forEach { (key, template) ->
        val expected = placeholder.findAll(template).map { it.groupValues[1] }.toSet()
        val actual = placeholder.findAll(table.getValue(key)).map { it.groupValues[1] }.toSet()
        assertEquals(expected, actual, "${locale.code}:$key")
      }
    }
  }

  @Test
  fun `all messages non-blank`() {
    MESSAGES.forEach { (locale, table) ->
      table.forEach { (key, value) -> assertTrue(value.isNotBlank(), "${locale.code}:$key blank") }
    }
  }

  @Test
  fun `translate returns localized chrome and substitutes placeholders`() {
    assertEquals("登录", translate(Locale.ZH_CN, "login.submit"))
    assertEquals("登入", translate(Locale.ZH_TW, "login.submit"))
    assertEquals("Sign in", translate(Locale.EN, "login.submit"))
    assertEquals("ログイン", translate(Locale.JA, "login.submit"))
    assertEquals("Anmelden", translate(Locale.DE, "login.submit"))
    assertEquals("Iniciar sesión", translate(Locale.ES, "login.submit"))
    assertEquals(
        "Switch backend: Next.js API ▾",
        translate(Locale.EN, "backend.switch.current", mapOf("label" to "Next.js API")),
    )
    assertEquals(
        "切换后端：Next.js API ▾",
        translate(Locale.ZH_CN, "backend.switch.current", mapOf("label" to "Next.js API")),
    )
    assertEquals("missing.key", translate(Locale.EN, "missing.key"))
  }

  @Test
  fun `hydrate empty prefs returns default without writing`() {
    assertEquals(Locale.ZH_CN, store.hydrate())
    assertTrue(prefs.map.isEmpty())
  }

  @Test
  fun `select persists and hydrate reads back`() {
    store.select(Locale.DE)
    assertEquals("de", prefs.map[LOCALE_STORAGE_KEY])
    assertEquals(Locale.DE, store.hydrate())
  }

  @Test
  fun `invalid stored value self-heals to default and is removed`() {
    prefs.map[LOCALE_STORAGE_KEY] = "fr"
    assertEquals(Locale.ZH_CN, store.hydrate())
    assertFalse(prefs.map.containsKey(LOCALE_STORAGE_KEY))
  }

  @Test
  fun `controller exposes hydrated locale and persists selection`() {
    val controller = LocaleController(store)
    assertEquals(Locale.ZH_CN, controller.locale)
    controller.select(Locale.ES)
    assertEquals(Locale.ES, controller.locale)
    assertEquals("es", prefs.map[LOCALE_STORAGE_KEY])
    assertEquals(Locale.ES, LocaleController(store).locale)
  }

  @Test
  fun `controller starts from persisted locale`() {
    prefs.map[LOCALE_STORAGE_KEY] = "ja"
    assertEquals(Locale.JA, LocaleController(store).locale)
  }
}
