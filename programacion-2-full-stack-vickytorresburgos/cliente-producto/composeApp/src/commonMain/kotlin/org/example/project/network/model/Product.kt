package org.example.project.network.model

import kotlinx.serialization.Serializable

@Serializable // la estructura del objeto se puede convertir en una cadena de texto
data class Product(
    val id: Long,
    val description: String,
    val price: Double
)