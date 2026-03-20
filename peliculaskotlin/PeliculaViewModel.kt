package com.example.peliculaskotlin

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class PeliculaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PeliculaRepository

    // Lista local (Room)
    private val _peliculas = MutableLiveData<List<Pelicula>>()
    val peliculas: LiveData<List<Pelicula>> = _peliculas

    // Lista remota (Retrofit)
    private val _resultadosBusqueda = MutableLiveData<List<Pelicula>>()
    val resultadosBusqueda: LiveData<List<Pelicula>> = _resultadosBusqueda

    init {
        val dao = AppDatabase.getDatabase(application).peliculaDao()
        repository = PeliculaRepository(dao)
        cargarPeliculas()
    }

    // Carga desde Room (Local)
    fun cargarPeliculas() {
        viewModelScope.launch {
            _peliculas.postValue(repository.obtenerPeliculasLocales())
        }
    }

    // Búsqueda en TVMaze (Remoto)
    fun buscarPeliculas(query: String) {
        viewModelScope.launch {
            val remotas = repository.buscarPeliculasRemotas(query)

            // "Mapeamos" de MovieRemote a Pelicula para que el Adapter no dé error
            val listaConvertida = remotas?.map { remote ->
                Pelicula(
                    id = remote.id,
                    titulo = remote.title,
                    descripcion = remote.overview ?: "Sin descripción",
                    foto = R.drawable.ic_launcher_background, // Placeholder
                    duracion = 0,
                    anio = 0,
                    pais = "Desconocido",
                    uriFoto = remote.image?.urlMedium // Aquí guardamos la URL de internet
                )
            }
            _resultadosBusqueda.postValue(listaConvertida ?: emptyList())
        }
    }

    // Otros métodos de la Unidad 12 (Eliminar, Foto, etc.) se mantienen igual...
    fun eliminarPelicula(peli: Pelicula) {
        viewModelScope.launch {
            repository.eliminarLocal(peli)
            cargarPeliculas()
        }
    }

    fun actualizarFoto(id: Int, uri: String) {
        viewModelScope.launch {
            repository.actualizarFotoLocal(id, uri)
            cargarPeliculas()
        }
    }
}