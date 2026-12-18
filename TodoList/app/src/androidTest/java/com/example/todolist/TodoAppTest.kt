package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class TodoAppTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    // Задачи читаются из JSON в фоновом потоке, поэтому ждём их появления
    private fun waitForTodos() {
        composeTestRule.waitUntil(5_000) {
            composeTestRule.onAllNodesWithText("Купить молоко")
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    // 3) Отображаются все 3 задачи из JSON
    @Test
    fun allThreeTodosAreDisplayed() {
        waitForTodos()

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // 4) Чекбокс переключает статус
    @Test
    fun checkbox_togglesStatus() {
        waitForTodos()

        val checkboxes = composeTestRule.onAllNodes(isToggleable())
        checkboxes[0].assertIsOff()      // "Купить молоко" — не выполнена
        checkboxes[1].assertIsOn()       // "Позвонить маме" — выполнена

        checkboxes[0].performClick()
        checkboxes[0].assertIsOn()

        checkboxes[1].performClick()
        checkboxes[1].assertIsOff()
    }

    // 5) Навигация List -> Detail -> List
    @Test
    fun navigation_listToDetailAndBack() {
        waitForTodos()

        // List -> Detail
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithText("Не выполнено").assertIsDisplayed()

        // Detail -> List
        composeTestRule.onNodeWithContentDescription("Назад").performClick()
        composeTestRule.onNodeWithText("Не выполнено").assertDoesNotExist()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}
