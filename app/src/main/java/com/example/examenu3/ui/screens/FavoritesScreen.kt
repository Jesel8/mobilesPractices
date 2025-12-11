package com.example.examenu3.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack // <--- Importante
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun FavoritesScreen(
    favorites: List<String>,
    onRemove: (String) -> Unit,
    onBack: () -> Unit // <--- 1. Nuevo parámetro para la navegación
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // --- 2. Cabecera con Botón de Regresar y Título ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Regresar"
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Mis Favoritos",
                style = MaterialTheme.typography.headlineMedium
            )
        }
        // --------------------------------------------------

        if (favorites.isEmpty()) {
            // Un Box para centrar el mensaje cuando está vacío
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No tienes favoritos aún.")
            }
        } else {
            LazyColumn {
                items(favorites) { url ->
                    FavoriteItem(url = url, onRemove = { onRemove(url) })
                }
            }
        }
    }
}

@Composable
fun FavoriteItem(url: String, onRemove: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = url,
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))

            // Lógica simple para mostrar nombre de raza
            val breed = url.substringAfter("breeds/").substringBefore("/")
            Text(text = breed.uppercase(), modifier = Modifier.weight(1f))

            IconButton(onClick = onRemove) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = Color.Red
                )
            }
        }
    }
}