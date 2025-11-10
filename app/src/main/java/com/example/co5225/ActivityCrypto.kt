package com.example.co5225

import android.R
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.co5225.databinding.ActivitycryptoBinding
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.math.*
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection



class ActivityCrypto : AppCompatActivity() {


    private lateinit var binding: ActivitycryptoBinding
    private var apiString2 = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin,ethereum,cardano,solana,xrp&vs_currencies=usd"
    private var array: MutableList<CryptoApi> = mutableListOf()
    private var selectedPosition: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitycryptoBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        hideButton()

        if(intent.getDoubleExtra("CurrencyResult", 0.0) != 0.0){
            fetchData2(apiString2)
        }
        else(updateTextView("Oops.. Something went wrong, try reloading the page"))

        binding.buttonFirstActivity.setOnClickListener {
            val intent = Intent(this, ActivityCurrency::class.java)
            startActivity(intent)
        }
        binding.CryptoSearch.setOnClickListener {
            Toast.makeText(this@ActivityCrypto, "Requesting Crypto Api", Toast.LENGTH_LONG).show()
            disableButtonSearch()
            onCryptoSearchPressed()
        }
        binding.CryptoArray.setOnItemClickListener { _, _, position, _ ->
            selectedPosition = position
        }
    }

    private fun fetchData2(urlString: String) {
        val thread = Thread {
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

                    array.clear() // Clear old data before adding new ones

                    val keys = jsonObject.keys()
                    while (keys.hasNext()) {
                        val id = keys.next()
                        val data = jsonObject.getJSONObject(id)
                        val rateUsd = data.getDouble("usd")

                        val symbol = id.take(3).uppercase() // Just a guess, you can refine this
                        val cryptoApi = CryptoApi(id, symbol, id.replaceFirstChar { it.uppercase() }, rateUsd)
                        array.add(cryptoApi)
                    }

                    showButton()
                    enableButtonSearch()
                    updateListView()
                } else {
                    updateTextView("The server returned an error: $responseCode")
                }
            } catch (e: IOException) {
                updateTextView("An error occurred retrieving data from the server: ${e.message}")
            } catch (e: JSONException) {
                updateTextView("JSON parse error: ${e.message}")
            }
        }
        thread.start()
    }

    //code adapted from https://developer.android.com/reference/kotlin/android/widget/ListView, 2024
    //and https://developer.android.com/develop/ui/views/layout/declaring-layout#FillingTheLayout, 2024
    private fun updateListView()
    {
        runOnUiThread{
            val adapter = ArrayAdapter(this, R.layout.simple_list_item_1, array)
            binding.CryptoArray.adapter = adapter
        }
    }
    //end of adapted code
    private fun updateTextView(error: String) {
        runOnUiThread{
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            enableButtonSearch()
        }
    }
    //stops the IDE from giving a lot of warning messages
    @SuppressLint("SetTextI18n")
    private fun onCryptoSearchPressed() {
        try {
            val userAmount = intent.getDoubleExtra("CurrencyResult", 0.0)

            if (userAmount == 0.0) {
                runOnUiThread {
                    Toast.makeText(
                        this,
                        "Please select a country or amount from the previous page",
                        Toast.LENGTH_LONG
                    ).show()
                }
                return
            }

            // Get user data from intent
            val userChoice = intent.getStringExtra("UserChoice") ?: "USD"
            val conversionResult = intent.getDoubleExtra("ConversionResult", 1.0)

            // Calculate conversion rate
            val conversion = conversionResult / userAmount

            // Get selected crypto data
            val crypto = array[selectedPosition]
            val price = crypto.rateUsd

            // Calculate amounts
            val amountWorth = userAmount / price
            val amountRequired = price * conversion

            // Formatter for 2 decimal places with commas
            val formatter = java.text.DecimalFormat("#,##0.00")

            // Format numbers
            val formattedConversionResult = formatter.format(conversionResult)
            val formattedAmountWorth = formatter.format(amountWorth)
            val formattedAmountRequired = formatter.format(amountRequired)

            // Update UI
            binding.CryptoResult.text =
                "With your $formattedConversionResult $userChoice you can purchase $formattedAmountWorth ${crypto.id}"
            binding.AmountRequired.text =
                "You would need $formattedAmountRequired $userChoice to purchase a single ${crypto.id}"

            enableButtonSearch()

        } catch (e: JSONException) {
            Toast.makeText(this, "Something went wrong, please try again", Toast.LENGTH_LONG).show()
        }
    }


    private fun disableButtonSearch() {
        runOnUiThread {
            binding.CryptoSearch.isEnabled = false
            binding.CryptoSearch.isClickable = false
        }
    }

    private fun enableButtonSearch() {
        runOnUiThread {
            binding.CryptoSearch.isEnabled = true
            binding.CryptoSearch.isClickable = true
        }
    }

    private fun hideButton(){
        runOnUiThread {
            binding.CryptoSearch.visibility = View.INVISIBLE
        }
    }

    private fun showButton(){
        runOnUiThread {
            binding.CryptoSearch.visibility = View.VISIBLE
        }
    }

}
