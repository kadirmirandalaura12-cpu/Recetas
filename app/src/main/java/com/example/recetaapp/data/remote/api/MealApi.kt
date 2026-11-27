package com.example.recetaapp.data.remote.api

import com.example.recetaapp.data.remote.dto.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApi {
    @GET("search.php")
    suspend fun buscarComidas(@Query("s") nombre: String): MealResponse
}
