package com.dev.velora.presentation.settings

import com.dev.velora.domain.model.ProductivityStats
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.model.ThemeMode

data class SettingsUiState(
    val userName: String = "",
    val themeMode: ThemeMode = ThemeMode.DARK,
    val defaultSortOption: TaskSortOption = TaskSortOption.PRIORITY_DESC,
    val stats: ProductivityStats = ProductivityStats()
)
