package com.example.examenu3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.examenu3.data.local.AppDatabase
import com.example.examenu3.data.repository.DogRepository
import com.example.examenu3.data.repository.FavoriteRepository
import com.example.examenu3.ui.nav.AppNavigation
import com.example.examenu3.ui.theme.Examenu3Theme // <--- IMPORTANTE: El nombre correcto de tu tema
import com.example.examenu3.ui.viewmodel.AppViewModel
import com.example.examenu3.ui.viewmodel.AppViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicialización de la Base de Datos
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "dog-database"
        ).build()

        // 2. Inicialización de Repositorios
        val favoriteRepository = FavoriteRepository(db.favoriteDao())
        val dogRepository = DogRepository()

        // 3. Factory del ViewModel
        val viewModelFactory = AppViewModelFactory(dogRepository, favoriteRepository)

        setContent {
            // USAR EL TEMA CORRECTO AQUÍ:
            Examenu3Theme {
                // Inyectamos el VM usando la factory
                val viewModel: AppViewModel = viewModel(factory = viewModelFactory)
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}