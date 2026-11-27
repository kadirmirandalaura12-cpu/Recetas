package com.example.recetaapp.data.remote.api

import com.example.recetaapp.data.remote.dto.DrinkResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface DrinkApi {
    @GET("search.php")
    suspend fun buscarBebidas(@Query("s") nombre: String): DrinkResponse
}
