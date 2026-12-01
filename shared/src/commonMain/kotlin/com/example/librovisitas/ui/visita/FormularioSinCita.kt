package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormularioSinCita(
    viewModel: SinCitaViewModel,
    onAviso: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var mostrarPrivacidad by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        when (viewModel.paso) {
            PasoFormulario.EMPRESA -> PasoEmpresaSinCita(
                estadoEmpresas = viewModel.estadoEmpresas,
                textoEmpresa = viewModel.textoEmpresa,
                fecha = viewModel.fecha,
                motivo = viewModel.motivo,
                puedeContinuar = viewModel.puedeContinuar,
                onTextoEmpresaCambia = viewModel::onTextoEmpresaCambia,
                onEmpresaSeleccionada = viewModel::onEmpresaSeleccionada,
                onRegistrarEmpresa = viewModel::onRegistrarEmpresa,
                onMotivoCambia = viewModel::onMotivoCambia,
                onReintentar = viewModel::cargarEmpresas,
                onSiguiente = viewModel::irADetalles,
                modifier = Modifier.fillMaxHeight()
            )

            PasoFormulario.DETALLES -> PasoDetalles(
                acompanante = viewModel.acompanante,
                numeroVisitantes = viewModel.numeroVisitantes,
                puedeContinuar = viewModel.puedeContinuarDetalles,
                onAcompananteCambia = viewModel::onAcompananteCambia,
                onNumeroVisitantesCambia = viewModel::onNumeroVisitantesCambia,
                onVolver = { viewModel.irAPaso(PasoFormulario.EMPRESA) },
                onSiguiente = viewModel::irAVisitantes,
                modifier = Modifier.fillMaxHeight()
            )

            PasoFormulario.VISITANTES -> PasoVisitantes(
                nombres = viewModel.nombres,
                firmas = viewModel.firmas,
                puedeEnviar = viewModel.puedeEnviar,
                onNombreCambia = viewModel::onNombreCambia,
                onFirmaCambia = viewModel::onFirmaCambia,
                onVolver = { viewModel.irAPaso(PasoFormulario.DETALLES) },
                onEnviar = { mostrarPrivacidad = true },
                modifier = Modifier.fillMaxHeight()
            )
        }
    }

    if (mostrarPrivacidad) {
        DialogoPrivacidad(
            onCancelar = { mostrarPrivacidad = false },
            onAceptar = {
                mostrarPrivacidad = false
                viewModel.enviar(
                    onEnviada = { onAviso("¡Gracias! Tu visita se ha registrado correctamente.") },
                    onError = { onAviso("No hemos podido registrar la visita. Por favor, avisa en recepción.") }
                )
            }
        )
    }
}