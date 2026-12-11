package com.dev.velora.core.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateTimeUtils {

    private val fullDateFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.getDefault())
    private val shortDateFormatter = DateTimeFormatter.ofPattern("MMM dd", Locale.getDefault())
    private val headerDateFormatter = DateTimeFormatter.ofPattern("EEEE, MMM d", Locale.getDefault())

    fun formatHeaderDate(epochMillis: Long = System.currentTimeMillis()): String {
        val date = Instant.ofEpochMilli(epochMillis)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
        return date.format(headerDateFormatter)
    }

    fun formatFullDate(epochMillis: Long): String {
        val date = Instant.ofEpochMilli(epochMillis)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
        return date.format(fullDateFormatter)
    }

    fun formatRelativeDueDate(
        dueDateMillis: Long?,
        nowMillis: Long = System.currentTimeMillis()
    ): String? {
        if (dueDateMillis == null) return null
        val zone = ZoneId.systemDefault()
        val today = Instant.ofEpochMilli(nowMillis).atZone(zone).toLocalDate()
        val dueDate = Instant.ofEpochMilli(dueDateMillis).atZone(zone).toLocalDate()

        return when {
            dueDate.isEqual(today) -> "Today"
            dueDate.isEqual(today.plusDays(1)) -> "Tomorrow"
            dueDate.isEqual(today.minusDays(1)) -> "Yesterday"
            dueDate.year == today.year -> dueDate.format(shortDateFormatter)
            else -> dueDate.format(fullDateFormatter)
        }
    }

    fun isOverdue(
        dueDateMillis: Long?,
        isCompleted: Boolean,
        nowMillis: Long = System.currentTimeMillis()
    ): Boolean {
        if (dueDateMillis == null || isCompleted) return false
        val zone = ZoneId.systemDefault()
        val startOfToday = Instant.ofEpochMilli(nowMillis)
            .atZone(zone)
            .toLocalDate()
            .atStartOfDay(zone)
            .toInstant()
            .toEpochMilli()
        return dueDateMillis < startOfToday
    }

    fun isDueToday(
        dueDateMillis: Long?,
        nowMillis: Long = System.currentTimeMillis()
    ): Boolean {
        if (dueDateMillis == null) return false
        val zone = ZoneId.systemDefault()
        val today = Instant.ofEpochMilli(nowMillis).atZone(zone).toLocalDate()
        val dueDate = Instant.ofEpochMilli(dueDateMillis).atZone(zone).toLocalDate()
        return dueDate.isEqual(today)
    }

    fun localDateToStartOfDayMillis(localDate: LocalDate): Long {
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
    }
}
