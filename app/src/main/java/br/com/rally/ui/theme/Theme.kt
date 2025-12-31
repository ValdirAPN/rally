package br.com.rally.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun RallyTheme(
    content: @Composable () -> Unit
) {

    CompositionLocalProvider(
        LocalRallyColorScheme provides rallyColorScheme,
        LocalRallyTypographyProvider provides Typography
    ) {
        content()
    }
}

val RallyColors: RallyColorScheme
    @Composable get() = LocalRallyColorScheme.current

val RallyType: Typography
    @Composable get() = LocalRallyTypographyProvider.current