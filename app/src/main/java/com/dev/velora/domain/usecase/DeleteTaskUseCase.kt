package com.dev.velora.domain.usecase

import com.dev.velora.domain.repository.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long): Result<Unit> =
        runCatching { repository.deleteTaskById(taskId) }

    suspend fun clearCompleted(): Result<Unit> =
        runCatching { repository.clearCompletedTasks() }
}
