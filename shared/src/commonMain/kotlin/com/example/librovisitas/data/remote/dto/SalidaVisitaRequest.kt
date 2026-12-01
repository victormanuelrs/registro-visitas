package com.example.librovisitas.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SalidaVisitaRequest(
    @SerialName("hora_salida") val horaSalida: String
)