package dev.anilbeesetti.nextplayer.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

/** Whether screens that show media may take their colors from its artwork. */
val LocalContentColorsEnabled = staticCompositionLocalOf { false }

/** Re-colors this scheme around [seed], keeping light or dark mode, error colors and pure black. */
fun ColorScheme.withContentColors(seed: Int): ColorScheme {
    val (_, _, hue) = toLch(seed)
    fun tone(tone: Double, chroma: Double, hueShift: Double = 0.0) =
        Color(fromLch(tone, chroma, (hue + hueShift) % 360))

    val dark = background.luminance() < 0.5f
    val accented = if (dark) {
        copy(
            primary = tone(80.0, 48.0),
            onPrimary = tone(20.0, 48.0),
            primaryContainer = tone(30.0, 48.0),
            onPrimaryContainer = tone(90.0, 48.0),
            secondary = tone(80.0, 18.0),
            onSecondary = tone(20.0, 18.0),
            secondaryContainer = tone(30.0, 18.0),
            onSecondaryContainer = tone(90.0, 18.0),
            tertiary = tone(80.0, 32.0, 60.0),
            onTertiary = tone(20.0, 32.0, 60.0),
            tertiaryContainer = tone(30.0, 32.0, 60.0),
            onTertiaryContainer = tone(90.0, 32.0, 60.0),
            inversePrimary = tone(40.0, 48.0),
        )
    } else {
        copy(
            primary = tone(40.0, 48.0),
            onPrimary = tone(100.0, 48.0),
            primaryContainer = tone(90.0, 48.0),
            onPrimaryContainer = tone(10.0, 48.0),
            secondary = tone(40.0, 18.0),
            onSecondary = tone(100.0, 18.0),
            secondaryContainer = tone(90.0, 18.0),
            onSecondaryContainer = tone(10.0, 18.0),
            tertiary = tone(40.0, 32.0, 60.0),
            onTertiary = tone(100.0, 32.0, 60.0),
            tertiaryContainer = tone(90.0, 32.0, 60.0),
            onTertiaryContainer = tone(10.0, 32.0, 60.0),
            inversePrimary = tone(80.0, 48.0),
        )
    }
    return when {
        background == Color.Black -> accented
        dark -> accented.copy(
            background = tone(6.0, 6.0),
            surface = tone(6.0, 6.0),
            surfaceDim = tone(6.0, 6.0),
            surfaceBright = tone(24.0, 6.0),
            surfaceContainerLowest = tone(4.0, 6.0),
            surfaceContainerLow = tone(10.0, 6.0),
            surfaceContainer = tone(12.0, 6.0),
            surfaceContainerHigh = tone(17.0, 6.0),
            surfaceContainerHighest = tone(22.0, 6.0),
            surfaceVariant = tone(30.0, 10.0),
            onBackground = tone(90.0, 6.0),
            onSurface = tone(90.0, 6.0),
            onSurfaceVariant = tone(80.0, 10.0),
            outline = tone(60.0, 10.0),
            outlineVariant = tone(30.0, 10.0),
            inverseSurface = tone(90.0, 6.0),
            inverseOnSurface = tone(20.0, 6.0),
        )
        else -> accented.copy(
            background = tone(98.0, 6.0),
            surface = tone(98.0, 6.0),
            surfaceDim = tone(87.0, 6.0),
            surfaceBright = tone(98.0, 6.0),
            surfaceContainerLowest = tone(100.0, 6.0),
            surfaceContainerLow = tone(96.0, 6.0),
            surfaceContainer = tone(94.0, 6.0),
            surfaceContainerHigh = tone(92.0, 6.0),
            surfaceContainerHighest = tone(90.0, 6.0),
            surfaceVariant = tone(90.0, 10.0),
            onBackground = tone(10.0, 6.0),
            onSurface = tone(10.0, 6.0),
            onSurfaceVariant = tone(30.0, 10.0),
            outline = tone(50.0, 10.0),
            outlineVariant = tone(80.0, 10.0),
            inverseSurface = tone(20.0, 6.0),
            inverseOnSurface = tone(95.0, 6.0),
        )
    }
}
