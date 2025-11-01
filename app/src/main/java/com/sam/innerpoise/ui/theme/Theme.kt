package com.sam.innerpoise.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = CalmBlue80,
    onPrimary = Color(0xFF003544),
    primaryContainer = CalmBlue40,
    onPrimaryContainer = CalmBlue80,
    secondary = SereneTeal80,
    onSecondary = Color(0xFF003738),
    secondaryContainer = SereneTeal40,
    onSecondaryContainer = SereneTeal80,
    tertiary = MindfulGreen80,
    onTertiary = Color(0xFF003A00),
    tertiaryContainer = MindfulGreen40,
    onTertiaryContainer = MindfulGreen80,
    background = Color(0xFF1A1C1E),
    onBackground = Color(0xFFE2E2E5),
    surface = Color(0xFF1A1C1E),
    onSurface = Color(0xFFE2E2E5),
    surfaceVariant = Color(0xFF40484C),
    onSurfaceVariant = Color(0xFFC0C8CD)
)

private val LightColorScheme = lightColorScheme(
    primary = CalmBlue40,
    onPrimary = Color.White,
    primaryContainer = CalmBlue80,
    onPrimaryContainer = Color(0xFF001F29),
    secondary = SereneTeal40,
    onSecondary = Color.White,
    secondaryContainer = SereneTeal80,
    onSecondaryContainer = Color(0xFF002020),
    tertiary = MindfulGreen40,
    onTertiary = Color.White,
    tertiaryContainer = MindfulGreen80,
    onTertiaryContainer = Color(0xFF002201),
    background = Color(0xFFFCFCFF),
    onBackground = Color(0xFF1A1C1E),
    surface = Color(0xFFFCFCFF),
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = SoftSage,
    onSurfaceVariant = Color(0xFF40484C)
)

@Composable
fun InnerPoiseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}