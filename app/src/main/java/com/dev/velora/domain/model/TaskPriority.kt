package com.dev.velora.domain.model

enum class TaskPriority(val level: Int, val displayName: String) {
    LOW(level = 1, displayName = "Low"),
    MEDIUM(level = 2, displayName = "Medium"),
    HIGH(level = 3, displayName = "High"),
    URGENT(level = 4, displayName = "Urgent");

    companion object {
        fun fromLevel(level: Int): TaskPriority =
            entries.find { it.level == level } ?: MEDIUM
    }
}
