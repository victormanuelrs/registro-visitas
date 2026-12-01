package com.example.librovisitas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val esquemaClaro = lightColorScheme(
    primary = azulCorporativo,
    onPrimary = Color.White,
    secondary = doradoCorporativo,
    onSecondary = azulCorporativo,
    background = Color.White,
    onBackground = azulCorporativo,   // texto sobre el fondo
    surface = Color.White,            // fondo de campos, tarjetas, menús…
    onSurface = azulCorporativo,      // texto sobre esas superficies
    outline = linea,                  // bordes
    surfaceContainer = Color.White    // fondo de menús desplegables
)

@Composable
fun LibroVisitasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = esquemaClaro,
        typography = tipografia(),    // tu fuente en toda la app
        content = content
    )
}