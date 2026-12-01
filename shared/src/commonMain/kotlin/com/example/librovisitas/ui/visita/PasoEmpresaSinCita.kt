package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.librovisitas.domain.formatearFecha
import com.example.librovisitas.domain.model.Empresa
import com.example.librovisitas.ui.components.BotonesPaso
import com.example.librovisitas.ui.components.CampoAutocompletar
import com.example.librovisitas.ui.components.CampoTexto

@Composable
fun PasoEmpresaSinCita(
    estadoEmpresas: EstadoCarga<List<Empresa>>,
    textoEmpresa: String,
    fecha: String,
    motivo: String,
    puedeContinuar: Boolean,
    onTextoEmpresaCambia: (String) -> Unit,
    onEmpresaSeleccionada: (String) -> Unit,
    onRegistrarEmpresa: (String) -> Unit,
    onMotivoCambia: (String) -> Unit,
    onReintentar: () -> Unit,
    onSiguiente: () -> Unit,
    modifier: Modifier = Modifier
) {
    val nombres = when (estadoEmpresas) {
        is EstadoCarga.Cargado -> estadoEmpresas.datos.map { it.nombre }
        else -> emptyList()
    }
    val mensajeEmpresas = when (estadoEmpresas) {
        EstadoCarga.Cargando -> "Cargando…"
        is EstadoCarga.Cargado -> "No hay empresas registradas."
        EstadoCarga.Error -> "Ahora mismo no podemos mostrar las empresas. Por favor, avisa en recepción."
    }

    Column(modifier = modifier.fillMaxWidth()) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            CampoAutocompletar(
                etiqueta = "Empresa / Entidad *",
                texto = textoEmpresa,
                onTextoCambia = onTextoEmpresaCambia,
                opciones = nombres,
                onSeleccionar = onEmpresaSeleccionada,
                onRegistrar = onRegistrarEmpresa,
                placeholder = "Escribe o selecciona la empresa",
                mensajeVacio = mensajeEmpresas,
                permitirRegistrar = estadoEmpresas is EstadoCarga.Cargado,   // solo si la lista cargó
                onAbrir = onReintentar,
                modifier = Modifier.fillMaxWidth()
            )

            CampoTexto(
                etiqueta = "Fecha de visita *",
                valor = formatearFecha(fecha),       // "Diciembre 2 de 2026"
                onValorCambia = {},
                habilitado = false,
                modifier = Modifier.fillMaxWidth()
            )

            CampoTexto(
                etiqueta = "Motivo de visita *",
                valor = motivo,
                onValorCambia = onMotivoCambia,
                placeholder = "Motivo",
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        BotonesPaso(
            onSiguiente = onSiguiente,
            siguienteHabilitado = puedeContinuar
        )
    }
}