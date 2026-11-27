package com.example.recetaapp.data.mapper

import com.example.recetaapp.data.model.Receta
import com.example.recetaapp.data.remote.dto.DrinkDto
import com.example.recetaapp.data.remote.dto.MealDto

// Convierte una comida de TheMealDB en una Receta
fun MealDto.toReceta(): Receta {
    return Receta(
        id = idMeal,
        nombre = strMeal,
        imagen = strMealThumb,
        categoria = strCategory ?: "Sin categoría",
        tipo = "Comida"
    )
}

// Convierte una bebida de TheCocktailDB en una Receta
fun DrinkDto.toReceta(): Receta {
    return Receta(
        id = idDrink,
        nombre = strDrink,
        imagen = strDrinkThumb,
        categoria = strCategory ?: "Sin categoría",
        tipo = "Bebida"
    )
}
