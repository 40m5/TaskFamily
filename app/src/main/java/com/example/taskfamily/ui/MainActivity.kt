package com.example.taskfamily.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.taskfamily.R
import java.text.SimpleDateFormat
import java.util.*
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    // Déclaration des éléments d'UI
    private lateinit var dateTextView: TextView
    private lateinit var btnJour: Button
    private lateinit var btnMembre: Button
    private lateinit var btnMembres: Button
    private lateinit var btnAjouterTache: Button
    private lateinit var btnPartagerPlanning: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)  // Lie le layout XML à cette activité

        // Récupération des vues par ID
        dateTextView = findViewById(R.id.dateTextView)
        btnJour = findViewById(R.id.btnJour)
        btnMembre = findViewById(R.id.btnMembre)
        btnMembres = findViewById(R.id.btnMembres)
        btnAjouterTache = findViewById(R.id.btnAjouterTache)
        btnPartagerPlanning = findViewById(R.id.btnPartagerPlanning)

        // Affichage de la date du jour
        val date = SimpleDateFormat("EEEE dd MMMM yyyy", Locale.FRENCH).format(Date())
        dateTextView.text = "Aujourd’hui nous sommes : ${date.replaceFirstChar { it.uppercase() }}"

        // Navigation vers la page "Vue par jour"
        btnJour.setOnClickListener {
            startActivity(Intent(this, JourActivity::class.java))
        }

        // Navigation vers la page "Vue par membre"
        btnMembre.setOnClickListener {
            startActivity(Intent(this, MembreActivity::class.java))
        }

        // Navigation vers la liste/gestion des membres
        btnMembres.setOnClickListener {
            startActivity(Intent(this, MembresActivity::class.java))
        }

        // Navigation vers l'écran d'ajout/modification de tâche
        btnAjouterTache.setOnClickListener {
            startActivity(Intent(this, FormTachesActivity::class.java))
        }

        // Navigation vers la page de partage du planning
        btnPartagerPlanning.setOnClickListener {
            startActivity(Intent(this, PartageActivity::class.java))
        }
    }
}




