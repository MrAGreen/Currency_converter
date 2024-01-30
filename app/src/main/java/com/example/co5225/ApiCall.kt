package com.example.co5225

import org.json.JSONObject
import java.util.Date

class ApiCall {
    var base: String
    var date: String
    var rates: JSONObject
    var amount: Double
/*
    var s: String
*/

    constructor(base: String, date: String, rates: JSONObject, amount: Double,/* s: String*/) {
        this.base = base
        this.date = date
        this.rates = rates
        this.amount = amount
/*
        this.s = s
*/
    }


}
