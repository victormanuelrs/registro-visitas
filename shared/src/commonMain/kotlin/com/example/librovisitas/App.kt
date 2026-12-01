package com.example.librovisitas

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.librovisitas.ui.theme.LibroVisitasTheme
import com.example.librovisitas.ui.visita.PantallaFichaVisita

@Composable
@Preview
fun App() {
    LibroVisitasTheme {
        PantallaFichaVisita()
    }
}