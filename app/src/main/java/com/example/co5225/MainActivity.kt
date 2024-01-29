package com.example.co5225

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import com.example.co5225.databinding.ActivityMainBinding
import org.json.JSONObject
import java.io.IOException
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var spinner: Spinner
    private lateinit var userChoice: String
    lateinit var rates: JSONObject
    var amount: Double = 0.0
    private lateinit var baseCurrency: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        //https://www.geeksforgeeks.org/spinner-in-kotlin/
        val languages = resources.getStringArray(R.array.countries)
        spinner = findViewById(R.id.spinner)
        if (spinner != null) {
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, languages)
            spinner.adapter = adapter

            spinner.onItemSelectedListener = object :
                AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View, position: Int, id: Long
                ) {
                    Toast.makeText(
                        this@MainActivity,
                        getString(R.string.selected_item) + " " +
                                "" + languages[position], Toast.LENGTH_SHORT
                    ).show()
                    val s = languages[position]
                    val countries = Countries()
                    userChoice  = countries.countryChecker(s)
                    updateCurrency(userChoice)
                }

                override fun onNothingSelected(parent: AdapterView<*>) {
                }
            }
        }

       fetchData("https://api.frankfurter.app/latest?base=GBP&amount=1")
    }

    private fun fetchData(urlString: String) {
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
                    val data = JSONObject(jsonString)
                    rates = data.getJSONObject("rates")
                    amount = data.getDouble("amount")
                    baseCurrency = data.getString("base")
                    textView(rates, amount, baseCurrency)
                } else {
                    updateTextView("the server returned an error: $responseCode - Adam")
                }
            } catch (e: IOException) {
                updateTextView("An error occurred retrieving data from the server - Adam")
            }
        }
        thread.start()
    }

    private fun updateTextView(apiRequest: String) {

    }

    // make it so that when the user chooses the country they are from, the base currency will change the api to that country.
    // make it so that the users country of travel updates the text box to have that currency. Will need a map of country+currency potentially.

    private fun textView(rates: JSONObject, amount: Double, baseCurrency: String) {
        runOnUiThread {

            binding.convert.text = String.format("%s: %.2f" , "USD",  rates.getDouble("USD"))
/*
            binding.convert.text = String.format("USD: %.2f", rates.getDouble("USD"))

*/
            binding.gbp.text = String.format("%s: %.2f", baseCurrency, amount)

        }
    }

    private fun updateCurrency(choice : String){

        binding.convert.text = String.format("%s: %.2f" , userChoice, rates.getDouble("USD"))
        /*
                    binding.convert.text = String.format("USD: %.2f", rates.getDouble("USD"))

        */
        binding.gbp.text = String.format("%s: %.2f", baseCurrency, amount)

    }


}