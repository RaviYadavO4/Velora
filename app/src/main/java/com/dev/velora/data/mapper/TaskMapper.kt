package com.dev.velora.data.mapper

import com.dev.velora.data.local.entity.TaskEntity
import com.dev.velora.domain.model.Task
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    category = TaskCategory.fromName(category),
    priority = TaskPriority.fromLevel(priority),
    dueDateMillis = dueDateMillis,
    isCompleted = isCompleted,
    createdAtMillis = createdAtMillis,
    updatedAtMillis = updatedAtMillis
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    category = category.name,
    priority = priority.level,
    dueDateMillis = dueDateMillis,
    isCompleted = isCompleted,
    createdAtMillis = createdAtMillis,
    updatedAtMillis = updatedAtMillis
)
