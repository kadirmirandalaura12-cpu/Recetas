package com.example.recetaapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabla distinta de favoritos a propósito: la caché se puede borrar,
// pero los favoritos son decisiones del usuario y no deben perderse
@Entity(tableName = "recetas_cache")
data class RecetaCacheEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val imagen: String,
    val categoria: String,
    val tipo: String
)
