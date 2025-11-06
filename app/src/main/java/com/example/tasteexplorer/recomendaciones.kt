import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tasteexplorer.R
import com.example.tasteexplorer.Recetas

import com.example.tasteexplorer.Recomendacion
import com.google.firebase.firestore.FirebaseFirestore

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class recomendaciones : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    private val db = FirebaseFirestore.getInstance()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecetasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_recomendaciones, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(activity)

        // Llamar a la función para cargar los datos de Firebase
        cargarDatosFirebase()
    }

    private fun cargarDatosFirebase() {
        val recomendacionesList = mutableListOf<Recomendacion>()

        db.collection("recetas")
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    val recomendacion = document.toObject(Recomendacion::class.java)
                    // Obtener el nombre de la dificultad usando el ID y agregarlo a la Recomendacion
                    obtenerNombreDificultad(recomendacion.id_dificultad) { nombreDificultad ->
                        recomendacion.nombre_dificultad = nombreDificultad
                        recomendacionesList.add(recomendacion)
                        adapter.notifyDataSetChanged() // Notificar al adaptador que los datos han cambiado
                    }
                }

                adapter = RecetasAdapter(recomendacionesList) { recomendacion ->
                    // Iniciar la actividad Recetas con los datos de la recomendación seleccionada
                    val intent = Intent(activity, Recetas::class.java)
                    intent.putExtra("recomendacion", recomendacion)
                    startActivity(intent)
                }
                recyclerView.adapter = adapter
            }
            .addOnFailureListener { exception ->
                Log.w(TAG, "Error getting documents: ", exception)
            }
    }

    // Función para obtener el nombre de la dificultad
    private fun obtenerNombreDificultad(idDificultad: String, callback: (String) -> Unit) {
        db.collection("dificultades").document(idDificultad)
            .get()
            .addOnSuccessListener { document ->
                val nombreDificultad = document.getString("nombre") ?: ""
                callback(nombreDificultad)
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Error getting difficulty name", exception)
                callback("") // Si hay un error, devolver una cadena vacía
            }
    }

    companion object {
        private const val TAG = "RecomendacionesFragment"
    }

    override fun onStart() {
        super.onStart()
        Log.d("recomendaciones", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("recomendaciones", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("recomendaciones", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("recomendaciones", "onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("recomendaciones", "onDestroyView")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("recomendaciones", "onDestroy")
    }
}
