package com.example.librovisitas.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Cuerpo de POST /visitas (lo mismo que manda tu web)
@Serializable
data class CrearVisitaRequest(
    @SerialName("id_empresa") val idEmpresa: Int,
    @SerialName("motivo_visita") val motivo: String,
    val observaciones: String,
    @SerialName("fecha_visita") val fechaVisita: String,
    @SerialName("numero_visitantes") val numeroVisitantes: Int
)