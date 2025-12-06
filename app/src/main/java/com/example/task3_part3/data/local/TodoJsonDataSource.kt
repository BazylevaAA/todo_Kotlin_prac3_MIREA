package com.example.task3_part3.data.local

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.task3_part3.data.model.TodoItemDto


class TodoJsonDataSource(private val context: Context) {

    private val gson = Gson()

    fun getTodos(): List<TodoItemDto> {
        val json = context.assets.open("todos.json").bufferedReader().use {
            it.readText()
        }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return gson.fromJson(json, type)
    }
}

