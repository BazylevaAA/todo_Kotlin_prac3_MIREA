package com.example.task3_part3.presentation.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.task3_part3.MainActivity
import org.junit.Rule
import org.junit.Test

class NavigationListDetailTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun go_to_detail_and_back() {
        // открыть задачу "Купить молоко"
        rule.onNodeWithText("Купить молоко").performClick()

        //проверяем описание
        rule.onNodeWithText("2 литра, обезжиренное").assertExists()

        // нажимаем кнопку "Back"
        rule.onNodeWithContentDescription("Back").performClick()

        // обратно на списке
        rule.onNodeWithText("Сделать ДЗ по Android").assertExists()
    }
}
