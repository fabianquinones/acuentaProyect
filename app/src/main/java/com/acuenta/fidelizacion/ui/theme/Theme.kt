package com.acuenta.fidelizacion.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ColorScheme = lightColorScheme(
    primary = RedAcuenta,
    onPrimary = White,
    secondary = Gold,
    background = BackgroundLight,
    surface = White,
    onSurface = androidx.compose.ui.graphics.Color.Black
)

@Composable
fun AcuentaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = TypographyAcuenta,
        content = content
    )
}
