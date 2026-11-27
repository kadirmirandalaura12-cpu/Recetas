package com.example.recetaapp.data.remote.dto

data class MealResponse(val meals: List<MealDto>?)

data class MealDto(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String,
    val strCategory: String?
)
