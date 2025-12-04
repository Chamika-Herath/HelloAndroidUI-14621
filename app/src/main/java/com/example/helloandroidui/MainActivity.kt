package com.example.helloandroidui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val clickMeButton: Button = findViewById(R.id.clickMeButton)
        clickMeButton.setOnClickListener {

            Toast.makeText(this, "Button Clicked! ", Toast.LENGTH_SHORT).show()
        }
    }
}