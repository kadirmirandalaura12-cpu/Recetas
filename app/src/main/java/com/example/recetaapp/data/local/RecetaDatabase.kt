package com.example.recetaapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [FavoritoEntity::class, RecetaCacheEntity::class],
    version = 2,
    exportSchema = false
)
abstract class RecetaDatabase : RoomDatabase() {

    abstract fun favoritoDao(): FavoritoDao
    abstract fun recetaCacheDao(): RecetaCacheDao

    companion object {
        @Volatile
        private var instancia: RecetaDatabase? = null

        // De la versión 1 a la 2: se crea la tabla nueva sin tocar los favoritos
        private val MIGRACION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `recetas_cache` (" +
                        "`id` TEXT NOT NULL, " +
                        "`nombre` TEXT NOT NULL, " +
                        "`imagen` TEXT NOT NULL, " +
                        "`categoria` TEXT NOT NULL, " +
                        "`tipo` TEXT NOT NULL, " +
                        "PRIMARY KEY(`id`))"
                )
            }
        }

        // Singleton: una sola instancia de la base de datos en toda la app
        fun obtener(context: Context): RecetaDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    RecetaDatabase::class.java,
                    "recetas.db"
                )
                    .addMigrations(MIGRACION_1_2)
                    .build()
                    .also { instancia = it }
            }
    }
}
