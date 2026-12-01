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

// Lo único que el ViewModel maneja por su cuenta: el estado de la conexión con la API
private data class EstadoRed(
    val cargando: Boolean = true,
    val error: String? = null
)

class RecetaViewModel(application: Application) : AndroidViewModel(application) {

    private val baseDeDatos = RecetaDatabase.obtener(application)
    private val repository = RecetaRepository(baseDeDatos.recetaCacheDao())
    private val favoritosRepository = FavoritosRepository(baseDeDatos.favoritoDao())

    private val _estadoRed = MutableStateFlow(EstadoRed())
    private val _busqueda = MutableStateFlow("")

    val uiState: StateFlow<RecetasUiState> = combine(
        repository.observarRecetas(),        // 1. las recetas guardadas en Room
        _busqueda,                           // 2. el texto que se buscó
        _estadoRed,                          // 3. cargando / error
        favoritosRepository.observarIds()    // 4. los favoritos
    ) { recetas, busqueda, red, favoritosIds ->
        RecetasUiState(
            recetas = recetas.filter { it.nombre.contains(busqueda, ignoreCase = true) },
            cargando = red.cargando,
            error = red.error,
            favoritosIds = favoritosIds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RecetasUiState(cargando = true)
    )

    init {
        viewModelScope.launch {
            if (repository.hayRecetasGuardadas()) {
                // Ya hay datos: se muestran al instante y NO se llama a la API
                _estadoRed.update { it.copy(cargando = false) }
            } else {
                // Primera vez (caché vacía): hay que descargar algo
                pedirALaApi("a")
            }
        }
    }

    fun buscar(texto: String) {
        _busqueda.value = texto
        _estadoRed.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch { pedirALaApi(texto) }
    }

    private suspend fun pedirALaApi(texto: String) {
        try {
            // El resultado NO trae la lista: el repositorio la guarda en Room y Room la emite sola
            repository.buscarYGuardar(texto)
            _estadoRed.update { it.copy(cargando = false, error = null) }
        } catch (e: Exception) {
            _estadoRed.update { it.copy(cargando = false, error = "Error: ${e.message}") }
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
