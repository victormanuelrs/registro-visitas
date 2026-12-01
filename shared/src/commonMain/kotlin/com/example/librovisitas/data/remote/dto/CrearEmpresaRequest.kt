package com.example.librovisitas.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CrearEmpresaRequest(
    @SerialName("empresa") val nombre: String     // en Kotlin "nombre", en el JSON "empresa"
)