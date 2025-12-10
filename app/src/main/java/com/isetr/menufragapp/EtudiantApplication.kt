package com.isetr.menufragapp

import android.app.Application
import com.isetr.menufragapp.data.database.EtudiantDatabase
import com.isetr.menufragapp.data.repository.EtudiantRepository

/**
 * Application class pour l'injection des dépendances
 * Fournit le database et le repository à travers l'app
 */
class EtudiantApplication : Application() {

    // Lazy initialization du database
    val database by lazy { EtudiantDatabase.getDatabase(this) }

    // Lazy initialization du repository
    val repository by lazy { EtudiantRepository(database.etudiantDao()) }
}
