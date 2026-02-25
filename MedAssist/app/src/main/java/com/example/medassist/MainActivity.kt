package com.example.medassist

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation des vues
        val symptomsEditText = findViewById<EditText>(R.id.symptoms_edit_text)
        val submitButton = findViewById<Button>(R.id.submit_button)
        val predictionTextView = findViewById<TextView>(R.id.prediction_text_view)

        // Vérifier si une prédiction a été envoyée via l'Intent
        val prediction = intent.getStringExtra("prediction")
        if (!prediction.isNullOrEmpty()) {
            // Afficher la prédiction reçue
            predictionTextView.text = prediction
        }

        // Toolbar avec retour en arrière
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Désactiver le bouton Soumettre au départ
        submitButton.isEnabled = false

        // Activer ou désactiver le bouton selon l'entrée de l'utilisateur
        symptomsEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                submitButton.isEnabled = !s.isNullOrBlank() && s.length > 2
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Action du bouton Soumettre
        submitButton.setOnClickListener {
            val symptoms = symptomsEditText.text.toString().trim()
            if (symptoms.isNotEmpty()) {
                fetchPrediction(symptoms)
            } else {
                Toast.makeText(this, "Veuillez entrer des symptômes valides", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Gérer le clic sur le bouton retour
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                // Rediriger vers IntroActivity
                val intent = Intent(this, IntroActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Fonction pour envoyer les symptômes et obtenir une prédiction
    private fun fetchPrediction(symptoms: String) {
        val url = "http://10.0.2.2:5000/chatbot/prediction"
        val json = JSONObject().apply { put("message", symptoms) }
        val body = json.toString().toRequestBody("application/json; charset=utf-8".toMediaType())

        val request = Request.Builder().url(url).post(body).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("MainActivity", "Erreur de connexion : ${e.message}")
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Erreur de connexion au serveur", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val responseData = response.body?.string()
                if (response.isSuccessful && responseData != null) {
                    try {
                        val jsonResponse = JSONObject(responseData)
                        val prediction = jsonResponse.getString("reponse")

                        runOnUiThread {
                            // Passer à l'activité suivante avec la prédiction
                            val intent = Intent(this@MainActivity, ResultActivity::class.java)
                            intent.putExtra("prediction", prediction)
                            startActivity(intent)
                        }
                    } catch (e: Exception) {
                        Log.e("MainActivity", "Erreur lors du traitement de la réponse : ${e.message}")
                        runOnUiThread {
                            Toast.makeText(this@MainActivity, "Erreur dans les données reçues", Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    Log.e("MainActivity", "Erreur du serveur : ${response.code}")
                    runOnUiThread {
                        Toast.makeText(this@MainActivity, "Erreur du serveur : ${response.code}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        })
    }
}
