package com.example.librovisitas.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.librovisitas.ui.theme.linea
import com.example.librovisitas.ui.theme.textoApagado

@Composable
fun Modal(
    onCerrar: () -> Unit,                                  // tu onClose
    modifier: Modifier = Modifier,                         // tu className (ancho, etc.)
    contenido: @Composable ColumnScope.() -> Unit          // tu children
) {
    Dialog(
        onDismissRequest = onCerrar,                       // tocar fuera o botón "atrás" de Android
        properties = DialogProperties(usePlatformDefaultWidth = false)   // el ancho lo decidimos nosotros
    ) {
        Surface(
            modifier = modifier,
            shape = RoundedCornerShape(16.dp),             // rounded-2xl
            color = Color.White,                           // bg-white
            border = BorderStroke(1.dp, linea),            // border border-line
            shadowElevation = 8.dp                         // la sombra grande del modal
        ) {
            Box {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp),   // gap-6
                    content = contenido
                )

                BotonCerrar(
                    onClick = onCerrar,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(14.dp)
                )
            }
        }
    }
}

@Composable
private fun BotonCerrar(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(28.dp)                                   // size-7
            .clip(CircleShape)                             // rounded-full
            .clickable(role = Role.Button, onClick = onClick)
            .semantics { contentDescription = "Cerrar" },  // tu aria-label
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(10.dp)) {
            val grosor = 1.2.dp.toPx()                     // strokeWidth="1.2"
            drawLine(textoApagado, Offset(size.width, 0f), Offset(0f, size.height), grosor, StrokeCap.Round)
            drawLine(textoApagado, Offset.Zero, Offset(size.width, size.height), grosor, StrokeCap.Round)
        }
    }
}