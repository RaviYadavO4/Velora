package com.dev.velora.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.velora.core.util.DateTimeUtils
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.repository.TaskRepository
import com.dev.velora.domain.usecase.GetProductivityStatsUseCase
import com.dev.velora.domain.usecase.ManageUserPreferencesUseCase
import com.dev.velora.domain.usecase.ToggleTaskCompletionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalTime
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    taskRepository: TaskRepository,
    getProductivityStatsUseCase: GetProductivityStatsUseCase,
    preferencesUseCase: ManageUserPreferencesUseCase,
    private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        taskRepository.getAllTasks(),
        getProductivityStatsUseCase(),
        preferencesUseCase.userName
    ) { allTasks, stats, userName ->
        val todaysTasks = allTasks
            .filter { task -> DateTimeUtils.isDueToday(task.dueDateMillis) }
            .sortedWith(
                compareBy<Task> { it.isCompleted }
                    .thenByDescending { it.priority.level }
            )

        val upcomingTasks = allTasks
            .filter { task ->
                !task.isCompleted &&
                        task.dueDateMillis != null &&
                        !DateTimeUtils.isDueToday(task.dueDateMillis) &&
                        !DateTimeUtils.isOverdue(task.dueDateMillis, task.isCompleted)
            }
            .sortedBy { it.dueDateMillis }
            .take(4)

        DashboardUiState(
            isLoading = false,
            formattedDate = DateTimeUtils.formatHeaderDate(),
            greeting = resolveGreeting(userName),
            stats = stats,
            todaysTasks = todaysTasks,
            upcomingTasks = upcomingTasks
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = DashboardUiState(
            formattedDate = DateTimeUtils.formatHeaderDate(),
            greeting = resolveGreeting("")
        )
    )

    fun onToggleTaskCompletion(taskId: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            toggleTaskCompletionUseCase(taskId, isCompleted)
        }
    }

    private fun resolveGreeting(userName: String): String {
        val hour = LocalTime.now().hour
        val baseGreeting = when (hour) {
            in 5..11 -> "Good morning"
            in 12..16 -> "Good afternoon"
            in 17..21 -> "Good evening"
            else -> "Late night focus"
        }
        val trimmedName = userName.trim()
        return if (trimmedName.isNotEmpty()) "$baseGreeting, $trimmedName" else baseGreeting
    }
}
