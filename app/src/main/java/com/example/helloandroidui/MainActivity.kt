package com.example.helloandroidui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.content.Intent // Import for navigation
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val clickMeButton: Button = findViewById(R.id.clickMeButton)
        val nameEditText: EditText = findViewById(R.id.nameEditText)

        // Set the click listener to handle input and navigation
        clickMeButton.setOnClickListener {

            val userName = nameEditText.text.toString()

            // Personalized Toast message
            if (userName.isBlank()) {
                Toast.makeText(this, "Please enter your name!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Stop execution if input is missing
            } else {
                Toast.makeText(this, "Hello, $userName! Navigating...", Toast.LENGTH_SHORT).show()
            }

            // Improvement 3: Navigate using an Intent
            val intent = Intent(this, ImprovedActivity::class.java)

            // Pass the user name to the next activity
            intent.putExtra("USER_NAME", userName)

            startActivity(intent)
        }
    }
}