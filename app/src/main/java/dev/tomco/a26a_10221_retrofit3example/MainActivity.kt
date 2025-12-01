package dev.tomco.a26a_10221_retrofit3example

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.URL

class MainActivity : AppCompatActivity() {

    private lateinit var btnFetchAll: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnFetchAll = findViewById(R.id.btnFetchAll)

        btnFetchAll.setOnClickListener {
            lifecycleScope.launch {
                fetchAllMovies()
            }
        }

    }

    private suspend fun fetchAllMovies() {


        withContext(Dispatchers.IO) {
            val lst = MoviesClient.api.loadMovies()
            for (movie in lst) {
                Log.d("pttt", "${movie.title}")
            }
        }

        withContext(Dispatchers.IO) {
            val obj = MoviesClient.api.loadMovieById("uWcaqqs9")
            Log.d("pttt", "${obj?.title} - ${obj?.genre} - ${obj?.rating}")
        }


    }


}