package com.example.task3_part3.presentation.ui

import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.task3_part3.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoCheckboxToggleTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun checkboxChangesState() {
        val checkbox = rule.onNodeWithTag("checkbox_1")

        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()

    }
}
