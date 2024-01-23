package com.example.co5225

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.annotation.RequiresApi
import com.example.co5225.databinding.ActivityMainBinding
import com.google.gson.Gson
import java.io.InputStreamReader
import java.net.URL
import javax.net.ssl.HttpsURLConnection

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding
    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        getApi().start()

    }

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    private fun getApi(): Thread
    {
        return Thread {
            val url = URL("https://api.freecurrencyapi.com/v1/latest?apikey=fca_live_PixaO5xwyHeurJO6KnAHsbdk1jSmMr99KRPje2tr")
            val connection = url.openConnection() as HttpsURLConnection

            if(connection.responseCode == 200)
            {
                val inputSystem = connection.inputStream
                val inputStreamReader = InputStreamReader(inputSystem, "UTF-8")
                val api = Gson().fromJson(inputStreamReader, ApiCall::class.java)
                updateUI(api)
                inputStreamReader.close()
                inputSystem.close()
            }
            else
            {

            }
        }
    }

    private fun updateUI(api: ApiCall)
    {
        runOnUiThread{
            kotlin.run{
                binding.DefaultCurrency.text = String.format("${api.defaultCurrency}: %.2f", api.currency.USD)
            }
        }
    }



}