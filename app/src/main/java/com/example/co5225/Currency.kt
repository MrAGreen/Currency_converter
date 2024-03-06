package com.example.co5225

class Currency(val code: String, val name: String){

    fun compareTo(other: Currency): Int {
        return code.compareTo(other.code)
    }

    override fun equals(other: Any?): Boolean {
        if (other is Currency){
            return code == other.code
        }
        return super.equals(other)
    }

    override fun toString(): String {
        return "$code: $name"
    }
}