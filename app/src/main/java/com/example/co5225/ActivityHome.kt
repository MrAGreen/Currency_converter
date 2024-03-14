package com.example.co5225

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.co5225.databinding.ActivityhomeBinding
class ActivityHome : AppCompatActivity() {

    private lateinit var binding: ActivityhomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityhomeBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        //mode 1 the user has no parameters to enter and can select any country with an amount of 10 of that currency
        binding.defaultButton.setOnClickListener {
            val intent = Intent(this, ActivityCurrency::class.java)
            ActivityCurrency.mode = 1
            startActivity(intent)
        }
        //mode 2 the user can enter an amount of their currency to convert
        binding.parameterButton.setOnClickListener {
            val intent = Intent(this, ActivityCurrency::class.java)
            ActivityCurrency.mode = 2
            startActivity(intent)
        }

        //simple dark mode switch for the user to change the theme from light to dark
        //code adapted from https://developer.android.com/develop/ui/views/theming/darktheme, 2024
        binding.DarkMode.setOnClickListener {
                if (binding.DarkMode.isChecked)
                {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                } else
                {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                }
        }
        //end of adapted code
    }
}