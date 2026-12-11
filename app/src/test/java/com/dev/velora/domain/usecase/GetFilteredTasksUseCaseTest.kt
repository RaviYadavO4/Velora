package com.dev.velora.domain.usecase

import app.cash.turbine.test
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.repository.TaskRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetFilteredTasksUseCaseTest {

    private lateinit var repository: TaskRepository
    private lateinit var useCase: GetFilteredTasksUseCase

    private val sampleTasks = listOf(
        Task(
            id = 1L,
            title = "Design System Architecture",
            description = "Glassmorphism cards",
            category = TaskCategory.WORK,
            priority = TaskPriority.HIGH,
            dueDateMillis = 3_000L,
            isCompleted = false
        ),
        Task(
            id = 2L,
            title = "Morning Run",
            description = "5km cardio session",
            category = TaskCategory.HEALTH,
            priority = TaskPriority.LOW,
            dueDateMillis = 1_000L,
            isCompleted = false
        ),
        Task(
            id = 3L,
            title = "Tax Filing Prep",
            description = "Organize receipts",
            category = TaskCategory.FINANCE,
            priority = TaskPriority.URGENT,
            dueDateMillis = 2_000L,
            isCompleted = true
        )
    )

    @Before
    fun setUp() {
        repository = mockk()
        every { repository.getAllTasks() } returns flowOf(sampleTasks)
        useCase = GetFilteredTasksUseCase(repository)
    }

    @Test
    fun `filters by search query case-insensitively across title and description`() = runTest {
        useCase(searchQuery = "cardio").test {
            val items = awaitItem()
            assertEquals(1, items.size)
            assertEquals(2L, items.first().id)
            awaitComplete()
        }
    }

    @Test
    fun `filters by category and active completion status`() = runTest {
        useCase(
            categoryFilter = TaskCategory.FINANCE,
            completionFilter = TaskCompletionFilter.ACTIVE
        ).test {
            val items = awaitItem()
            assertEquals(0, items.size)
            awaitComplete()
        }
    }

    @Test
    fun `sorts active tasks by priority descending and keeps completed tasks at bottom`() = runTest {
        useCase(sortOption = TaskSortOption.PRIORITY_DESC).test {
            val items = awaitItem()
            assertEquals(listOf(1L, 2L, 3L), items.map { it.id })
            awaitComplete()
        }
    }

    @Test
    fun `sorts active tasks by due date ascending`() = runTest {
        useCase(sortOption = TaskSortOption.DUE_DATE_ASC).test {
            val items = awaitItem()
            assertEquals(listOf(2L, 1L, 3L), items.map { it.id })
            awaitComplete()
        }
    }
}
