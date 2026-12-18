package com.example.todolist

import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// Поддельный репозиторий для unit-тестов (без Android и без JSON-файла)
class FakeTodoRepository : TodoRepository {
    private val items = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index >= 0) items[index] = items[index].copy(isCompleted = !items[index].isCompleted)
    }
}

class TodoUseCasesTest {

    // 1) GetTodosUseCase возвращает 3 задачи
    @Test
    fun getTodosUseCase_returnsThreeTodos() = runTest {
        val useCase = GetTodosUseCase(FakeTodoRepository())

        val result = useCase()

        assertEquals(3, result.size)
    }

    // 2) toggleTodo меняет isCompleted
    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val repository = FakeTodoRepository()
        val toggle = ToggleTodoUseCase(repository)
        val get = GetTodosUseCase(repository)

        // задача 1 изначально не выполнена
        assertFalse(get().first { it.id == 1 }.isCompleted)

        toggle(1)
        assertTrue(get().first { it.id == 1 }.isCompleted)

        toggle(1)
        assertFalse(get().first { it.id == 1 }.isCompleted)
    }
}
