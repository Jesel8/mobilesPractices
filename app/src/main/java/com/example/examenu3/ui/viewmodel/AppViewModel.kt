package com.example.examenu3.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.examenu3.data.repository.DogRepository
import com.example.examenu3.data.repository.FavoriteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Estado de la UI
sealed class UiState {
    object Loading : UiState()
    data class Success(val dogs: List<String>) : UiState()
    data class Error(val message: String) : UiState()
}

class AppViewModel(
    private val dogRepository: DogRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    // Estado de la API
    private val _dogState = MutableStateFlow<UiState>(UiState.Loading)
    val dogState: StateFlow<UiState> = _dogState.asStateFlow()

    // Estado de Favoritos (Directo de Room como Flow -> StateFlow)
    val favoritesState: StateFlow<List<String>> = favoriteRepository.allFavorites
        .combine(MutableStateFlow(true)) { list, _ -> list.map { it.imageUrl } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        fetchDogs()
    }

    fun fetchDogs() {
        viewModelScope.launch {
            _dogState.value = UiState.Loading
            try {
                val dogs = dogRepository.getDogs()
                _dogState.value = UiState.Success(dogs)
            } catch (e: Exception) {
                _dogState.value = UiState.Error("Error al cargar: ${e.message}")
            }
        }
    }

    fun toggleFavorite(url: String, isFavorite: Boolean) {
        viewModelScope.launch {
            if (isFavorite) {
                favoriteRepository.removeFavorite(url)
            } else {
                favoriteRepository.addFavorite(url)
            }
        }
    }
}

