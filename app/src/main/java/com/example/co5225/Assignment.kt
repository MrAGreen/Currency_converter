package com.example.co5225

import android.os.Build
import androidx.annotation.RequiresApi
import java.io.Serializable
import java.sql.Date
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class Assignment(var id: Int?, var title:String, var weight: Int, var deadline: Date, var module: Module) : Comparable<Assignment>, Serializable{

    override fun compareTo(other: Assignment): Int {
       return deadline.compareTo(other.deadline)
    }
    override fun equals(other: Any?): Boolean{
        if(other is Module){
            return deadline.equals(other.code)
        }
        return super.equals(other)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    val current = LocalDateTime.now()

    @RequiresApi(Build.VERSION_CODES.O)
    val formatter = DateTimeFormatter.ofPattern("dd-MM-yy")

    @RequiresApi(Build.VERSION_CODES.O)
    val formatted = current.format(formatter)

    @RequiresApi(Build.VERSION_CODES.O)
    override fun toString(): String{
        return formatted + "CO5225 Assignment title (25%)"
    }
}