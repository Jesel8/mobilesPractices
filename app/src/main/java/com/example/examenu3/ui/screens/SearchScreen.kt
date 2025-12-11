package com.example.examenu3.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.examenu3.ui.viewmodel.UiState
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun SearchScreen(
    uiState: UiState,
    favorites: List<String>,
    onToggleFavorite: (String, Boolean) -> Unit,
    onItemClick: (String) -> Unit,
    onGoToFavorites: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Buscador y Botón de Favoritos
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Buscar raza...") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = onGoToFavorites) {
                Text("Favs")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (uiState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Error -> {
                Text(text = uiState.message, color = Color.Red)
            }
            is UiState.Success -> {
                val filteredList = uiState.dogs.filter {
                    it.contains(searchQuery, ignoreCase = true)
                }

                LazyColumn {
                    items(filteredList) { dogUrl ->
                        val isFav = favorites.contains(dogUrl)
                        DogItem(
                            url = dogUrl,
                            isFavorite = isFav,
                            onToggleFavorite = { onToggleFavorite(dogUrl, isFav) },
                            onClick = {
                                val encodedUrl = URLEncoder.encode(dogUrl, StandardCharsets.UTF_8.toString())
                                onItemClick(encodedUrl)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DogItem(
    url: String,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = url,
                contentDescription = "Dog",
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            // Extraer el nombre de la raza de la URL para mostrar algo de texto
            // URL tipo: .../breeds/husky/image.jpg
            val breed = url.substringAfter("breeds/").substringBefore("/")
            Text(text = breed, modifier = Modifier.weight(1f))

            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.Gray
                )
            }
        }
    }
}