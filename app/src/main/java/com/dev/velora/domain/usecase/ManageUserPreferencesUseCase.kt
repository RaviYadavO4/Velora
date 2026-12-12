package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.model.ThemeMode
import com.dev.velora.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManageUserPreferencesUseCase @Inject constructor(
    private val preferencesRepository: UserPreferencesRepository
) {
    val userName: Flow<String> = preferencesRepository.userName
    val themeMode: Flow<ThemeMode> = preferencesRepository.themeMode
    val defaultSortOption: Flow<TaskSortOption> = preferencesRepository.defaultSortOption
    val showCompletedTasks: Flow<Boolean> = preferencesRepository.showCompletedTasks

    suspend fun updateUserName(name: String) {
        preferencesRepository.setUserName(name.trim())
    }

    suspend fun updateThemeMode(themeMode: ThemeMode) {
        preferencesRepository.setThemeMode(themeMode)
    }

    suspend fun updateDefaultSortOption(sortOption: TaskSortOption) {
        preferencesRepository.setDefaultSortOption(sortOption)
    }

    suspend fun updateShowCompletedTasks(show: Boolean) {
        preferencesRepository.setShowCompletedTasks(show)
    }
}
