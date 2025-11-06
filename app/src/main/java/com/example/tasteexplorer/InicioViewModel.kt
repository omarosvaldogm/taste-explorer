import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.tasteexplorer.Recomendacion

class InicioViewModel : ViewModel() {
    private val _recomendacionesList = MutableLiveData<List<Recomendacion>>()
    val recomendacionesList: LiveData<List<Recomendacion>> = _recomendacionesList

    // Método para actualizar la lista de recomendaciones
    fun actualizarRecomendaciones(nuevaLista: List<Recomendacion>) {
        _recomendacionesList.value = nuevaLista
    }
}
