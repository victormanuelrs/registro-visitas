package com.example.librovisitas.ui.visita

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.librovisitas.data.remote.VisitaApi
import com.example.librovisitas.data.remote.dto.CrearVisitaRequest
import com.example.librovisitas.data.remote.dto.EntradaVisitaRequest
import com.example.librovisitas.domain.fechaHoy
import com.example.librovisitas.domain.horaActual
import com.example.librovisitas.domain.model.Empresa
import kotlinx.coroutines.launch

class SinCitaViewModel : FormularioVisitaViewModel() {

    var estadoEmpresas by mutableStateOf<EstadoCarga<List<Empresa>>>(EstadoCarga.Cargando)
        private set
    var textoEmpresa by mutableStateOf("")
        private set
    var empresa by mutableStateOf<Empresa?>(null)
        private set
    var motivo by mutableStateOf("")
        private set
    var fecha by mutableStateOf(fechaHoy())
        private set

    val puedeContinuar: Boolean
        get() = empresa != null && motivo.isNotBlank()

    init {
        cargarEmpresas()
    }

    fun cargarEmpresas() {
        val anteriores = (estadoEmpresas as? EstadoCarga.Cargado)?.datos

        viewModelScope.launch {
            if (anteriores == null) estadoEmpresas = EstadoCarga.Cargando

            estadoEmpresas = try {
                EstadoCarga.Cargado(conReintentos { VisitaApi.obtenerEmpresas() })
            } catch (e: Exception) {
                if (anteriores != null) EstadoCarga.Cargado(anteriores) else EstadoCarga.Error
            }
        }
    }

    fun onTextoEmpresaCambia(texto: String) {
        textoEmpresa = texto
        empresa = buscarEmpresa(texto)
    }

    fun onEmpresaSeleccionada(nombre: String) {
        textoEmpresa = nombre
        empresa = buscarEmpresa(nombre)
    }

    fun onRegistrarEmpresa(nombre: String) {
        val limpio = nombre.trim()
        if (limpio.isEmpty()) return

        viewModelScope.launch {
            try {
                val id = VisitaApi.crearEmpresa(limpio)
                val nueva = Empresa(id = id, nombre = limpio)
                val lista = (estadoEmpresas as? EstadoCarga.Cargado)?.datos ?: emptyList()
                estadoEmpresas = EstadoCarga.Cargado(lista + nueva)
                textoEmpresa = nueva.nombre
                empresa = nueva
            } catch (e: Exception) {
            }
        }
    }

    fun onMotivoCambia(texto: String) {
        motivo = texto
    }

    fun irADetalles() {
        if (puedeContinuar) irAPaso(PasoFormulario.DETALLES)
    }

    override fun reiniciar() {
        super.reiniciar()
        textoEmpresa = ""
        empresa = null
        motivo = ""
        fecha = fechaHoy()
    }

    override suspend fun registrarEnApi() {
        val elegida = empresa ?: error("No hay empresa seleccionada")

        val idVisita = VisitaApi.crearVisita(
            CrearVisitaRequest(
                idEmpresa = elegida.id,
                motivo = motivo.trim(),
                observaciones = "",
                fechaVisita = fechaHoy(),
                numeroVisitantes = numeroVisitantes
            )
        )

        VisitaApi.registrarEntrada(
            idVisita,
            EntradaVisitaRequest(
                horaEntrada = horaActual(),
                numeroVisitantes = numeroVisitantes,
                acompanante = acompanante.trim()
            )
        )

        VisitaApi.crearVisitantes(idVisita, visitantesParaEnviar())
    }

    private fun buscarEmpresa(nombre: String): Empresa? {
        val lista = (estadoEmpresas as? EstadoCarga.Cargado)?.datos ?: return null
        return lista.find { it.nombre.equals(nombre.trim(), ignoreCase = true) }
    }
}