
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.tasteexplorer.R


class login : AppCompatActivity() {

    override fun onStart() {
        super.onStart()
        Log.d("login", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("login", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("login", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("login", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("login", "onDestroy")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        Log.d("login", "onCreate")


    }



}
