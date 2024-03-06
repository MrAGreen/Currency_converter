package com.example.co5225

import java.math.BigDecimal

class CryptoApi(var id: String, var symbol: String, var currencySymbol: String, var type: String, var rateUsd: BigDecimal) {
    override fun toString(): String {
        return id
    }

}
