package com.example.recetaapp.data.model

// Modelo único que usa la app, venga de comidas o de bebidas.
// tipo será "Comida" o "Bebida".
data class Receta(
    val id: String,
    val nombre: String,
    val imagen: String,
    val categoria: String,
    val tipo: String
)
