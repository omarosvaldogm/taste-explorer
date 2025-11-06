package com.example.tasteexplorer

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import com.example.tasteexplorer.databinding.ActivityMenuBinding
import favoritos
import inicio
import perfil
import recomendaciones

class Menu : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            replaceFragment(inicio())
        }

        binding.bottomNavigationView.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.inicio -> replaceFragment(inicio())
                R.id.favoritos -> replaceFragment(favoritos())
                R.id.recomendaciones -> replaceFragment(recomendaciones())
                R.id.perfil -> replaceFragment(perfil())
                R.id.prueba -> replaceFragment(pruebagemini())
                else -> {
                    // Manejar otro caso si es necesario
                }
            }
            true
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

    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frame_layout, fragment)
        fragmentTransaction.commit()
    }
}
