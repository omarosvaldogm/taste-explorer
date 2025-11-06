
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.tasteexplorer.R

class registro : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
        Log.d("registro", "onCreate")
    }

    override fun onStart() {
        super.onStart()
        Log.d("registro", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("registro", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("registro", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("registro", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("registro", "onDestroy")
    }
}
