package com.example.librovisitas.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Empresa(
    @SerialName("id_empresa") val id: Int,
    @SerialName("empresa") val nombre: String
)
