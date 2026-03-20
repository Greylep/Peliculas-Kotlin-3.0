package com.example.peliculaskotlin

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.peliculaskotlin.databinding.ActivityVisorFotoBinding

class VisorFotoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVisorFotoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVisorFotoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recibimos la película
        val pelicula = intent.getSerializableExtra(MainActivity.EXTRA_PELICULA) as? Pelicula

        // Si la película tiene una URI (foto hecha), la cargamos con Glide
        if (pelicula != null && !pelicula.uriFoto.isNullOrEmpty()) {
            Glide.with(this)
                .load(Uri.parse(pelicula.uriFoto))
                .into(binding.ivFotoGrande)
        } else {
            Toast.makeText(this, "No hay foto para mostrar", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}