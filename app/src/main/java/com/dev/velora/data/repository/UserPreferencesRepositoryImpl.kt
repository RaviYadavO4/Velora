package com.dev.velora.data.repository

import com.dev.velora.data.local.datastore.VeloraPreferencesDataSource
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.model.ThemeMode
import com.dev.velora.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserPreferencesRepositoryImpl @Inject constructor(
    private val dataSource: VeloraPreferencesDataSource
) : UserPreferencesRepository {

    override val userName: Flow<String> = dataSource.userName
    override val themeMode: Flow<ThemeMode> = dataSource.themeMode
    override val defaultSortOption: Flow<TaskSortOption> = dataSource.defaultSortOption
    override val showCompletedTasks: Flow<Boolean> = dataSource.showCompletedTasks

    override suspend fun setUserName(name: String) =
        dataSource.setUserName(name)

    override suspend fun setThemeMode(themeMode: ThemeMode) =
        dataSource.setThemeMode(themeMode)

    override suspend fun setDefaultSortOption(sortOption: TaskSortOption) =
        dataSource.setDefaultSortOption(sortOption)

    override suspend fun setShowCompletedTasks(show: Boolean) =
        dataSource.setShowCompletedTasks(show)
}
