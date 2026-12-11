package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.Task
import com.dev.velora.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTaskByIdUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(taskId: Long): Flow<Task?> = repository.getTaskById(taskId)
}
