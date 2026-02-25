package com.example.medassist

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.widget.Button

class GoodRecoveryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_good_recovery)

        // Initialiser la Toolbar avec la flèche de retour
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)  // Afficher la flèche de retour

        // Action du bouton "Retour"
        val buttonBack: Button = findViewById(R.id.button_back)
        buttonBack.setOnClickListener {
            val intent = Intent(this, IntroActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()  // Fermer GoodRecoveryActivity
        }
    }

    // Personnaliser l'action du bouton retour (flèche de retour dans la Toolbar)
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                // Lorsque la flèche de retour est cliquée, rediriger vers IntroActivity
                val intent = Intent(this, IntroActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                finish()  // Fermer GoodRecoveryActivity
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
