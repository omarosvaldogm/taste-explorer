package com.example.tasteexplorer

import android.content.ContentValues.TAG
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore

class favoritos_adapter(private val favoritosList: List<Recomendacion>, private val onItemClick: (Recomendacion) -> Unit) :
    RecyclerView.Adapter<favoritos_adapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageView4)
        val nombreRecetaTextView: TextView = itemView.findViewById(R.id.textView4)
        val dificultadRecetaTextView: TextView = itemView.findViewById(R.id.textView5)
        val tiempoReceta:TextView = itemView.findViewById(R.id.tiemporeceta)
        val verRecetaTextView: TextView = itemView.findViewById(R.id.verReceta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.favoritos_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Log.d("favoritos_adapter", "onBindViewHolder called for position: $position")
        val recomendacion = favoritosList[position]
        // Establecer los valores de la receta en las vistas del elemento de la lista
        holder.nombreRecetaTextView.text = recomendacion.nombre
        holder.dificultadRecetaTextView.text = "Dificultad de la receta: ${recomendacion.nombre_dificultad}"
        holder.tiempoReceta.text ="Tiempo de elaboración: ${recomendacion.duracion} minutos"
        // Cargar la imagen utilizando Glide
        Glide.with(holder.itemView)
            .load(recomendacion.imagen)
            .into(holder.imageView)

        holder.verRecetaTextView.setOnClickListener {
            onItemClick(recomendacion)
        }

    }
    private fun eliminarReceta(recomendacion: Recomendacion) {
        val db = FirebaseFirestore.getInstance()
        db.collection("recetas").document(recomendacion.nombre)
            .delete()
            .addOnSuccessListener {
                Log.d(TAG, "Receta eliminada correctamente")
                // Aquí puedes agregar lógica adicional si es necesario, como actualizar la UI
            }
            .addOnFailureListener { e ->
                Log.e(TAG, "Error al eliminar la receta", e)
            }
    }

    override fun getItemCount(): Int {
        return favoritosList.size
    }
}
