package com.dev.velora.presentation.taskdetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.velora.core.navigation.VeloraRoute
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.usecase.AddTaskUseCase
import com.dev.velora.domain.usecase.DeleteTaskUseCase
import com.dev.velora.domain.usecase.GetTaskByIdUseCase
import com.dev.velora.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getTaskByIdUseCase: GetTaskByIdUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val rawTaskId: Long = when (val arg = savedStateHandle.get<Any?>(VeloraRoute.TaskDetails.ARG_TASK_ID)) {
        is Long -> arg
        is Int -> arg.toLong()
        is String -> arg.toLongOrNull() ?: -1L
        else -> -1L
    }

    private val _uiState = MutableStateFlow(TaskDetailsUiState(taskId = rawTaskId))
    val uiState: StateFlow<TaskDetailsUiState> = _uiState.asStateFlow()

    init {
        if (rawTaskId > 0L) {
            loadTask(rawTaskId)
        }
    }

    private fun loadTask(id: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val existingTask = getTaskByIdUseCase(id).firstOrNull()
            if (existingTask != null) {
                _uiState.update {
                    it.copy(
                        taskId = existingTask.id,
                        title = existingTask.title,
                        description = existingTask.description,
                        category = existingTask.category,
                        priority = existingTask.priority,
                        dueDateMillis = existingTask.dueDateMillis,
                        isCompleted = existingTask.isCompleted,
                        createdAtMillis = existingTask.createdAtMillis,
                        isLoading = false
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun onTitleChange(newTitle: String) {
        _uiState.update {
            it.copy(
                title = newTitle,
                titleError = if (newTitle.isNotBlank()) null else it.titleError
            )
        }
    }

    fun onDescriptionChange(newDescription: String) {
        _uiState.update { it.copy(description = newDescription) }
    }

    fun onCategorySelected(category: TaskCategory) {
        _uiState.update { it.copy(category = category) }
    }

    fun onPrioritySelected(priority: TaskPriority) {
        _uiState.update { it.copy(priority = priority) }
    }

    fun onDueDateSelected(dueDateMillis: Long?) {
        _uiState.update { it.copy(dueDateMillis = dueDateMillis) }
    }

    fun onCompletedToggle(isCompleted: Boolean) {
        _uiState.update { it.copy(isCompleted = isCompleted) }
    }

    fun onSaveTask() {
        val current = _uiState.value
        if (current.title.isBlank()) {
            _uiState.update { it.copy(titleError = "Please enter a task title") }
            return
        }

        viewModelScope.launch {
            val task = Task(
                id = if (current.isEditMode) current.taskId else 0L,
                title = current.title,
                description = current.description,
                category = current.category,
                priority = current.priority,
                dueDateMillis = current.dueDateMillis,
                isCompleted = current.isCompleted,
                createdAtMillis = current.createdAtMillis
            )

            val result = if (current.isEditMode) {
                updateTaskUseCase(task)
            } else {
                addTaskUseCase(task).map { }
            }

            result.onSuccess {
                _uiState.update { it.copy(isSaved = true) }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(titleError = error.message ?: "Unable to save task")
                }
            }
        }
    }

    fun onDeleteTask() {
        val currentId = _uiState.value.taskId
        if (currentId <= 0L) return

        viewModelScope.launch {
            deleteTaskUseCase(currentId).onSuccess {
                _uiState.update { it.copy(isDeleted = true) }
            }
        }
    }
}
