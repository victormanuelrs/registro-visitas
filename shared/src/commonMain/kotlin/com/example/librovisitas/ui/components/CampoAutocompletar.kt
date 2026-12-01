package com.example.librovisitas.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.fondoPanel
import com.example.librovisitas.ui.theme.textoApagado
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta
import com.example.librovisitas.ui.theme.verdeBorde
import com.example.librovisitas.ui.theme.verdeFondo
import com.example.librovisitas.ui.theme.verdeTexto
import librovisitas.shared.generated.resources.Res
import librovisitas.shared.generated.resources.ic_check
import org.jetbrains.compose.resources.painterResource

private val FormaMenu = RoundedCornerShape(12.dp)

private val PaddingMenu = 8.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampoAutocompletar(
    etiqueta: String,
    texto: String,                           // lo escrito (viene de fuera)
    onTextoCambia: (String) -> Unit,         // al escribir
    opciones: List<String>,                  // todas las empresas
    onSeleccionar: (String) -> Unit,         // al elegir una de la lista
    onRegistrar: (String) -> Unit,           // al pulsar "Registrar empresa"
    modifier: Modifier = Modifier,
    placeholder: String = "",
    mensajeVacio: String = "No hay opciones disponibles",
    permitirRegistrar: Boolean = true,
    onAbrir: () -> Unit = {}
) {
    var abierto by remember { mutableStateOf(false) }
    val interaccion = remember { MutableInteractionSource() }
    val enfocado by interaccion.collectIsFocusedAsState()

    val filtradas = opciones.filter { it.contains(texto.trim(), ignoreCase = true) }
    val mostrarRegistrar = permitirRegistrar && texto.isNotBlank() && filtradas.isEmpty()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EtiquetaCampo(etiqueta)

        ExposedDropdownMenuBox(
            expanded = abierto,
            onExpandedChange = {
                abierto = it
                if (it) onAbrir()
            }
        ) {
            BasicTextField(
                value = texto,
                onValueChange = {
                    onTextoCambia(it)
                    abierto = true                       // al escribir, se abre la lista
                },
                singleLine = true,
                interactionSource = interaccion,
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 14.sp,
                    color = tinta
                ),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryEditable)   // ancla EDITABLE: el teclado no se cierra
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),                      // hueco entre el campo y el menú
                decorationBox = { campo ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .estiloCampo(activo = abierto || enfocado),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart   // centra en vertical el placeholder y el cursor
                        ) {
                            if (texto.isEmpty()) {
                                Text(text = placeholder, fontSize = 14.sp, color = textoSutil)
                            }
                            campo()
                        }

                        // La X para limpiar: solo si hay algo escrito
                        if (texto.isNotEmpty()) {
                            BotonLimpiar(onClick = { onTextoCambia("") })
                        }
                    }
                }
            )

            ExposedDropdownMenu(
                expanded = abierto,
                onDismissRequest = { abierto = false },
                shape = FormaMenu,
                containerColor = Color.White,
                shadowElevation = 3.dp,
                modifier = Modifier.heightIn(max = 240.dp)
            ) {
                if (filtradas.isEmpty() && !mostrarRegistrar) {
                    Text(
                        text = mensajeVacio,
                        fontSize = 14.sp,
                        color = textoSutil,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                    )
                }

                filtradas.forEach { opcion ->
                    val esSeleccionada = opcion.equals(texto.trim(), ignoreCase = true)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = PaddingMenu)            // separación con el borde del menú
                            .clip(FormaCampo)
                            .background(if (esSeleccionada) fondoPanel else Color.Transparent)
                            .clickable {
                                onSeleccionar(opcion)
                                abierto = false
                            }
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = opcion,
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
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                if (mostrarRegistrar) {
                    OpcionRegistrar(
                        onClick = {
                            onRegistrar(texto.trim())
                            abierto = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun BotonLimpiar(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(20.dp)                    // zona de toque algo mayor que el dibujo
            .clip(CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(8.dp)) {
            val grosor = 1.5.dp.toPx()
            drawLine(textoApagado, Offset(0f, 0f), Offset(size.width, size.height), grosor, StrokeCap.Round)
            drawLine(textoApagado, Offset(size.width, 0f), Offset(0f, size.height), grosor, StrokeCap.Round)
        }
    }
}

@Composable
private fun OpcionRegistrar(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = PaddingMenu)
            .clip(FormaCampo)
            .background(verdeFondo)
            .border(1.dp, verdeBorde, FormaCampo)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Registrar empresa",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = verdeTexto,
            modifier = Modifier.weight(1f)
        )
        Canvas(modifier = Modifier.size(12.dp)) {
            val grosor = 1.5.dp.toPx()
            drawLine(verdeTexto, Offset(0f, size.height / 2), Offset(size.width, size.height / 2), grosor, StrokeCap.Round)
            drawLine(verdeTexto, Offset(size.width / 2, 0f), Offset(size.width / 2, size.height), grosor, StrokeCap.Round)
        }
    }
}