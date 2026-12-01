package com.example.recetaapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.recetaapp.data.model.Receta

@Composable
fun RecetasScreen(
    onVerFavoritos: () -> Unit,
    viewModel: RecetaViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var texto by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        // Título con el botón para ir a Favoritos
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Recetas",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onVerFavoritos) {
                Icon(Icons.Default.Favorite, contentDescription = "Ver favoritos")
            }
        }

        // Buscador
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Buscar receta") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { viewModel.buscar(texto) }) {
                Text("Buscar")
            }
        }

        Spacer(modifier = Modifier.padding(8.dp))

        // Contenido según el estado.
        // Si hay error (por ejemplo sin internet) la lista guardada en Room sigue visible
        if (uiState.cargando) {
            CircularProgressIndicator()
        }
        if (uiState.error != null) {
            Text(text = uiState.error ?: "")
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(uiState.recetas) { receta ->
                FilaReceta(
                    receta = receta,
                    esFavorito = receta.id in uiState.favoritosIds,
                    onFavoritoClick = { viewModel.alternarFavorito(receta) }
                )
            }
        }
    }
}

// La fila no sabe de Room: recibe si es favorito y avisa cuando se toca el corazón
@Composable
fun FilaReceta(
    receta: Receta,
    esFavorito: Boolean,
    onFavoritoClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        AsyncImage(
            model = receta.imagen,
            contentDescription = receta.nombre,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = receta.nombre, fontWeight = FontWeight.Bold)
            Text(text = "${receta.tipo} • ${receta.categoria}")
        }
        IconButton(onClick = onFavoritoClick) {
            Icon(
                imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = if (esFavorito) "Quitar de favoritos" else "Agregar a favoritos",
                tint = if (esFavorito) Color(0xFFE53935) else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
