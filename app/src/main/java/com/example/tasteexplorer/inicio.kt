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
import android.widget.Button
import android.widget.SearchView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tasteexplorer.Cat_recetas
import com.example.tasteexplorer.EditPerfil
import com.example.tasteexplorer.R
import com.example.tasteexplorer.Recetas
import com.example.tasteexplorer.Recomendacion
import com.example.tasteexplorer.agregar_recetas
import com.example.tasteexplorer.databinding.ActivityMainBinding
import com.google.firebase.firestore.FirebaseFirestore
import java.io.Serializable

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
class inicio : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding: ActivityMainBinding
    private val db = FirebaseFirestore.getInstance()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: Inicio_adapter
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var searchView:SearchView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
        sharedPreferences = requireActivity().getSharedPreferences("com.example.tasteexplorer.PREFERENCES", Context.MODE_PRIVATE)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_inicio, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(activity)
        adapter = Inicio_adapter(emptyList()) { recomendacion ->
            // Aquí va tu lógica para manejar el clic en la recomendación
        }
        recyclerView.adapter = adapter

        val searchView = view.findViewById<SearchView>(R.id.searchView)
        val buttonSearch = view.findViewById<Button>(R.id.button4)

        // Agregar un OnClickListener al botón para activar la búsqueda
        buttonSearch.setOnClickListener {
            val query = searchView.query.toString()
            (recyclerView.adapter as? Inicio_adapter)?.filterItems(query)

            // Logcat para depuración
            Log.d("InicioFragment", "Haciendo clic en el botón de búsqueda. Query: $query")
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                newText?.let {
                    (recyclerView.adapter as? Inicio_adapter)?.filterItems(newText)

                    // Logcat para depuración
                    Log.d("InicioFragment", "Filtro aplicado. Nueva cantidad de elementos en el RecyclerView: ${adapter.itemCount}")
                }
                return true
            }
        })

        // Llamar a la función para cargar los datos de Firebase
        cargarDatosFirebase()

        // Logcat para depuración
        Log.d("InicioFragment", "Vista creada. Inicializando RecyclerView.")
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

                adapter = Inicio_adapter(recomendacionesList) { recomendacion ->
                    // Iniciar la actividad Recetas con los datos de la recomendación seleccionada
                    val intent = Intent(activity, Recetas::class.java)
                    intent.putExtra("recomendacion", recomendacion)
                    startActivity(intent)
                }
                recyclerView.adapter = adapter

                // Logcat para depuración
                Log.d("InicioFragment", "Datos de Firebase cargados. Tamaño de la lista: ${recomendacionesList.size}")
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
    override fun onStart() {
        super.onStart()
        Log.d("inicio", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("inicio", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("inicio", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("inicio", "onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("inicio", "onDestroyView")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("inicio", "onDestroy")
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            inicio().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

}