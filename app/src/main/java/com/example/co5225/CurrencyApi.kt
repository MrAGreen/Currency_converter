package com.example.co5225

import org.json.JSONObject
class CurrencyApi(var base: String, var date: String, var rates: JSONObject, var amount: Double) {
}
/*
class CurrencyApi {
    var base: String
    var date: String
    var rates: JSONObject
    var amount: Double
    constructor(base: String, date: String, rates: JSONObject, amount: Double) {
        this.base = base
        this.date = date
        this.rates = rates
        this.amount = amount
    }
}
*/

