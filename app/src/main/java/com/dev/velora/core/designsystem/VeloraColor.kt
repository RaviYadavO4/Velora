package com.dev.velora.core.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Serene Deep Midnight & Slate Surfaces
val NavyDeep950 = Color(0xFF0A0F1D)       // Calm Deep Midnight Background
val NavySurface900 = Color(0xFF11182B)    // Soft Elevated Surface
val NavyCard850 = Color(0xFF172038)       // Airy Card Container
val NavyBorder800 = Color(0xFF253252)     // Subtle Divider

val VioletPrimary = Color(0xFF8B5CF6)     // Softer Luminous Violet
val VioletLight = Color(0xFFC4B5FD)       // Gentle Lavender Highlight
val VioletContainerDark = Color(0xFF271B4D)

val CyanSecondary = Color(0xFF22D3EE)     // Tranquil Aqua Cyan
val CyanLight = Color(0xFFA5F3FC)         // Mist Cyan Glow
val CyanContainerDark = Color(0xFF133B4B)

// Light Theme Surfaces (Warm Mist & Pure White)
val SlateLightBg = Color(0xFFF6F8FC)
val SlateLightSurface = Color(0xFFFFFFFF)
val SlateLightCard = Color(0xFFEEF2F9)
val SlateLightBorder = Color(0xFFE2E8F0)

// Soft Semantic & Priority Colors
val EmeraldSuccess = Color(0xFF34D399)
val AmberWarning = Color(0xFFFBBF24)
val RoseUrgent = Color(0xFFFB7185)
val SkyInfo = Color(0xFF60A5FA)

@Immutable
data class VeloraExtendedColors(
    val glassSurface: Color,
    val glassBorder: Color,
    val cardElevated: Color,
    val success: Color,
    val warning: Color,
    val urgent: Color,
    val primaryGradient: Brush,
    val glassGradient: Brush,
    val accentGlowGradient: Brush
)

val DarkVeloraExtendedColors = VeloraExtendedColors(
    glassSurface = Color(0xB3161F36),
    glassBorder = Color(0x26FFFFFF),
    cardElevated = NavyCard850,
    success = EmeraldSuccess,
    warning = AmberWarning,
    urgent = RoseUrgent,
    primaryGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFF7C3AED), Color(0xFF06B6D4))
    ),
    glassGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1B2540).copy(alpha = 0.72f),
            Color(0xFF11182B).copy(alpha = 0.85f)
        )
    ),
    accentGlowGradient = Brush.horizontalGradient(
        colors = listOf(
            VioletPrimary.copy(alpha = 0.18f),
            CyanSecondary.copy(alpha = 0.12f)
        )
    )
)

val LightVeloraExtendedColors = VeloraExtendedColors(
    glassSurface = Color(0xF2FFFFFF),
    glassBorder = Color(0x1A0F172A),
    cardElevated = SlateLightSurface,
    success = Color(0xFF10B981),
    warning = Color(0xFFF59E0B),
    urgent = Color(0xFFF43F5E),
    primaryGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFF7C3AED), Color(0xFF0891B2))
    ),
    glassGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFFFFF),
            Color(0xFFF8FAFC)
        )
    ),
    accentGlowGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF7C3AED).copy(alpha = 0.10f),
            Color(0xFF0891B2).copy(alpha = 0.08f)
        )
    )
)

val LocalVeloraColors = staticCompositionLocalOf { DarkVeloraExtendedColors }
