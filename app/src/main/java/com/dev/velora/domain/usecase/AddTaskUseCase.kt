package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.Task
import com.dev.velora.domain.repository.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task): Result<Long> {
        val trimmedTitle = task.title.trim()
        if (trimmedTitle.isEmpty()) {
            return Result.failure(IllegalArgumentException("Task title cannot be empty"))
        }
        val now = System.currentTimeMillis()
        val sanitizedTask = task.copy(
            title = trimmedTitle,
            description = task.description.trim(),
            createdAtMillis = now,
            updatedAtMillis = now
        )
        return runCatching { repository.insertTask(sanitizedTask) }
    }
}
