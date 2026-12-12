package com.dev.velora.presentation.tasks

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dev.velora.R
import com.dev.velora.core.designsystem.VeloraCard
import com.dev.velora.core.designsystem.VeloraIconButton
import com.dev.velora.core.designsystem.VeloraLottieAnimation
import com.dev.velora.core.designsystem.VeloraSwipeableTaskCard
import com.dev.velora.core.designsystem.VeloraTextField
import com.dev.velora.core.designsystem.VeloraTheme
import com.dev.velora.core.designsystem.accentColor
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.usecase.TaskCompletionFilter
import kotlinx.coroutines.launch

@Composable
fun TasksScreen(
    onNavigateToCreateTask: () -> Unit,
    onNavigateToTaskDetails: (Long) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TasksViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val spacing = VeloraTheme.spacing
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = spacing.screenHorizontal,
                end = spacing.screenHorizontal,
                top = spacing.screenVertical,
                bottom = 110.dp
            ),
            verticalArrangement = Arrangement.spacedBy(spacing.medium)
        ) {
            // Header Row
            item(key = "tasks_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "TASK ORGANIZER",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "All Tasks (${uiState.tasks.size})",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(spacing.small)) {
                        VeloraIconButton(
                            icon = Icons.Rounded.FilterList,
                            contentDescription = "Toggle filters and sorting",
                            highlighted = uiState.isFilterPanelExpanded || uiState.activeFilterCount > 0,
                            onClick = viewModel::onToggleFilterPanel
                        )
                        VeloraIconButton(
                            icon = Icons.Rounded.Add,
                            contentDescription = "Create new task",
                            highlighted = true,
                            onClick = onNavigateToCreateTask
                        )
                    }
                }
            }

            // Search Input
            item(key = "search_bar") {
                VeloraTextField(
                    value = uiState.searchQuery,
                    onValueChange = viewModel::onSearchQueryChange,
                    placeholder = "Search by title or description...",
                    leadingIcon = Icons.Rounded.Search,
                    showClearButton = true
                )
            }

            // Completion Status Filter Chips
            item(key = "completion_tabs") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(spacing.small)
                ) {
                    TaskCompletionFilter.entries.forEach { filter ->
                        val selected = uiState.completionFilter == filter
                        FilterChip(
                            selected = selected,
                            onClick = { viewModel.onCompletionFilterSelected(filter) },
                            label = {
                                Text(
                                    text = filter.displayName,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.White,
                                containerColor = Color.White.copy(alpha = 0.05f),
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = Color.White.copy(alpha = 0.1f),
                                selectedBorderColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }

            // Expandable Filter & Sort Panel
            item(key = "filter_panel") {
                AnimatedVisibility(
                    visible = uiState.isFilterPanelExpanded,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    VeloraCard(modifier = Modifier.fillMaxWidth()) {
                        Column(verticalArrangement = Arrangement.spacedBy(spacing.medium)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "FILTERS & SORTING",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                if (uiState.activeFilterCount > 0 || uiState.searchQuery.isNotEmpty()) {
                                    TextButton(onClick = viewModel::onClearFilters) {
                                        Text(
                                            text = "Reset",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = VeloraTheme.colors.urgent
                                        )
                                    }
                                }
                            }

                            // Category Chips
                            Text(
                                text = "Category",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(spacing.small)
                            ) {
                                TaskCategory.entries.forEach { category ->
                                    val selected = uiState.selectedCategory == category
                                    FilterChip(
                                        selected = selected,
                                        onClick = { viewModel.onCategorySelected(category) },
                                        label = { Text(category.displayName) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = category.accentColor().copy(alpha = 0.25f),
                                            selectedLabelColor = category.accentColor()
                                        )
                                    )
                                }
                            }
// Priority Chips
                            Text(
                                text = "Priority",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(spacing.small)
                            ) {
                                TaskPriority.entries.forEach { priority ->
                                    val selected = uiState.selectedPriority == priority
                                    FilterChip(
                                        selected = selected,
                                        onClick = { viewModel.onPrioritySelected(priority) },
                                        label = { Text(priority.displayName) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = priority.accentColor().copy(alpha = 0.25f),
                                            selectedLabelColor = priority.accentColor()
                                        )
                                    )
                                }
                            }
// Sort Options
                            Text(
                                text = "Sort By",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(spacing.small)
                            ) {
                                TaskSortOption.entries.forEach { option ->
                                    val selected = uiState.sortOption == option
                                    FilterChip(
                                        selected = selected,
                                        onClick = { viewModel.onSortOptionSelected(option) },
                                        label = { Text(option.displayName) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.secondary
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
// Task Items or Radar Lottie Empty State
            if (!uiState.isLoading && uiState.tasks.isEmpty()) {
                item(key = "tasks_empty") {
                    Spacer(modifier = Modifier.height(spacing.medium))
                    VeloraCard(
                        onClick = onNavigateToCreateTask,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = spacing.large),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(spacing.small)
                        ) {
                            VeloraLottieAnimation(
                                rawResId = R.raw.velora_radar_scan,
                                size = 110.dp
                            )
                            Text(
                                text = "No matching tasks found",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Tap + to add a new task or reset filters",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.tasks,
                    key = { "task_${it.id}" }
                ) { task ->
                    VeloraSwipeableTaskCard(
                        task = task,
                        onToggleComplete = { completed ->
                            viewModel.onToggleTaskCompletion(task.id, completed)
                        },
                        onClick = { onNavigateToTaskDetails(task.id) },
                        onDelete = {
                            viewModel.onDeleteTask(task)
                            coroutineScope.launch {
                                val result = snackbarHostState.showSnackbar(
                                    message = "Deleted ${task.title}",
                                actionLabel = "Undo",
                                duration = SnackbarDuration.Short
                                )
                                if (result == SnackbarResult.ActionPerformed) {
                                    viewModel.onUndoDelete()
                                }
                            }
                        },

                        modifier = Modifier.animateItem()
                    )
                }
            }
        }
    }
}