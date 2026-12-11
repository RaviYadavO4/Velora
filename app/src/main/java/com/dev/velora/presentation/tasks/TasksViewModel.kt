package com.dev.velora.presentation.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.usecase.AddTaskUseCase
import com.dev.velora.domain.usecase.DeleteTaskUseCase
import com.dev.velora.domain.usecase.GetFilteredTasksUseCase
import com.dev.velora.domain.usecase.ManageUserPreferencesUseCase
import com.dev.velora.domain.usecase.TaskCompletionFilter
import com.dev.velora.domain.usecase.ToggleTaskCompletionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private data class FilterCriteria(
    val query: String = "",
    val category: TaskCategory? = null,
    val priority: TaskPriority? = null,
    val completion: TaskCompletionFilter = TaskCompletionFilter.ALL,
    val sort: TaskSortOption = TaskSortOption.PRIORITY_DESC
)

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val getFilteredTasksUseCase: GetFilteredTasksUseCase,
    private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val preferencesUseCase: ManageUserPreferencesUseCase
) : ViewModel() {

    private val filterCriteria = MutableStateFlow(FilterCriteria())
    private val isFilterExpanded = MutableStateFlow(false)
    private var recentlyDeletedTask: Task? = null

    init {
        viewModelScope.launch {
            val defaultSort = preferencesUseCase.defaultSortOption.first()
            filterCriteria.update { it.copy(sort = defaultSort) }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<TasksUiState> = filterCriteria
        .flatMapLatest { criteria ->
            combine(
                getFilteredTasksUseCase(
                    searchQuery = criteria.query,
                    categoryFilter = criteria.category,
                    priorityFilter = criteria.priority,
                    completionFilter = criteria.completion,
                    sortOption = criteria.sort
                ),
                isFilterExpanded
            ) { tasks, expanded ->
                TasksUiState(
                    isLoading = false,
                    tasks = tasks,
                    searchQuery = criteria.query,
                    selectedCategory = criteria.category,
                    selectedPriority = criteria.priority,
                    completionFilter = criteria.completion,
                    sortOption = criteria.sort,
                    isFilterPanelExpanded = expanded
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = TasksUiState()
        )

    fun onSearchQueryChange(query: String) {
        filterCriteria.update { it.copy(query = query) }
    }

    fun onCategorySelected(category: TaskCategory?) {
        filterCriteria.update { current ->
            current.copy(category = if (current.category == category) null else category)
        }
    }

    fun onPrioritySelected(priority: TaskPriority?) {
        filterCriteria.update { current ->
            current.copy(priority = if (current.priority == priority) null else priority)
        }
    }

    fun onCompletionFilterSelected(filter: TaskCompletionFilter) {
        filterCriteria.update { it.copy(completion = filter) }
    }

    fun onSortOptionSelected(sortOption: TaskSortOption) {
        filterCriteria.update { it.copy(sort = sortOption) }
    }

    fun onToggleFilterPanel() {
        isFilterExpanded.update { !it }
    }

    fun onClearFilters() {
        filterCriteria.update {
            it.copy(
                query = "",
                category = null,
                priority = null,
                completion = TaskCompletionFilter.ALL
            )
        }
    }

    fun onToggleTaskCompletion(taskId: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            toggleTaskCompletionUseCase(taskId, isCompleted)
        }
    }

    fun onDeleteTask(task: Task) {
        recentlyDeletedTask = task
        viewModelScope.launch {
            deleteTaskUseCase(task.id)
        }
    }

    fun onUndoDelete() {
        val taskToRestore = recentlyDeletedTask ?: return
        recentlyDeletedTask = null
        viewModelScope.launch {
            addTaskUseCase(taskToRestore.copy(id = 0L))
        }
    }
}
