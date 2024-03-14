package com.example.co5225

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.co5225.databinding.ActivitycurrencyBinding
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection

class ActivityCurrency : AppCompatActivity() {

    private lateinit var binding: ActivitycurrencyBinding
    //mode allows the user to choose between searching an amount or having the default set to 0
    companion object { var mode = 0 }
    //function turns the spinner position into a valid currency code and saves it as user choice
    private lateinit var userChoice: String
    //initialise all my variables
    private val countries = Countries()
    private var currencyApi: CurrencyApi? = null
    private var apiString = "https://api.frankfurter.app/latest?base=GBP&amount=10"
    private var userAmount : Int = 10
    private var conversionResult : Double = 0.0
    private var result : Double = 0.0
    private lateinit var currentDate : String
    private lateinit var modeTwoAmount: Editable

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivitycurrencyBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        //disable button by default so that the user cannot search until an api has been called
        disableButtonSearch()
        //hide the button for the second activity so that we cannot progress until the first api has been used
        hideButtonActivity()
        fetchData(apiString)
        //select mode for parameter mode or not
        modeSelect()

        //populate the spinner with my countries
        //code adapted from //https://www.geeksforgeeks.org/spinner-in-kotlin/, 2024
        val selectedCountry = resources.getStringArray(R.array.countries)
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, selectedCountry)
        binding.spinner.adapter = spinnerAdapter
        binding.spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                userChoice = countries.countryChecker(selectedCountry[position])
                //created a default position on the spinner so the user has to change it to search
            }
        //end of adapted code
            override fun onNothingSelected(parent: AdapterView<*>) {
                Toast.makeText(this@ActivityCurrency, "Please Select a country", Toast.LENGTH_LONG)
                    .show()
            }
        }
        //button to make a request
        //code adapted from https://developer.android.com/reference/kotlin/android/widget/Button, 2024
        binding.button.setOnClickListener {
            Toast.makeText(this@ActivityCurrency, "Requesting Currency Api", Toast.LENGTH_LONG).show()
            makeRequest()
        }
        //button to swap activity
        binding.buttonSecondActivity.setOnClickListener {
            val intent = Intent(this, ActivityCrypto::class.java)
            //need to pass these variables into the second activity in order to link APIs between activity
            intent.putExtra("CurrencyResult", result)
            intent.putExtra("ConversionResult", conversionResult)
            intent.putExtra("UserChoice", userChoice)
            startActivity(intent)
        }
    }
    private fun fetchData(urlString: String) {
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
                    val base = data.getString("base")
                    val date = data.getString("date")
                    currentDate = "Currency API last updated on $date"
                    val rates: JSONObject = data.getJSONObject("rates")
                    val amount = data.getDouble("amount")
                    currencyApi = CurrencyApi(base, date, rates, amount)
                    defaultTextView(currencyApi!!)
                    result = rates.getDouble("USD")
                    conversionResult = amount
                    //Re-enable the buttons upon successful api call
                    runOnUiThread {
                        enableButtonSearch()
                        showButtonActivity()
                    }
                } else {
                    updateTextView("error: $responseCode \n Try selecting a country and/or amount to enter")
                }
            } catch (e: IOException) {
                updateTextView("Unable to retrieve data, Please try again")
            }
        }.start()
    }

    private fun defaultTextView(currencyApi: CurrencyApi) {
        runOnUiThread {
            binding.gbp.text = String.format("%s: %.2f", currencyApi.base, currencyApi.amount)
            binding.usd.text = String.format("%s: %.2f", "USD ", currencyApi.rates.getDouble("USD"))
            binding.date.text = currentDate
        }
    }

    private fun updateCurrency(currencyApi: CurrencyApi) {
        runOnUiThread {
            try {
                    binding.gbp.text = String.format("%s: %.2f", currencyApi.base, currencyApi.amount)
                    binding.usd.text = String.format("%s: %.2f", "USD ", currencyApi.rates.getDouble("USD"))
            } catch (e: JSONException) {
                Toast.makeText(this, "Can't find $userChoice in rates", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun disableButtonSearch() {
        runOnUiThread {
            binding.button.isEnabled = false
            binding.button.isClickable = false
            binding.buttonSecondActivity.isEnabled = false
            binding.buttonSecondActivity.isClickable = false
        }
    }
    private fun enableButtonSearch() {
        runOnUiThread {
            binding.button.isEnabled = true
            binding.button.isClickable = true
            binding.buttonSecondActivity.isEnabled = true
            binding.buttonSecondActivity.isClickable = true
        }
    }
    private fun makeRequest() {
        if(mode == 1){
            apiString = "https://api.frankfurter.app/latest?base=$userChoice&amount=$userAmount"
        }
        if(mode == 2){
            modeTwoAmount = binding.numInput.text
            apiString = "https://api.frankfurter.app/latest?base=$userChoice&amount=$modeTwoAmount"
        }
        disableButtonSearch()
        fetchData(apiString)
        //adapted from Muncey, 2024
        currencyApi?.let { updateCurrency(it) }
        //end of adapted code
    }
    private fun updateTextView(error: String) {
        runOnUiThread{
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            enableButtonSearch()
            hideButtonActivity()
        }
    }

    //if user has selected mode 1 to use the app without parameters then we hide the num inputs and text
    //if we want to select mode 2 we bring them back if the user has backed out of mode 1 and wants to use mode 2
    private fun modeSelect(){
        if(mode == 1){
            binding.numInput.visibility = View.INVISIBLE
            binding.enterAmount.visibility = View.INVISIBLE
        }
        if(mode == 2){
            binding.numInput.visibility = View.VISIBLE
            binding.enterAmount.visibility = View.VISIBLE
        }
    }

    //hiding the button for the second activity so that the user cannot go to it without having variables to compare
    private fun hideButtonActivity() {
        runOnUiThread {
            binding.buttonSecondActivity.visibility = View.INVISIBLE
        }
    }
    private fun showButtonActivity() {
        runOnUiThread {
            binding.buttonSecondActivity.visibility = View.VISIBLE
        }
    }

}




