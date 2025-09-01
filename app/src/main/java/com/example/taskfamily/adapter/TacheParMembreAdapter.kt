package com.example.taskfamily.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskfamily.R
import com.example.taskfamily.model.Membre
import com.example.taskfamily.model.StatutTache
import com.example.taskfamily.model.Tache

class TacheParMembreAdapter(
    private val membres: List<Membre>,
    private val taches: List<Tache>,
    private val onStatutChange: (Tache, StatutTache) -> Unit, //  Enum au lieu de String
    private val onModifierMembre: (Membre) -> Unit,
    private val onSupprimerMembre: (Membre) -> Unit
) : RecyclerView.Adapter<TacheParMembreAdapter.MembreViewHolder>() {

    class MembreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nomMembre: TextView = view.findViewById(R.id.prenomMembre)
        val avatarMembre: ImageView = view.findViewById(R.id.avatarMembre)
        val buttonModifier: Button = view.findViewById(R.id.btnModifierMembre)
        val buttonSupprimer: Button = view.findViewById(R.id.btnSupprimerMembre)
        val recyclerTaches: RecyclerView = view.findViewById(R.id.recyclerTachesMembre)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MembreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_membre_taches, parent, false)
        return MembreViewHolder(view)
    }

    override fun getItemCount(): Int = membres.size

    override fun onBindViewHolder(holder: MembreViewHolder, position: Int) {
        val membre = membres[position]

        holder.nomMembre.text = membre.prenom
        try {
            holder.avatarMembre.setBackgroundColor(android.graphics.Color.parseColor(membre.avatarColor))
        } catch (e: Exception) {
            holder.avatarMembre.setBackgroundColor(android.graphics.Color.GRAY)
        }

        // Boutons Modifier / Supprimer
        holder.buttonModifier.setOnClickListener { onModifierMembre(membre) }
        holder.buttonSupprimer.setOnClickListener { onSupprimerMembre(membre) }

        // RecyclerView des tâches de ce membre
        val tachesMembre = taches.filter { it.membreId == membre.id }.toMutableList()
        holder.recyclerTaches.layoutManager = LinearLayoutManager(holder.itemView.context)
        holder.recyclerTaches.adapter = TacheAdapter(tachesMembre, membres, onStatutChange)

    }
}







