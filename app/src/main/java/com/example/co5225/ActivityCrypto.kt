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
import java.math.RoundingMode
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection
import java.math.*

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
        if(intent.getDoubleExtra("CurrencyResult", 0.0) != 0.0){
            fetchData2(apiString2)
        }
        else(updateTextView("Oops.. Something went wrong"))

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
    private fun updateTextView(error: String) {
        runOnUiThread{
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
        }
    }
    @SuppressLint("SetTextI18n")
    private fun onCryptoSearchPressed() {
        try {
            if(intent.getDoubleExtra("CurrencyResult", 0.0) == 0.0){
                runOnUiThread {
                    val toast = Toast.makeText(this, "Please Select a country or amount from the previous page", Toast.LENGTH_LONG)
                    toast.show()
                }
            }
            else{
                val userChoice = intent.getStringExtra("UserChoice")
                val userAmount = intent.getDoubleExtra("CurrencyResult", 1.0).toBigDecimal()
                val conversionResult = intent.getDoubleExtra("ConversionResult", 1.0).toBigDecimal()
                val conversion = conversionResult / userAmount
                val price = array[selectedPosition].rateUsd
                val scale = 20
                //https://stackoverflow.com/questions/71542592/kotlin-big-decimal-division-returning-inaccurate-results
                //When dividing a very tiny number without setting a scale we end up with 0.0000 instead of 0.000000000123123123 for example
                //cases like this can happen if users currency for example is japanese yen and they wish to buy bitcoin that is worth 60,000
                //check if divided by 0
                val amountWorth = userAmount.divide(price, scale, RoundingMode.HALF_EVEN)
                val amountRequired : BigDecimal =  price * conversion
                binding.CryptoResult.text = "With your $conversionResult $userChoice you can purchase $amountWorth " + array[selectedPosition].id

                binding.AmountRequired.text = "You would need $amountRequired $userChoice to purchase a single " +
                        array[selectedPosition].id
                val conversion1 = conversionResult / userAmount

            }


        } catch (e: JSONException) {
            Toast.makeText(this, "Can't find a asdasdasdasdasdasdasd in rates", Toast.LENGTH_LONG).show()
        }

    }
}
