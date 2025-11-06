import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.tasteexplorer.Cat_recetas
import com.example.tasteexplorer.DBHelper
import com.example.tasteexplorer.EditPerfil
import com.example.tasteexplorer.MainActivity
import com.example.tasteexplorer.R
import com.example.tasteexplorer.agregar_recetas
import com.example.tasteexplorer.login2
import kotlin.with as with1

class perfil : Fragment() {
    private lateinit var prefs: SharedPreferences
    private lateinit var dbHelper: DBHelper
    private lateinit var verNombrePerfil: TextView
    private lateinit var verCorreoPerfil: TextView
    private lateinit var verContrasenaPerfil: TextView
    companion object {
        private const val EDIT_PERFIL_REQUEST_CODE = 1
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_perfil, container, false)

        prefs = requireActivity().getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)

        verNombrePerfil = view.findViewById<TextView>(R.id.verNombrePerfil)
        verCorreoPerfil = view.findViewById<TextView>(R.id.verCorreoPerfil)
        verContrasenaPerfil = view.findViewById<TextView>(R.id.verContrasenaPerfil)
        val catalogos = view.findViewById<Button>(R.id.addreceta)
        val cerrarSesionButton = view.findViewById<Button>(R.id.cerrarsesion)
        val editPerfilButton = view.findViewById<Button>(R.id.EditPerfil)
        catalogos.setOnClickListener{
            val intent = Intent(requireContext(), Cat_recetas::class.java)
            startActivity(intent)
        }
        editPerfilButton.setOnClickListener {
            val intent = Intent(requireContext(), EditPerfil::class.java)
            intent.putExtra("username", prefs.getString("nombre", ""))
            intent.putExtra("email", prefs.getString("email", ""))
            intent.putExtra("password", prefs.getString("password", ""))
            startActivityForResult(intent, EDIT_PERFIL_REQUEST_CODE)
        }
        if (isSessionActive()) {
            // Mostrar datos del usuario
            verNombrePerfil.text = prefs.getString("nombre", "")
            verCorreoPerfil.text = prefs.getString("email", "")
            verContrasenaPerfil.text = prefs.getString("password", "")
        } else {
            // Limpiar datos del usuario
            verNombrePerfil.text = ""
            verCorreoPerfil.text = ""
            verContrasenaPerfil.text = ""
        }

        cerrarSesionButton.setOnClickListener {
            // Cerrar sesión
            cerrarSesion()
            // Limpiar datos del usuario
            verNombrePerfil.text = ""
            verCorreoPerfil.text = ""
            verContrasenaPerfil.text = ""
        }

        return view

    }

    private fun isSessionActive(): Boolean {
        val prefs = requireActivity().getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)
        return prefs.contains("email")
    }

    private fun cerrarSesion() {
        // Eliminar datos del usuario al cerrar sesión
        prefs.edit().clear().apply()
        // Redirigir a la pantalla de inicio de sesión
        startActivity(Intent(requireActivity(), login2::class.java))
        requireActivity().finish()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == EDIT_PERFIL_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            // Actualizar los datos en el fragmento con los datos recibidos
            val nuevoUsername = data?.getStringExtra("username")
            val nuevoEmail = data?.getStringExtra("email")
            val nuevaPassword = data?.getStringExtra("password")

            // Actualizar los TextViews en el fragmento con los nuevos datos
            verNombrePerfil.text = nuevoUsername
            verCorreoPerfil.text = nuevoEmail
            verContrasenaPerfil.text = nuevaPassword
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("perfil", "On create")
        dbHelper = DBHelper(requireContext())
    }
    override fun onStart() {
        super.onStart()
        Log.i("perfil", "On start")
    }


    override fun onDestroy() {
        super.onDestroy()
        Log.i("perfil","On destroy")
    }




}