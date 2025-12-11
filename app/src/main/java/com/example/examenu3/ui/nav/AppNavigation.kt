package com.example.examenu3.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.examenu3.ui.screens.FavoritesScreen
import com.example.examenu3.ui.screens.LoadingScreen
import com.example.examenu3.ui.screens.SearchScreen
import com.example.examenu3.ui.screens.ViewDetailsScreen
import com.example.examenu3.ui.viewmodel.AppViewModel
import com.example.examenu3.ui.viewmodel.UiState

sealed class AppScreens(val route: String) {
    object Loading : AppScreens("loading")
    object Search : AppScreens("search")
    object Favorites : AppScreens("favorites")
    object Details : AppScreens("details/{url}") {
        fun createRoute(url: String) = "details/$url"
    }
}

@Composable
fun AppNavigation(viewModel: AppViewModel) {
    val navController = rememberNavController()
    val dogState by viewModel.dogState.collectAsState()
    val favorites by viewModel.favoritesState.collectAsState()

    NavHost(navController = navController, startDestination = AppScreens.Loading.route) {

        // 1. Loading Screen
        composable(AppScreens.Loading.route) {
            LoadingScreen {}

            // Lógica de navegación automática
            LaunchedEffect(dogState) {
                if (dogState is UiState.Success) {
                    navController.navigate(AppScreens.Search.route) {
                        popUpTo(AppScreens.Loading.route) { inclusive = true }
                    }
                }
            }
        }

        // 2. Search Screen
        composable(AppScreens.Search.route) {
            SearchScreen(
                uiState = dogState,
                favorites = favorites,
                onToggleFavorite = { url, isFav -> viewModel.toggleFavorite(url, isFav) },
                onItemClick = { encodedUrl -> navController.navigate(AppScreens.Details.createRoute(encodedUrl)) },
                onGoToFavorites = { navController.navigate(AppScreens.Favorites.route) }
            )
        }

        // 3. Favorites Screen
        composable(AppScreens.Favorites.route) {
            FavoritesScreen(
                favorites = favorites,
                onRemove = { url -> viewModel.toggleFavorite(url, true) },
                onBack = { navController.popBackStack() }
            )
        }

        // 4. Details Screen
        composable(
            route = AppScreens.Details.route,
            arguments = listOf(navArgument("url") { type = NavType.StringType })
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: ""
            ViewDetailsScreen(url = url)
        }
    }
}