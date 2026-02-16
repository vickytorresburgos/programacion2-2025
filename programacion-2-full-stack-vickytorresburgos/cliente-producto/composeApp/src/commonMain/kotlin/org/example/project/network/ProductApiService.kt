package org.example.project.network

import io.ktor.client.call.body
import io.ktor.client.request.get
import org.example.project.network.model.Product


class ProductApiService(
    private val baseUrl: String = "http://10.0.2.2:8080"
) {
    private val httpClient = NetworkUtils.httpClient
    suspend fun getAllProducts(): List<Product> { // fuerza a una funcion asincronica a esperar un resultado
        return httpClient.get("$baseUrl/products").body()
    }
}