package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.model.TaskSortOption
import com.dev.velora.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

enum class TaskCompletionFilter(val displayName: String) {
    ALL("All"),
    ACTIVE("Active"),
    COMPLETED("Completed")
}

class GetFilteredTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(
        searchQuery: String = "",
        categoryFilter: TaskCategory? = null,
        priorityFilter: TaskPriority? = null,
        completionFilter: TaskCompletionFilter = TaskCompletionFilter.ALL,
        sortOption: TaskSortOption = TaskSortOption.PRIORITY_DESC
    ): Flow<List<Task>> {
        return repository.getAllTasks().map { tasks ->
            val query = searchQuery.trim()

            tasks
                .filter { task ->
                    val matchesQuery = query.isEmpty() ||
                            task.title.contains(query, ignoreCase = true) ||
                            task.description.contains(query, ignoreCase = true)

                    val matchesCategory = categoryFilter == null || task.category == categoryFilter
                    val matchesPriority = priorityFilter == null || task.priority == priorityFilter
                    val matchesCompletion = when (completionFilter) {
                        TaskCompletionFilter.ALL -> true
                        TaskCompletionFilter.ACTIVE -> !task.isCompleted
                        TaskCompletionFilter.COMPLETED -> task.isCompleted
                    }

                    matchesQuery && matchesCategory && matchesPriority && matchesCompletion
                }
                .sortWithOption(sortOption)
        }
    }

    private fun List<Task>.sortWithOption(sortOption: TaskSortOption): List<Task> {
        return when (sortOption) {
            TaskSortOption.PRIORITY_DESC -> sortedWith(
                compareBy<Task> { it.isCompleted }
                    .thenByDescending { it.priority.level }
                    .thenBy { it.dueDateMillis ?: Long.MAX_VALUE }
            )
            TaskSortOption.DUE_DATE_ASC -> sortedWith(
                compareBy<Task> { it.isCompleted }
                    .thenBy { it.dueDateMillis ?: Long.MAX_VALUE }
                    .thenByDescending { it.priority.level }
            )
            TaskSortOption.CREATED_DESC -> sortedWith(
                compareBy<Task> { it.isCompleted }
                    .thenByDescending { it.createdAtMillis }
            )
            TaskSortOption.TITLE_ASC -> sortedWith(
                compareBy<Task> { it.isCompleted }
                    .thenBy(String.CASE_INSENSITIVE_ORDER) { it.title }
            )
        }
    }
}
