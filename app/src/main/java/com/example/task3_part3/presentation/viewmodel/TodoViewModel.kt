package com.example.task3_part3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task3_part3.domain.model.TodoItem
import com.example.task3_part3.domain.usecase.GetTodosUseCase
import com.example.task3_part3.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getUseCase: GetTodosUseCase,
    private val toggleUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val _list = MutableStateFlow<List<TodoItem>>(emptyList())
    val list: StateFlow<List<TodoItem>> = _list.asStateFlow()

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch {
            _list.value = getUseCase()
        }
    }

    fun onToggle(id: Int) {
        viewModelScope.launch {
            toggleUseCase(id)
            _list.value = getUseCase()
        }
    }
}
