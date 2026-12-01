package com.example.librovisitas.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.fondoPanel
import com.example.librovisitas.ui.theme.gris300
import com.example.librovisitas.ui.theme.gris400
import com.example.librovisitas.ui.theme.linea
import com.example.librovisitas.ui.theme.textoApagado
import com.example.librovisitas.ui.theme.textoCuerpo
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta
import librovisitas.shared.generated.resources.Res
import librovisitas.shared.generated.resources.ic_check
import librovisitas.shared.generated.resources.ic_chevron_down
import org.jetbrains.compose.resources.painterResource
private val FormaMenu = RoundedCornerShape(12.dp)    // rounded-xl

@OptIn(ExperimentalMaterial3Api::class)   // este componente aún está marcado como "experimental"
@Composable
fun CampoDesplegable(
    etiqueta: String,
    opciones: List<String>,
    seleccionada: String?,               // null = no hay nada elegido -> se ve el placeholder
    placeholder: String,
    onSeleccionar: (String) -> Unit,
    modifier: Modifier = Modifier,
    mensajeVacio: String = "No hay opciones disponibles",
    onAbrir: () -> Unit = {},
    textoOpcion: (String) -> String = { it }
) {
    var abierto by remember { mutableStateOf(false) }

    val giroFlecha by animateFloatAsState(
        targetValue = if (abierto) 180f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "giroFlecha"
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)                      // gap-2
    ) {
        Text(
            text = etiqueta,
            fontSize = 14.sp,                                                 // text-sm
            fontWeight = FontWeight.Medium,                                   // font-medium
            color = textoCuerpo                                               // text-body
        )

        ExposedDropdownMenuBox(
            expanded = abierto,
            onExpandedChange = {
                abierto = it
                if (it) onAbrir()
            }
        ) {
            Row(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)                           // ← NUEVO: hueco entre el campo y el menú
                    .height(40.dp)                                    // h-10
                    .then(                                            // halo exterior, solo al abrir
                        if (abierto) Modifier.dropShadow(
                            shape = FormaCampo,
                            shadow = Shadow(
                                radius = 6.dp,                    // difuminado: borde suave, no un anillo
                                spread = 0.dp,                    // no se expande, solo se difumina
                                offset = DpOffset(0.dp, 1.dp),    // un pelín hacia abajo, como luz cenital
                                color = Color.Black,
                                alpha = 0.06f                     // muy tenue
                            )
                        ) else Modifier
                    )
                    .background(Color.White, FormaCampo)      // bg-white
                    .border(
                        width = 1.dp,
                        color = if (abierto) gris400.copy(alpha = 0.7f) else gris300,
                        shape = FormaCampo
                    )
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = seleccionada?.let(textoOpcion) ?: placeholder,
                    fontSize = 14.sp,
                    color = if (seleccionada != null) tinta else textoSutil,  // text-ink / text-subtle
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,                         // truncate
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    painter = painterResource(Res.drawable.ic_chevron_down),
                    contentDescription = null,
                    tint = textoApagado,                                      // text-muted
                    modifier = Modifier
                        .size(16.dp)                                          // size-4
                        .rotate(giroFlecha)
                )
            }
            ExposedDropdownMenu(
                expanded = abierto,
                onDismissRequest = { abierto = false },
                shape = FormaMenu,                                             // rounded-xl
                containerColor = Color.White,                                  // bg-white
                shadowElevation = 3.dp,                                        // más sutil
                modifier = Modifier.heightIn(max = 240.dp)                     // max-h-60 (con scroll)
            ) {
                if (opciones.isEmpty()) {
                    Text(
                        text = mensajeVacio,
                        fontSize = 14.sp,
                        color = textoSutil,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                    )
                }
                opciones.forEach { opcion ->
                    val esSeleccionada = opcion == seleccionada
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)                                   // separación con el borde del menú
                            .clip(FormaCampo)                                             // rounded-lg
                            .background(if (esSeleccionada) fondoPanel else Color.Transparent)   // [&.selected]:bg-panel
                            .clickable {
                                onSeleccionar(opcion)
                                abierto = false
                            }
                            .padding(horizontal = 10.dp, vertical = 8.dp),                // px-2.5 py-2
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)                // gap-2
                    ) {
                        Text(
                            text = textoOpcion(opcion),
                            fontSize = 14.sp,
                            color = tinta,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        if (esSeleccionada) {
                            Icon(
                                painter = painterResource(Res.drawable.ic_check),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,                 // text-primary
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}