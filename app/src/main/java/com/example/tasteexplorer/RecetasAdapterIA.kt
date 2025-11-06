package com.example.tasteexplorer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class RecetasAdapterIA(
    private val recetasList: List<RecomendacionIA>,
    private val onItemClick: (RecomendacionIA) -> Unit
) : RecyclerView.Adapter<RecetasAdapterIA.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageView4)
        val nombreRecetaTextView: TextView = itemView.findViewById(R.id.textView4)
        val dificultadRecetaTextView: TextView = itemView.findViewById(R.id.textView5)
        val tiempoRecetaTextView: TextView = itemView.findViewById(R.id.tiemporeceta2)
        val verRecetaTextView: TextView = itemView.findViewById(R.id.verReceta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recomendaciones_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val receta = recetasList[position]

        holder.nombreRecetaTextView.text = receta.nombre
        holder.dificultadRecetaTextView.text = "Dificultad: ${receta.nombre_dificultad}"
        holder.tiempoRecetaTextView.text = "Duración: ${receta.duracion}"

        Glide.with(holder.itemView.context)
            .load(receta.imagen)
            .placeholder(R.drawable.placeholder)
            .error(R.drawable.placeholder)
            .into(holder.imageView)

        holder.verRecetaTextView.setOnClickListener {
            onItemClick(receta)
        }
    }

    override fun getItemCount(): Int = recetasList.size
}