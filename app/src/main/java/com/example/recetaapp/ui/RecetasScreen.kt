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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.recetaapp.data.model.Receta

@Composable
fun RecetasScreen(viewModel: RecetaViewModel = viewModel()) {
    var texto by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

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

        // Contenido según el estado
        if (viewModel.cargando) {
            CircularProgressIndicator()
        } else if (viewModel.error != null) {
            Text(text = viewModel.error ?: "")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.recetas) { receta ->
                    FilaReceta(receta)
                }
            }
        }
    }
}

@Composable
fun FilaReceta(receta: Receta) {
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
        Column {
            Text(text = receta.nombre, fontWeight = FontWeight.Bold)
            Text(text = "${receta.tipo} • ${receta.categoria}")
        }
    }
}
