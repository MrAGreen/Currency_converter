package com.example.co5225

class CryptoApi(var id: String, var symbol: String, var currencySymbol: String, var type: String, var rateUsd: Double) {
    override fun toString(): String {
        return id
    }

}
