package com.example.taskfamily.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.taskfamily.R
import com.example.taskfamily.model.Tache
import com.example.taskfamily.storage.JsonStorage

class PartageActivity : AppCompatActivity() {

    private lateinit var textPlanningResume: TextView
    private lateinit var buttonPartager: Button
    private lateinit var buttonRetourAccueil: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_partage)

        // Récupération des vues
        textPlanningResume = findViewById(R.id.textPlanningResume)
        buttonPartager = findViewById(R.id.buttonPartager)
        buttonRetourAccueil = findViewById(R.id.buttonRetourAccueil)

        // Charger le planning depuis le stockage
        val taches = JsonStorage.loadTaches(this)
        val membres = JsonStorage.loadMembres(this)

        // Générer un résumé lisible
        val resume = if (taches.isEmpty()) {
            "Aucune tâche prévue pour le moment."
        } else {
            buildString {
                append("Planning des tâches :\n\n")
                val tachesParJour = taches.groupBy { it.jour }
                for ((jour, tachesDuJour) in tachesParJour) {
                    append("📅 $jour :\n")
                    tachesDuJour.forEach { tache ->
                        val membre = membres.find { it.id == tache.membreId }?.prenom ?: "Inconnu"
                        append("   - ${tache.titre} (pour $membre, statut: ${tache.statut})\n")
                    }
                    append("\n")
                }
            }
        }

        // Afficher le planning dans la zone texte
        textPlanningResume.text = resume

        // Action pour partager le planning
        buttonPartager.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_SUBJECT, "Planning familial")
            intent.putExtra(Intent.EXTRA_TEXT, resume)
            startActivity(Intent.createChooser(intent, "Partager le planning via"))
        }

        // Retour à l'accueil
        buttonRetourAccueil.setOnClickListener {
            finish()
        }
    }
}
