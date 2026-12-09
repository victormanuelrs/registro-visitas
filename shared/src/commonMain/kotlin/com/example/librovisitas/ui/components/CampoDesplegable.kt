package com.example.librovisitas.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.PopupProperties
import com.example.librovisitas.ui.theme.textoApagado
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta
import librovisitas.shared.generated.resources.Res
import librovisitas.shared.generated.resources.ic_chevron_down
import org.jetbrains.compose.resources.painterResource

@Composable
fun CampoDesplegable(
    etiqueta: String,
    opciones: List<String>,
    seleccionada: String?,
    placeholder: String,
    onSeleccionar: (String) -> Unit,
    modifier: Modifier = Modifier,
    mensajeVacio: String = "No hay opciones disponibles",
    onAbrir: () -> Unit = {},
    textoOpcion: (String) -> String = { it }
) {
    var abierto by remember { mutableStateOf(false) }
    var anchoCampoPx by remember { mutableIntStateOf(0) }

    val giroFlecha by animateFloatAsState(
        targetValue = if (abierto) 180f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "giroFlecha"
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EtiquetaCampo(etiqueta)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .onSizeChanged { anchoCampoPx = it.width }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        if (!abierto) onAbrir()
                        abierto = !abierto
                    }
                    .estiloCampo(activo = abierto),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = seleccionada?.let(textoOpcion) ?: placeholder,
                    fontSize = 14.sp,
                    color = if (seleccionada != null) tinta else textoSutil,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    painter = painterResource(Res.drawable.ic_chevron_down),
                    contentDescription = null,
                    tint = textoApagado,
                    modifier = Modifier
                        .size(16.dp)
                        .rotate(giroFlecha)
                )
            }

            if (abierto && anchoCampoPx > 0) {
                MenuFlotante(
                    anchoPx = anchoCampoPx,
                    onCerrar = { abierto = false },
                    properties = PopupProperties(focusable = true)
                ) {
                    if (opciones.isEmpty()) {
                        item { MensajeMenuVacio(mensajeVacio) }
                    }
                    items(opciones) { opcion ->
                        OpcionMenu(
                            texto = textoOpcion(opcion),
                            seleccionada = opcion == seleccionada,
                            onClick = {
                                onSeleccionar(opcion)
                                abierto = false
                            }
                        )
                    }
                }
            }
        }
    }
}