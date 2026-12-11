package com.dev.velora.core.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class VeloraSpacing(
    val none: Dp = 0.dp,
    val extraSmall: Dp = 4.dp,
    val small: Dp = 8.dp,
    val medium: Dp = 12.dp,
    val default: Dp = 16.dp,
    val large: Dp = 20.dp,
    val extraLarge: Dp = 24.dp,
    val section: Dp = 32.dp,
    val screenHorizontal: Dp = 20.dp,
    val screenVertical: Dp = 16.dp,
    val cardPadding: Dp = 16.dp,
    val cardGap: Dp = 12.dp
)

@Immutable
data class VeloraRadius(
    val small: Dp = 8.dp,
    val medium: Dp = 12.dp,
    val large: Dp = 16.dp,
    val extraLarge: Dp = 24.dp,
    val full: Dp = 999.dp
)

val LocalVeloraSpacing = staticCompositionLocalOf { VeloraSpacing() }
val LocalVeloraRadius = staticCompositionLocalOf { VeloraRadius() }
