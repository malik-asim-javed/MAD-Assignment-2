package com.example.mad_assignment_no_2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {

            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            // Empty Field Validation
            if (name.isEmpty() ||
                phone.isEmpty() ||
                email.isEmpty() ||
                password.isEmpty()) {

                Toast.makeText(
                    this,
                    "All fields are required",
                    Toast.LENGTH_SHORT
                ).show()

            }

            // Email Validation
            else if (!email.endsWith("@UCP.com")) {

                Toast.makeText(
                    this,
                    "Email must end with @UCP.com",
                    Toast.LENGTH_SHORT
                ).show()

            }

            // Password Validation
            else if (!password.contains(name)) {

                Toast.makeText(
                    this,
                    "Password must contain your name",
                    Toast.LENGTH_SHORT
                ).show()

            }

            else {

                val sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)

                val editor = sharedPreferences.edit()

                editor.putString("email", email)
                editor.putString("password", password)

                editor.apply()

                val userData =
                    "Name: $name\nPhone: $phone\nEmail: $email"

                Toast.makeText(
                    this,
                    userData,
                    Toast.LENGTH_LONG
                ).show()

                Toast.makeText(
                    this,
                    "Registered Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                finish()

            }
        }
    }
}