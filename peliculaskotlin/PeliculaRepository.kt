package com.example.peliculaskotlin

class PeliculaRepository(private val dao: PeliculaDao) {

    // --- LÓGICA LOCAL (ROOM - Unidad 12) ---
    suspend fun obtenerPeliculasLocales() = dao.getAll()
    suspend fun insertarLocal(pelicula: Pelicula) = dao.insert(pelicula)
    suspend fun eliminarLocal(pelicula: Pelicula) = dao.delete(pelicula)
    suspend fun actualizarFotoLocal(id: Int, uri: String) = dao.updateFoto(id, uri)

    // --- LÓGICA REMOTA (RETROFIT - Unidad 13) ---
    // Esta función conecta con la API de TVMaze
    suspend fun buscarPeliculasRemotas(query: String): List<MovieRemote>? {
        val respuesta = RetrofitClient.instance.buscarPeliculas(query)

        return if (respuesta.isSuccessful) {
            // Si la web responde bien, extraemos las películas de los "envoltorios"
            respuesta.body()?.map { it.movie }
        } else {
            null // Si hay error (ej: no hay internet), devolvemos nulo
        }
    }
}