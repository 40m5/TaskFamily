package com.example.taskfamily.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskfamily.R
import com.example.taskfamily.adapter.TacheParMembreAdapter
import com.example.taskfamily.model.Membre
import com.example.taskfamily.model.Tache
import com.example.taskfamily.storage.JsonStorage
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MembreActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var membres: MutableList<Membre>
    private lateinit var taches: MutableList<Tache>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_membre)

        // Bouton retour à l’accueil
        findViewById<Button>(R.id.buttonRetourAccueil).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
        }

        // Initialisation RecyclerView
        recyclerView = findViewById(R.id.recyclerViewTachesMembre)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Chargement initial
        chargerDonnees()
    }

    override fun onResume() {
        super.onResume()
        // Recharge les données quand on revient sur l’écran
        chargerDonnees()
    }

    private fun chargerDonnees() {
        membres = JsonStorage.loadMembres(this).toMutableList()
        taches = JsonStorage.loadTaches(this).toMutableList()

        recyclerView.adapter = TacheParMembreAdapter(
            membres,
            taches,
            onStatutChange = { tache, nouveauStatut ->
                // Mise à jour du statut dans le JSON
                val listeTaches = JsonStorage.loadTaches(this).toMutableList()
                val index = listeTaches.indexOfFirst { it.id == tache.id }
                if (index != -1) {
                    listeTaches[index] = listeTaches[index].copy(statut = nouveauStatut)
                    JsonStorage.saveTaches(this, listeTaches)
                }
            },
            onModifierMembre = { membre ->
                val intent = Intent(this, FormMembreActivity::class.java)
                intent.putExtra("MEMBRE_ID", membre.id)
                startActivity(intent)
            },
            onSupprimerMembre = { membre ->
                membres.remove(membre)
                JsonStorage.saveMembres(this, membres)
                recyclerView.adapter?.notifyDataSetChanged()
            }
        )
    }
}



