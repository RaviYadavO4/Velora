package com.dev.velora.domain.model

enum class TaskCategory(val displayName: String) {
    WORK("Work"),
    PERSONAL("Personal"),
    HEALTH("Health"),
    FINANCE("Finance"),
    LEARNING("Learning"),
    OTHER("Other");

    companion object {
        fun fromName(name: String): TaskCategory =
            entries.find { it.name.equals(name, ignoreCase = true) } ?: OTHER
    }
}
