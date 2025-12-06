package com.example.task3_part3.domain.usecase

import com.example.task3_part3.domain.model.TodoItem
import com.example.task3_part3.domain.repository.TodoRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class FakeRepo : TodoRepository {
    private val list = listOf(
        TodoItem(1, "t1", "d1", false),
        TodoItem(2, "t2", "d2", true),
        TodoItem(3, "t3", "d3", false)
    )

    override suspend fun getTodos(): List<TodoItem> = list
    override suspend fun toggleTodo(id: Int) {}
}

class GetTodosUseCaseTest {

    @Test
    fun getTodosReturns3Items() = runBlocking {
        val repo = FakeRepo()
        val useCase = GetTodosUseCase(repo)

        val result = useCase()

        assertEquals(3, result.size)
    }
}
