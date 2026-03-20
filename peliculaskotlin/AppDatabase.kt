package com.example.peliculaskotlin

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Declaramos las entidades y la versión de la base de datos
@Database(entities = [Pelicula::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun peliculaDao(): PeliculaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // Patrón Singleton: evita que se abran varias conexiones a la vez
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "peliculas_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}