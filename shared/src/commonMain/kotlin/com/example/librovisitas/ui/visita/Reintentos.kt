package com.example.librovisitas.ui.visita

import kotlinx.coroutines.delay

// Reintenta en silencio: 3 intentos, esperando 1 s y 2 s entre ellos
suspend fun <T> conReintentos(intentos: Int = 3, peticion: suspend () -> T): T {
    repeat(intentos - 1) { i ->
        try {
            return peticion()
        } catch (e: Exception) {
            delay(1000L * (i + 1))
        }
    }
    return peticion()
}