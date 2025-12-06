package com.example.task3_part3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.task3_part3.domain.usecase.GetTodosUseCase
import com.example.task3_part3.domain.usecase.ToggleTodoUseCase

class TodoViewModelFactory(
    private val getUseCase: GetTodosUseCase,
    private val toggleUseCase: ToggleTodoUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(getUseCase, toggleUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
