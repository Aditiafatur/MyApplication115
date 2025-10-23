package com.example.myapplication115

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication115.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitButton.setOnClickListener {
            val fullName = binding.inputFullName.text.toString()
            val username = binding.inputUsername.text.toString()
            val age = binding.inputAge.text.toString()
            val email = binding.inputEmail.text.toString()
            val password = binding.inputPassword.text.toString()
            val confirmPassword = binding.inputConfirmPassword.text.toString()
            val gender = if (binding.radioMale.isChecked) "Laki-laki" else "Perempuan"

            if (password == confirmPassword) {
                val intent = Intent(this, ResultActivity::class.java).apply {
                    putExtra("FULLNAME", fullName)
                    putExtra("USERNAME", username)
                    putExtra("AGE", age)
                    putExtra("EMAIL", email)
                    putExtra("GENDER", gender)
                }
                startActivity(intent)
            } else {
                binding.inputConfirmPassword.error = "Password tidak cocok"
            }
        }
    }
}
