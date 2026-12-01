package com.example.librovisitas.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun BotonesPaso(
    onSiguiente: () -> Unit,
    modifier: Modifier = Modifier,
    onVolver: (() -> Unit)? = null,          // null = no hay botón "Volver" (paso 1)
    textoSiguiente: String = "Siguiente",    // en el paso 3 será "Enviar"
    siguienteHabilitado: Boolean = true
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        // Con "Volver": uno a cada lado. Sin él: "Siguiente" a la derecha
        horizontalArrangement = if (onVolver != null) Arrangement.SpaceBetween else Arrangement.End
    ) {
        if (onVolver != null) {
            Boton(
                texto = "Volver",
                onClick = onVolver,
                variante = VarianteBoton.SECUNDARIO
            )
        }
        Boton(
            texto = textoSiguiente,
            onClick = onSiguiente,
            habilitado = siguienteHabilitado
        )
    }
}