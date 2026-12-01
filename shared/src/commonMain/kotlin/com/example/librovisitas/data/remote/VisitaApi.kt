package com.example.librovisitas.data.remote

import com.example.librovisitas.data.remote.dto.CrearEmpresaRequest
import com.example.librovisitas.data.remote.dto.CrearVisitaRequest
import com.example.librovisitas.data.remote.dto.EmpresasAbiertasDto
import com.example.librovisitas.data.remote.dto.EmpresasActivasDto
import com.example.librovisitas.data.remote.dto.EntradaVisitaRequest
import com.example.librovisitas.data.remote.dto.FechasVisitaDto
import com.example.librovisitas.data.remote.dto.SalidaVisitaRequest
import com.example.librovisitas.domain.model.Empresa
import com.example.librovisitas.domain.model.Visita
import com.example.librovisitas.domain.model.Visitante
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType

object VisitaApi {

    // La API responde 404 cuando no hay resultados: lo tratamos como lista vacía
    private suspend fun <T> vacioSi404(peticion: suspend () -> List<T>): List<T> =
        try {
            peticion()
        } catch (e: ClientRequestException) {
            if (e.response.status == HttpStatusCode.NotFound) emptyList() else throw e
        }

    // ───────────── CITA PREVIA ─────────────

    // GET /empresas/visitas/abiertas
    suspend fun obtenerEmpresasAbiertas(): List<String> = vacioSi404 {
        clienteHttp
            .get("empresas/visitas/abiertas")
            .body<EmpresasAbiertasDto>()
            .empresas
    }

    // GET /empresas/visitas/abiertas?empresa=…
    suspend fun obtenerFechasAbiertas(empresa: String): List<String> = vacioSi404 {
        clienteHttp
            .get("empresas/visitas/abiertas") {
                parameter("empresa", empresa)
            }
            .body<FechasVisitaDto>()
            .fechaVisita
    }

    // GET /empresas/visitas/abiertas?empresa=…&fecha_visita=…
    suspend fun obtenerVisitaAbierta(empresa: String, fecha: String): Visita {
        return clienteHttp
            .get("empresas/visitas/abiertas") {
                parameter("empresa", empresa)
                parameter("fecha_visita", fecha)
            }
            .body<Visita>()
    }

    // PATCH /visitas/{id} con hora de entrada, nº de visitantes y acompañante
    suspend fun registrarEntrada(idVisita: Int, datos: EntradaVisitaRequest) {
        clienteHttp.patch("visitas/$idVisita") {
            contentType(ContentType.Application.Json)
            setBody(datos)
        }
    }

    // POST /visitas/{id}/visitantes
    suspend fun crearVisitantes(idVisita: Int, visitantes: List<Visitante>) {
        clienteHttp.post("visitas/$idVisita/visitantes") {
            contentType(ContentType.Application.Json)
            setBody(visitantes)
        }
    }

    // ───────────── SIN CITA PREVIA ─────────────

    // GET /empresas (la respuesta ya es la lista: sin caja)
    suspend fun obtenerEmpresas(): List<Empresa> = vacioSi404 {
        clienteHttp
            .get("empresas")
            .body<List<Empresa>>()
    }

    // POST /empresas
    suspend fun crearEmpresa(nombre: String): Int {
        return clienteHttp
            .post("empresas") {
                contentType(ContentType.Application.Json)
                setBody(CrearEmpresaRequest(nombre = nombre))
            }
            .body<Int>()
    }

    // POST /visitas → devuelve el id de la visita creada
    suspend fun crearVisita(datos: CrearVisitaRequest): Int {
        return clienteHttp
            .post("visitas") {
                contentType(ContentType.Application.Json)
                setBody(datos)
            }
            .body<Int>()
    }

    // ───────────── CERRAR VISITA ─────────────

    // GET /empresas/visitas/cerrar
    suspend fun obtenerEmpresasConVisitasActivas(): List<Empresa> = vacioSi404 {
        clienteHttp
            .get("empresas/visitas/cerrar")
            .body<EmpresasActivasDto>()
            .empresas
    }

    // GET /visitas/empresa/{id}
    suspend fun obtenerVisitasDeEmpresa(idEmpresa: Int): List<Visita> = vacioSi404 {
        clienteHttp
            .get("visitas/empresa/$idEmpresa")
            .body<List<Visita>>()
    }

    // PATCH /visitas/{id} con la hora de salida
    suspend fun registrarSalida(idVisita: Int, datos: SalidaVisitaRequest) {
        clienteHttp.patch("visitas/$idVisita") {
            contentType(ContentType.Application.Json)
            setBody(datos)
        }
    }
}