package com.dev.velora.domain.usecase

import com.dev.velora.domain.repository.TaskRepository
import javax.inject.Inject

class ToggleTaskCompletionUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long, isCompleted: Boolean): Result<Unit> =
        runCatching { repository.toggleTaskCompletion(taskId, isCompleted) }
}
