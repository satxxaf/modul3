package com.example.module3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.module3.ui.theme.Module3Theme

/* ЗАДАНИЕ 2: экран для демонстрации темы (цвета, шрифты, формы) */
@Composable
fun ThemeDemoScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Заголовок (titleLarge)", style = MaterialTheme.typography.titleLarge)
        Text("Обычный текст (bodyLarge) — пользовательский шрифт", style = MaterialTheme.typography.bodyLarge)
        Text("Подпись (labelSmall)", style = MaterialTheme.typography.labelSmall)
        Button(onClick = {}) { Text("Кнопка") }
        Card(modifier = Modifier.fillMaxWidth()) {
            Text("Карточка с формой medium", modifier = Modifier.padding(16.dp))
        }
        OutlinedTextField(value = "Поле ввода", onValueChange = {}, label = { Text("Форма small") })
    }
}

@Preview(showSystemUi = true)
@Composable
fun ThemeDemoPreview() { Module3Theme { Surface { ThemeDemoScreen() } } }

@Preview(showSystemUi = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ThemeDemoDarkPreview() { Module3Theme { Surface { ThemeDemoScreen() } } }
