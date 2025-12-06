package com.example.task3_part3.domain.usecase

import com.example.task3_part3.domain.repository.TodoRepository

class ToggleTodoUseCase(private val repo: TodoRepository) {
    suspend operator fun invoke(id: Int) {
        repo.toggleTodo(id)
    }
}
