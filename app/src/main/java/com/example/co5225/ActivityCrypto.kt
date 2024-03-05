package com.example.co5225

import android.R
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.co5225.databinding.ActivitycryptoBinding
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.math.BigDecimal
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection

class ActivityCrypto : AppCompatActivity() {

    private lateinit var binding: ActivitycryptoBinding
    private var cryptoApi: CryptoApi? = null
    private var apiString2 = "https://api.coincap.io/v2/rates"
    private var array: MutableList<CryptoApi> = mutableListOf()
    private var selectedPosition: Int = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitycryptoBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        fetchData2(apiString2)

        binding.buttonFirstActivity.setOnClickListener {
            val intent = Intent(this, ActivityCurrency::class.java)
            startActivity(intent)
        }

        binding.CryptoSearch.setOnClickListener {
            onCryptoSearchPressed()
        }

        binding.CryptoArray.setOnItemClickListener() { parent, view, position, id ->
            selectedPosition = position

        }
    }

   private fun fetchData2(urlString: String) {
        val thread = Thread{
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
                    val jsonObject = JSONObject(jsonString)
                    val jsonArray = JSONArray(jsonObject.getString("data"))
                    for (i in 0..<jsonArray.length()){
                        val data = jsonArray.getJSONObject(i)
                        val id = data.getString("id")
                        val symbol = data.getString("symbol")
                        val currencySymbol = data.getString("currencySymbol")
                        val type = data.getString("type")
                        val rateUsdLong = data.getLong("rateUsd")
                        val rateUsd = rateUsdLong.toBigDecimal()
                        cryptoApi = CryptoApi(id,symbol,currencySymbol,type,rateUsd)
                        if(type == "crypto"){
                            array.add(cryptoApi!!)
                        }
                    }
                    updateListView()
                } else {
                    updateTextView("the server returned an error: $responseCode - Adam")
                }
            } catch (e: IOException) {
                updateTextView("An error occurred retrieving data from the server - Adam")
            }
        }
       thread.start()
    }

    private fun Double.formatter(): String = "%.8f".format(this)


    private fun updateListView()
    {
        runOnUiThread{
            val adapter = ArrayAdapter(this, R.layout.simple_list_item_1, array)
            binding.CryptoArray.adapter = adapter
        }
    }
    private fun updateTextView(apiRequest: String) {
    }
    @SuppressLint("SetTextI18n")
    private fun onCryptoSearchPressed() {
        try {
            val userAmount = intent.getDoubleExtra("CurrencyResult", 1.0)
            val userAmountBigDecimal = userAmount.toBigDecimal()

            if(userAmount == 0.0){
                runOnUiThread {
                    val toast = Toast.makeText(this, "Please Select a country or amount from the previous page", Toast.LENGTH_LONG)
                    toast.show()
                }
            }

            val myResult : BigDecimal =  userAmountBigDecimal / array[selectedPosition].rateUsd

            binding.CryptoResult.text = "With your $$userAmount you can purchase "+
                    myResult.toString() + " worth of " + array[selectedPosition].id

            binding.AmountRequired.text = "You would need $" + array[selectedPosition].rateUsd+ " to purchase a single " +
                    array[selectedPosition].id
        } catch (e: JSONException) {
            Toast.makeText(this, "Can't find a asdasdasdasdasdasdasd in rates", Toast.LENGTH_LONG).show()
        }

    }
}
