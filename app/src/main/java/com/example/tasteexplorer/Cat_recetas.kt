package com.example.tasteexplorer

import android.app.Activity
import android.content.ContentValues.TAG
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID


class Cat_recetas : AppCompatActivity() {
    private val db = FirebaseFirestore.getInstance()
    private lateinit var dificultadSpinner: Spinner
    private lateinit var categoriasSpinner: Spinner
    private lateinit var imagenRecetaImageView: ImageView
    private lateinit var nombreEditText : EditText
    private lateinit var duracionEditText : EditText
    private lateinit var ingredienteEditText : EditText
    private lateinit var procedimientoEditText : EditText
    private var imagenSeleccionadaUri: Uri? = null
    private lateinit var dbHelper: DBHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cat_recetas)
        dbHelper = DBHelper(this)

        dificultadSpinner = findViewById(R.id.dificultad)
        categoriasSpinner = findViewById(R.id.name_categoria)
        imagenRecetaImageView = findViewById(R.id.imagenreceta)
        nombreEditText = findViewById(R.id.nombre)
        duracionEditText = findViewById(R.id.duracion)
        ingredienteEditText = findViewById(R.id.ingrediente)
        procedimientoEditText = findViewById(R.id.procedimiento)


        val seleccionarImagenButton: Button = findViewById(R.id.imagen)
        seleccionarImagenButton.setOnClickListener {
            abrirGaleria()
        }
        val publicarRecetaButton: Button = findViewById(R.id.button7)
        publicarRecetaButton.setOnClickListener {
            val idUsuario = obtenerIdUsuario()
            Log.d("Cat_recetas", "ID del usuario: $idUsuario")
            guardarReceta(idUsuario)
        }

        obtenerDificultadesDesdeFirestore()
        obtenerCategoriasDesdeFirestore()
    }

    private fun obtenerDificultadesDesdeFirestore() {
        db.collection("dificultades")
            .get()
            .addOnSuccessListener { documents ->
                val dificultadesList = mutableListOf<String>()
                for (document in documents) {
                    val dificultad = document.getString("nombre")
                    dificultadesList.add(dificultad!!)
                }
                val dificultadesAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, dificultadesList)
                dificultadesAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                dificultadSpinner.adapter = dificultadesAdapter
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Error al obtener las dificultades", exception)
            }
    }

    private fun obtenerCategoriasDesdeFirestore() {
        db.collection("categoria")
            .get()
            .addOnSuccessListener { documents ->
                val categoriasList = mutableListOf<String>()
                for (document in documents) {
                    val categoria = document.getString("nombre")
                    categoriasList.add(categoria!!)
                }
                val categoriasAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categoriasList)
                categoriasAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                categoriasSpinner.adapter = categoriasAdapter
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Error al obtener las categorías", exception)
            }
    }

    private fun abrirGaleria() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, GALERIA_REQUEST_CODE)
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == GALERIA_REQUEST_CODE && resultCode == Activity.RESULT_OK && data != null) {
            imagenSeleccionadaUri = data.data
            imagenRecetaImageView.setImageURI(imagenSeleccionadaUri)
        }
    }

    private fun guardarReceta(idUsuario: Long) {
        val nombreReceta = findViewById<EditText>(R.id.nombre).text.toString()
        val duracionReceta = findViewById<EditText>(R.id.duracion).text.toString()
        val ingredientesReceta = findViewById<EditText>(R.id.ingrediente).text.toString()
        val procedimientoReceta = findViewById<EditText>(R.id.procedimiento).text.toString()

        val imagenSeleccionadaUri = obtenerImagenSeleccionadaUri()
        subirImagenFirebaseStorage(imagenSeleccionadaUri) { imageUrl ->
            obtenerIdCategoria { idCategoria ->
                obtenerIdDificultad { idDificultad ->
                    val receta = hashMapOf(
                        "id_usuario" to idUsuario,
                        "id_categoria" to idCategoria,
                        "id_dificultad" to idDificultad,
                        "nombre" to nombreReceta,
                        "duracion" to duracionReceta,
                        "ingredientes" to ingredientesReceta,
                        "procedimiento" to procedimientoReceta,
                        "imagen" to imageUrl
                    )

                    db.collection("recetas")
                        .add(receta)
                        .addOnSuccessListener { documentReference ->
                            Log.d(TAG, "Receta agregada con ID: ${documentReference.id}")
                            Toast.makeText(this, "Receta agregada correctamente", Toast.LENGTH_SHORT).show()
                            vaciarCampos()
                        }
                        .addOnFailureListener { e ->
                            Log.e(TAG, "Error al agregar la receta", e)
                            Toast.makeText(this, "Error al agregar la receta", Toast.LENGTH_SHORT).show()
                        }
                }
            }
        }
    }

    private fun obtenerIdUsuario(): Long {
        val sharedPreferences: SharedPreferences = getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)
        return sharedPreferences.getLong("id", 0)
    }
    private fun obtenerIdCategoria(callback: (String) -> Unit) {
        val categoriaSeleccionada: String = categoriasSpinner.selectedItem.toString()

        db.collection("categoria")
            .whereEqualTo("nombre", categoriaSeleccionada)
            .get()
            .addOnSuccessListener { documents ->
                for (document in documents) {
                    val idCategoriaSeleccionada = document.id
                    callback(idCategoriaSeleccionada)
                    return@addOnSuccessListener
                }
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Error al obtener el ID de la categoría", exception)
            }
    }

    private fun obtenerIdDificultad(callback: (String) -> Unit) {
        val dificultadSeleccionada: String = dificultadSpinner.selectedItem.toString()

        db.collection("dificultades")
            .whereEqualTo("nombre", dificultadSeleccionada)
            .get()
            .addOnSuccessListener { documents ->
                for (document in documents) {
                    val idDificultadSeleccionada = document.id
                    callback(idDificultadSeleccionada)
                    return@addOnSuccessListener
                }
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Error al obtener el ID de la dificultad", exception)
            }
    }
    private fun obtenerImagenSeleccionadaUri(): Uri? {
        return imagenSeleccionadaUri ?: run {
            Log.e(TAG, "URI de la imagen seleccionada es nula")
            null
        }
    }

    private fun subirImagenFirebaseStorage(uri: Uri?, onComplete: (String) -> Unit) {
        if (uri != null) {
            val nombreImagen = UUID.randomUUID().toString()
            val storageRef = FirebaseStorage.getInstance().reference.child("imagenes/$nombreImagen")

            storageRef.putFile(uri)
                .addOnSuccessListener { taskSnapshot ->
                    storageRef.downloadUrl.addOnSuccessListener { uri ->
                        val imageUrl = uri.toString()
                        onComplete(imageUrl)
                    }.addOnFailureListener { e ->
                        Log.e(TAG, "Error al obtener la URL de descarga de la imagen", e)
                    }
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "Error al subir la imagen al Firebase Storage", e)
                }
        } else {
            Log.e(TAG, "URI de la imagen es nula")
        }
    }

    private fun vaciarCampos() {
        nombreEditText.text.clear()
        duracionEditText.text.clear()
        ingredienteEditText.text.clear()
        procedimientoEditText.text.clear()

        imagenRecetaImageView.setImageDrawable(null)

        dificultadSpinner.setSelection(0)
        categoriasSpinner.setSelection(0)
    }

    companion object {
        private const val GALERIA_REQUEST_CODE = 100
    }

}