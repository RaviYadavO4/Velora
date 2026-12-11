package com.dev.velora.core.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Core Brand Palette
val NavyDeep950 = Color(0xFF080C18)       // Primary Dark Background
val NavySurface900 = Color(0xFF0F1629)    // Elevated Surface
val NavyCard850 = Color(0xFF151E36)       // Card Container
val NavyBorder800 = Color(0xFF233052)     // Subtle Glass Border

val VioletPrimary = Color(0xFF7C3AED)     // Electric Violet Accent
val VioletLight = Color(0xFFA78BFA)       // Soft Violet Highlight
val VioletContainerDark = Color(0xFF2E1065)

val CyanSecondary = Color(0xFF06B6D4)     // Vibrant Cyan Accent
val CyanLight = Color(0xFF67E8F9)         // Soft Cyan Glow
val CyanContainerDark = Color(0xFF164E63)

// Light Theme Surfaces
val SlateLightBg = Color(0xFFF8FAFC)
val SlateLightSurface = Color(0xFFFFFFFF)
val SlateLightCard = Color(0xFFF1F5F9)
val SlateLightBorder = Color(0xFFE2E8F0)

// Semantic & Priority Colors
val EmeraldSuccess = Color(0xFF10B981)
val AmberWarning = Color(0xFFF59E0B)
val RoseUrgent = Color(0xFFF43F5E)
val SkyInfo = Color(0xFF38BDF8)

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
    glassSurface = Color(0xCC151E36),
    glassBorder = Color(0x4D7C3AED),
    cardElevated = NavyCard850,
    success = EmeraldSuccess,
    warning = AmberWarning,
    urgent = RoseUrgent,
    primaryGradient = Brush.linearGradient(
        colors = listOf(VioletPrimary, CyanSecondary)
    ),
    glassGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1A2542).copy(alpha = 0.85f),
            Color(0xFF0F1629).copy(alpha = 0.95f)
        )
    ),
    accentGlowGradient = Brush.horizontalGradient(
        colors = listOf(
            VioletPrimary.copy(alpha = 0.25f),
            CyanSecondary.copy(alpha = 0.15f)
        )
    )
)

val LightVeloraExtendedColors = VeloraExtendedColors(
    glassSurface = Color(0xE6FFFFFF),
    glassBorder = Color(0x337C3AED),
    cardElevated = SlateLightSurface,
    success = Color(0xFF059669),
    warning = Color(0xFFD97706),
    urgent = Color(0xFFE11D48),
    primaryGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF6D28D9), Color(0xFF0891B2))
    ),
    glassGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFFFFF),
            Color(0xFFF1F5F9)
        )
    ),
    accentGlowGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF6D28D9).copy(alpha = 0.12f),
            Color(0xFF0891B2).copy(alpha = 0.08f)
        )
    )
)

val LocalVeloraColors = staticCompositionLocalOf { DarkVeloraExtendedColors }

