package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.Task
import com.dev.velora.domain.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task): Result<Unit> {
        val trimmedTitle = task.title.trim()
        if (trimmedTitle.isEmpty()) {
            return Result.failure(IllegalArgumentException("Task title cannot be empty"))
        }
        val sanitizedTask = task.copy(
            title = trimmedTitle,
            description = task.description.trim(),
            updatedAtMillis = System.currentTimeMillis()
        )
        return runCatching { repository.updateTask(sanitizedTask) }
    }
}
