package com.example.librovisitas.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EntradaVisitaRequest(
    @SerialName("hora_entrada") val horaEntrada: String,
    @SerialName("numero_visitantes") val numeroVisitantes: Int,
    @SerialName("acompañante") val acompanante: String
)