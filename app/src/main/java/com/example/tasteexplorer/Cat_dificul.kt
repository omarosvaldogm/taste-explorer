package com.example.tasteexplorer

import android.content.ContentValues.TAG
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore

class Cat_dificul : AppCompatActivity() {
    private lateinit var nombreEditText: EditText
    private lateinit var enviarButton: Button

    private val db = FirebaseFirestore.getInstance()
    private val dificultadesCollection = db.collection("dificultades")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cat_dificul)
        nombreEditText = findViewById(R.id.editTextText5)
        enviarButton = findViewById(R.id.button3)

        enviarButton.setOnClickListener {
            val nombre = nombreEditText.text.toString().trim()

            if (nombre.isNotEmpty()) {
                agregarDificultad(nombre)
            } else {
                // Manejar el caso en que el campo esté vacío
            }
        }
    }
    private fun agregarDificultad(nombre: String) {
        val nuevaDificultad = hashMapOf(
            "nombre" to nombre
        )

        dificultadesCollection.add(nuevaDificultad)
            .addOnSuccessListener { documentReference ->
                // La dificultad se agregó correctamente
                Toast.makeText(this, "Dificultad agregada correctamente", Toast.LENGTH_SHORT).show()
                nombreEditText.text.clear() // Limpiar el campo de texto después de agregar la dificultad
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al agregar la dificultad", Toast.LENGTH_SHORT).show()
                Log.e(TAG, "Error al agregar la dificultad", e)
            }
    }
}