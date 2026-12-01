package com.example.librovisitas.ui.visita

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.gris300
import com.example.librovisitas.ui.theme.textoCuerpo
import com.example.librovisitas.ui.theme.tinta

// Los tres modos, cada uno con su texto
enum class ModoRegistro(val texto: String) {
    CON_CITA("Cita previa"),
    SIN_CITA("Sin cita previa"),
    CERRAR_VISITA("Cerrar visita")
}

private val FormaOpcion = RoundedCornerShape(8.dp)

@Composable
fun SelectorModo(
    seleccionado: ModoRegistro,
    onSeleccionar: (ModoRegistro) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(IntrinsicSize.Max),       // todas igual de anchas: la más ancha manda
    ) {
        ModoRegistro.entries.forEach { modo ->
            OpcionModo(
                texto = modo.texto,
                seleccionada = modo == seleccionado,
                onClick = { onSeleccionar(modo) }
            )
        }
    }
}

@Composable
private fun OpcionModo(
    texto: String,
    seleccionada: Boolean,
    onClick: () -> Unit
) {
    Text(
        text = texto,
        fontSize = 14.sp,
        color = if (seleccionada) tinta else textoCuerpo,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            // Seleccionada: sombra suave + fondo blanco + borde (como en tu captura)
            .then(
                if (seleccionada) Modifier
                    .dropShadow(
                        shape = FormaOpcion,
                        shadow = Shadow(
                            radius = 2.dp,
                            offset = DpOffset(0.dp, 1.dp),
                            color = Color.Black,
                            alpha = 0.05f
                        )
                    )
                    .background(Color.White, FormaOpcion)
                    .border(1.dp, gris300, FormaOpcion)
                else Modifier
            )
            .clip(FormaOpcion)
            .selectable(                                    // es una pestaña: pulsable y "seleccionada"
                selected = seleccionada,
                onClick = onClick,
                role = Role.Tab
            )
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}