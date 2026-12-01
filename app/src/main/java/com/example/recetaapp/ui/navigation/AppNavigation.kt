package com.example.recetaapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recetaapp.ui.RecetasScreen
import com.example.recetaapp.ui.favoritos.FavoritosScreen

private const val RUTA_RECETAS = "recetas"
private const val RUTA_FAVORITOS = "favoritos"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RUTA_RECETAS) {
        composable(RUTA_RECETAS) {
            RecetasScreen(
                onVerFavoritos = { navController.navigate(RUTA_FAVORITOS) }
            )
        }
        composable(RUTA_FAVORITOS) {
            FavoritosScreen(
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
