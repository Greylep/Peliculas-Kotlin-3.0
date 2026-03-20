package com.example.peliculaskotlin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
// Cambiamos el import al nombre correcto generado por tu XML
import com.example.peliculaskotlin.databinding.ItemPeliculaBinding

class PeliculaAdapter(
    private var lista: MutableList<Pelicula>,
    private val onClick: (Pelicula) -> Unit,
    private val onLongClick: (Pelicula, Int) -> Boolean
) : RecyclerView.Adapter<PeliculaAdapter.ViewHolder>() {

    // Usamos ItemPeliculaBinding
    inner class ViewHolder(val binding: ItemPeliculaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Inflamos usando ItemPeliculaBinding
        val binding = ItemPeliculaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val peli = lista[position]

        with(holder.binding) {
            tvTitulo.text = peli.titulo

            // Nota: Tu item_pelicula.xml NO tiene tvDescripcion actualmente
            // tvDescripcion.text = peli.descripcion

            if (!peli.uriFoto.isNullOrEmpty()) {
                Glide.with(ivFoto.context)
                    .load(peli.uriFoto)
                    .placeholder(R.drawable.la_vida_es_bella)
                    .into(ivFoto)
            } else {
                ivFoto.setImageResource(peli.foto)
            }

            root.setOnClickListener { onClick(peli) }
            root.setOnLongClickListener { onLongClick(peli, position) }
        }
    }

    override fun getItemCount() = lista.size

    fun recargarLista(nuevaLista: List<Pelicula>) {
        lista.clear()
        lista.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}