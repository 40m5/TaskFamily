package com.example.taskfamily.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskfamily.R
import com.example.taskfamily.adapter.TacheAdapter
import com.example.taskfamily.model.StatutTache
import com.example.taskfamily.storage.JsonStorage

class JourFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var textViewTitre: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_jour, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewTachesJour)
        textViewTitre = view.findViewById(R.id.textViewTitreJour)

        // Récupère le jour passé en argument
        val jour = arguments?.getString(ARG_JOUR) ?: ""

        // Met à jour le titre depuis strings.xml
        textViewTitre.text = getString(R.string.titre_taches_jour, jour)

        // Charge les données
        val membres = JsonStorage.loadMembres(requireContext())
        val taches = JsonStorage.loadTaches(requireContext())

        // Filtrer uniquement les tâches de ce jour et trier
        val tachesFiltrees = taches.filter { it.jour.lowercase() == jour.lowercase() }
            .sortedWith(compareBy({ it.membreId }, { it.statut.ordinal }))

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = TacheAdapter(
            tachesFiltrees.toMutableList(),
            membres
        ) { tache, nouveauStatut ->
            // Mise à jour du statut dans le stockage
            val toutesLesTaches = JsonStorage.loadTaches(requireContext()).toMutableList()
            val index = toutesLesTaches.indexOfFirst { it.id == tache.id }
            if (index != -1) {
                toutesLesTaches[index] = toutesLesTaches[index].copy(statut = nouveauStatut)
                JsonStorage.saveTaches(requireContext(), toutesLesTaches)
            }
        }

        return view
    }

    companion object {
        private const val ARG_JOUR = "jour"

        fun newInstance(jour: String): JourFragment {
            val fragment = JourFragment()
            val args = Bundle()
            args.putString(ARG_JOUR, jour)
            fragment.arguments = args
            return fragment
        }
    }
}


