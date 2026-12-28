package io.xr.harness.i18n

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/** 登录页语言选择行（六语）：单行紧凑——左标签单行省略，右下拉按钮只占自身内容宽， 不挤压既有登录字段（防窄屏变形）。 */
@Composable
fun LanguageSwitcher(locale: Locale, onSelect: (Locale) -> Unit) {
  var expanded by remember { mutableStateOf(false) }
  Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
        text = translate(locale, "language.switch"),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.weight(1f),
    )
    Spacer(modifier = Modifier.width(8.dp))
    Box {
      TextButton(onClick = { expanded = true }) {
        Text(text = "${locale.displayName} ▾", maxLines = 1)
      }
      DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
        Locale.entries.forEach { candidate ->
          DropdownMenuItem(
              text = { Text(text = candidate.displayName) },
              onClick = {
                expanded = false
                onSelect(candidate)
              },
          )
        }
      }
    }
  }
}
