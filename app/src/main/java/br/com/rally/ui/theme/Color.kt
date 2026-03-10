package br.com.rally.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val Cyan300 = Color(0xFF52EAFD)

val Slate50 = Color(0xFFF8FAFB)
val Slate300 = Color(0xFFCAD5E2)
val Slate700 = Color(0xFF324158)
val Slate900 = Color(0xFF0E172B)
val Slate950 = Color(0xFF020617)

data class RallyColorScheme(
    val primary: Color,
    val backgroundBody: Color,
    val backgroundSurface: Color,
    val contentHigh: Color,
    val contentLow: Color,
    val contentHighOnPrimary: Color,
    val border: Color,
)

val rallyColorScheme = RallyColorScheme(
    primary = Cyan300,
    backgroundBody = Slate950,
    backgroundSurface = Slate900,
    contentHigh = Slate50,
    contentLow = Slate300,
    contentHighOnPrimary = Slate950,
    border = Slate700,
)

internal val LocalRallyColorScheme =
    staticCompositionLocalOf<RallyColorScheme> { error("Colors not provided.") }