package com.dev.velora.core.designsystem

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PersonOutline
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.dev.velora.domain.model.TaskCategory
import com.dev.velora.domain.model.TaskPriority

fun TaskPriority.accentColor(): Color = when (this) {
    TaskPriority.LOW -> SkyInfo
    TaskPriority.MEDIUM -> CyanSecondary
    TaskPriority.HIGH -> AmberWarning
    TaskPriority.URGENT -> RoseUrgent
}

fun TaskCategory.icon(): ImageVector = when (this) {
    TaskCategory.WORK -> Icons.Rounded.WorkOutline
    TaskCategory.PERSONAL -> Icons.Rounded.PersonOutline
    TaskCategory.HEALTH -> Icons.Rounded.FavoriteBorder
    TaskCategory.FINANCE -> Icons.Rounded.AccountBalanceWallet
    TaskCategory.LEARNING -> Icons.Rounded.School
    TaskCategory.OTHER -> Icons.Rounded.Category
}

fun TaskCategory.accentColor(): Color = when (this) {
    TaskCategory.WORK -> VioletLight
    TaskCategory.PERSONAL -> CyanSecondary
    TaskCategory.HEALTH -> EmeraldSuccess
    TaskCategory.FINANCE -> AmberWarning
    TaskCategory.LEARNING -> SkyInfo
    TaskCategory.OTHER -> Color(0xFF94A3B8)
}
