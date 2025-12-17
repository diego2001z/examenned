package com.example.examen2devappmov

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examen2devappmov.databinding.ItemLibroBinding

class LibroAdapter(
    private val listaLibros: List<Libro>,
    private val alHacerClick: (Libro) -> Unit
) : RecyclerView.Adapter<LibroAdapter.LibroViewHolder>() {

    var tituloDestacado: String? = null

    inner class LibroViewHolder(val binding: ItemLibroBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LibroViewHolder {
        val binding = ItemLibroBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LibroViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LibroViewHolder, position: Int) {
        val libro = listaLibros[position]
        holder.binding.libro = libro
        holder.binding.esDestacado = libro.titulo == tituloDestacado
        holder.binding.executePendingBindings()

        holder.itemView.setOnClickListener {
            alHacerClick(libro)
        }
    }

    override fun getItemCount() = listaLibros.size
}