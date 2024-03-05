package com.example.co5225

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.co5225.databinding.ActivityhomeBinding
class ActivityHome : AppCompatActivity() {

    private lateinit var binding: ActivityhomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityhomeBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.defaultButton.setOnClickListener() {
            val intent = Intent(this, ActivityCurrency::class.java)
            ActivityCurrency.mode = 1
            startActivity(intent)
        }
        binding.parameterButton.setOnClickListener() {
            val intent = Intent(this, ActivityCurrency::class.java)
            ActivityCurrency.mode = 2
            startActivity(intent)
        }

    }


}