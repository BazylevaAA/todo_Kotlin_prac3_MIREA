package com.example.task3_part3.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.task3_part3.domain.model.TodoItem
import com.example.task3_part3.presentation.ui.component.TodoItemCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(
    list: List<TodoItem>,
    onItemClick: (Int) -> Unit,
    onToggle: (Int) -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Todo List") }) }
    ) { paddings ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddings)
        ) {
            items(list) { item ->
                TodoItemCard(
                    item = item,
                    onClick = { onItemClick(item.id) },
                    onToggle = { onToggle(item.id) }
                )
            }
        }
    }
}
