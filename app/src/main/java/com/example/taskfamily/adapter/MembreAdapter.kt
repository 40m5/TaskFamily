package com.example.taskfamily.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskfamily.R
import com.example.taskfamily.model.Membre
import com.example.taskfamily.storage.JsonStorage
import com.example.taskfamily.ui.FormMembreActivity

class MembreAdapter(
    private val context: Context,
    private val membres: MutableList<Membre>
) : RecyclerView.Adapter<MembreAdapter.MembreViewHolder>() {

    class MembreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val prenomView: TextView = view.findViewById(R.id.prenomMembre)
        val btnModifier: Button = view.findViewById(R.id.btnModifierMembre)
        val btnSupprimer: Button = view.findViewById(R.id.btnSupprimerMembre)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MembreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_membre_taches, parent, false)
        return MembreViewHolder(view)
    }

    override fun getItemCount(): Int = membres.size

    override fun onBindViewHolder(holder: MembreViewHolder, position: Int) {
        val membre = membres[position]
        holder.prenomView.text = membre.prenom

        // Bouton Modifier
        holder.btnModifier.setOnClickListener {
            val intent = Intent(context, FormMembreActivity::class.java)
            intent.putExtra("MEMBRE_ID", membre.id)
            context.startActivity(intent)
        }

        // Bouton Supprimer
        holder.btnSupprimer.setOnClickListener {
            membres.removeAt(position)
            JsonStorage.saveMembres(context, membres)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, membres.size)
        }
    }
}



