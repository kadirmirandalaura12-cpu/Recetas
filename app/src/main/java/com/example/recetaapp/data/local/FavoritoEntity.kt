package com.example.recetaapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabla "favoritos": cada objeto es una fila
@Entity(tableName = "favoritos")
data class FavoritoEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val imagen: String,
    val categoria: String,
    val tipo: String,
    // Momento en que se marcó como favorito, sirve para ordenar
    val agregadoEn: Long = System.currentTimeMillis()
)
