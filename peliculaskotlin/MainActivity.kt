package com.example.peliculaskotlin

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.peliculaskotlin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: PeliculaViewModel by viewModels()
    private lateinit var adapter: PeliculaAdapter
    private var peliculaSeleccionada: Pelicula? = null

    companion object {
        const val EXTRA_PELICULA = "pelicula_obj"
        private const val MENU_ELIMINAR = 1
        private const val MENU_DETALLE = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecyclerView()

        // OBSERVADOR 1: Datos de Room (Locales)
        viewModel.peliculas.observe(this) { lista ->
            adapter.recargarLista(lista)
        }

        // OBSERVADOR 2: Datos de Retrofit (Internet)
        viewModel.resultadosBusqueda.observe(this) { listaRemota ->
            if (listaRemota.isNotEmpty()) {
                adapter.recargarLista(listaRemota)
            }
        }
    }

    private fun configurarRecyclerView() {
        adapter = PeliculaAdapter(mutableListOf(), { peli ->
            // Al pulsar, abrimos el mapa (Paso de la Unidad 12)
            val intent = Intent(this, MapsActivity::class.java).apply {
                putExtra("PELICULA_ID", peli.id)
                putExtra("PELICULA_TITULO", peli.titulo)
            }
            startActivity(intent)
        }, { peli, _ ->
            peliculaSeleccionada = peli
            false // Permitimos que aparezca el menú contextual
        })
        binding.rvPeliculas.layoutManager = LinearLayoutManager(this)
        binding.rvPeliculas.adapter = adapter
        registerForContextMenu(binding.rvPeliculas)
    }

    // BUSCADOR EN LA APP BAR (Unidad 13)
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)

        val searchItem = menu.findItem(R.id.action_search)
        val searchView = searchItem.actionView as SearchView

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    viewModel.buscarPeliculas(query) // Buscamos en la API
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    viewModel.cargarPeliculas() // Si borramos, volvemos a la DB local
                }
                return true
            }
        })
        return true
    }

    // MENÚ CONTEXTUAL (Para borrar o ver detalle)
    override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menu?.add(Menu.NONE, MENU_ELIMINAR, 1, "Eliminar de favoritos")
        menu?.add(Menu.NONE, MENU_DETALLE, 2, "Ver detalle completo")
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            MENU_ELIMINAR -> {
                peliculaSeleccionada?.let { viewModel.eliminarPelicula(it) }
                true
            }
            MENU_DETALLE -> {
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra(EXTRA_PELICULA, peliculaSeleccionada)
                }
                startActivity(intent)
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.cargarPeliculas()
    }
}