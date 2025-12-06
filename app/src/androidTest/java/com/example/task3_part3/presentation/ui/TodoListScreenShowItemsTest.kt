package com.example.task3_part3.presentation.ui

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.task3_part3.MainActivity
import org.junit.Rule
import org.junit.Test

class TodoListScreenShowItemsTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun all_three_items_are_displayed() {
        rule.onNodeWithText("Купить молоко").assertExists()
        rule.onNodeWithText("Позвонить маме").assertExists()
        rule.onNodeWithText("Сделать ДЗ по Android").assertExists()
    }
}
