package com.example.librovisitas.ui.visita

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.librovisitas.data.remote.VisitaApi
import com.example.librovisitas.data.remote.dto.EntradaVisitaRequest
import com.example.librovisitas.domain.horaActual
import com.example.librovisitas.domain.model.Visita
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class ConCitaViewModel : FormularioVisitaViewModel() {

    var estadoEmpresas by mutableStateOf<EstadoCarga<List<String>>>(EstadoCarga.Cargando)
        private set
    var empresa by mutableStateOf<String?>(null)
        private set
    var fechas by mutableStateOf<List<String>>(emptyList())
        private set
    var fecha by mutableStateOf<String?>(null)
        private set
    var visita by mutableStateOf<Visita?>(null)
        private set

    private var trabajoFechas: Job? = null
    private var trabajoVisita: Job? = null

    init {
        cargarEmpresas()
    }

    fun cargarEmpresas() {
        val anteriores = (estadoEmpresas as? EstadoCarga.Cargado)?.datos

        viewModelScope.launch {
            if (anteriores == null) estadoEmpresas = EstadoCarga.Cargando

            estadoEmpresas = try {
                EstadoCarga.Cargado(conReintentos { VisitaApi.obtenerEmpresasAbiertas() })
            } catch (e: Exception) {
                if (anteriores != null) EstadoCarga.Cargado(anteriores) else EstadoCarga.Error
            }
        }
    }

    fun onEmpresaSeleccionada(nombre: String) {
        empresa = nombre
        fechas = emptyList()
        fecha = null
        visita = null

        trabajoVisita?.cancel()
        trabajoFechas?.cancel()
        trabajoFechas = viewModelScope.launch {
            fechas = try {
                conReintentos { VisitaApi.obtenerFechasAbiertas(nombre) }
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    fun onFechaSeleccionada(nueva: String) {
        val nombre = empresa ?: return
        fecha = nueva
        visita = null

        trabajoVisita?.cancel()
        trabajoVisita = viewModelScope.launch {
            visita = try {
                conReintentos { VisitaApi.obtenerVisitaAbierta(nombre, nueva) }
            } catch (e: Exception) {
                null
            }
        }
    }

    fun irADetalles() {
        if (visita != null) irAPaso(PasoFormulario.DETALLES)
    }

    override fun reiniciar() {
        super.reiniciar()
        trabajoFechas?.cancel()
        trabajoVisita?.cancel()
        empresa = null
        fechas = emptyList()
        fecha = null
        visita = null
        cargarEmpresas()
    }

    override suspend fun registrarEnApi() {
        val actual = visita ?: error("No hay visita seleccionada")

        VisitaApi.crearVisitantes(actual.id, visitantesParaEnviar())
        VisitaApi.registrarEntrada(
            actual.id,
            EntradaVisitaRequest(
                horaEntrada = horaActual(),
                numeroVisitantes = numeroVisitantes,
                acompanante = acompanante.trim()
            )
        )
    }
}