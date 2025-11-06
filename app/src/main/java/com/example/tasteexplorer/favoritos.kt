import android.content.ContentValues.TAG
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
import com.example.tasteexplorer.favoritos_adapter
import com.google.firebase.firestore.FirebaseFirestore

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class favoritos : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    private val db = FirebaseFirestore.getInstance()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: favoritos_adapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("favoritos", "onCreate")
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_favoritos, container, false)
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

        // Obtener el ID del usuario actualmente logueado desde SharedPreferences
        val sharedPreferences = requireActivity().getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)
        val userId = sharedPreferences.getLong("id", 0)

        if (userId != 0L) {
            db.collection("recetas")

                .whereEqualTo("id_usuario", userId)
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

                    adapter = favoritos_adapter(recomendacionesList) { recomendacion ->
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
    override fun onStart() {
        super.onStart()
        Log.d("favoritos", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("favoritos", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("favoritos", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("favoritos", "onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("favoritos", "onDestroyView")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("favoritos", "onDestroy")
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            favoritos().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}