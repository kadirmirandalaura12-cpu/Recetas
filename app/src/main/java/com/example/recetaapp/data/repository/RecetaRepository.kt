package com.example.recetaapp.data.repository

import com.example.recetaapp.data.local.RecetaCacheDao
import com.example.recetaapp.data.mapper.toCacheEntity
import com.example.recetaapp.data.mapper.toReceta
import com.example.recetaapp.data.model.Receta
import com.example.recetaapp.data.remote.api.RetrofitClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecetaRepository(private val cacheDao: RecetaCacheDao) {

    // La lista que ve el usuario: lo que haya guardado en Room, con o sin internet
    fun observarRecetas(): Flow<List<Receta>> =
        cacheDao.observarTodas().map { entidades -> entidades.map { it.toReceta() } }

    suspend fun hayRecetasGuardadas(): Boolean = cacheDao.contar() > 0

    // Busca en las 2 APIs y GUARDA el resultado en Room. No devuelve la lista:
    // Room la emite sola. Devuelve cuántas recetas llegaron
    suspend fun buscarYGuardar(busqueda: String): Int {
        val respuestaComidas = RetrofitClient.mealApi.buscarComidas(busqueda)
        val respuestaBebidas = RetrofitClient.drinkApi.buscarBebidas(busqueda)

        // Si la API no encuentra nada devuelve null, por eso usamos emptyList()
        val comidas = (respuestaComidas.meals ?: emptyList()).map { it.toReceta() }
        val bebidas = (respuestaBebidas.drinks ?: emptyList()).map { it.toReceta() }
        val recetas = comidas + bebidas

        cacheDao.insertarTodas(recetas.map { it.toCacheEntity() })
        return recetas.size
    }
}
