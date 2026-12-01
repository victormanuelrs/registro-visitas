package com.example.librovisitas.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Visitante(
    val nombre: String,
    val firma: String,
    @SerialName("acepta_politica") val aceptaPolitica: Boolean
)

