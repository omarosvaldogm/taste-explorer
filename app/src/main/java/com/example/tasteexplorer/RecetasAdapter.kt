import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tasteexplorer.R
import com.example.tasteexplorer.Recetas
import com.example.tasteexplorer.Recomendacion

class RecetasAdapter(private val recomendacionesList: List<Recomendacion>, private val onItemClick: (Recomendacion) -> Unit) :
    RecyclerView.Adapter<RecetasAdapter.ViewHolder>() {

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
        val recomendacion = recomendacionesList[position]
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

    override fun getItemCount(): Int {
        return recomendacionesList.size
    }
}
