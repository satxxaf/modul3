package com.example.todolist.data.model

import com.example.todolist.domain.model.TodoItem

// Модель данных (как в JSON-файле)
data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)

// Преобразование Data-модели в Domain-модель
fun TodoItemDto.toDomain(): TodoItem = TodoItem(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)
