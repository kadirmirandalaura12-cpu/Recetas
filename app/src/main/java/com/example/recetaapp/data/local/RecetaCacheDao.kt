package com.example.recetaapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetaCacheDao {

    @Query("SELECT * FROM recetas_cache ORDER BY nombre ASC")
    fun observarTodas(): Flow<List<RecetaCacheEntity>>

    // Cuántas recetas hay guardadas
    @Query("SELECT COUNT(*) FROM recetas_cache")
    suspend fun contar(): Int

    // Una sola llamada = una sola transacción: se guarda todo o nada
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodas(recetas: List<RecetaCacheEntity>)
}
