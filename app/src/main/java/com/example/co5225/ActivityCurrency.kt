package com.example.co5225

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.co5225.databinding.ActivitycurrencyBinding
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
class ActivityCurrency : AppCompatActivity() {

    private lateinit var binding: ActivitycurrencyBinding
    //mode allows the user to choose between searching an amount or having the defualt set to 0
    companion object { var mode = 0 }
    //simple spinner
    private lateinit var spinner: Spinner
    //function turns the spinner position into a valid currency code and saves it as userchoice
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
        fetchData(apiString)
        modeSelect(mode)
        //hide the button for the second activity so that we cannot progress until the first api has been used
        hideButtonActivity()
        //populate the spinner with my countries
        val selectedCountry = resources.getStringArray(R.array.countries)
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, selectedCountry)
        binding.spinner.adapter = spinnerAdapter
        binding.spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                userChoice = countries.countryChecker(selectedCountry[position])
                //created a default position on the spinner so the user has to change it to search
                //the toast should not display that they have selected this
                if(position != 0){
                Toast.makeText(
                    this@ActivityCurrency,
                    getString(R.string.selected_item) + " " +
                            "" + selectedCountry[position], Toast.LENGTH_SHORT).show()
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {
                Toast.makeText(this@ActivityCurrency, "Please Select a country", Toast.LENGTH_LONG)
                    .show()
            }
        }
        //button to make a request
        binding.button.setOnClickListener {
            makeRequest()
        }
        //button to swap activity
        binding.buttonSecondActivity.setOnClickListener() {
            val intent = Intent(this, ActivityCrypto::class.java)
            intent.putExtra("CurrencyResult", result)
            intent.putExtra("ConversionResult", conversionResult)
            intent.putExtra("UserChoice", userChoice)
            startActivity(intent)
        }
    }
    private fun fetchData(urlString: String) {
        //hide the button during api search so that the user cannot search again before its completed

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
                    Thread.sleep(10000)
                    runOnUiThread(){
                        enableButtonSearch()
                    }
                } else {
                    updateTextView("the server returned an error: $responseCode \nTry selecting a country and/or amount to enter")
                }
            } catch (e: IOException) {
                updateTextView("Error: $e")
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
        runOnUiThread(){
            binding.button.isClickable = false
        }
    }

    private fun enableButtonSearch() {
        runOnUiThread(){
        binding.button.isClickable = true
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
        showButtonActivity()

        //adapted from Muncey, 2024
        currencyApi?.let { updateCurrency(it) }
        //end of adapted code
    }
    private fun updateTextView(error: String) {
        runOnUiThread{
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            enableButtonSearch()

        }
    }

    //if user has selected mode 1 to use the app without parameters then we hide the num inputs and text
    //if we want to select mode 2 we bring them back if the user has backed out of mode 1 and wants to use mode 2
    private fun modeSelect(mode: Int){
        if(Companion.mode == 1){
            binding.numInput.visibility = View.INVISIBLE;
            binding.enterAmount.visibility = View.INVISIBLE
        }
        if(Companion.mode == 2){
            binding.numInput.visibility = View.VISIBLE;
            binding.enterAmount.visibility = View.VISIBLE
        }
    }

    private fun hideButtonActivity() {
        runOnUiThread(){
            binding.buttonSecondActivity.visibility = View.INVISIBLE
        }
    }
    private fun showButtonActivity() {
        runOnUiThread(){
            binding.buttonSecondActivity.visibility = View.VISIBLE
        }
    }

}




