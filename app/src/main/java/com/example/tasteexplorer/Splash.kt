package com.example.tasteexplorer

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler

class Splash : AppCompatActivity() {
    private val SPLASH_TIME_OUT: Long = 2000 // Tiempo de duración de la animación en milisegundos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Usar un Handler para retrasar el inicio de la siguiente actividad
        Handler().postDelayed({
            // Intent para iniciar tu actividad principal
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
            finish() // Cerrar la actividad actual después de iniciar la siguiente
        }, SPLASH_TIME_OUT)
    }
}