package com.example.peliculaskotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.example.peliculaskotlin.databinding.ActivityMapsBinding

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private lateinit var binding: ActivityMapsBinding
    private var idPelicula: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtenemos los datos básicos del Intent
        idPelicula = intent.getIntExtra("PELICULA_ID", -1)
        val titulo = intent.getStringExtra("PELICULA_TITULO") ?: "Mapa"
        this.title = "Cines: $titulo"

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // TEORÍA UD12: Para simplificar, cargamos los cines del Provider
        // En una app real, haríamos una consulta a Room aquí.
        val listaCines = PeliculaProvider.cargarCines()

        if (listaCines.isNotEmpty()) {
            for (cine in listaCines) {
                val posicion = LatLng(cine.latitud, cine.longitud)
                mMap.addMarker(MarkerOptions().position(posicion).title(cine.nombre))
            }
            // Centramos la cámara en el primer cine
            val primerCine = LatLng(listaCines[0].latitud, listaCines[0].longitud)
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(primerCine, 12f))
        }
    }
}