package com.example.librovisitas.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FechasVisitaDto(
    @SerialName("fechas_visita") val fechaVisita: List<String>
)