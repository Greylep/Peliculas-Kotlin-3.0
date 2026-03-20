package com.example.peliculaskotlin

import com.google.gson.annotations.SerializedName

/**
 * Representa cada resultado de búsqueda que devuelve TVMaze.
 */
data class SearchResult(
    @SerializedName("show") val movie: MovieRemote
)

/**
 * Representa la película o serie dentro del resultado.
 */
data class MovieRemote(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val title: String,
    @SerializedName("summary") val overview: String?,
    // ESTA ES LA PROPIEDAD QUE TE FALTA
    @SerializedName("image") val image: ImageRemote?
)

/**
 * Contenedor para las URLs de las imágenes.
 */
data class ImageRemote(
    @SerializedName("medium") val urlMedium: String?
)