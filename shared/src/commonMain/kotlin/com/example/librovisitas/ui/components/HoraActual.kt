package com.example.librovisitas.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.librovisitas.domain.horaActual
import kotlinx.coroutines.delay

@Composable
fun rememberHoraActual(): String {
    var hora by remember { mutableStateOf(horaActual()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1_000)
            hora = horaActual()
        }
    }

    return hora
}