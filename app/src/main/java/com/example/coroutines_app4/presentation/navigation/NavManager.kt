package com.example.coroutines_app4.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.coroutines_app4.presentation.viewmodel.CoroutinesViewModel
import com.example.coroutines_app4.presentation.views.ButtonsView
import com.example.coroutines_app4.presentation.views.DashboardView

/**
 * Sealed class para gestionar las rutas de navegación de forma segura.
 * Esto evita errores por escribir mal las rutas como strings.
 */
sealed class Routes(val route: String) {
    object Dashboard : Routes("dashboard_view")
    object Buttons : Routes("buttons_view")
}

@Composable
fun NavManager(viewModel: CoroutinesViewModel) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.Dashboard.route // <-- Ruta de inicio actualizada
    ) {
        composable(
            route = Routes.Dashboard.route // <-- Ruta actualizada
        ) {
            DashboardView(navController)
        }

        composable(
            route = Routes.Buttons.route // <-- Ruta actualizada
        ) {
            ButtonsView(navController, viewModel)
        }
    }
}
