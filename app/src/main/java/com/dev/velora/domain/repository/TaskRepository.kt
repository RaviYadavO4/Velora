package com.dev.velora.domain.repository

import com.dev.velora.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    fun getTaskById(taskId: Long): Flow<Task?>
    suspend fun insertTask(task: Task): Long
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)
    suspend fun deleteTaskById(taskId: Long)
    suspend fun toggleTaskCompletion(taskId: Long, isCompleted: Boolean)
    suspend fun clearCompletedTasks()
}
