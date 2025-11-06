package com.example.tasteexplorer

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tasteexplorer.models.RecetaIA
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RecomendacionesIA : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecetasAdapterIA
    private lateinit var inputPrompt: EditText
    private lateinit var btnGenerarIA: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvMensaje: TextView

    companion object {
        private const val TAG = "RecomendacionesIA"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "Fragment inicializado")
        return inflater.inflate(R.layout.fragment_recomendaciones, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar vistas
        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(activity)

        inputPrompt = view.findViewById(R.id.inputPrompt)
        btnGenerarIA = view.findViewById(R.id.btnGenerarIA)
        progressBar = view.findViewById(R.id.progressBar)
        tvMensaje = view.findViewById(R.id.tvMensaje)

        // Inicializar adapter vacío para evitar errores de RecyclerView
        adapter = RecetasAdapterIA(emptyList()) { }
        recyclerView.adapter = adapter

        btnGenerarIA.setOnClickListener {
            val prompt = inputPrompt.text.toString().trim()
            if (prompt.isNotEmpty()) {
                Log.d(TAG, "Botón presionado. Prompt: $prompt")
                generarRecomendaciones(prompt)
            } else {
                tvMensaje.text = "Ingresa un ingrediente o plato."
            }
        }
    }

    private fun generarRecomendaciones(prompt: String) {
        progressBar.visibility = View.VISIBLE
        tvMensaje.text = "Generando recetas..."
        recyclerView.adapter = null

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val recetaIA = RecetaIA(requireContext())

                // Log de prueba para verificar ejecución
                Log.d(TAG, "Llamando a obtenerRecomendacionesAI()")
                val recomendacionesList = recetaIA.obtenerRecomendacionesAI(prompt)

                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    if (recomendacionesList.isNotEmpty()) {
                        Log.d(TAG, "Se recibieron ${recomendacionesList.size} recomendaciones")

                        adapter = RecetasAdapterIA(recomendacionesList) { recomendacion ->
                            val intent = Intent(activity, Recetas::class.java)
                            intent.putExtra("recomendacion", recomendacion)
                            startActivity(intent)
                        }
                        recyclerView.adapter = adapter
                        tvMensaje.text = "Se generaron ${recomendacionesList.size} recetas."
                    } else {
                        tvMensaje.text = "No se generaron recetas. Intenta otro ingrediente."
                        Log.w(TAG, "⚠️ La IA no devolvió recetas válidas")
                    }
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    tvMensaje.text = "Error al generar recetas: ${e.message}"
                }
                Log.e(TAG, "❌ Error al generar recomendaciones IA: ${e.message}", e)
            }
        }
    }
}
