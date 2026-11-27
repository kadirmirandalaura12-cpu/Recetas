package com.example.recetaapp.data.remote.dto

data class DrinkResponse(val drinks: List<DrinkDto>?)

data class DrinkDto(
    val idDrink: String,
    val strDrink: String,
    val strDrinkThumb: String,
    val strCategory: String?
)
