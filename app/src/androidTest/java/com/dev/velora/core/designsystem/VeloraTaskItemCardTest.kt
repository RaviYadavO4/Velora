package com.dev.velora.core.designsystem

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class VeloraTaskItemCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun taskCard_displaysTitleCategoryPriority_andHandlesClick() {
        var cardClicked = false
        var deleteClicked = false

        val sampleTask = Task(
            id = 1L,
            title = "Prepare Portfolio Demo",
            description = "Record walkthrough video",
            category = TaskCategory.WORK,
            priority = TaskPriority.URGENT,
            isCompleted = false
        )

        composeTestRule.setContent {
            VeloraDesignSystemTheme(darkTheme = true) {
                VeloraTaskItemCard(
                    task = sampleTask,
                    onToggleComplete = {},
                    onClick = { cardClicked = true },
                    onDelete = { deleteClicked = true }
                )
            }
        }

        composeTestRule.onNodeWithText("Prepare Portfolio Demo").assertIsDisplayed()
        composeTestRule.onNodeWithText("Work").assertIsDisplayed()
        composeTestRule.onNodeWithText("Urgent").assertIsDisplayed()

        composeTestRule.onNodeWithText("Prepare Portfolio Demo").performClick()
        assertTrue(cardClicked)

        composeTestRule.onNodeWithContentDescription("Delete task").performClick()
        assertTrue(deleteClicked)
    }
}
