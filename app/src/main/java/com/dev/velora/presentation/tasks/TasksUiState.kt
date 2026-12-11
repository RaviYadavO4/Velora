package com.dev.velora.presentation.tasks

import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.usecase.TaskCompletionFilter

data class TasksUiState(
    val isLoading: Boolean = true,
    val tasks: List<Task> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: TaskCategory? = null,
    val selectedPriority: TaskPriority? = null,
    val completionFilter: TaskCompletionFilter = TaskCompletionFilter.ALL,
    val sortOption: TaskSortOption = TaskSortOption.PRIORITY_DESC,
    val isFilterPanelExpanded: Boolean = false
) {
    val activeFilterCount: Int
        get() = listOfNotNull(selectedCategory, selectedPriority).size
}
