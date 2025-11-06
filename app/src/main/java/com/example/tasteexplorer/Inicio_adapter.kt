    import android.content.ContentValues.TAG
    import android.content.Context
    import android.util.Log
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import android.widget.CheckBox
    import android.widget.ImageView
    import android.widget.TextView
    import androidx.recyclerview.widget.RecyclerView
    import com.bumptech.glide.Glide
    import com.example.tasteexplorer.R
    import com.example.tasteexplorer.Recomendacion
    import java.text.Normalizer
    import com.google.firebase.firestore.FirebaseFirestore


    class Inicio_adapter(private val recomendacionesList: List<Recomendacion>, private val onItemClick: (Recomendacion) -> Unit) :
        RecyclerView.Adapter<Inicio_adapter.ViewHolder>() {
        private val recomendacionesMutableList = mutableListOf<Recomendacion>()

        init {
            recomendacionesMutableList.addAll(recomendacionesList)
        }

        inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val imageView: ImageView = itemView.findViewById(R.id.imageView4)
            val nombreRecetaTextView: TextView = itemView.findViewById(R.id.textView4)
            val dificultadRecetaTextView: TextView = itemView.findViewById(R.id.textView5)
            val verRecetaTextView: TextView = itemView.findViewById(R.id.verReceta)
            val tiempoReceta:TextView = itemView.findViewById(R.id.tiemporeceta2)

            val context = itemView.context // Obtener el contexto desde la vista
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.recomendaciones_layout, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val recomendacion = recomendacionesMutableList[position] // Cambio aquí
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

        fun filterItems(query: String) {
            // Normalizar la cadena de búsqueda
            val normalizedQuery = normalizeString(query)

            val filteredList = mutableListOf<Recomendacion>()
            recomendacionesList.forEach { recomendacion ->
                // Normalizar el campo de ingredientes
                val normalizedIngredientes = normalizeString(recomendacion.ingredientes)
                if (normalizedIngredientes.contains(normalizedQuery)) {
                    filteredList.add(recomendacion)
                }
            }
            // Limpiar la lista original y agregar los elementos filtrados
            recomendacionesMutableList.clear()
            recomendacionesMutableList.addAll(filteredList)
            // Notificar al adaptador usando la lista filtrada
            notifyDataSetChanged()
        }

        private fun normalizeString(input: String): String {
            return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replace("[^\\p{ASCII}]".toRegex(), "")
                .toLowerCase()
        }


        override fun getItemCount(): Int {
            return recomendacionesMutableList.size
        }
    }
