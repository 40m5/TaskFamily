package com.example.taskfamily.storage

import android.content.Context
import com.example.taskfamily.model.Membre
import com.example.taskfamily.model.StatutTache
import com.example.taskfamily.model.Tache
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * JsonStorage gère la sauvegarde et le chargement
 * des données (membres et tâches) dans des fichiers JSON
 * dans la mémoire interne de l'application.
 */

object JsonStorage {
    private const val FILE_MEMBRES = "membres.json"
    private const val FILE_TACHES = "taches.json"

    // Sauvegarder la liste des membres

    fun saveMembres(context: Context, membres: List<Membre>) {
        val json = Gson().toJson(membres)
        context.openFileOutput(FILE_MEMBRES, Context.MODE_PRIVATE).use { it.write(json.toByteArray()) }
    }

    // Charger la liste des membres

    fun loadMembres(context: Context): List<Membre> {
        return try {
            val json = context.openFileInput(FILE_MEMBRES).bufferedReader().readText()
            Gson().fromJson(json, object : TypeToken<List<Membre>>() {}.type)
        } catch (e: Exception) {
            // Si aucun fichier n'existe, renvoyer une liste par défaut

            val defaultMembres = listOf(Membre(1, "Emma", "#FF9800"), Membre(2, "Léo", "#4CAF50"))
            saveMembres(context, defaultMembres)
            defaultMembres
        }
    }
    // Sauvegarder la liste des tâches

    fun saveTaches(context: Context, taches: List<Tache>) {
        val json = Gson().toJson(taches)
        context.openFileOutput(FILE_TACHES, Context.MODE_PRIVATE).use { it.write(json.toByteArray()) }
    }

    // Charger la liste des tâches

    fun loadTaches(context: Context): List<Tache> {
        return try {
            val json = context.openFileInput(FILE_TACHES).bufferedReader().readText()
            Gson().fromJson(json, object : TypeToken<List<Tache>>() {}.type)
        } catch (e: Exception) {
            val defaultTaches = listOf(
                Tache(1, "Sortir la poubelle", 1, "mardi", StatutTache.A_FAIRE),
                Tache(2, "Mettre la table", 2, "mardi", StatutTache.FAIT)
            )
            saveTaches(context, defaultTaches)
            defaultTaches
        }
    }
}



