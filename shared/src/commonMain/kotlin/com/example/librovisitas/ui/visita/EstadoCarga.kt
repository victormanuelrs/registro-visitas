package com.example.librovisitas.ui.visita

sealed interface EstadoCarga<out T> {
    data object Cargando : EstadoCarga<Nothing>
    data class Cargado<T>(val datos: T) : EstadoCarga<T>
    data object Error : EstadoCarga<Nothing>
}