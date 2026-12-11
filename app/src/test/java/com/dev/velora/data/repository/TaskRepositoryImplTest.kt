package com.dev.velora.data.repository

import app.cash.turbine.test
import com.dev.velora.data.local.dao.TaskDao
import com.dev.velora.data.local.entity.TaskEntity
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class TaskRepositoryImplTest {

    private lateinit var taskDao: TaskDao
    private lateinit var repository: TaskRepositoryImpl

    @Before
    fun setUp() {
        taskDao = mockk(relaxed = true)
        repository = TaskRepositoryImpl(taskDao)
    }

    @Test
    fun `getAllTasks maps TaskEntity list to Domain Task models accurately`() = runTest {
        val entity = TaskEntity(
            id = 7L,
            title = "Learn Kotlin Coroutines",
            description = "Structured concurrency",
            category = "LEARNING",
            priority = 4,
            dueDateMillis = 10_000L,
            isCompleted = false,
            createdAtMillis = 5_000L,
            updatedAtMillis = 5_000L
        )
        every { taskDao.observeAllTasks() } returns flowOf(listOf(entity))

        repository.getAllTasks().test {
            val tasks = awaitItem()
            assertEquals(1, tasks.size)
            val domain = tasks.first()
            assertEquals(7L, domain.id)
            assertEquals(TaskCategory.LEARNING, domain.category)
            assertEquals(TaskPriority.URGENT, domain.priority)
            awaitComplete()
        }
    }

    @Test
    fun `insertTask converts Domain Task to TaskEntity and returns generated ID`() = runTest {
        coEvery { taskDao.insertTask(any()) } returns 15L

        val task = Task(
            title = "Team Standup",
            category = TaskCategory.WORK,
            priority = TaskPriority.MEDIUM
        )

        val insertedId = repository.insertTask(task)

        assertEquals(15L, insertedId)
        coVerify(exactly = 1) {
            taskDao.insertTask(
                match {
                    it.title == "Team Standup" &&
                            it.category == "WORK" &&
                            it.priority == 2
                }
            )
        }
    }
}
