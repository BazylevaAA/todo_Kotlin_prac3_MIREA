package com.example.task3_part3.domain.usecase

import com.example.task3_part3.domain.model.TodoItem
import com.example.task3_part3.domain.repository.TodoRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeToggleRepo : TodoRepository {

    private val list = mutableListOf(
        TodoItem(1, "t1", "d1", false)
    )

    override suspend fun getTodos(): List<TodoItem> = list

    override suspend fun toggleTodo(id: Int) {
        val i = list.indexOfFirst { it.id == id }
        if (i != -1) {
            val old = list[i]
            list[i] = old.copy(isCompleted = !old.isCompleted)
        }
    }
}

class ToggleTodoUseCaseTest {

    @Test
    fun toggleTodoChangesIsCompleted() = runBlocking {
        val repo = FakeToggleRepo()
        val useCase = ToggleTodoUseCase(repo)

        useCase(1)

        assertTrue(repo.getTodos()[0].isCompleted)
    }
}
