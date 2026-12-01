package com.example.librovisitas.ui.visita

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.librovisitas.domain.model.Visitante
import kotlinx.coroutines.launch

typealias Firma = List<List<Offset>>

abstract class FormularioVisitaViewModel : ViewModel() {

    var paso by mutableStateOf(PasoFormulario.EMPRESA)
        protected set
    var acompanante by mutableStateOf("")
        private set
    var numeroVisitantes by mutableStateOf(1)
        private set
    var nombres by mutableStateOf(listOf(""))
        private set
    var firmas by mutableStateOf(listOf<Firma>(emptyList()))
        private set
    var enviando by mutableStateOf(false)
        private set

    val puedeContinuarDetalles: Boolean
        get() = acompanante.isNotBlank()

    val puedeEnviar: Boolean
        get() = nombres.all { it.isNotBlank() } && firmas.all { it.isNotEmpty() } && !enviando

    fun onAcompananteCambia(texto: String) {
        acompanante = texto
    }

    fun onNumeroVisitantesCambia(numero: Int) {
        numeroVisitantes = numero
        nombres = List(numero) { i -> nombres.getOrElse(i) { "" } }
        firmas = List(numero) { i -> firmas.getOrElse(i) { emptyList() } }
    }

    fun onNombreCambia(indice: Int, nombre: String) {
        val copia = nombres.toMutableList()
        copia[indice] = nombre
        nombres = copia
    }

    fun onFirmaCambia(indice: Int, firma: Firma) {
        val copia = firmas.toMutableList()
        copia[indice] = firma
        firmas = copia
    }

    fun irAPaso(nuevo: PasoFormulario) {
        paso = nuevo
    }

    fun irAVisitantes() {
        if (puedeContinuarDetalles) paso = PasoFormulario.VISITANTES
    }

    open fun reiniciar() {
        paso = PasoFormulario.EMPRESA
        acompanante = ""
        numeroVisitantes = 1
        nombres = listOf("")
        firmas = listOf(emptyList())
    }

    protected fun visitantesParaEnviar(): List<Visitante> =
        nombres.zip(firmas) { nombre, firma ->
            Visitante(
                nombre = nombre.trim(),
                firma = firmaADataUrl(firma),
                aceptaPolitica = true
            )
        }

    protected abstract suspend fun registrarEnApi()

    fun enviar(onEnviada: () -> Unit, onError: () -> Unit) {
        viewModelScope.launch {
            enviando = true
            try {
                registrarEnApi()
                reiniciar()
                onEnviada()
            } catch (e: Exception) {
                println("ERROR enviar: $e")
                onError()
            } finally {
                enviando = false
            }
        }
    }
}