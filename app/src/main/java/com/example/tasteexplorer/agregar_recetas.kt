package com.example.tasteexplorer

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class agregar_recetas : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_recetas)

        val cat_recetas = findViewById<TextView>(R.id.recetas)
        val cat_dificultades = findViewById<TextView>(R.id.dificultades)
        val cat_favoritos = findViewById<TextView>(R.id.favorito)
        val cat_estatus = findViewById<TextView>(R.id.estatus)

        cat_recetas.setOnClickListener{
            val intent = Intent(this, Cat_recetas::class.java)
            startActivity(intent)
        }
        cat_dificultades.setOnClickListener{
            val intent = Intent(this, Cat_dificul::class.java)
            startActivity(intent)
        }
        cat_favoritos.setOnClickListener{
            val intent = Intent(this, Cat_favoritos::class.java)
            startActivity(intent)
        }
        cat_estatus.setOnClickListener{
            val intent = Intent(this, Cat_estatus::class.java)
            startActivity(intent)
        }
    }
}

