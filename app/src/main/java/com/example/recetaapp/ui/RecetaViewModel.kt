package com.example.recetaapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetaapp.data.model.Receta
import com.example.recetaapp.data.repository.RecetaRepository
import kotlinx.coroutines.launch

class RecetaViewModel : ViewModel() {

    private val repository = RecetaRepository()

    // Estado que observa la vista
    var recetas by mutableStateOf(listOf<Receta>())
    var cargando by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    init {
        // Carga algo al abrir la pantalla
        buscar("a")
    }

    fun buscar(texto: String) {
        viewModelScope.launch {
            cargando = true
            error = null
            try {
                recetas = repository.obtenerRecetas(texto)
            } catch (e: Exception) {
                error = "Error: ${e.message}"
            }
            cargando = false
        }
    }
}
