package com.example.librovisitas.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.gris300
import com.example.librovisitas.ui.theme.textoApagado
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta

private val MargenBotones = 8.dp

@Composable
fun CampoFirma(
    trazos: List<List<Offset>>,                          // la firma (viene de fuera)
    onTrazosCambian: (List<List<Offset>>) -> Unit,       // avisa cuando cambia
    activo: Boolean,                                     // ¿se puede dibujar ahora?
    onActivar: () -> Unit,                               // al tocar la caja inactiva
    onTerminar: () -> Unit,                              // al pulsar "Listo"
    modifier: Modifier = Modifier,
    etiqueta: String = "Firma *"
) {
    var trazoActual by remember { mutableStateOf<List<Offset>>(emptyList()) }

    val trazosRecientes by rememberUpdatedState(trazos)
    val avisarCambio by rememberUpdatedState(onTrazosCambian)

    val firmado = trazos.isNotEmpty()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(Color.White, FormaCampo)
            .border(1.dp, gris300, FormaCampo)               // mismo borde siempre
            .clip(FormaCampo)
            // Inactiva: toda la caja es un botón que la activa
            .then(if (!activo) Modifier.clickable(onClick = onActivar) else Modifier)
    ) {
        Text(
            text = etiqueta,
            fontSize = 14.sp,
            color = textoSutil,
            modifier = Modifier.padding(12.dp)
        )

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (activo) Modifier.pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { inicio -> trazoActual = listOf(inicio) },
                            onDrag = { cambio, _ -> trazoActual = trazoActual + cambio.position },
                            onDragEnd = {
                                avisarCambio(trazosRecientes + listOf(trazoActual))
                                trazoActual = emptyList()
                            }
                        )
                    } else Modifier
                )
        ) {
            (trazos + listOf(trazoActual)).forEach { puntos ->
                for (i in 1 until puntos.size) {
                    drawLine(
                        color = tinta,
                        start = puntos[i - 1],
                        end = puntos[i],
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        if (!activo && !firmado) {
            Text(
                text = "Toca para firmar",
                fontSize = 14.sp,
                color = textoApagado,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        when {
            activo -> Row(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(MargenBotones),                  // misma distancia a la derecha y abajo
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BotonPequeno(texto = "Limpiar", onClick = { onTrazosCambian(emptyList()) })
                BotonPequeno(texto = "Listo", onClick = onTerminar, principal = true)
            }

            firmado -> Text(
                text = "Toca para cambiar",
                fontSize = 12.sp,
                color = textoSutil,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(MargenBotones)
            )
        }
    }
}

@Composable
private fun BotonPequeno(
    texto: String,
    onClick: () -> Unit,
    principal: Boolean = false
) {
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 0.dp) {
        OutlinedButton(
            onClick = onClick,
            shape = RoundedCornerShape(6.dp),
            border = if (principal) null else BorderStroke(1.dp, gris300),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = if (principal) MaterialTheme.colorScheme.primary else Color.White,
                contentColor = if (principal) MaterialTheme.colorScheme.onPrimary else tinta
            ),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
            modifier = Modifier.defaultMinSize(minWidth = 1.dp, minHeight = 1.dp)
        ) {
            Text(text = texto, fontSize = 13.sp, fontWeight = FontWeight.Medium)
        }
    }
}