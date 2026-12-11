package com.dev.velora.domain.model

enum class TaskSortOption(val displayName: String) {
    PRIORITY_DESC("Priority (High → Low)"),
    DUE_DATE_ASC("Due Date (Earliest)"),
    CREATED_DESC("Recently Added"),
    TITLE_ASC("Alphabetical (A → Z)")
}
