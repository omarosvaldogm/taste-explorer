package com.example.tasteexplorer

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.tasteexplorer.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onStart() {
        super.onStart()
        Log.i("MainActivity","On start")
    }

    override fun onResume() {
        super.onResume()
        Log.i("MainActivity","On resume")
    }

    override fun onPause() {
        super.onPause()
        Log.i("MainActivity","On pause")
    }

    override fun onStop() {
        super.onStop()
        Log.i("MainActivity","On stop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("MainActivity","On destroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i("MainActivity","On restart")
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            val intent = Intent(this, Menu::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }

        binding.registro.setOnClickListener {
            val intent = Intent(this, registro2::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }

        binding.button2.setOnClickListener {
            val intent = Intent(this, login2::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
    }
}