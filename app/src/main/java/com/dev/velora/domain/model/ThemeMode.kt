package com.dev.velora.domain.model

enum class ThemeMode(val displayName: String) {
    SYSTEM("System Default"),
    DARK("Deep Navy Dark"),
    LIGHT("Clean Light");

    companion object {
        fun fromName(name: String): ThemeMode =
            entries.find { it.name.equals(name, ignoreCase = true) } ?: DARK
    }
}
