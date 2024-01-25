package com.example.co5225

import org.json.JSONObject
import java.util.Date

class ApiCall(
    var base: Double,
    var date: Date,
    var rates: JSONObject,
    var currency: Currencies
)