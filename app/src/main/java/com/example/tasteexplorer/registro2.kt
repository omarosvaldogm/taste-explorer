package com.example.tasteexplorer

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class registro2 : AppCompatActivity() {

    override fun onStart() {
        super.onStart()
        Log.d("registro2", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("registro2", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("registro2", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("registro2", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("registro2", "onDestroy")
    }

    private lateinit var dbHelper: DBHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro2)
        Log.d("registro2", "onCreate")

        dbHelper = DBHelper(this)
        var email = findViewById<EditText>(R.id.correo2)
        var user = findViewById<EditText>(R.id.nombreusuario)
        var password = findViewById<EditText>(R.id.contraseña2)
        var confirmPassword = findViewById<EditText>(R.id.contraseña2A)
        var btnregistro = findViewById<Button>(R.id.botonregistro)

        btnregistro.setOnClickListener {
            val name = user.text.toString()
            val email = email.text.toString()
            val pass = password.text.toString()
            val confirmPass = confirmPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            } else if (pass != confirmPass) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            } else {
                registrarUser(name, email, pass)
            }
        }
    }

    private fun registrarUser(name: String, email:String ,pass: String){
        val idregistro = dbHelper.insertarUsuario(name,email, pass)
        if (idregistro != -1L) {
            Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, login2::class.java)
            startActivity(intent)
            finish()
        }else{
            Toast.makeText(this,"Error en el registro", Toast.LENGTH_SHORT).show()
        }
    }
}
