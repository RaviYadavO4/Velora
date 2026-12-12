package com.dev.velora.domain.repository

import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    val userName: Flow<String>
    val themeMode: Flow<ThemeMode>
    val defaultSortOption: Flow<TaskSortOption>
    val showCompletedTasks: Flow<Boolean>

    suspend fun setUserName(name: String)
    suspend fun setThemeMode(themeMode: ThemeMode)
    suspend fun setDefaultSortOption(sortOption: TaskSortOption)
    suspend fun setShowCompletedTasks(show: Boolean)
}
