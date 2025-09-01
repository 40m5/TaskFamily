package com.example.taskfamily.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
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
        setContentView(R.layout.activity_membres)

        // Bouton retour vers le menu
        findViewById<ImageButton>(R.id.buttonMenu).setOnClickListener {
            finish()
        }

        // Initialisation RecyclerView
        recyclerView = findViewById(R.id.recyclerViewMembres)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Bouton + pour ajouter un membre
        findViewById<FloatingActionButton>(R.id.fabAjouterMembre).setOnClickListener {
            val intent = Intent(this, FormMembreActivity::class.java)
            startActivity(intent)
        }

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
                intent.putExtra("MEMBRE_ID", membre.id) // ⚠️ clé corrigée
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


