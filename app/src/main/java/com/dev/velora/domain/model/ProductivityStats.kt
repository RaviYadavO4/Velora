package com.dev.velora.domain.model

data class ProductivityStats(
    val totalTasks: Int = 0,
    val completedTasks: Int = 0,
    val pendingTasks: Int = 0,
    val overdueTasks: Int = 0,
    val dueTodayTasks: Int = 0,
    val highPriorityPending: Int = 0
) {
    val completionRate: Float
        get() = if (totalTasks == 0) 0f else completedTasks.toFloat() / totalTasks.toFloat()

    val completionPercentage: Int
        get() = (completionRate * 100).toInt()
}
