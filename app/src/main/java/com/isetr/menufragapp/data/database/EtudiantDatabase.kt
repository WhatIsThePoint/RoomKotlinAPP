package com.isetr.menufragapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.isetr.menufragapp.data.dao.EtudiantDao
import com.isetr.menufragapp.data.model.Etudiant

/**
 * Base de données Room avec pattern Singleton
 */
@Database(entities = [Etudiant::class], version = 1, exportSchema = false)
abstract class EtudiantDatabase : RoomDatabase() {

    abstract fun etudiantDao(): EtudiantDao

    companion object {
        @Volatile
        private var INSTANCE: EtudiantDatabase? = null

        fun getDatabase(context: Context): EtudiantDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EtudiantDatabase::class.java,
                    "etudiant_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
