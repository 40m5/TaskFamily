package com.example.taskfamily.ui

import android.graphics.Color
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import com.example.taskfamily.R
import com.example.taskfamily.model.Membre
import com.example.taskfamily.storage.JsonStorage

class FormMembreActivity : AppCompatActivity() {

    private var selectedColor: String = "#FF9800" // couleur par défaut
    private var membreId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_membre)

        val editTextPrenom = findViewById<EditText>(R.id.editTextPrenom)
        val colorPicker = findViewById<LinearLayout>(R.id.colorPicker)
        val buttonAjouter = findViewById<Button>(R.id.buttonAjouter)
        val buttonModifier = findViewById<Button>(R.id.buttonModifier)
        val buttonSupprimer = findViewById<Button>(R.id.buttonSupprimer)
        val buttonRetourAccueil = findViewById<Button>(R.id.buttonRetourAccueil)

        // Charger les membres existants
        val membres = JsonStorage.loadMembres(this).toMutableList()

        // Vérifier si on est en mode "modification"
        membreId = intent.getIntExtra("membreId", -1)
        val membreExistant = membres.find { it.id == membreId }

        if (membreExistant != null) {
            // Mode modification
            editTextPrenom.setText(membreExistant.prenom)
            selectedColor = membreExistant.avatarColor
            buttonAjouter.visibility = View.GONE
            buttonModifier.visibility = View.VISIBLE
            buttonSupprimer.visibility = View.VISIBLE
        }

        // Génération des bulles de couleur
        val colors = listOf("#FF9800", "#F44336", "#4CAF50", "#2196F3", "#9C27B0")
        colors.forEach { color ->
            val circle = View(this)
            val size = 80
            val params = LinearLayout.LayoutParams(size, size)
            params.setMargins(16, 0, 16, 0)
            circle.layoutParams = params
            circle.setBackgroundColor(Color.parseColor(color))
            circle.background = ResourcesCompat.getDrawable(resources, R.drawable.avatar_circle, null)

            circle.setOnClickListener {
                selectedColor = color
                Toast.makeText(this, "Couleur sélectionnée", Toast.LENGTH_SHORT).show()
            }

            colorPicker.addView(circle)
        }

        // Ajouter un membre
        buttonAjouter.setOnClickListener {
            val prenom = editTextPrenom.text.toString().trim()
            if (prenom.isNotEmpty()) {
                val newId = if (membres.isEmpty()) 1 else (membres.maxOf { it.id } + 1)
                val nouveauMembre = Membre(newId, prenom, selectedColor)
                membres.add(nouveauMembre)
                JsonStorage.saveMembres(this, membres)
                finish()
            } else {
                Toast.makeText(this, "Veuillez entrer un prénom", Toast.LENGTH_SHORT).show()
            }
        }

        // Modifier un membre existant
        buttonModifier.setOnClickListener {
            val prenom = editTextPrenom.text.toString().trim()
            if (prenom.isNotEmpty() && membreExistant != null) {
                val index = membres.indexOfFirst { it.id == membreId }
                if (index != -1) {
                    membres[index] = membreExistant.copy(prenom = prenom, avatarColor = selectedColor)
                    JsonStorage.saveMembres(this, membres)
                    finish()
                }
            }
        }

        // Supprimer un membre existant
        buttonSupprimer.setOnClickListener {
            if (membreExistant != null) {
                membres.remove(membreExistant)
                JsonStorage.saveMembres(this, membres)
                finish()
            }
        }

        buttonRetourAccueil.setOnClickListener {
            // Crée un Intent vers MainActivity
            val intent = Intent(this, MainActivity::class.java)
            // Si MainActivity est déjà dans la pile, évite de la recréer
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
        }
    }
}




