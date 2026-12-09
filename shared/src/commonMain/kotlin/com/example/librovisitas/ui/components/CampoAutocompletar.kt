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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.textoApagado
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta
import com.example.librovisitas.ui.theme.verdeBorde
import com.example.librovisitas.ui.theme.verdeFondo
import com.example.librovisitas.ui.theme.verdeTexto

@Composable
fun CampoAutocompletar(
    etiqueta: String,
    texto: String,
    onTextoCambia: (String) -> Unit,
    opciones: List<String>,
    onSeleccionar: (String) -> Unit,
    onRegistrar: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    mensajeVacio: String = "No hay opciones disponibles",
    permitirRegistrar: Boolean = true,
    onAbrir: () -> Unit = {}
) {
    val focusManager = LocalFocusManager.current
    val interaccion = remember { MutableInteractionSource() }
    val enfocado by interaccion.collectIsFocusedAsState()
    var mostrarLista by remember { mutableStateOf(false) }
    var anchoCampoPx by remember { mutableIntStateOf(0) }
    val onAbrirActual by rememberUpdatedState(onAbrir)

    LaunchedEffect(enfocado) {
        mostrarLista = enfocado
        if (enfocado) onAbrirActual()
    }

    val filtradas = remember(opciones, texto) {
        val busqueda = texto.trim()
        opciones.filter { it.contains(busqueda, ignoreCase = true) }
    }
    val textoActual = texto.trim()
    val mostrarRegistrar = permitirRegistrar && textoActual.isNotEmpty() && filtradas.isEmpty()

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
            BasicTextField(
                value = texto,
                onValueChange = {
                    onTextoCambia(it)
                    mostrarLista = true
                },
                singleLine = true,
                interactionSource = interaccion,
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 14.sp,
                    color = tinta
                ),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                modifier = Modifier.fillMaxWidth(),
                decorationBox = { campo ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .estiloCampo(activo = enfocado),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (texto.isEmpty()) {
                                Text(text = placeholder, fontSize = 14.sp, color = textoSutil)
                            }
                            campo()
                        }

                        if (texto.isNotEmpty()) {
                            BotonLimpiar(onClick = { onTextoCambia("") })
                        }
                    }
                }
            )

            if (mostrarLista && anchoCampoPx > 0) {
                MenuFlotante(
                    anchoPx = anchoCampoPx,
                    onCerrar = { focusManager.clearFocus() },
                    properties = propiedadesListaFlotante()
                ) {
                    if (filtradas.isEmpty() && !mostrarRegistrar) {
                        item { MensajeMenuVacio(mensajeVacio) }
                    }
                    items(filtradas) { opcion ->
                        OpcionMenu(
                            texto = opcion,
                            seleccionada = opcion.equals(textoActual, ignoreCase = true),
                            onClick = {
                                onSeleccionar(opcion)
                                focusManager.clearFocus()
                            }
                        )
                    }
                    if (mostrarRegistrar) {
                        item {
                            OpcionRegistrar(
                                onClick = {
                                    onRegistrar(textoActual)
                                    focusManager.clearFocus()
                                }
                            )
                        }
                    }
                }
            }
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
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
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

@Composable
private fun BotonLimpiar(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .offset(x = 8.dp)
            .size(32.dp)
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