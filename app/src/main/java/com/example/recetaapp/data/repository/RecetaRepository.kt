package com.example.recetaapp.data.repository

import com.example.recetaapp.data.mapper.toReceta
import com.example.recetaapp.data.model.Receta
import com.example.recetaapp.data.remote.api.RetrofitClient

class RecetaRepository {

    // Busca en las 2 APIs con el mismo texto y junta todo en una sola lista
    suspend fun obtenerRecetas(busqueda: String): List<Receta> {
        val respuestaComidas = RetrofitClient.mealApi.buscarComidas(busqueda)
        val respuestaBebidas = RetrofitClient.drinkApi.buscarBebidas(busqueda)

        // Si la API no encuentra nada devuelve null, por eso usamos emptyList()
        val comidas = (respuestaComidas.meals ?: emptyList()).map { it.toReceta() }
        val bebidas = (respuestaBebidas.drinks ?: emptyList()).map { it.toReceta() }

        return comidas + bebidas
    }
}
