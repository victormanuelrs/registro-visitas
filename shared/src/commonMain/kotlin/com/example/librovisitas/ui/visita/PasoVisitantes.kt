package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.librovisitas.ui.components.BotonesPaso
import com.example.librovisitas.ui.components.CampoFirma
import com.example.librovisitas.ui.components.CampoTexto

@Composable
fun PasoVisitantes(
    nombres: List<String>,
    firmas: List<Firma>,
    puedeEnviar: Boolean,
    onNombreCambia: (Int, String) -> Unit,
    onFirmaCambia: (Int, Firma) -> Unit,
    onVolver: () -> Unit,
    onEnviar: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Qué visitante está firmando ahora (null = ninguno). Es estado VISUAL: se queda aquí
    var firmando by remember { mutableStateOf<Int?>(null) }

    Column(modifier = modifier.fillMaxWidth()) {

        // La lista de visitantes, con scroll
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(30.dp)  // separación entre visitantes
        ) {
            nombres.indices.forEach { indice ->
                Column(verticalArrangement = Arrangement.spacedBy(22.dp)) {
                    CampoTexto(
                        etiqueta = "Visitante ${indice + 1} *",
                        valor = nombres[indice],
                        onValorCambia = { onNombreCambia(indice, it) },
                        placeholder = "Introduce tu nombre",
                        modifier = Modifier.fillMaxWidth()
                    )
                    CampoFirma(
                        trazos = firmas[indice],
                        onTrazosCambian = { onFirmaCambia(indice, it) },
                        activo = firmando == indice,
                        onActivar = { firmando = indice },
                        onTerminar = { firmando = null }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        BotonesPaso(
            onVolver = onVolver,
            onSiguiente = onEnviar,
            textoSiguiente = "Enviar",
            siguienteHabilitado = puedeEnviar  // hasta que estén todos los nombres y firmas
        )
    }
}