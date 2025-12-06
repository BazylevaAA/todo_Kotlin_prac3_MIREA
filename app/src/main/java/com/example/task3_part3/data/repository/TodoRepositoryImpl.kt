package com.example.task3_part3.data.repository

import com.example.task3_part3.data.local.TodoJsonDataSource
import com.example.task3_part3.data.model.TodoItemDto
import com.example.task3_part3.domain.model.TodoItem
import com.example.task3_part3.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val ds: TodoJsonDataSource
) : TodoRepository {

    private var cache: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = withContext(Dispatchers.IO) {
        if (cache == null) {
            val dtoList = ds.getTodos()
            cache = dtoList.map { it.toDomain() }.toMutableList()
        }
        cache!!.toList()
    }

    override suspend fun toggleTodo(id: Int) = withContext(Dispatchers.IO) {
        val list = cache ?: return@withContext
        val idx = list.indexOfFirst { it.id == id }
        if (idx != -1) {
            val item = list[idx]
            list[idx] = item.copy(isCompleted = !item.isCompleted)
        }
    }

    private fun TodoItemDto.toDomain(): TodoItem {
        return TodoItem(id, title, description, isCompleted)
    }
}
