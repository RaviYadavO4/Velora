package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.repository.TaskRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AddTaskUseCaseTest {

    private lateinit var repository: TaskRepository
    private lateinit var addTaskUseCase: AddTaskUseCase

    @Before
    fun setUp() {
        repository = mockk(relaxed = true)
        addTaskUseCase = AddTaskUseCase(repository)
    }

    @Test
    fun `invoke with blank title returns failure and does not call repository`() = runTest {
        val blankTask = Task(title = "   ", description = "Test")

        val result = addTaskUseCase(blankTask)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is IllegalArgumentException)
        coVerify(exactly = 0) { repository.insertTask(any()) }
    }

    @Test
    fun `invoke with valid task trims title and description and inserts into repository`() = runTest {
        val taskSlot = slot<Task>()
        coEvery { repository.insertTask(capture(taskSlot)) } returns 42L

        val input = Task(
            title = "  Ship VELORA v1.0  ",
            description = "  Complete test suite  ",
            category = TaskCategory.WORK,
            priority = TaskPriority.URGENT
        )

        val result = addTaskUseCase(input)

        assertTrue(result.isSuccess)
        assertEquals(42L, result.getOrNull())
        assertEquals("Ship VELORA v1.0", taskSlot.captured.title)
        assertEquals("Complete test suite", taskSlot.captured.description)
        assertEquals(TaskPriority.URGENT, taskSlot.captured.priority)
    }
}
