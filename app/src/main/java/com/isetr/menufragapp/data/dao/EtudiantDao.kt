package com.isetr.menufragapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.isetr.menufragapp.data.model.Etudiant

/**
 * Data Access Object pour les opérations CRUD sur les étudiants
 */
@Dao
interface EtudiantDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(etudiant: Etudiant)

    @Delete
    suspend fun delete(etudiant: Etudiant)

    @Update
    suspend fun update(etudiant: Etudiant)

    @Query("SELECT * FROM etudiant_table ORDER BY id DESC")
    fun getAllEtudiants(): LiveData<List<Etudiant>>

    @Query("SELECT * FROM etudiant_table WHERE classe LIKE :searchQuery")
    fun searchEtudiants(searchQuery: String): LiveData<List<Etudiant>>

    @Query("SELECT * FROM etudiant_table WHERE id = :id")
    fun getEtudiantById(id: Int): LiveData<Etudiant?>
}
