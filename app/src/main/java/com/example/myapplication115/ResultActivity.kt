package com.example.myapplication115

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication115.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra("FULLNAME")
        val username = intent.getStringExtra("USERNAME")
        val age = intent.getStringExtra("AGE")
        val email = intent.getStringExtra("EMAIL")
        val gender = intent.getStringExtra("GENDER")

        binding.textResult.text = """
            Full Name: $fullName
            Username: $username
            Age: $age
            Email: $email
            Gender: $gender
        """.trimIndent()
    }
}
