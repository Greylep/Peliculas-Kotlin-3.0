package com.example.peliculaskotlin

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "peliculas") // Nombre de la tabla en Room
data class Pelicula(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // ID automático
    val titulo: String,
    val descripcion: String,
    val foto: Int,
    val duracion: Int,
    val anio: Int,
    val pais: String,
    var uriFoto: String? = null
) : Serializable