package com.dev.velora.presentation.taskdetails

import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority

data class TaskDetailsUiState(
    val taskId: Long = -1L,
    val title: String = "",
    val description: String = "",
    val category: TaskCategory = TaskCategory.PERSONAL,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val dueDateMillis: Long? = null,
    val isCompleted: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val titleError: String? = null,
    val isLoading: Boolean = false,
    val isSaved: Boolean = false,
    val isDeleted: Boolean = false
) {
    val isEditMode: Boolean
        get() = taskId > 0L
}
