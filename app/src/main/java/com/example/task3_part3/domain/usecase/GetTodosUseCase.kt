package com.example.task3_part3.domain.usecase

import com.example.task3_part3.domain.model.TodoItem
import com.example.task3_part3.domain.repository.TodoRepository

class GetTodosUseCase(private val repo: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repo.getTodos()
}
