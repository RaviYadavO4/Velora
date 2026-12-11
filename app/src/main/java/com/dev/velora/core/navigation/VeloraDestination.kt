package com.dev.velora.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class VeloraRoute(val route: String) {
    data object Dashboard : VeloraRoute("dashboard")
    data object Tasks : VeloraRoute("tasks")
    data object Settings : VeloraRoute("settings")
    data object TaskDetails : VeloraRoute("task_details?taskId={taskId}") {
        const val ARG_TASK_ID = "taskId"
        fun createRoute(taskId: Long? = null): String {
            return if (taskId != null && taskId > 0L) {
                "task_details?taskId=$taskId"
            } else {
                "task_details?taskId=-1"
            }
        }
    }
}

enum class BottomNavDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    DASHBOARD(
        route = VeloraRoute.Dashboard.route,
        label = "Dashboard",
        selectedIcon = Icons.Rounded.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard
    ),
    TASKS(
        route = VeloraRoute.Tasks.route,
        label = "Tasks",
        selectedIcon = Icons.Rounded.CheckCircle,
        unselectedIcon = Icons.Outlined.CheckCircle
    ),
    SETTINGS(
        route = VeloraRoute.Settings.route,
        label = "Settings",
        selectedIcon = Icons.Rounded.Settings,
        unselectedIcon = Icons.Outlined.Settings
    )
}
