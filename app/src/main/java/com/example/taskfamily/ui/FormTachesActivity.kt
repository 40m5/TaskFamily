package com.example.taskfamily.ui

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.taskfamily.R
import com.example.taskfamily.model.Membre
import com.example.taskfamily.model.StatutTache
import com.example.taskfamily.model.Tache
import com.example.taskfamily.storage.JsonStorage

class FormTachesActivity : AppCompatActivity() {

    private var tacheId: Int = -1
    private lateinit var spinnerMembres: Spinner
    private lateinit var spinnerJour: Spinner
    private lateinit var editTitre: EditText
    private lateinit var buttonAjouter: Button
    private lateinit var buttonModifier: Button
    private lateinit var buttonSupprimer: Button
    private lateinit var buttonRetourAccueil: Button

    private lateinit var membres: MutableList<Membre>
    private lateinit var taches: MutableList<Tache>
    private val jours = listOf("Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi", "Dimanche")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_tache)

        // Récupération des vues
        spinnerMembres = findViewById(R.id.spinnerMembres)
        spinnerJour = findViewById(R.id.spinnerJour)
        editTitre = findViewById(R.id.editTitre)
        buttonAjouter = findViewById(R.id.buttonAjouter)
        buttonModifier = findViewById(R.id.buttonModifier)
        buttonSupprimer = findViewById(R.id.buttonSupprimer)
        buttonRetourAccueil = findViewById(R.id.buttonRetourAccueil)

        // Charger données JSON
        membres = JsonStorage.loadMembres(this).toMutableList()
        taches = JsonStorage.loadTaches(this).toMutableList()

        // Remplir le spinner des membres
        val noms = membres.map { it.prenom }
        spinnerMembres.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, noms)

        // Remplir le spinner des jours
        val adapterJours = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, jours)
        spinnerJour.adapter = adapterJours

        // Vérifier si on est en mode modification
        tacheId = intent.getIntExtra("TACHE_ID", -1)
        val tacheExistante = taches.find { it.id == tacheId }

        if (tacheExistante != null) {
            // Préremplir le formulaire
            editTitre.setText(tacheExistante.titre)

            // Sélectionner le membre
            val indexMembre = membres.indexOfFirst { it.id == tacheExistante.membreId }
            if (indexMembre != -1) spinnerMembres.setSelection(indexMembre)

            // Sélectionner le jour
            val indexJour = jours.indexOfFirst { it.equals(tacheExistante.jour, ignoreCase = true) }
            if (indexJour != -1) spinnerJour.setSelection(indexJour)

            buttonAjouter.visibility = View.GONE
            buttonModifier.visibility = View.VISIBLE
            buttonSupprimer.visibility = View.VISIBLE
        }

        // Gestion des clics
        buttonAjouter.setOnClickListener { ajouterTache() }
        buttonModifier.setOnClickListener { modifierTache() }
        buttonSupprimer.setOnClickListener { supprimerTache() }


        buttonRetourAccueil.setOnClickListener {
            finish()
        }
    }

    private fun ajouterTache() {
        val titre = editTitre.text.toString().trim()
        if (titre.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un titre", Toast.LENGTH_SHORT).show()
            return
        }

        val membreId = membres[spinnerMembres.selectedItemPosition].id
        val jour = spinnerJour.selectedItem.toString()
        val newId = if (taches.isEmpty()) 1 else (taches.maxOf { it.id } + 1)

        val nouvelleTache = Tache(
            id = newId,
            titre = titre,
            membreId = membreId,
            jour = jour,
            statut = StatutTache.A_FAIRE
        )

        taches.add(nouvelleTache)
        JsonStorage.saveTaches(this, taches)

        Toast.makeText(this, "Tâche ajoutée", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun modifierTache() {
        val tacheExistante = taches.find { it.id == tacheId } ?: return
        val titre = editTitre.text.toString().trim()
        if (titre.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un titre", Toast.LENGTH_SHORT).show()
            return
        }

        val membreId = membres[spinnerMembres.selectedItemPosition].id
        val jour = spinnerJour.selectedItem.toString()
        val index = taches.indexOfFirst { it.id == tacheId }

        taches[index] = tacheExistante.copy(
            titre = titre,
            membreId = membreId,
            jour = jour
        )

        JsonStorage.saveTaches(this, taches)
        Toast.makeText(this, "Tâche modifiée", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun supprimerTache() {
        val tacheExistante = taches.find { it.id == tacheId } ?: return
        taches.remove(tacheExistante)
        JsonStorage.saveTaches(this, taches)
        Toast.makeText(this, "Tâche supprimée", Toast.LENGTH_SHORT).show()
        finish()
    }
}



