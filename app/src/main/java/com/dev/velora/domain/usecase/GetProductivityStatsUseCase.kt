package com.dev.velora.domain.usecase

import com.dev.velora.domain.model.ProductivityStats
import com.dev.velora.domain.model.TaskPriority
import com.dev.velora.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class GetProductivityStatsUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(
        zoneId: ZoneId = ZoneId.systemDefault(),
        nowMillis: Long = System.currentTimeMillis()
    ): Flow<ProductivityStats> {
        return repository.getAllTasks().map { tasks ->
            val today = Instant.ofEpochMilli(nowMillis).atZone(zoneId).toLocalDate()
            val startOfTodayMillis = today.atStartOfDay(zoneId).toInstant().toEpochMilli()
            val endOfTodayMillis = today.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli() - 1

            val total = tasks.size
            val completed = tasks.count { it.isCompleted }
            val pending = total - completed

            val overdue = tasks.count { task ->
                !task.isCompleted &&
                        task.dueDateMillis != null &&
                        task.dueDateMillis < startOfTodayMillis
            }

            val dueToday = tasks.count { task ->
                !task.isCompleted &&
                        task.dueDateMillis != null &&
                        task.dueDateMillis in startOfTodayMillis..endOfTodayMillis
            }

            val highPriorityPending = tasks.count { task ->
                !task.isCompleted &&
                        (task.priority == TaskPriority.HIGH || task.priority == TaskPriority.URGENT)
            }

            ProductivityStats(
                totalTasks = total,
                completedTasks = completed,
                pendingTasks = pending,
                overdueTasks = overdue,
                dueTodayTasks = dueToday,
                highPriorityPending = highPriorityPending
            )
        }
    }
}
