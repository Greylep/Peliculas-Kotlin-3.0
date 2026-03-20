package com.example.peliculaskotlin

object PeliculaContract {
    // Incrementamos la versión porque vamos a añadir tablas nuevas
    const val DATABASE_NAME = "peliculas.db"
    const val DATABASE_VERSION = 3

    // Esquema para la tabla películas
    object Peliculas {
        const val TABLE_NAME = "peliculas"
        const val COLUMN_ID = "id"
        const val COLUMN_TITULO = "titulo"
        const val COLUMN_DESCRIPCION = "descripcion"
        const val COLUMN_FOTO = "foto"
        const val COLUMN_DURACION = "duracion"
        const val COLUMN_ANIO = "anio"
        const val COLUMN_PAIS = "pais"
        const val COLUMN_URI_FOTO = "uri_foto"
    }

    // Esquema para la tabla cines
    object Cines {
        const val TABLE_NAME = "cines"
        const val COLUMN_ID = "id"
        const val COLUMN_NOMBRE = "nombre"
        const val COLUMN_CIUDAD = "ciudad"
        const val COLUMN_LATITUD = "latitud"
        const val COLUMN_LONGITUD = "longitud"
    }

    // Esquema para la tabla de relación de que peli hay en cada cine
    object Proyecciones {
        const val TABLE_NAME = "proyecciones"
        const val COLUMN_ID_PELICULA = "id_pelicula"
        const val COLUMN_ID_CINE = "id_cine"
    }
}