package com.dev.velora.core.designsystem

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = VioletPrimary,
    onPrimary = Color.White,
    primaryContainer = VioletContainerDark,
    onPrimaryContainer = VioletLight,
    secondary = CyanSecondary,
    onSecondary = Color(0xFF042F2E),
    secondaryContainer = CyanContainerDark,
    onSecondaryContainer = CyanLight,
    tertiary = RoseUrgent,
    onTertiary = Color.White,
    background = NavyDeep950,
    onBackground = Color(0xFFF8FAFC),
    surface = NavySurface900,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = NavyCard850,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = NavyBorder800,
    outlineVariant = Color(0xFF1E293B)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6D28D9),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEDE9FE),
    onPrimaryContainer = Color(0xFF2E1065),
    secondary = Color(0xFF0891B2),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFFAFE),
    onSecondaryContainer = Color(0xFF164E63),
    tertiary = Color(0xFFE11D48),
    onTertiary = Color.White,
    background = SlateLightBg,
    onBackground = Color(0xFF0F172A),
    surface = SlateLightSurface,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = SlateLightCard,
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1),
    outlineVariant = SlateLightBorder
)

object VeloraTheme {
    val colors: VeloraExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalVeloraColors.current

    val spacing: VeloraSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalVeloraSpacing.current

    val radius: VeloraRadius
        @Composable
        @ReadOnlyComposable
        get() = LocalVeloraRadius.current
}

@Composable
fun VeloraDesignSystemTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkVeloraExtendedColors else LightVeloraExtendedColors
    val spacing = VeloraSpacing()
    val radius = VeloraRadius()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalVeloraColors provides extendedColors,
        LocalVeloraSpacing provides spacing,
        LocalVeloraRadius provides radius
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = VeloraTypography,
            content = content
        )
    }
}
