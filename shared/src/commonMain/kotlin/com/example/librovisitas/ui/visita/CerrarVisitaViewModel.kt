package com.example.librovisitas.ui.visita

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.librovisitas.data.remote.VisitaApi
import com.example.librovisitas.data.remote.dto.SalidaVisitaRequest
import com.example.librovisitas.domain.horaActual
import com.example.librovisitas.domain.model.Empresa
import com.example.librovisitas.domain.model.Visita
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class CerrarVisitaViewModel : ViewModel() {

    var estadoEmpresas by mutableStateOf<EstadoCarga<List<Empresa>>>(EstadoCarga.Cargando)
        private set
    var empresa by mutableStateOf<Empresa?>(null)
        private set
    var visitas by mutableStateOf<List<Visita>>(emptyList())
        private set
    var cargandoVisitas by mutableStateOf(false)
        private set
    var visita by mutableStateOf<Visita?>(null)
        private set
    var cerrando by mutableStateOf(false)
        private set

    val puedeCerrar: Boolean
        get() = visita != null && !cerrando

    private var trabajoVisitas: Job? = null

    fun abrir() {
        empresa = null
        visitas = emptyList()
        visita = null
        cerrando = false
        cargarEmpresas()
    }

    fun cargarEmpresas() {
        viewModelScope.launch {
            estadoEmpresas = EstadoCarga.Cargando
            estadoEmpresas = try {
                EstadoCarga.Cargado(conReintentos { VisitaApi.obtenerEmpresasConVisitasActivas() })
            } catch (e: Exception) {
                println("ERROR cerrar empresas: $e")
                EstadoCarga.Error
            }
        }
    }

    fun onEmpresaSeleccionada(nombre: String) {
        val lista = (estadoEmpresas as? EstadoCarga.Cargado)?.datos ?: return
        val elegida = lista.find { it.nombre == nombre } ?: return

        empresa = elegida
        visita = null
        visitas = emptyList()

        trabajoVisitas?.cancel()
        trabajoVisitas = viewModelScope.launch {
            cargandoVisitas = true
            visitas = try {
                conReintentos { VisitaApi.obtenerVisitasDeEmpresa(elegida.id) }
                    .filter { it.horaEntrada != null && it.horaSalida == null }
            } catch (e: Exception) {
                println("ERROR visitas: $e")
                emptyList()
            }
            cargandoVisitas = false
        }
    }

    fun onVisitaSeleccionada(idVisita: String) {
        visita = visitas.find { it.id.toString() == idVisita }
        println("Visita seleccionada: $visita")
    }

    fun cerrarVisita(onCerrada: () -> Unit) {
        val actual = visita ?: return
        viewModelScope.launch {
            cerrando = true
            try {
                VisitaApi.registrarSalida(actual.id, SalidaVisitaRequest(horaSalida = horaActual()))
                onCerrada()
            } catch (e: Exception) {
            } finally {
                cerrando = false
            }
        }
    }
}