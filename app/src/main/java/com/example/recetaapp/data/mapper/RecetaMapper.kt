package com.example.recetaapp.data.mapper

import com.example.recetaapp.data.local.FavoritoEntity
import com.example.recetaapp.data.local.RecetaCacheEntity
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

// Convierte un favorito de Room en una Receta
fun FavoritoEntity.toReceta(): Receta {
    return Receta(
        id = id,
        nombre = nombre,
        imagen = imagen,
        categoria = categoria,
        tipo = tipo
    )
}

// Convierte una Receta en un favorito para guardarlo en Room
fun Receta.toFavoritoEntity(): FavoritoEntity {
    return FavoritoEntity(
        id = id,
        nombre = nombre,
        imagen = imagen,
        categoria = categoria,
        tipo = tipo
    )
}

// Convierte una receta de la caché de Room en una Receta
fun RecetaCacheEntity.toReceta(): Receta {
    return Receta(
        id = id,
        nombre = nombre,
        imagen = imagen,
        categoria = categoria,
        tipo = tipo
    )
}

// Convierte una Receta en una fila de la caché
fun Receta.toCacheEntity(): RecetaCacheEntity {
    return RecetaCacheEntity(
        id = id,
        nombre = nombre,
        imagen = imagen,
        categoria = categoria,
        tipo = tipo
    )
}
