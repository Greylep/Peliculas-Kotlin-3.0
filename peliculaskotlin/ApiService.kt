package com.example.peliculaskotlin

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
// IMPORTANTE: Este es el import que te faltaba
import com.google.gson.annotations.SerializedName

interface ApiService {
    // Buscamos series por texto. La respuesta es una lista de SearchResult
    @GET("search/shows")
    suspend fun buscarPeliculas(
        @Query("q") query: String
    ): Response<List<SearchResult>>
}
