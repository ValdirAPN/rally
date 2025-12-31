package br.com.rally.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val Red50 = Color(0xFFFEF3F2)
val Red300 = Color(0xFFFFA2A3)
val Red500 = Color(0xFFFA2C37)
val Red800 = Color(0xFF9E0812)

val Cyan300 = Color(0xFF52EAFD)

val Slate50 = Color(0xFFF8FAFB)
val Slate700 = Color(0xFF324158)
val Slate950 = Color(0xFF020617)

data class RallyColorScheme(
    val primary: Color,
    val backgroundSurface: Color,
    val onPrimary: Color,
    val onBackgroundSurface: Color,
    val border: Color,
)

val rallyColorScheme = RallyColorScheme(
    primary = Cyan300,
    backgroundSurface = Slate50.copy(alpha = 0.1f),
    onPrimary = Slate950,
    onBackgroundSurface = Slate50,
    border = Slate50.copy(alpha = 0.5f)
)

internal val LocalRallyColorScheme =
    staticCompositionLocalOf<RallyColorScheme> { error("Colors not provided.") }