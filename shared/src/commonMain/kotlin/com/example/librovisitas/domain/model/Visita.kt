package com.example.librovisitas.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Visita(
    @SerialName("id_visita") val id: Int,
    @SerialName("fecha_visita") val fechaVisita: String,
    val motivo: String? = null,
    @SerialName("hora_entrada") val horaEntrada: String? = null,
    @SerialName("hora_salida") val horaSalida: String? = null,
    @SerialName("numero_visitantes") val numeroVisitantes: Int? = null,
    @SerialName("acompañante") val acompanante: String? = null
)