package com.isetr.menufragapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity représentant un étudiant dans la base de données Room
 */
@Entity(tableName = "etudiant_table")
data class Etudiant(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nom: String,
    val mail: String,
    val classe: String
)
