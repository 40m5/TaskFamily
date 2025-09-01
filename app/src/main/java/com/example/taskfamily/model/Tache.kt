package com.example.taskfamily.model

data class Tache(
    val id: Int,
    val titre: String,
    val membreId: Int,
    val jour: String,
    val statut: StatutTache
)

