package com.isetr.menufragapp.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.network.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EtudiantViewModel : ViewModel() {

    // Liste des étudiants
    private val _etudiants = MutableLiveData<MutableList<Etudiant>>()
    val etudiants: LiveData<MutableList<Etudiant>> = _etudiants

    // Message d'erreur
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    // Étudiant sélectionné
    val etudiantSelectionne = MutableLiveData<Etudiant?>()

    // LiveData pour le résultat de l'ajout
    private val _addResult = MutableLiveData<Etudiant?>()
    val addResult: LiveData<Etudiant?> = _addResult

    init {
        // Charger la liste depuis l'API au démarrage
        getAllEtudiants()
    }

    /**
     * Récupère tous les étudiants depuis l'API
     */
    private fun getAllEtudiants() {
        _errorMessage.postValue(null)

        // Lancer la coroutine pour le travail réseau sur le thread I/O
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitInstance.api.getEtudiants()
                val errorMsg = "Erreur de serveur: ${response.code()}"

                if (response.isSuccessful && response.body() != null) {
                    val etudiantsList = response.body()!!

                    if (etudiantsList.isNotEmpty()) {
                        // Succès avec données
                        Log.d("API_CALL", "Liste étudiant trouvée.")
                        _etudiants.postValue(etudiantsList.toMutableList())
                        _errorMessage.postValue(null)
                    } else {
                        // Succès mais liste vide
                        Log.d("API_CALL", "Aucun étudiant trouvé.")
                        _etudiants.postValue(mutableListOf())
                        _errorMessage.postValue("Aucun étudiant trouvé.")
                    }
                } else {
                    // Erreur HTTP ou serveur non disponible
                    _errorMessage.postValue(errorMsg)
                    _etudiants.postValue(mutableListOf())
                    Log.e("API_CALL", errorMsg)
                }
            } catch (e: Exception) {
                // Erreur réseau ou parsing
                val errorMsg = "Erreur de connexion. Vérifiez l'URL de l'API."
                _errorMessage.postValue(errorMsg)
                _etudiants.postValue(mutableListOf())
                Log.e("API_CALL", "Erreur réseau/parsing: ${e.message}", e)
            }
        }
    }

    /**
     * Ajoute un nouvel étudiant via l'API
     */
    fun addNewEtudiant(newEtudiant: Etudiant) {
        _errorMessage.postValue(null)
        _addResult.postValue(null)

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitInstance.api.addEtudiant(newEtudiant)

                if (response.isSuccessful && response.body() != null) {
                    val createdEtudiant = response.body()
                    _addResult.postValue(createdEtudiant)

                    // Rafraîchir la liste après l'ajout
                    getAllEtudiants()
                } else {
                    val errorMsg = "Erreur lors de l'ajout (Code: ${response.code()})."
                    _errorMessage.postValue(errorMsg)
                    _addResult.postValue(null)
                    Log.e("API_CALL", errorMsg)
                }
            } catch (e: Exception) {
                val errorMsg = "Erreur réseau lors de l'ajout."
                _errorMessage.postValue(errorMsg)
                _addResult.postValue(null)
                Log.e("API_CALL", "Erreur réseau/parsing (POST): ${e.message}", e)
            }
        }
    }

    /**
     * Ancienne méthode addEtudiant - À garder pour compatibilité ou supprimer
     */
    fun addEtudiant(etudiant: Etudiant) {
        addNewEtudiant(etudiant)
    }

    /**
     * Sélectionne un étudiant
     */
    fun selectionnerEtudiant(etudiant: Etudiant) {
        etudiantSelectionne.value = etudiant
    }

    /**
     * Rafraîchit manuellement la liste
     */
    fun refreshEtudiants() {
        getAllEtudiants()
    }
}