package com.example.librovisitas.ui.visita

import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

private val FormaTarjeta = RoundedCornerShape(34.dp)

@Composable
fun PantallaFichaVisita(
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    var modo by remember { mutableStateOf(ModoRegistro.CON_CITA) }
    var mostrarCerrarVisita by remember { mutableStateOf(false) }
    val avisos = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val conCitaViewModel = viewModel { ConCitaViewModel() }
    val sinCitaViewModel = viewModel { SinCitaViewModel() }

    fun avisar(mensaje: String) {
        scope.launch { avisos.showSnackbar(mensaje) }
    }

    Scaffold(
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(avisos) { datos ->
                Snackbar(
                    snackbarData = datos,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    shape = RoundedCornerShape(8.dp)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { focusManager.clearFocus() })
                }
                .padding(vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SelectorModo(
                    seleccionado = modo,
                    onSeleccionar = { elegido ->
                        if (elegido == ModoRegistro.CERRAR_VISITA) {
                            mostrarCerrarVisita = true
                        } else if (elegido != modo) {
                            when (modo) {
                                ModoRegistro.CON_CITA -> conCitaViewModel.reiniciar()
                                ModoRegistro.SIN_CITA -> sinCitaViewModel.reiniciar()
                                ModoRegistro.CERRAR_VISITA -> Unit
                            }
                            modo = elegido
                        }
                    }
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(22.dp),
                    modifier = Modifier
                        .height(560.dp)
                        .clip(FormaTarjeta)
                        .border(1.dp, MaterialTheme.colorScheme.outline, FormaTarjeta)
                        .padding(10.dp)
                ) {
                    PanelLateral()

                    Column(
                        modifier = Modifier
                            .width(420.dp)
                            .fillMaxHeight()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(36.dp)
                    ) {
                        Text(text = "Ficha de visita", fontWeight = FontWeight.Medium)

                        when (modo) {
                            ModoRegistro.CON_CITA -> FormularioConCita(
                                viewModel = conCitaViewModel,
                                onAviso = ::avisar,
                                modifier = Modifier.weight(1f)
                            )

                            ModoRegistro.SIN_CITA -> FormularioSinCita(
                                viewModel = sinCitaViewModel,
                                onAviso = ::avisar,
                                modifier = Modifier.weight(1f)
                            )

                            ModoRegistro.CERRAR_VISITA -> Unit
                        }
                    }
                }
            }
        }
    }

    if (mostrarCerrarVisita) {
        DialogoCerrarVisita(
            onCancelar = { mostrarCerrarVisita = false },
            onVisitaCerrada = {
                mostrarCerrarVisita = false
                avisar("Visita cerrada correctamente.")
            }
        )
    }
}