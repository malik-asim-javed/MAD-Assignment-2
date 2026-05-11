package com.example.mad_assignment_no_2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            // Empty Fields Validation
            if (email.isEmpty() || password.isEmpty()) {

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
                    "Invalid Email Format",
                    Toast.LENGTH_SHORT
                ).show()

            }

            else {

                val sharedPreferences =
                    getSharedPreferences("UserData", MODE_PRIVATE)

                val savedEmail =
                    sharedPreferences.getString("email", "")

                val savedPassword =
                    sharedPreferences.getString("password", "")

                if (email == savedEmail && password == savedPassword) {

                    Toast.makeText(
                        this,
                        "Login Successful",
                        Toast.LENGTH_SHORT
                    ).show()

                }

                else {

                    Toast.makeText(
                        this,
                        "Wrong Email or Password",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            }
        }
    }
}