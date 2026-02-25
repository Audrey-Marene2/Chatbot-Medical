package com.example.medassist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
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

class ResultActivity : AppCompatActivity() {

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    private var prediction: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Initialisation de la Toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Activer la flèche de retour
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Résultat de Prédiction"

        // Récupérer la prédiction à partir de l'Intent (si disponible)
        prediction = intent.getStringExtra("prediction")

        val predictionTextView = findViewById<TextView>(R.id.prediction_text_view)
        predictionTextView.text = prediction ?: "Aucune prédiction disponible"

        // Initialisation des vues
        val detailTextView = findViewById<TextView>(R.id.detail_text_view)
        val buttonCauses = findViewById<Button>(R.id.button_causes)
        val buttonTreatment = findViewById<Button>(R.id.button_treatment)
        val buttonPrevention = findViewById<Button>(R.id.button_prevention)
        val buttonComplications = findViewById<Button>(R.id.button_complications)
        val buttonOk = findViewById<Button>(R.id.button_ok)

        // Actions des boutons pour récupérer les détails de la maladie
        buttonCauses.setOnClickListener { fetchDetails("Causes", detailTextView) }
        buttonTreatment.setOnClickListener { fetchDetails("Traitements", detailTextView) }
        buttonPrevention.setOnClickListener { fetchDetails("Préventions", detailTextView) }
        buttonComplications.setOnClickListener { fetchDetails("Complications", detailTextView) }

        // Bouton "OK" qui redirige vers GoodRecoveryActivity
        buttonOk.setOnClickListener {
            val intent = Intent(this@ResultActivity, GoodRecoveryActivity::class.java)
            intent.putExtra("prediction", prediction)  // Passer la maladie prédite
            startActivity(intent)
            finish()  // Terminer ResultActivity
        }
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                // Retour à MainActivity sans perdre la prédiction
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("prediction", prediction)  // Passer la prédiction
                startActivity(intent)
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun fetchDetails(category: String, detailTextView: TextView) {
        val cleanPrediction = prediction?.split(":")?.getOrNull(1)?.trim()?.split(".")?.getOrNull(0)?.trim()

        if (cleanPrediction.isNullOrEmpty()) {
            Toast.makeText(this, "Nom de maladie introuvable", Toast.LENGTH_SHORT).show()
            return
        }

        val url = "http://10.0.2.2:5000/chatbot/details"
        val json = JSONObject().apply {
            put("categorie", category)
            put("maladie", cleanPrediction)
        }

        val mediaType = "application/json; charset=utf-8".toMediaType()
        val body = json.toString().toRequestBody(mediaType)

        val request = Request.Builder().url(url).post(body).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onResponse(call: Call, response: Response) {
                if (response.isSuccessful) {
                    val responseBody = response.body?.string()
                    val jsonResponse = JSONObject(responseBody ?: "{}")
                    val detail = jsonResponse.optString("reponse", "Aucun détail disponible")

                    runOnUiThread {
                        detailTextView.text = detail
                    }
                } else {
                    runOnUiThread {
                        Toast.makeText(
                            this@ResultActivity,
                            "Erreur serveur : ${response.code}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }

            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(
                        this@ResultActivity,
                        "Erreur de communication avec le serveur.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        })
    }
}
