package com.dev.velora.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.model.ThemeMode
import com.dev.velora.domain.usecase.DeleteTaskUseCase
import com.dev.velora.domain.usecase.GetProductivityStatsUseCase
import com.dev.velora.domain.usecase.ManageUserPreferencesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesUseCase: ManageUserPreferencesUseCase,
    getProductivityStatsUseCase: GetProductivityStatsUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = combine(
        preferencesUseCase.userName,
        preferencesUseCase.themeMode,
        preferencesUseCase.defaultSortOption,
        getProductivityStatsUseCase()
    ) { userName, themeMode, defaultSort, stats ->
        SettingsUiState(
            userName = userName,
            themeMode = themeMode,
            defaultSortOption = defaultSort,
            stats = stats
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = SettingsUiState()
    )

    fun onUserNameChange(newName: String) {
        viewModelScope.launch {
            preferencesUseCase.updateUserName(newName)
        }
    }

    fun onThemeModeSelected(mode: ThemeMode) {
        viewModelScope.launch {
            preferencesUseCase.updateThemeMode(mode)
        }
    }

    fun onDefaultSortSelected(option: TaskSortOption) {
        viewModelScope.launch {
            preferencesUseCase.updateDefaultSortOption(option)
        }
    }

    fun onClearCompletedTasks() {
        viewModelScope.launch {
            deleteTaskUseCase.clearCompleted()
        }
    }
}
