package com.example.librovisitas.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import librovisitas.shared.generated.resources.Res
import librovisitas.shared.generated.resources.aktiv_grotesk_400
import librovisitas.shared.generated.resources.aktiv_grotesk_500
import org.jetbrains.compose.resources.Font

// La familia: un archivo por grosor (tu --font-aktiv)
@Composable
fun aktivGrotesk() = FontFamily(
    Font(Res.font.aktiv_grotesk_400, FontWeight.Normal),    // 400
    Font(Res.font.aktiv_grotesk_500, FontWeight.Medium)     // 500
)

// Todos los estilos de texto de Material, con tu fuente
@Composable
fun tipografia(): Typography {
    val familia = aktivGrotesk()
    val base = Typography()
    return Typography(
        displayLarge = base.displayLarge.copy(fontFamily = familia),
        displayMedium = base.displayMedium.copy(fontFamily = familia),
        displaySmall = base.displaySmall.copy(fontFamily = familia),
        headlineLarge = base.headlineLarge.copy(fontFamily = familia),
        headlineMedium = base.headlineMedium.copy(fontFamily = familia),
        headlineSmall = base.headlineSmall.copy(fontFamily = familia),
        titleLarge = base.titleLarge.copy(fontFamily = familia),
        titleMedium = base.titleMedium.copy(fontFamily = familia),
        titleSmall = base.titleSmall.copy(fontFamily = familia),
        bodyLarge = base.bodyLarge.copy(fontFamily = familia),
        bodyMedium = base.bodyMedium.copy(fontFamily = familia),
        bodySmall = base.bodySmall.copy(fontFamily = familia),
        labelLarge = base.labelLarge.copy(fontFamily = familia),
        labelMedium = base.labelMedium.copy(fontFamily = familia),
        labelSmall = base.labelSmall.copy(fontFamily = familia)
    )
}