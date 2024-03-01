package com.example.co5225

import org.json.JSONObject

class CryptoApi {

    var id: String
    var symbol: String
    var name: String
    var priceUsd: Double

    constructor(id: String, symbol: String, name: String, priceUsd: Double) {
        this.id = id
        this.symbol = symbol
        this.name = name
        this.priceUsd = priceUsd
    }
}
