package com.example.todolist.domain.repository

import com.example.todolist.domain.model.TodoItem

// Интерфейс репозитория живёт в Domain, реализация — в Data
interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
