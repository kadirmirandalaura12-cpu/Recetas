package com.example.recetaapp.data.repository

import com.example.recetaapp.data.local.FavoritoDao
import com.example.recetaapp.data.mapper.toFavoritoEntity
import com.example.recetaapp.data.mapper.toReceta
import com.example.recetaapp.data.model.Receta
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritosRepository(private val dao: FavoritoDao) {

    fun observarFavoritos(): Flow<List<Receta>> =
        dao.observarFavoritos().map { entidades -> entidades.map { it.toReceta() } }

    fun observarIds(): Flow<Set<String>> =
        dao.observarIdsFavoritos().map { ids -> ids.toSet() }

    suspend fun agregar(receta: Receta) = dao.insertar(receta.toFavoritoEntity())

    suspend fun quitar(id: String) = dao.eliminarPorId(id)
}
