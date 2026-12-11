package com.dev.velora.presentation.dashboard

import com.dev.velora.domain.model.ProductivityStats
import com.dev.velora.domain.model.Task

data class DashboardUiState(
    val isLoading: Boolean = true,
    val formattedDate: String = "",
    val greeting: String = "Welcome back",
    val stats: ProductivityStats = ProductivityStats(),
    val todaysTasks: List<Task> = emptyList(),
    val upcomingTasks: List<Task> = emptyList()
)
