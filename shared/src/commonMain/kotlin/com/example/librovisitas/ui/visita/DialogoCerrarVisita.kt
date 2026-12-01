package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.librovisitas.domain.formatearFecha
import com.example.librovisitas.ui.components.Boton
import com.example.librovisitas.ui.components.CampoDesplegable
import com.example.librovisitas.ui.components.CampoTexto
import com.example.librovisitas.ui.components.Modal
import com.example.librovisitas.ui.components.VarianteBoton
import com.example.librovisitas.ui.components.rememberHoraActual
import com.example.librovisitas.ui.theme.tinta
import kotlin.collections.emptyList

@Composable
fun DialogoCerrarVisita(
    onCancelar: () -> Unit,
    onVisitaCerrada: () -> Unit,
    viewModel: CerrarVisitaViewModel = viewModel { CerrarVisitaViewModel() }
) {
    LaunchedEffect(Unit) {
        viewModel.abrir()
    }

    val estadoEmpresas = viewModel.estadoEmpresas
    val visitas = viewModel.visitas

    val nombresEmpresas = when (estadoEmpresas) {
        is EstadoCarga.Cargado -> estadoEmpresas.datos.map { it.nombre }
        else -> emptyList()
    }
    val mensajeEmpresas = when (estadoEmpresas) {
        EstadoCarga.Cargando -> "Cargando…"
        is EstadoCarga.Cargado -> "No hay visitas en curso."
        EstadoCarga.Error -> "Ahora mismo no podemos mostrar las empresas. Por favor, avisa en recepción."
    }
    val mensajeFechas = when {
        viewModel.empresa == null -> "Debes seleccionar la empresa."
        viewModel.cargandoVisitas -> "Cargando…"
        else -> "Esta empresa no tiene visitas en curso."
    }

    Modal(
        onCerrar = onCancelar,
        modifier = Modifier.width(400.dp)
    ) {
        Text(
            text = "Cerrar visita",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = tinta,
            modifier = Modifier.padding(end = 32.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            CampoDesplegable(
                etiqueta = "Empresa / Entidad *",
                opciones = nombresEmpresas,
                seleccionada = viewModel.empresa?.nombre,
                placeholder = "Selecciona la empresa",
                onSeleccionar = viewModel::onEmpresaSeleccionada,
                mensajeVacio = mensajeEmpresas,
                onAbrir = { if (estadoEmpresas == EstadoCarga.Error) viewModel.cargarEmpresas() },
                modifier = Modifier.fillMaxWidth()
            )

            CampoDesplegable(
                etiqueta = "Fecha de la visita *",
                opciones = visitas.map { it.id.toString() },
                seleccionada = viewModel.visita?.id?.toString(),
                placeholder = "Selecciona la fecha",
                onSeleccionar = viewModel::onVisitaSeleccionada,
                mensajeVacio = mensajeFechas,
                textoOpcion = { id ->
                    visitas.find { it.id.toString() == id }
                        ?.let { formatearFecha(it.fechaVisita) }
                        ?: id
                },
                modifier = Modifier.fillMaxWidth()
            )

            CampoTexto(
                etiqueta = "Hora salida *",
                valor = rememberHoraActual(),
                onValorCambia = {},
                habilitado = false,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Botones
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End)
        ) {
            Boton(texto = "Cancelar", onClick = onCancelar, variante = VarianteBoton.SECUNDARIO)
            Boton(
                texto = if (viewModel.cerrando) "Cerrando…" else "Cerrar visita",
                onClick = { viewModel.cerrarVisita(onCerrada = onVisitaCerrada) },
                habilitado = viewModel.puedeCerrar
            )
        }
    }
}