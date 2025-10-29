package com.example.app_biblioteca

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LivroAdapter(private val listaLivros: List<Livro>) :
    RecyclerView.Adapter<LivroAdapter.LivroViewHolder>() {

    class LivroViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageLivro: ImageView = itemView.findViewById(R.id.image_view_livro)
        val textTitulo: TextView = itemView.findViewById(R.id.text_view_titulo)
        val textAutor: TextView = itemView.findViewById(R.id.text_view_autor)
        val textDisponibilidade: TextView = itemView.findViewById(R.id.text_view_disponibilidade)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivroViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.livro_item, parent, false)
        return LivroViewHolder(view)
    }

    override fun onBindViewHolder(holder: LivroViewHolder, position: Int) {
        val livro = listaLivros[position]
        holder.imageLivro.setImageResource(livro.imagemResId)
        holder.textTitulo.text = livro.titulo
        holder.textAutor.text = "Autor: ${livro.autor}"
        holder.textDisponibilidade.text = livro.disponibilidade

        if (livro.disponibilidade == "Indisponível") {
            holder.textDisponibilidade.setTextColor(holder.itemView.context.getColor(android.R.color.holo_red_dark))
        } else {
            holder.textDisponibilidade.setTextColor(holder.itemView.context.getColor(android.R.color.holo_green_dark))
        }
    }

    override fun getItemCount(): Int = listaLivros.size
}
