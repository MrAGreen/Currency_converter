package com.example.co5225

import android.widget.Toast

class Countries {

    private val countryMap = mapOf(
        "Please Select a country" to "AAA",
        "Albania" to "LEK",
        "Australia" to "AUD",
        "Austria" to "EUR",
        "Belgium" to "EUR",
        "Brazil" to "BRL",
        "Bulgaria" to "BGN",
        "Canada" to "CAD",
        "China" to "CNY",
        "Croatia" to "EUR",
        "Czech Republic" to "CZK",
        "Denmark" to "DKK",
        "Estonia" to "EUR",
        "Finland" to "EUR",
        "France" to "EUR",
        "Germany" to "EUR",
        "Greece" to "EUR",
        "Hong Kong" to "HKD",
        "Hungary" to "HKF",
        "Iceland" to "ISK",
        "India" to "INR",
        "Indonesia" to "IDR",
        "Ireland" to "EUR",
        "Israel" to "ILS",
        "Italy" to "EUR",
        "Japan" to "JPY",
        "Latvia" to "EUR",
        "Lithuania" to "EUR",
        "Luxembourg" to "EUR",
        "Malaysia" to "MYR",
        "Mexico" to "MXN",
        "Netherlands" to "EUR",
        "New Zealand" to "NZD",
        "Norway" to "NOK",
        "Philippines" to "PHP",
        "Poland" to "PLN",
        "Portugal" to "EUR",
        "Romania" to "RON",
        "Singapore" to "SGD",
        "Slovakia" to "EUR",
        "Slovenia" to "EUR",
        "South Africa" to "ZAR",
        "South Korea" to "KRW",
        "Spain" to "EUR",
        "Sweden" to "SEK",
        "Switzerland" to "CHF",
        "Thailand" to "THB",
        "Turkey" to "TRY",
        "United Kingdom" to "GBP",
        "United States" to "USD")

    fun countryChecker(s: String): String{
        countryMap.forEach{
            entry ->
            if(entry.key == s)
            {
                return entry.value
            }

        }
        return ""
    }

/*
      var AUD : Double,
    var BGN : Double,
    var BRL : Double,
    var CAD : Double,
    var CHF : Double,
    var CNY : Double,
    var CZK : Double,
    var DKK : Double,
    var EUR : Double,
    var HKD : Double,
    var HRK : Double,
    var HUF : Double,
    var IDR : Double,
    var ILS : Double,
    var INR : Double,
    var ISK : Double,
    var JPY : Double,
    var KRW : Double,
    var MXN : Double,
    var MYR : Double,
    var NOK : Double,
    var NZD : Double,
    var PHP : Double,
    var PLN : Double,
    var RON : Double,
    var RUB : Double,
    var SEK : Double,
    var SGD : Double,
    var THB : Double,
    var TRY : Double,
    var USD : Double,
    var ZAR : Double,
*/

}