package com.example.co5225

import android.content.Context
import android.database.sqlite.SQLiteDatabase

class DataManager(context: Context) {
/*
    private val db: SQLiteDatabase = context.openOrCreateDatabase("CurrencySQL", Context.MODE_PRIVATE, null)
    init {


        val currencyCreateQuery = "CREATE TABLE IF NOT EXISTS `Currency` ( `base` TEXT NOT NULL PRIMARY KEY , `date` TEXT NOT NULL, `rates` JSONObject NOT NULL,`amount` FLOAT NOT NULL)"
*//*
        val cryptoCreateQuery = "CREATE TABLE IF NOT EXISTS `Crypto` ( `id` TEXT NOT NULL PRIMARY KEY , `symbol` TEXT NOT NULL, `currencySymbol` TEXT NOT NULL, `type` TEXT NOT NULL,`rateUsd` BIGDECIMAL NOT NULL,)"
*//*
        db.execSQL(currencyCreateQuery)
*//*
        db.execSQL(cryptoCreateQuery)
*//*
    }

    fun add(currency: Currency){
        val query = "INSERT INTO Currency (code, name) VALUES ('${Currency.code}',${Currency.name}')"
        db.execSQL(query)
    }

    fun addModules():List<Module>{
        val modules = mutableListOf<Module>()

        val cursor = db.rawQuery("SELECT * FROM Modules", null)
        if(cursor.moveToFirst()){
            do{
                val code = cursor.getString(cursor.getColumnIndexOrThrow("Code"))
                val name = cursor.getString(cursor.getColumnIndexOrThrow("Name"))
                val module = Module(code, name)
                modules.add(module)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return modules.sorted()
    }*/
}
