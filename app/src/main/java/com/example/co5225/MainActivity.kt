package com.example.co5225

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import com.example.co5225.databinding.ActivityMainBinding
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.URL
import java.util.Scanner
import javax.net.ssl.HttpsURLConnection


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var spinner: Spinner
    private lateinit var userChoice: String
    val countries = Countries()
    var apiCall: ApiCall? = null

    private fun makeRequest(){
        Log.d("TEST","Make request button pressed")

        //todo: take logic from onItemSelectedListener and move here


        //todo: ensure a second request cannot be made until the first request has finished or failed
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        val amount = binding.numInput.id

        //https://developer.android.com/reference/kotlin/android/widget/ListView
        //https://developer.android.com/develop/ui/views/layout/declaring-layout#FillingTheLayout
        binding.buttonSecondActivity.setOnClickListener(){
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }

       /* val myStringArray = {"hello", E}
        val CryptoAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, myStringArray)*/

        //todo: make sure the request varies based on the currency selected

        //https://developer.android.com/reference/kotlin/android/widget/Button
        //https://www.geeksforgeeks.org/spinner-in-kotlin/
        val selectedCountry = resources.getStringArray(R.array.countries)

        val SpinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, selectedCountry)
        binding.spinner.adapter = SpinnerAdapter

        binding.spinner.onItemSelectedListener = object :
            AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View, position: Int, id: Long) {
                Toast.makeText(
                    this@MainActivity,
                    getString(R.string.selected_item) + " " +
                            "" + selectedCountry[position], Toast.LENGTH_SHORT
                ).show()

                val s = selectedCountry[position]
                userChoice = countries.countryChecker(s)
                //adapted from Muncey, 2024
                binding.button.setOnClickListener {
                    //end of adapted code

                    var amount = binding.numInput.text
                    var apiString =
                        "https://api.frankfurter.app/latest?base=$userChoice&amount=$amount"
                    fetchData(apiString)
                    makeRequest()
                    //adapted from Muncey, 2024
                    apiCall?.let { updateCurrency(it) }
                    //end of adapted code
                }
                if (apiCall == null) {
                    Toast.makeText(this@MainActivity, "apiCall is null", Toast.LENGTH_LONG).show()
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {
            }
        }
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
                    apiCall = ApiCall(base, date, rates, amount)
                    textView(apiCall!!)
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

    // make it so that when the user chooses the country they are from, the base currency will change the api to that country.
    // make it so that the users country of travel updates the text box to have that currency. Will need a map of country+currency potentially.

    private fun textView(apiCall: ApiCall) {
        runOnUiThread {
            binding.gbp.text = String.format("%s: %.2f", apiCall.base, apiCall.amount)
            binding.usd.text = String.format("%s: %.2f", "USD ", apiCall.rates.getDouble("USD"))
        }
    }

    private fun updateCurrency(apiCall: ApiCall){
        runOnUiThread {
            var currencyValue : Double? = null
            try {
                  currencyValue = apiCall.rates.getDouble(userChoice)
              } catch (e: JSONException){
                  Toast.makeText(this,"Can't fine $userChoice in rates", Toast.LENGTH_LONG).show()
              }
            if (currencyValue != null) {
            }
        }
    }
}

