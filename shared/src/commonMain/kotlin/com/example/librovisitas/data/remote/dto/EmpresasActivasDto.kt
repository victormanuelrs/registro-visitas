package com.example.librovisitas.data.remote.dto

import com.example.librovisitas.domain.model.Empresa
import kotlinx.serialization.Serializable

@Serializable
data class EmpresasActivasDto(
    val empresas: List<Empresa>
)