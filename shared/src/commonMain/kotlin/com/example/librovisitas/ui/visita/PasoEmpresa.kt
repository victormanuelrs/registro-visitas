package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.librovisitas.domain.formatearFecha
import com.example.librovisitas.ui.components.BotonesPaso
import com.example.librovisitas.ui.components.CampoDesplegable
import com.example.librovisitas.ui.components.CampoTexto

@Composable
fun PasoEmpresa(
    estadoEmpresas: EstadoCarga<List<String>>,
    empresa: String?,
    fechas: List<String>,
    fecha: String?,
    motivo: String?,
    onEmpresaSeleccionada: (String) -> Unit,
    onFechaSeleccionada: (String) -> Unit,
    onReintentar: () -> Unit,
    onSiguiente: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Qué mostrar en el desplegable de empresas según el estado
    val opcionesEmpresas = when (estadoEmpresas) {
        is EstadoCarga.Cargado -> estadoEmpresas.datos      // ← antes: .empresas
        else -> emptyList()
    }

    val mensajeEmpresas = when (estadoEmpresas) {
        EstadoCarga.Cargando -> "Cargando…"
        is EstadoCarga.Cargado -> "No hay visitas programadas para hoy."
        EstadoCarga.Error -> "Ahora mismo no podemos mostrar las empresas. Por favor, avisa en recepción."
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CampoDesplegable(
                etiqueta = "Empresa / Entidad *",
                opciones = opcionesEmpresas,
                seleccionada = empresa,
                placeholder = "Selecciona la empresa",
                onSeleccionar = onEmpresaSeleccionada,
                mensajeVacio = mensajeEmpresas,
                onAbrir = onReintentar,
                modifier = Modifier.fillMaxWidth()
            )

            CampoDesplegable(
                etiqueta = "Fecha de visita *",
                opciones = fechas,
                textoOpcion = ::formatearFecha,
                seleccionada = fecha,
                placeholder = "Selecciona la fecha",
                onSeleccionar = onFechaSeleccionada,
                mensajeVacio = if (empresa == null) "Debes seleccionar la empresa." else "Cargando…",
                modifier = Modifier.fillMaxWidth()
            )

            CampoTexto(
                etiqueta = "Motivo de visita",
                valor = motivo ?: "",
                onValorCambia = {},
                placeholder = "Motivo",
                habilitado = false,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        BotonesPaso(
            onSiguiente = onSiguiente,
            siguienteHabilitado = motivo != null        // "Siguiente" solo cuando ya tenemos la visita
        )
    }
}