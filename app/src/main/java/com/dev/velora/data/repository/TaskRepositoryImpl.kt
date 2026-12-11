package com.dev.velora.data.repository

import com.dev.velora.data.local.dao.TaskDao
import com.dev.velora.data.mapper.toDomain
import com.dev.velora.data.mapper.toEntity
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> =
        taskDao.observeAllTasks().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getTaskById(taskId: Long): Flow<Task?> =
        taskDao.observeTaskById(taskId).map { entity ->
            entity?.toDomain()
        }

    override suspend fun insertTask(task: Task): Long =
        taskDao.insertTask(task.toEntity())

    override suspend fun updateTask(task: Task) =
        taskDao.updateTask(task.toEntity())

    override suspend fun deleteTask(task: Task) =
        taskDao.deleteTask(task.toEntity())

    override suspend fun deleteTaskById(taskId: Long) =
        taskDao.deleteTaskById(taskId)

    override suspend fun toggleTaskCompletion(taskId: Long, isCompleted: Boolean) =
        taskDao.updateCompletionStatus(
            taskId = taskId,
            isCompleted = isCompleted,
            updatedAtMillis = System.currentTimeMillis()
        )

    override suspend fun clearCompletedTasks() =
        taskDao.deleteCompletedTasks()
}
