package com.example.librovisitas.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.textoApagado
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta

@Composable
fun CampoTexto(
    etiqueta: String,
    valor: String,
    onValorCambia: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    habilitado: Boolean = true,                                   // tu atributo disabled
    opcionesTeclado: KeyboardOptions = KeyboardOptions.Default    // para el numérico, más adelante
) {
    val interaccion = remember { MutableInteractionSource() }
    val enfocado by interaccion.collectIsFocusedAsState()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)          // gap-2
    ) {
        EtiquetaCampo(etiqueta)

        BasicTextField(
            value = valor,
            onValueChange = onValorCambia,
            enabled = habilitado,
            singleLine = true,
            keyboardOptions = opcionesTeclado,
            interactionSource = interaccion,
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp,
                color = if (habilitado) tinta else textoApagado
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { campo ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .estiloCampo(activo = enfocado, habilitado = habilitado),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (valor.isEmpty()) {
                        Text(text = placeholder, fontSize = 14.sp, color = textoSutil)
                    }
                    campo()   // el texto editable de verdad
                }
            }
        )
    }
}