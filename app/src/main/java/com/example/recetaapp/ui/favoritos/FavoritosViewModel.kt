package com.example.recetaapp.ui.favoritos

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetaapp.data.local.RecetaDatabase
import com.example.recetaapp.data.model.Receta
import com.example.recetaapp.data.repository.FavoritosRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FavoritosUiState(
    val favoritos: List<Receta> = emptyList(),
    val cargando: Boolean = true
)

// Aquí no hay red: todo sale de Room, por eso funciona sin internet
class FavoritosViewModel(application: Application) : AndroidViewModel(application) {

    private val favoritosRepository =
        FavoritosRepository(RecetaDatabase.obtener(application).favoritoDao())

    val uiState: StateFlow<FavoritosUiState> = favoritosRepository.observarFavoritos()
        .map { lista -> FavoritosUiState(favoritos = lista, cargando = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FavoritosUiState()
        )

    fun quitar(receta: Receta) {
        viewModelScope.launch { favoritosRepository.quitar(receta.id) }
    }
}
