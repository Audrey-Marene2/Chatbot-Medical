package com.example.medassist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class IntroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intro)

        // Initialisation du bouton démarrer
        val startButton = findViewById<Button>(R.id.start_button)

        // Action du bouton
        startButton.setOnClickListener {
            // Redirige vers MainActivity pour entrer les symptômes
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()  // On termine l'IntroActivity pour ne pas revenir en arrière
        }
    }
}
