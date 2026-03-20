package com.example.peliculaskotlin
import java.io.Serializable
data class Cine (
    val id: Int,
    val nombre: String,
    val ciudad: String,
    val latitud: Double,
    val longitud: Double,
) : Serializable