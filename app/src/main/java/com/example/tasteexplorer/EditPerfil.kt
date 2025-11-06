package com.example.tasteexplorer

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import perfil

class EditPerfil : AppCompatActivity() {
    val DBHelper = DBHelper(this)

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_perfil)

        val etNuevoUsername = findViewById<EditText>(R.id.etNuevoUsername)
        val etNuevoEmail = findViewById<EditText>(R.id.etNuevoEmail)
        val etNuevaPassword = findViewById<EditText>(R.id.etNuevaPassword)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnCancelar = findViewById<Button>(R.id.btnCancelar)

        // Obtener datos del usuario desde los extras
        val username = intent.getStringExtra("username")
        val email = intent.getStringExtra("email")
        val password = intent.getStringExtra("password")

        // Mostrar datos del usuario en los EditText
        etNuevoUsername.setText(username)
        etNuevoEmail.setText(email)
        etNuevaPassword.setText(password)

        btnGuardar.setOnClickListener {
            val nuevoUsername = etNuevoUsername.text.toString()
            val nuevoEmail = etNuevoEmail.text.toString()
            val nuevaPassword = etNuevaPassword.text.toString()

            // Obtener el ID del usuario actual desde SharedPreferences
            val prefs = getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)

            val idUsuario = prefs.getLong("id", -1)

            // Actualizar los datos del usuario en la base de datos
            val filasActualizadas = DBHelper.actualizarUsuario(idUsuario,nuevaPassword, nuevoUsername,nuevoEmail)

            // Actualizar datos en SharedPreferences
            val editor = prefs.edit()
            editor.putString("username", nuevoUsername)
            editor.putString("email", nuevoEmail)
            editor.putString("password", nuevaPassword)
            editor.apply()

            if (filasActualizadas > 0) {
                val intent = Intent()
                intent.putExtra("username", nuevoUsername)
                intent.putExtra("email", nuevoEmail)
                intent.putExtra("password", nuevaPassword)
                setResult(Activity.RESULT_OK, intent)
                finish()
            } else {

            }
        }
        btnCancelar.setOnClickListener {
            // Si el usuario decide cancelar la edición, simplemente cierra la actividad
            finish()
        }
    }
    override fun onStart() {
        super.onStart()
        Log.i("EditPerfil","On start")
    }

    override fun onResume() {
        super.onResume()
        Log.i("EditPerfil","On resume")
    }

    override fun onPause() {
        super.onPause()
        Log.i("EditPerfil","On pause")
    }

    override fun onStop() {
        super.onStop()
        Log.i("EditPerfil","On stop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("EditPerfil","On destroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i("EditPerfil","On restart")
    }



}