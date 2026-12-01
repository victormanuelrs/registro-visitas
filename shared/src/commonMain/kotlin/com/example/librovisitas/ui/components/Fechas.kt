package com.example.librovisitas.domain

private val meses = listOf(
    "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
    "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
)

// "2026-04-24" → "24 de abril de 2026"
fun formatearFecha(fecha: String): String {
    val partes = fecha.split("-")
    if (partes.size != 3) return fecha

    val anio = partes[0]
    val numeroMes = partes[1].toIntOrNull() ?: return fecha
    val dia = partes[2].toIntOrNull() ?: return fecha

    val mes = meses.getOrNull(numeroMes - 1) ?: return fecha

    return "$mes $dia de $anio"
}