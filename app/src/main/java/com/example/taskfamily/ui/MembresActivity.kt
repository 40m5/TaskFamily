package com.example.taskfamily.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskfamily.R
import com.example.taskfamily.adapter.MembreAdapter
import com.example.taskfamily.model.Membre
import com.example.taskfamily.storage.JsonStorage
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MembresActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var membres: MutableList<Membre>
    private lateinit var adapter: MembreAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_membres)

        // Initialisation RecyclerView
        recyclerView = findViewById(R.id.recyclerViewMembres)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Chargement des membres depuis le stockage JSON
        membres = JsonStorage.loadMembres(this).toMutableList()
        adapter = MembreAdapter(this, membres)
        recyclerView.adapter = adapter

        // Bouton pour ajouter un nouveau membre
        val fabAjouter: FloatingActionButton = findViewById(R.id.fabAjouterMembre)
        fabAjouter.setOnClickListener {
            val intent = Intent(this, FormMembreActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Recharge la liste des membres au retour de FormMembreActivity
        membres.clear()
        membres.addAll(JsonStorage.loadMembres(this))
        adapter.notifyDataSetChanged()
    }
}


