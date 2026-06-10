package com.example.contactosapp.model

/**
 * Modelo de datos que representa un contacto.
 * fotoRes: ID de recurso drawable para el avatar del contacto.
 */
data class Contacto(
    val nombre: String,
    val telefono: String,
    val fotoRes: Int
)
