package com.example.taskfamily.model


data class Membre(
    val id: Int,
    val prenom: String,
    val avatarColor: String = "#5C6BC0" // code hex ex : "#F44336"
)
