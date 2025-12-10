package com.isetr.menufragapp.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isetr.menufragapp.data.model.Etudiant
import com.isetr.menufragapp.data.repository.EtudiantRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * ViewModel pour gérer les données des étudiants avec Room
 */
class EtudiantViewModel(private val repository: EtudiantRepository) : ViewModel() {

    // Liste de tous les étudiants (observée automatiquement via Room)
    val allEtudiants: LiveData<List<Etudiant>> = repository.allEtudiants

    // Résultats de recherche
    private val _searchResults = MutableLiveData<List<Etudiant>>()
    val searchResults: LiveData<List<Etudiant>> = _searchResults

    // Étudiant sélectionné pour la navigation vers les détails
    private val _selectedEtudiant = MutableLiveData<Etudiant?>()
    val selectedEtudiant: LiveData<Etudiant?> = _selectedEtudiant

    // Message d'erreur
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    /**
     * Ajoute un nouvel étudiant
     */
    fun addEtudiant(etudiant: Etudiant) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.insert(etudiant)
                _errorMessage.postValue(null)
            } catch (e: Exception) {
                _errorMessage.postValue("Erreur lors de l'ajout: ${e.message}")
            }
        }
    }

    /**
     * Supprime un étudiant
     */
    fun deleteEtudiant(etudiant: Etudiant) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.delete(etudiant)
                _errorMessage.postValue(null)
            } catch (e: Exception) {
                _errorMessage.postValue("Erreur lors de la suppression: ${e.message}")
            }
        }
    }

    /**
     * Met à jour un étudiant
     */
    fun updateEtudiant(etudiant: Etudiant) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.update(etudiant)
                _errorMessage.postValue(null)
            } catch (e: Exception) {
                _errorMessage.postValue("Erreur lors de la mise à jour: ${e.message}")
            }
        }
    }

    /**
     * Recherche les étudiants par classe
     */
    fun setSearchQuery(query: String) {
        if (query.isBlank()) {
            // Si la requête est vide, on réinitialise les résultats
            _searchResults.value = emptyList()
            return
        }
        
        // Observer les résultats de recherche
        repository.search(query).observeForever { results ->
            _searchResults.postValue(results)
        }
    }

    /**
     * Sélectionne un étudiant pour afficher ses détails
     */
    fun selectEtudiant(etudiant: Etudiant?) {
        _selectedEtudiant.value = etudiant
    }

    /**
     * Efface le message d'erreur
     */
    fun clearError() {
        _errorMessage.value = null
    }
}