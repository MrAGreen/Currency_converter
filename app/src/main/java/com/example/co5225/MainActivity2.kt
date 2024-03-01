package com.example.co5225

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Spinner
import android.widget.Toast
import com.example.co5225.databinding.ActivityMain2Binding
import com.example.co5225.databinding.ActivityMainBinding
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection

class MainActivity2 : AppCompatActivity() {



    private lateinit var binding2: ActivityMain2Binding
    var cryptoApi: CryptoApi? = null
    var tempString2: String = "";
    var apiString2 = "api.coincap.io/v2/rates"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding2 = ActivityMain2Binding.inflate(layoutInflater)
        val view = binding2.root
        setContentView(view)
        fetchData2(apiString2)

        binding2.buttonFirstActivity.setOnClickListener() {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding2.CryptoSearch.setOnClickListener {
           makeRequest()
        }

    }

       private fun fetchData2(urlString: String) {
            Thread {
                try {
                    val url = URL(urlString)
                    val connection: HttpsURLConnection = url.openConnection() as HttpsURLConnection
                    connection.connectTimeout = 10000
                    connection.readTimeout = 10000
                    connection.requestMethod = "GET"
                    connection.connect()

                    val responseCode = connection.responseCode
                    if (responseCode == HttpsURLConnection.HTTP_OK) {
                        val scanner = Scanner(connection.inputStream).useDelimiter("\\A")
                        val jsonString = if (scanner.hasNext()) scanner.next() else ""
                        val data = JSONObject(jsonString)

                        val id = data.getString("id")
                        val symbol = data.getString("symbol")
                        val name = data.getString("name")
                        val priceUsd = data.getDouble("priceUsd")
                        cryptoApi = CryptoApi(id, symbol, name, priceUsd)
                        textView(cryptoApi!!)
                        updateCrypto(cryptoApi!!)
                    } else {
                        updateTextView("the server returned an error: $responseCode - Adam")
                    }
                } catch (e: IOException) {
                    updateTextView("An error occurred retrieving data from the server - Adam")
                }
            }.start()
        }
    private fun updateTextView(apiRequest: String) {
    }

    private fun textView(CryptoApi: CryptoApi) {
        runOnUiThread {

        }
    }

    private fun makeRequest(){
        Log.d("TEST","Make request button pressed")
        apiString2 = "api.coincap.io/v2/rates"
        if (cryptoApi == null) {
            //if null they need to select a currency so that the api can use their choice
            Toast.makeText(this@MainActivity2, "CurrencyAPI is null, try selecting a country and amount to convert", Toast.LENGTH_LONG).show()
        }
        fetchData2(apiString2)
        //adapted from Muncey, 2024
        cryptoApi?.let { updateCrypto(it) }
        //end of adapted code
    }
    private fun updateCrypto(CryptoApi: CryptoApi) {
        runOnUiThread {
            var currencyValue: Double? = null
            try {
                currencyValue = CryptoApi.priceUsd
                binding2.CryptoResult.text = String.format("%s: %.2f", "USD is equal too", currencyValue )
            } catch (e: JSONException) {
                Toast.makeText(this, "Can't fine $currencyValue in rates", Toast.LENGTH_LONG).show()
            }
        }
    }


}

