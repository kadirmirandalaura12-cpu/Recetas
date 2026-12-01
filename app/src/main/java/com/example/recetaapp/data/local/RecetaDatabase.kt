package com.example.recetaapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FavoritoEntity::class], version = 1, exportSchema = false)
abstract class RecetaDatabase : RoomDatabase() {

    abstract fun favoritoDao(): FavoritoDao

    companion object {
        @Volatile
        private var instancia: RecetaDatabase? = null

        // Singleton: una sola instancia de la base de datos en toda la app
        fun obtener(context: Context): RecetaDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    RecetaDatabase::class.java,
                    "recetas.db"
                ).build().also { instancia = it }
            }
    }
}
