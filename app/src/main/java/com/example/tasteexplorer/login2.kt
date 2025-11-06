package com.example.tasteexplorer

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class login2 : AppCompatActivity() {

    override fun onStart() {
        super.onStart()
        Log.d("login2", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("login2", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("login2", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("login2", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("login2", "onDestroy")
    }

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        Log.d("login", "onCreate")

        dbHelper = DBHelper(this)

        var Login1 = findViewById<Button>(R.id.Login1)
        var email = findViewById<EditText>(R.id.Email1)
        var password = findViewById<EditText>(R.id.password1)

        Login1.setOnClickListener{
            val email = email.text.toString()
            val psw = password.text.toString()

            if (validarUsuario(email, psw)) {
                Toast.makeText(this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()

                // Obtener datos del usuario
                val usuario = dbHelper.obtenerUsuarioPorNombre(email)
                // Guardar datos del usuario en SharedPreferences
                guardarDatosUsuarioEnPrefs(usuario)
                // Crear un Intent para pasar a la actividad de cuenta
                val intent = Intent(this, MainActivity::class.java)

                // Pasar datos del usuario como extras al Intent
                intent.putExtra("id", usuario?.id)
               intent.putExtra("email", usuario?.email)
                intent.putExtra("username", usuario?.username)
                intent.putExtra("password", usuario?.password)

                // Iniciar la actividad de cuenta
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Inicio de sesión fallido", Toast.LENGTH_SHORT).show()
            }
            login(email, psw)
        }
    }


    private fun login(email: String, password: String) {
        val usuario = dbHelper.leerUsuario(email, password)
        if(usuario){
            Toast.makeText(this, "Iniciaste Sesión",Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Menu::class.java)
            startActivity(intent)
            finish()
        }else{
            Toast.makeText(this, "USUARIO Y CONTRASEÑA INCORRECTOS",Toast.LENGTH_SHORT).show()
        }
    }

    private fun guardarDatosUsuarioEnPrefs(usuario: DBHelper.Usuario?) {
        val prefs = getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)
        val editor = prefs.edit()

        // Guardar datos del usuario en SharedPreferences
        editor.putLong("id", usuario?.id ?: -1)
        editor.putString("nombre", usuario?.username)
        editor.putString("email", usuario?.email)
        editor.putString("password", usuario?.password)

        // Aplicar cambios
        editor.apply()
        }
    private fun validarUsuario(email: String, password: String): Boolean {
        return dbHelper.leerusuario(email, password)
    }


}


