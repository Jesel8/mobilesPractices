package com.example.botones_app.presentation.NavManager

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.botones_app.presentation.Views.DetailsView
import com.example.botones_app.presentation.Views.HomeView

sealed class Routes(val route: String) {
    object Home : Routes("home")
    object Details : Routes("details")
}

@Composable
fun NavManager() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.Home.route
    ) {
        composable(Routes.Home.route) {
            HomeView(navController)
        }
        composable(Routes.Details.route) {
            DetailsView(navController)
        }
    }
}