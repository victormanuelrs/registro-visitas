package com.example.librovisitas.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private const val URL_BASE = "https://api-intra.rsramonsoler.com/"

// El cliente de toda la app: se crea una vez y se reutiliza (como tu export default axiosClient)
val clienteHttp = HttpClient {

    // baseURL: todas las peticiones empiezan por aquí
    defaultRequest {
        url(URL_BASE)
    }

    // Convertir JSON ↔ data class
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true  // ignora los campos del JSON que no estén en tus clases
        })
    }

    // timeout: si en 15 s no responde, se corta
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
    }

    // Si la API responde con error (404, 500…), lanza una excepción, como hace axios
    expectSuccess = true
}