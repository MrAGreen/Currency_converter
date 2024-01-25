package com.example.co5225

import android.widget.Toast

class Countries {

    val countryMap = mapOf(
     "Albania" to "LEK",
     "Australia" to "AUD",
     "Austria" to "EUR",
     "Belgium" to "EUR",
     "Brazil" to "BRL",
     "Bulgaria" to "BGN",
     "Canada" to "CAD",
     "China" to "CNY",
     "Croatia" to "EUR",
     "Czech_Republic" to "CZK",
     "Denmark" to "DKK",
     "Estonia" to "EUR",
     "Finland" to "EUR",
     "France" to "EUR",
     "Germany" to "EUR",
     "Greece" to "EUR",
     "Hong_Kong" to "HKD",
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
     "New_Zealand" to "NZD",
     "Norway" to "NOK",
     "Philippines" to "PHP",
     "Poland" to "PLN",
     "Portugal" to "EUR",
     "Romania" to "RON",
     "Russia" to "RUB",
     "Singapore" to "SGD",
     "Slovakia" to "EUR",
     "Slovenia" to "EUR",
     "South_Africa" to "ZAR",
     "South_Korea" to "KRW",
     "Spain" to "EUR",
    "Sweden" to "SEK",
    "Switzerland" to "CHF",
    "Thailand" to "THB",
    "Turkey" to "TRY",
    "United_Kingdom" to "GBP",
    "United_States" to "USD")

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
    val albania : String = "LEK",
    val australia = "AUD",
    val austria = "EUR",
    val belgium = "EUR",
    val brazil = "BRL",
    val bulgaria = "BGN",
    val canada = "CAD",
    val china = "CNY",
    val croatia = "EUR",
    val czech_Republic = "CZK",
    val denmark = "DKK",
    val estonia = "EUR",
    val finland = "EUR",
    val france = "EUR",
    val germany = "EUR",
    val greece = "EUR",
    val hong_Kong = "HKD",
    val hungary = "HKF",
    val iceland = "ISK",
    val india = "INR",
    val indonesia = "IDR",
    val ireland = "EUR",
    val israel = "ILS",
    val italy = "EUR",
    val japan = "JPY",
    val latvia = "EUR",
    val lithuania = "EUR",
    val luxembourg = "EUR",
    val malaysia = "MYR",
    val mexico = "MXN",
    val netherlands = "EUR",
    val new_Zealand = "NZD",
    val norway = "NOK",
    val philippines = "PHP",
    val poland = "PLN",
    val portugal = "EUR",
    val romania = "RON",
    val russia = "RUB",
    val singapore = "SGD",
    val slovakia = "EUR",
    val slovenia = "EUR",
    val south_Africa = "ZAR",
    val south_Korea = "KRW",
    val spain = "EUR",
    val sweden = "SEK",
    val switzerland = "CHF",
    val thailand = "THB",
    val turkey = "TRY",
    val united_Kingdom = "GBP",
    val united_States = "USD",
*/

}