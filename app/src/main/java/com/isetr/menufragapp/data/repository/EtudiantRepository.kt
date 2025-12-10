package com.isetr.menufragapp.data.repository

import androidx.lifecycle.LiveData
import com.isetr.menufragapp.data.dao.EtudiantDao
import com.isetr.menufragapp.data.model.Etudiant

/**
 * Repository qui centralise la logique métier et l'accès aux données
 */
class EtudiantRepository(private val dao: EtudiantDao) {

    val allEtudiants: LiveData<List<Etudiant>> = dao.getAllEtudiants()

    suspend fun insert(etudiant: Etudiant) = dao.insert(etudiant)

    suspend fun delete(etudiant: Etudiant) = dao.delete(etudiant)

    suspend fun update(etudiant: Etudiant) = dao.update(etudiant)

    fun search(query: String): LiveData<List<Etudiant>> =
        dao.searchEtudiants("%$query%")

    fun getById(id: Int): LiveData<Etudiant?> = dao.getEtudiantById(id)
}
