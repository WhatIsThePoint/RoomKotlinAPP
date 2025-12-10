package com.isetr.menufragapp.data

import com.google.gson.annotations.SerializedName

/**
 * Modèle de données pour un étudiant.
 * Adapté pour correspondre à la structure JSON de l'API
 */
data class Etudiant(
    @SerializedName("cin")
    val identifiant: String,

    @SerializedName("filiere")
    val classe: String,

    @SerializedName("email")
    val email: String,

    // Champs supplémentaires selon l'API
    @SerializedName("nom")
    val nom: String? = null,

    @SerializedName("prenom")
    val prenom: String? = null,

    @SerializedName("dateNaissance")
    val dateNaissance: String? = null,

    @SerializedName("id")
    val id: Long? = null
)