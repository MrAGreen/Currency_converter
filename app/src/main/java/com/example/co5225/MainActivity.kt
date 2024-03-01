package com.example.co5225

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import com.example.co5225.databinding.ActivityMainBinding
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection


//https://developer.android.com/reference/kotlin/android/widget/Button
//https://www.geeksforgeeks.org/spinner-in-kotlin/
//https://developer.android.com/reference/kotlin/android/widget/ListView
//https://developer.android.com/develop/ui/views/layout/declaring-layout#FillingTheLayout
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var spinner: Spinner
    private lateinit var userChoice: String
    val countries = Countries()
    var currencyApi: CurrencyApi? = null
    var tempString: String = "";
    var apiString = "https://api.frankfurter.app/latest?base=GBP&amount=1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        //populate the spinner with my countries
        val selectedCountry = resources.getStringArray(R.array.countries)
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, selectedCountry)
        binding.spinner.adapter = spinnerAdapter
        binding.spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected( parent: AdapterView<*>, view: View, position: Int, id: Long) {
                Toast.makeText(
                    this@MainActivity,
                    getString(R.string.selected_item) + " " +
                            "" + selectedCountry[position], Toast.LENGTH_SHORT
                )/*.show() no need to show this*/
                tempString = selectedCountry[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>) {
                Toast.makeText(this@MainActivity, "Please Select a Country", Toast.LENGTH_LONG).show()
            }
        }
        //button to make a request
        binding.button.setOnClickListener {
           makeRequest()
        }
        //button to swap activity
        binding.buttonSecondActivity.setOnClickListener(){
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
        /* val myStringArray = {"hello", E}
         val CryptoAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, myStringArray)*/
    }

    private fun fetchData(urlString: String) {
         Thread{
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

                    val base = data.getString("base")
                    val date = data.getString("date")
                    val rates: JSONObject = data.getJSONObject("rates")
                    val amount = data.getDouble("amount")
                    currencyApi = CurrencyApi(base, date, rates, amount)
                    defaultTextView(currencyApi!!)
                    updateCurrency(currencyApi!!)
                } else {
                    updateTextView("the server returned an error: $responseCode - Adam")
                }
            } catch (e: IOException) {
                updateTextView("An error occurred retrieving data from the server - Adam")
            }
        }.start()
    }

    private fun defaultTextView(currencyApi: CurrencyApi) {
        runOnUiThread {
            binding.gbp.text = String.format("%s: %.2f", currencyApi.base, currencyApi.amount)
            binding.usd.text = String.format("%s: %.2f", "USD ", currencyApi.rates.getDouble("USD"))
        }
    }

    private fun updateCurrency(currencyApi: CurrencyApi){
        runOnUiThread {
            try {
                binding.gbp.text = String.format("%s: %.2f", currencyApi.base, currencyApi.amount)
                binding.usd.text = String.format("%s: %.2f", "USD ", currencyApi.rates.getDouble("USD"))
              } catch (e: JSONException){
                  Toast.makeText(this,"Can't find $userChoice in rates", Toast.LENGTH_LONG).show()
              }
        }
    }
    private fun makeRequest(){
        Log.d("TEST","Make request button pressed")
        userChoice = countries.countryChecker(tempString)
        val amount = binding.numInput.text
        apiString = "https://api.frankfurter.app/latest?base=$userChoice&amount=$amount"
        if (currencyApi == null) {
            //if null they need to select a currency so that the api can use their choice
            Toast.makeText(this@MainActivity, "CurrencyAPI is null, try selecting a country and amount to convert", Toast.LENGTH_LONG).show()
        }
        fetchData(apiString)
        //adapted from Muncey, 2024
        currencyApi?.let { updateCurrency(it) }
        //end of adapted code
    }
    private fun selectCountry(){
    }
    private fun updateTextView(apiRequest: String) {
    }
}


