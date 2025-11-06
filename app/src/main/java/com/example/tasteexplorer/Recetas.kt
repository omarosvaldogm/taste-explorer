package com.example.tasteexplorer

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore

class Recetas : AppCompatActivity() {
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receta2)

        // Inicializar Firestore
        db = FirebaseFirestore.getInstance()

        // Obtener los datos de la receta del Intent
        val recomendacion = intent.getSerializableExtra("recomendacion") as Recomendacion

        // Referenciar los TextView y el ImageView en tu diseño
        val nameRecetaTextView = findViewById<TextView>(R.id.name_receta)
        val nameCategoriaTextView = findViewById<TextView>(R.id.name_categoria)
        val nameDificultadTextView = findViewById<TextView>(R.id.name_dificultad)
        val tiempoElabTextView = findViewById<TextView>(R.id.tiempo_elab)
        val listIngredientesTextView = findViewById<TextView>(R.id.list_ingredientes)
        val elaboracionTextView = findViewById<TextView>(R.id.elaboracion)
        val imgRecetaImageView = findViewById<ImageView>(R.id.img_receta)

        // Establecer los datos de la receta en los TextView
        nameRecetaTextView.text = recomendacion.nombre
        tiempoElabTextView.text = "Tiempo aproximado: ${recomendacion.duracion} minutos"
        listIngredientesTextView.text = recomendacion.ingredientes.replace(",", "\n")
        elaboracionTextView.text = recomendacion.procedimiento.replace(",", "\n")

        // Cargar la imagen en el ImageView utilizando Glide
        Glide.with(this)
            .load(recomendacion.imagen)
            .into(imgRecetaImageView)

        // Obtener el nombre de la categoría
        obtenerNombreCategoria(recomendacion.id_categoria) { nombreCategoria ->
            nameCategoriaTextView.text = nombreCategoria
        }

        // Obtener el nombre de la dificultad
        obtenerNombreDificultad(recomendacion.id_dificultad) { nombreDificultad ->
            nameDificultadTextView.text = nombreDificultad
        }
    }
    // Función para obtener el nombre de la categoría
    private fun obtenerNombreCategoria(idCategoria: String, callback: (String) -> Unit) {
        db.collection("categoria").document(idCategoria)
            .get()
            .addOnSuccessListener { document ->
                val nombreCategoria = document.getString("nombre") ?: ""
                callback(nombreCategoria)
            }
            .addOnFailureListener { exception ->
                // Manejar errores
                callback("")
            }
    }

    // Función para obtener el nombre de la dificultad
    private fun obtenerNombreDificultad(idDificultad: String, callback: (String) -> Unit) {
        db.collection("dificultades").document(idDificultad)
            .get()
            .addOnSuccessListener { document ->
                val nombreDificultad = document.getString("nombre") ?: ""
                callback(nombreDificultad)
            }
            .addOnFailureListener { exception ->
                // Manejar errores
                callback("")
            }
    }

    override fun onStart() {
        super.onStart()
        Log.d("receta", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("receta", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("receta", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("receta", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("receta", "onDestroy")
    }

}