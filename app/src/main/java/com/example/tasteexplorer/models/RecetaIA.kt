package com.example.tasteexplorer.models

import android.content.Context
import android.util.Log
import com.example.tasteexplorer.RecomendacionIA
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.util.Properties

class RecetaIA(private val context: Context) {

    companion object {
        private const val TAG = "RecetaIA"
    }

    // 🔹 Función que obtiene recomendaciones IA
    suspend fun obtenerRecomendacionesAI(promptUsuario: String): List<RecomendacionIA> {
        return withContext(Dispatchers.IO) {
            val recomendacionesList = mutableListOf<RecomendacionIA>()

            try {
                val apiKey = getGeminiApiKey()
                if (apiKey.isEmpty()) {
                    Log.e(TAG, "❌ No se encontró la API Key de Gemini.")
                    return@withContext recomendacionesList
                }

                // Inicializar Gemini 2.5
                val generativeModel = GenerativeModel(
                    modelName = "gemini-2.5-flash",
                    apiKey = apiKey
                )

                val prompt = """
                    Eres un chef experto. Devuelve un arreglo JSON con 5 recetas que incluyan "$promptUsuario".
                    Cada receta debe tener:
                    {
                      "titulo": "Nombre de la receta",
                      "descripcion": "Breve descripción",
                      "imagenUrl": "URL de imagen"
                    }
                    Devuelve SOLO el JSON válido.
                """.trimIndent()

                Log.d(TAG, "🔹 Enviando prompt a Gemini...")

                val response = generativeModel.generateContent(prompt)
                var textResult = response.text ?: ""

                // Limpiar posibles ```json o texto extra
                textResult = textResult.replace("```json", "")
                    .replace("```", "")
                    .trim()

                try {
                    val jsonArray = JSONArray(textResult)

                    for (i in 0 until jsonArray.length()) {
                        val item = jsonArray.getJSONObject(i)
                        val recomendacion = RecomendacionIA(
                            nombre = item.optString("titulo", "Receta sin nombre"),
                            duracion = item.optString("descripcion", "Sin descripción."),
                            imagen = item.optString("imagenUrl", "")
                        )
                        recomendacionesList.add(recomendacion)
                    }

                    Log.d(TAG, "✅ Se generaron ${recomendacionesList.size} recetas IA.")

                } catch (e: Exception) {
                    Log.e(TAG, "⚠️ Error parseando JSON: ${e.message}")
                    Log.d(TAG, "Contenido devuelto:\n$textResult")
                }

            } catch (e: Exception) {
                Log.e(TAG, "❌ Error al generar recomendaciones IA: ${e.message}", e)
            }

            recomendacionesList
        }
    }

    // 🔐 Leer API Key desde assets/local.properties
    private fun getGeminiApiKey(): String {
        return try {
            val properties = Properties()
            val inputStream = context.assets.open("local.properties")
            properties.load(inputStream)
            val apiKey = properties.getProperty("GEMINI_API_KEY", "")
            Log.d(TAG, "🔑 Clave Gemini leída correctamente: $apiKey")
            apiKey
        } catch (e: Exception) {
            Log.e(TAG, "Error leyendo local.properties: ${e.message}")
            ""
        }
    }
    // Devuelve el JSON crudo que regresa Gemini
    suspend fun obtenerJsonCrudo(promptUsuario: String): String {
        val generativeModel = GenerativeModel(
            modelName = "gemini-2.5-flash",
            apiKey = getGeminiApiKey()
        )

        val prompt = """
        Eres un chef experto. Devuelve un arreglo JSON con 5 recetas que incluyan "$promptUsuario".
        Cada receta debe tener:
        {
          "titulo": "Nombre de la receta",
          "descripcion": "Breve descripción",
          "imagenUrl": "URL de imagen"
        }
        Devuelve SOLO el JSON válido.
    """.trimIndent()

        val response = generativeModel.generateContent(prompt)
        var textResult = response.text ?: ""
        textResult = textResult.replace("```json", "").replace("```", "").trim()
        return textResult
    }

    // Parsear un JSON en lista de RecomendacionIA
    fun parsearJson(json: String): List<RecomendacionIA> {
        val lista = mutableListOf<RecomendacionIA>()
        try {
            val jsonArray = JSONArray(json)
            for (i in 0 until jsonArray.length()) {
                val item = jsonArray.getJSONObject(i)
                lista.add(
                    RecomendacionIA(
                        nombre = item.optString("titulo", "Receta sin nombre"),
                        duracion = item.optString("descripcion", "Sin descripción."),
                        imagen = item.optString("imagenUrl", "")
                    )
                )
            }
        } catch (e: Exception) {
            Log.e("RecetaIA", "Error parseando JSON: ${e.message}\n$json")
        }
        return lista
    }

}
