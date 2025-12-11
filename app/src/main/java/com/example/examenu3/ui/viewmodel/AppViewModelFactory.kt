package com.example.examenu3.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.examenu3.data.repository.DogRepository
import com.example.examenu3.data.repository.FavoriteRepository
import com.example.examenu3.ui.viewmodel.AppViewModel

// Factory manual para inyectar repositorios
class AppViewModelFactory(
    private val dogRepository: DogRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AppViewModel(dogRepository, favoriteRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}