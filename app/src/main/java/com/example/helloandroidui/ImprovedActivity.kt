package com.example.helloandroidui


    import androidx.appcompat.app.AppCompatActivity
    import android.os.Bundle
    import android.widget.TextView

    class ImprovedActivity : AppCompatActivity() {

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_improved)

            val welcomeTextView: TextView = findViewById(R.id.welcomeMessageTextView)


            val userName = intent.getStringExtra("USER_NAME")


            if (userName.isNullOrEmpty()) {
                welcomeTextView.text = "Welcome to the Improved UI!"
            } else {
                welcomeTextView.text = "Hello, $userName! Great improvements!"
            }
        }
    }


