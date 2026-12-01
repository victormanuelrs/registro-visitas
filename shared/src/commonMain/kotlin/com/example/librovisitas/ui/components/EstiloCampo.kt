package com.example.librovisitas.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.fondoPanel
import com.example.librovisitas.ui.theme.gris300
import com.example.librovisitas.ui.theme.gris400
import com.example.librovisitas.ui.theme.textoCuerpo

internal val FormaCampo = RoundedCornerShape(8.dp)   // rounded-lg
internal val AltoCampo = 40.dp                       // h-10

@Composable
internal fun EtiquetaCampo(texto: String) {
    Text(
        text = texto,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = textoCuerpo
    )
}

internal fun Modifier.estiloCampo(
    activo: Boolean,               // enfocado o desplegado → halo y borde más oscuro
    habilitado: Boolean = true     // desactivado → fondo gris
): Modifier = this
    .height(AltoCampo)
    .then(
        if (activo) Modifier.dropShadow(
            shape = FormaCampo,
            shadow = Shadow(
                radius = 6.dp,
                offset = DpOffset(0.dp, 1.dp),
                color = Color.Black,
                alpha = 0.06f
            )
        ) else Modifier
    )
    .background(if (habilitado) Color.White else fondoPanel, FormaCampo)
    .border(
        width = 1.dp,
        color = if (activo) gris400.copy(alpha = 0.7f) else gris300,
        shape = FormaCampo
    )
    .padding(horizontal = 12.dp)