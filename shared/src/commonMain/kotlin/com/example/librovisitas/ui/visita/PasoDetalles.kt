package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.librovisitas.ui.components.BotonesPaso
import com.example.librovisitas.ui.components.CampoContador
import com.example.librovisitas.ui.components.CampoTexto
import com.example.librovisitas.ui.components.rememberHoraActual

@Composable
fun PasoDetalles(
    acompanante: String,
    numeroVisitantes: Int,
    puedeContinuar: Boolean,
    onAcompananteCambia: (String) -> Unit,
    onNumeroVisitantesCambia: (Int) -> Unit,
    onVolver: () -> Unit,
    onSiguiente: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {

        // FIELDS_SPACE: los campos, cada uno en su fila
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            // Acompañante
            CampoTexto(
                etiqueta = "Acompañante *",
                valor = acompanante,
                onValorCambia = onAcompananteCambia,
                placeholder = "Nombre del acompañante",
                modifier = Modifier.fillMaxWidth()
            )

            // FIELDS_GROUP: asistentes y hora en la misma fila
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CampoContador(
                    etiqueta = "Número de asistentes *",
                    valor = numeroVisitantes,
                    onValorCambia = onNumeroVisitantesCambia,
                    modifier = Modifier.width(170.dp)
                )

                CampoTexto(
                    etiqueta = "Hora entrada *",
                    valor = rememberHoraActual(),
                    onValorCambia = {},
                    habilitado = false,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // STEP_ACTIONS_BETWEEN: Volver a la izquierda, Siguiente a la derecha
        BotonesPaso(
            onVolver = onVolver,
            onSiguiente = onSiguiente,
            siguienteHabilitado = puedeContinuar          // sin acompañante, no avanza
        )
    }
}