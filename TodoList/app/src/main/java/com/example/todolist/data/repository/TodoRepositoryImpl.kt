package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.model.toDomain
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Заглушка репозитория: читает задачи из JSON, а изменения хранит только в памяти (локально)
class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cache: MutableList<TodoItem>? = null

    private fun loadedList(): MutableList<TodoItem> {
        return cache ?: dataSource.getTodos()
            .map { it.toDomain() }
            .toMutableList()
            .also { cache = it }
    }

    override suspend fun getTodos(): List<TodoItem> = withContext(Dispatchers.IO) {
        loadedList().toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val list = loadedList()
        val index = list.indexOfFirst { it.id == id }
        if (index >= 0) {
            list[index] = list[index].copy(isCompleted = !list[index].isCompleted)
        }
    }
}
