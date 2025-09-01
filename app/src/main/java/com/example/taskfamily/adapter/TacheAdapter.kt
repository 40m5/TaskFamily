package com.example.taskfamily.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.taskfamily.R
import com.example.taskfamily.model.Membre
import com.example.taskfamily.model.StatutTache
import com.example.taskfamily.model.Tache
import com.example.taskfamily.storage.JsonStorage
import com.example.taskfamily.ui.FormTachesActivity

class TacheAdapter(
    private val taches: MutableList<Tache>,
    private val membres: List<Membre>,
    private val onStatutChange: ((Tache, StatutTache) -> Unit)? = null
) : RecyclerView.Adapter<TacheAdapter.TacheViewHolder>() {

    class TacheViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nomMembre: TextView = itemView.findViewById(R.id.nomMembre)
        val titreTache: TextView = itemView.findViewById(R.id.titreTache)
        val jourTache: TextView = itemView.findViewById(R.id.jourTache)
        val btnAFaire: View = itemView.findViewById(R.id.btnAFaire)
        val btnEnCours: View = itemView.findViewById(R.id.btnEnCours)
        val btnFait: View = itemView.findViewById(R.id.btnFait)
        val btnModifier: Button = itemView.findViewById(R.id.btnModifierTache)
        val btnSupprimer: Button = itemView.findViewById(R.id.btnSupprimerTache)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TacheViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tache, parent, false)
        return TacheViewHolder(view)
    }

    override fun onBindViewHolder(holder: TacheViewHolder, position: Int) {
        val tache = taches[position]
        val membre = membres.find { it.id == tache.membreId }

        holder.nomMembre.text = membre?.prenom ?: "Inconnu"
        holder.titreTache.text = tache.titre
        holder.jourTache.text = "Jour : ${tache.jour}"

        updateButtons(holder, tache.statut)

        // Pastilles de statut
        holder.btnAFaire.setOnClickListener {
            updateStatut(position, StatutTache.A_FAIRE, holder)
        }
        holder.btnEnCours.setOnClickListener {
            updateStatut(position, StatutTache.EN_COURS, holder)
        }
        holder.btnFait.setOnClickListener {
            updateStatut(position, StatutTache.FAIT, holder)
        }

        // Modifier tâche
        holder.btnModifier.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, FormTachesActivity::class.java)
            intent.putExtra("TACHE_ID", tache.id)
            context.startActivity(intent)
        }

        // Supprimer tâche
        holder.btnSupprimer.setOnClickListener {
            val context = holder.itemView.context
            val allTaches = JsonStorage.loadTaches(context).toMutableList()
            val index = allTaches.indexOfFirst { it.id == tache.id }
            if (index != -1) {
                allTaches.removeAt(index)
                JsonStorage.saveTaches(context, allTaches)
                taches.removeAt(position)
                notifyItemRemoved(position)
                Toast.makeText(context, "Tâche supprimée", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = taches.size

    private fun updateStatut(position: Int, newStatut: StatutTache, holder: TacheViewHolder) {
        val tache = taches[position]
        val updated = tache.copy(statut = newStatut)
        taches[position] = updated

        val context = holder.itemView.context
        val allTaches = JsonStorage.loadTaches(context).toMutableList()
        val index = allTaches.indexOfFirst { it.id == tache.id }
        if (index != -1) {
            allTaches[index] = updated
            JsonStorage.saveTaches(context, allTaches)
        }

        //Appel du callback pour qu'il comprenne le changement du statut
        onStatutChange?.invoke(updated, newStatut)

        notifyItemChanged(position)
    }

    private fun updateButtons(holder: TacheViewHolder, statut: StatutTache) {
        holder.btnAFaire.alpha = if (statut == StatutTache.A_FAIRE) 1f else 0.5f
        holder.btnEnCours.alpha = if (statut == StatutTache.EN_COURS) 1f else 0.5f
        holder.btnFait.alpha = if (statut == StatutTache.FAIT) 1f else 0.5f
    }
}








