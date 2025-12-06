package com.example.task3_part3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.task3_part3.data.local.TodoJsonDataSource
import com.example.task3_part3.data.repository.TodoRepositoryImpl
import com.example.task3_part3.domain.usecase.GetTodosUseCase
import com.example.task3_part3.domain.usecase.ToggleTodoUseCase
import com.example.task3_part3.navigation.AppNavGraph
import com.example.task3_part3.presentation.viewmodel.TodoViewModel
import com.example.task3_part3.presentation.viewmodel.TodoViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val ds = TodoJsonDataSource(this)
        val repo = TodoRepositoryImpl(ds)
        val getUseCase = GetTodosUseCase(repo)
        val toggleUseCase = ToggleTodoUseCase(repo)
        val factory = TodoViewModelFactory(getUseCase, toggleUseCase)
        val vm = ViewModelProvider(this, factory)[TodoViewModel::class.java]

        setContent {
            AppNavGraph(vm = vm)
        }
    }
}
