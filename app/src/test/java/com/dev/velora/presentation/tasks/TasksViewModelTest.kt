package com.dev.velora.presentation.tasks

import app.cash.turbine.test
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.repository.TaskRepository
import com.dev.velora.domain.usecase.AddTaskUseCase
import com.dev.velora.domain.usecase.DeleteTaskUseCase
import com.dev.velora.domain.usecase.GetFilteredTasksUseCase
import com.dev.velora.domain.usecase.ManageUserPreferencesUseCase
import com.dev.velora.domain.usecase.ToggleTaskCompletionUseCase
import com.dev.velora.util.MainDispatcherRule
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TasksViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var taskRepository: TaskRepository
    private lateinit var preferencesUseCase: ManageUserPreferencesUseCase
    private lateinit var viewModel: TasksViewModel

    private val tasks = listOf(
        Task(id = 1L, title = "Alpha Work", category = TaskCategory.WORK, priority = TaskPriority.HIGH),
        Task(id = 2L, title = "Beta Health", category = TaskCategory.HEALTH, priority = TaskPriority.LOW)
    )

    @Before
    fun setUp() {
        taskRepository = mockk(relaxed = true)
        preferencesUseCase = mockk(relaxed = true)

        every { taskRepository.getAllTasks() } returns flowOf(tasks)
        every { preferencesUseCase.defaultSortOption } returns flowOf(TaskSortOption.PRIORITY_DESC)

        viewModel = TasksViewModel(
            getFilteredTasksUseCase = GetFilteredTasksUseCase(taskRepository),
            toggleTaskCompletionUseCase = ToggleTaskCompletionUseCase(taskRepository),
            deleteTaskUseCase = DeleteTaskUseCase(taskRepository),
            addTaskUseCase = AddTaskUseCase(taskRepository),
            preferencesUseCase = preferencesUseCase
        )
    }

    @Test
    fun `search query updates uiState and filters visible tasks`() = runTest {
        viewModel.uiState.test {
            awaitItem() // initial
            advanceUntilIdle()
            val loaded = awaitItem()
            assertEquals(2, loaded.tasks.size)

            viewModel.onSearchQueryChange("Beta")
            advanceUntilIdle()
            val filtered = awaitItem()
            assertEquals(1, filtered.tasks.size)
            assertEquals("Beta Health", filtered.tasks.first().title)
        }
    }

    @Test
    fun `deleting task and invoking undo restores task via repository`() = runTest {
        val target = tasks.first()
        viewModel.onDeleteTask(target)
        advanceUntilIdle()

        coVerify(exactly = 1) { taskRepository.deleteTaskById(target.id) }

        viewModel.onUndoDelete()
        advanceUntilIdle()

        coVerify(exactly = 1) { taskRepository.insertTask(match { it.title == target.title }) }
    }
}
