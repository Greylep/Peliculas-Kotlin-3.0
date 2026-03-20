package com.example.peliculaskotlin

import androidx.room.*

@Dao
interface PeliculaDao {
    // Nombre para obtener la lista
    @Query("SELECT * FROM peliculas")
    suspend fun getAll(): List<Pelicula>

    // Nombre para insertar
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pelicula: Pelicula)

    // Nombre para eliminar
    @Delete
    suspend fun delete(pelicula: Pelicula)

    // Nombre para actualizar la foto
    @Query("UPDATE peliculas SET uriFoto = :uri WHERE id = :idPeli")
    suspend fun updateFoto(idPeli: Int, uri: String)
}