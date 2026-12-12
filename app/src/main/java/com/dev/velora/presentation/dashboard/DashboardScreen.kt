package com.dev.velora.presentation.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dev.velora.R
import com.dev.velora.core.designsystem.VeloraCard
import com.dev.velora.core.designsystem.VeloraIconButton
import com.dev.velora.core.designsystem.VeloraLottieAnimation
import com.dev.velora.core.designsystem.VeloraTaskItemCard
import com.dev.velora.core.designsystem.VeloraTheme

@Composable
fun DashboardScreen(
    onNavigateToCreateTask: () -> Unit,
    onNavigateToTaskDetails: (Long) -> Unit,
    onNavigateToAllTasks: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val spacing = VeloraTheme.spacing

    val allTasksCompleted = uiState.stats.totalTasks > 0 && uiState.stats.pendingTasks == 0

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = spacing.screenHorizontal,
            end = spacing.screenHorizontal,
            top = spacing.screenVertical,
            bottom = 110.dp
        ),
        verticalArrangement = Arrangement.spacedBy(spacing.large)
    ) {
        // Top Brand & Greeting Header
        item(key = "header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = uiState.formattedDate.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = uiState.greeting,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                VeloraIconButton(
                    icon = Icons.Rounded.Add,
                    contentDescription = "Create new task",
                    highlighted = true,
                    onClick = onNavigateToCreateTask
                )
            }
        }

        // Productivity Ring Card
        item(key = "productivity_pulse") {
            ProductivityOverviewCard(stats = uiState.stats)
        }

        // 100% Completion Celebration Banner (Lottie: velora_zen_spark)
        item(key = "zen_celebration") {
            AnimatedVisibility(
                visible = allTasksCompleted,
                enter = fadeIn() + expandVertically(),
                exit = shrinkVertically()
            ) {
                VeloraCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(spacing.medium)
                    ) {
                        VeloraLottieAnimation(
                            rawResId = R.raw.velora_zen_spark,
                            size = 62.dp
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "100% Flow Achieved",
                                style = MaterialTheme.typography.titleMedium,
                                color = VeloraTheme.colors.success
                            )
                            Text(
                                text = "Every single task is complete. Take a calm breather!",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Today's Tasks Section Header
        item(key = "today_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today's Focus",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                TextButton(onClick = onNavigateToAllTasks) {
                    Text(
                        text = "View All",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }

        if (uiState.todaysTasks.isEmpty()) {
            item(key = "today_empty") {
                VeloraCard(
                    onClick = onNavigateToCreateTask,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(spacing.medium)
                    ) {
                        VeloraLottieAnimation(
                            rawResId = R.raw.velora_calm_orb,
                            size = 64.dp
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Clear schedule for today",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Tap + to plan a high-impact task",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        } else {
            items(
                items = uiState.todaysTasks,
                key = { "today_${it.id}" }
            ) { task ->
                VeloraTaskItemCard(
                    task = task,
                    onToggleComplete = { completed ->
                        viewModel.onToggleTaskCompletion(task.id, completed)
                    },
                    onClick = { onNavigateToTaskDetails(task.id) },
                    modifier = Modifier.animateItem()
                )
            }
        }

        // Upcoming Tasks Section
        if (uiState.upcomingTasks.isNotEmpty()) {
            item(key = "upcoming_header") {
                Spacer(modifier = Modifier.height(spacing.extraSmall))
                Text(
                    text = "Upcoming",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(
                items = uiState.upcomingTasks,
                key = { "upcoming_${it.id}" }
            ) { task ->
                VeloraTaskItemCard(
                    task = task,
                    onToggleComplete = { completed ->
                        viewModel.onToggleTaskCompletion(task.id, completed)
                    },
                    onClick = { onNavigateToTaskDetails(task.id) },
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}