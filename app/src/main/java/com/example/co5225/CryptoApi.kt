package com.example.co5225

import java.math.BigDecimal

class CryptoApi(var id: String, var symbol: String, var currencySymbol: String, var type: String, var rateUsd: BigDecimal) {
    override fun toString(): String {
        return id
    }
}



/*
class CryptoApi {

    var id: String
    var symbol: String
    var name: String
    var rateUsd: Double

    constructor(id: String, symbol: String, name: String, rateUsd: Double) {
        this.id = id
        this.symbol = symbol
        this.name = name
        this.rateUsd = rateUsd
    }
}
*/
