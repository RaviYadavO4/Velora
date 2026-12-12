package com.dev.velora.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.model.ThemeMode
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.veloraDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "velora_user_preferences"
)

@Singleton
class VeloraPreferencesDataSource @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val USER_NAME = stringPreferencesKey("user_name")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DEFAULT_SORT = stringPreferencesKey("default_sort_option")
        val SHOW_COMPLETED = booleanPreferencesKey("show_completed_tasks")
    }

    private val safeDataFlow: Flow<Preferences> = context.veloraDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }

    val userName: Flow<String> = safeDataFlow.map { prefs ->
        prefs[Keys.USER_NAME].orEmpty()
    }

    val themeMode: Flow<ThemeMode> = safeDataFlow.map { prefs ->
        val raw = prefs[Keys.THEME_MODE] ?: ThemeMode.DARK.name
        ThemeMode.fromName(raw)
    }

    val defaultSortOption: Flow<TaskSortOption> = safeDataFlow.map { prefs ->
        val raw = prefs[Keys.DEFAULT_SORT] ?: TaskSortOption.PRIORITY_DESC.name
        TaskSortOption.entries.find { it.name == raw } ?: TaskSortOption.PRIORITY_DESC
    }

    val showCompletedTasks: Flow<Boolean> = safeDataFlow.map { prefs ->
        prefs[Keys.SHOW_COMPLETED] ?: true
    }

    suspend fun setUserName(name: String) {
        context.veloraDataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = name
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.veloraDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }

    suspend fun setDefaultSortOption(option: TaskSortOption) {
        context.veloraDataStore.edit { prefs ->
            prefs[Keys.DEFAULT_SORT] = option.name
        }
    }

    suspend fun setShowCompletedTasks(show: Boolean) {
        context.veloraDataStore.edit { prefs ->
            prefs[Keys.SHOW_COMPLETED] = show
        }
    }
}
