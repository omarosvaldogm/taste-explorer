package com.example.tasteexplorer


import android.R.attr.text
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Properties



class pruebagemini : Fragment() {

    companion object {
        private const val TAG = "PruebaGemini"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ejecutar prueba al iniciar el fragment
        CoroutineScope(Dispatchers.IO).launch {
            probarGemini("Empanada")
        }
    }

    private suspend fun probarGemini(prompt: String) {
        try {
            // 🔐 Leer API Key desde assets/local.properties
            val apiKey = getGeminiApiKey()
            Log.d(TAG, "Clave Gemini leída: $apiKey")

            if (apiKey.isEmpty()) {
                Log.e(TAG, "No se encontró la API Key. Colócala en assets/local.properties")
                return
            }

            // Inicializar modelo
            val model = GenerativeModel(
                modelName = "gemini-2.5-flash",
                apiKey = apiKey
            )

            // Llamar al modelo pasando un String directamente
            val response = model.generateContent("Dame 1 receta rápida con $prompt en formato JSON simple")

            val texto = response.text ?: "Sin respuesta del modelo"
            Log.d(TAG, "Respuesta de Gemini: $texto")

        } catch (e: Exception) {
            Log.e(TAG, "Error al probar Gemini: ${e.message}", e)
        }
    }

    private fun getGeminiApiKey(): String {
        return try {
            val properties = Properties()
            val inputStream = requireContext().assets.open("local.properties")
            properties.load(inputStream)
            properties.getProperty("GEMINI_API_KEY", "")
        } catch (e: Exception) {
            Log.e(TAG, "Error leyendo local.properties: ${e.message}")
            ""
        }
    }
}


