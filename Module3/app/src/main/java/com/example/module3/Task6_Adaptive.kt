package com.example.module3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/* ЗАДАНИЕ 6: адаптивный интерфейс по WindowWidthSizeClass */
private val topics = listOf(
    "Compose" to "Современный декларативный UI-фреймворк для Android.",
    "ViewModel" to "Хранит состояние экрана и переживает смену конфигурации.",
    "Navigation" to "Библиотека для навигации между экранами Compose.",
    "Room" to "Обёртка над SQLite для хранения данных на устройстве.",
    "Flow" to "Асинхронный поток данных на основе корутин."
)

@Composable
fun AdaptiveScreen(widthSizeClass: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableIntStateOf(0) }

    when (widthSizeClass) {
        // Compact — одна колонка: список сверху, детали ниже
        WindowWidthSizeClass.Compact -> {
            Column(modifier = Modifier.fillMaxSize()) {
                TopicList(
                    selected = selected,
                    onSelect = { selected = it },
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
                HorizontalDivider()
                TopicDetails(
                    index = selected,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
            }
        }
        // Medium и Expanded — две колонки: список слева, детали справа
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(modifier = Modifier.fillMaxSize()) {
                TopicList(
                    selected = selected,
                    onSelect = { selected = it },
                    modifier = Modifier.weight(1f).fillMaxHeight()
                )
                VerticalDivider()
                TopicDetails(
                    index = selected,
                    modifier = Modifier.weight(1f).fillMaxHeight()
                )
            }
        }
        else -> {
            TopicList(selected, { selected = it }, Modifier.fillMaxSize())
        }
    }
}

@Composable
private fun TopicList(selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier, contentPadding = PaddingValues(8.dp)) {
        itemsIndexed(topics) { index, topic ->
            ListItem(
                headlineContent = { Text(topic.first) },
                modifier = Modifier.clickable { onSelect(index) },
                colors = ListItemDefaults.colors(
                    containerColor = if (index == selected)
                        MaterialTheme.colorScheme.secondaryContainer
                    else MaterialTheme.colorScheme.surface
                )
            )
        }
    }
}

@Composable
private fun TopicDetails(index: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text(topics[index].first, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(topics[index].second, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(name = "Compact", showSystemUi = true, device = "spec:width=411dp,height=891dp")
@Composable
fun AdaptiveCompactPreview() {
    MaterialTheme { Surface { AdaptiveScreen(WindowWidthSizeClass.Compact) } }
}

@Preview(name = "Expanded", showSystemUi = true, device = "spec:width=1000dp,height=600dp")
@Composable
fun AdaptiveExpandedPreview() {
    MaterialTheme { Surface { AdaptiveScreen(WindowWidthSizeClass.Expanded) } }
}
