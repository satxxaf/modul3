package com.example.module3

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/* ЗАДАНИЕ 1: прокручиваемый список LazyColumn */
// data class элемента списка: заголовок, описание, идентификатор ресурса изображения
data class CardItem(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

// Коллекция объектов (для примера используется стандартная иконка проекта;
// можно заменить своими картинками из res/drawable)
val cardItems = List(20) { index ->
    CardItem(
        id = index,
        title = "Карточка №${index + 1}",
        description = "Описание карточки номер ${index + 1}",
        imageRes = R.drawable.ic_launcher_foreground
    )
}

@Composable
fun CardListScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(cardItems, key = { it.id }) { item ->
            CardItemView(item)
        }
    }
}

@Composable
fun CardItemView(item: CardItem) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(item.imageRes),
                contentDescription = item.title,
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                Text(text = item.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun CardListPreview() { CardListScreen() }
