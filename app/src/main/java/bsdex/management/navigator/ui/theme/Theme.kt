package bsdex.management.navigator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = BsdexAccent,
    onPrimary = BsdexOnPrimary,
    secondary = BsdexPrimary,
    tertiary = BsdexWarning,
    background = BsdexDarkBackground,
    surface = BsdexDarkSurface,
    onSurface = BsdexSurface,
    onBackground = BsdexSurface,
    surfaceVariant = BsdexDarkSurface,
    onSurfaceVariant = BsdexBorder,
    outline = BsdexMuted,
)

private val LightColorScheme = lightColorScheme(
    primary = BsdexPrimary,
    onPrimary = BsdexOnPrimary,
    secondary = BsdexAccent,
    onSecondary = BsdexOnPrimary,
    tertiary = BsdexWarning,
    background = BsdexBackground,
    onBackground = BsdexOnSurface,
    surface = BsdexSurface,
    onSurface = BsdexOnSurface,
    surfaceVariant = BsdexChipBackground,
    onSurfaceVariant = BsdexMuted,
    outline = BsdexBorder,
)

@Composable
fun ServiceSkeletonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
