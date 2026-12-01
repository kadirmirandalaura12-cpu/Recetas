package com.example.recetaapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetaapp.data.local.RecetaDatabase
import com.example.recetaapp.data.model.Receta
import com.example.recetaapp.data.repository.FavoritosRepository
import com.example.recetaapp.data.repository.RecetaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RecetasUiState(
    val recetas: List<Receta> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val favoritosIds: Set<String> = emptySet()
)

class RecetaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = RecetaRepository()
    private val favoritosRepository =
        FavoritosRepository(RecetaDatabase.obtener(application).favoritoDao())

    // Estado que viene de la API (solo este ViewModel lo modifica)
    private val _estadoApi = MutableStateFlow(RecetasUiState())

    // Lo que ve la pantalla = estado de la API + ids favoritos que emite Room
    val uiState: StateFlow<RecetasUiState> = combine(
        _estadoApi,
        favoritosRepository.observarIds()
    ) { estadoApi, ids ->
        estadoApi.copy(favoritosIds = ids)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RecetasUiState(cargando = true)
    )

    init {
        // Carga algo al abrir la pantalla
        buscar("a")
    }

    fun buscar(texto: String) {
        _estadoApi.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch {
            try {
                val recetas = repository.obtenerRecetas(texto)
                _estadoApi.update { it.copy(recetas = recetas, cargando = false) }
            } catch (e: Exception) {
                _estadoApi.update { it.copy(cargando = false, error = "Error: ${e.message}") }
            }
        }
    }

    // Si ya era favorito lo quita, si no lo guarda. Room avisa y el corazón cambia solo
    fun alternarFavorito(receta: Receta) {
        val esFavorito = receta.id in uiState.value.favoritosIds
        viewModelScope.launch {
            if (esFavorito) favoritosRepository.quitar(receta.id)
            else favoritosRepository.agregar(receta)
        }
    }
}
