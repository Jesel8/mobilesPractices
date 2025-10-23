package com.example.projectcourse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.practica4a.ui.screens.DashboardScreen
import com.example.projectcourse.presentation.ui.NavRoutes
import com.example.projectcourse.presentation.ui.StudentViewModel
import com.example.projectcourse.presentation.ui.screens.AddScreen
import com.example.projectcourse.presentation.ui.screens.DetailsScreen
import com.example.projectcourse.presentation.ui.screens.EditScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App()
        }
    }
}

@Composable
fun App() {
    val nav = rememberNavController()
    val vm: StudentViewModel = viewModel()

    NavHost(nav, startDestination = NavRoutes.DASHBOARD) {
        composable(NavRoutes.DASHBOARD) {
            DashboardScreen(vm, onAdd = { nav.navigate(NavRoutes.ADD) }) { id ->
                nav.navigate(NavRoutes.details(id))
            }
        }
        composable(
            "${NavRoutes.DETAILS}/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) {
            val id = it.arguments?.getString("id") ?: ""
            DetailsScreen(
                id, vm, onBack = { nav.popBackStack() },
                onEdit = { nav.navigate(NavRoutes.edit(it)) },
                onDeleteDone = { nav.popBackStack() })
        }
        composable(NavRoutes.ADD) {
            AddScreen(
                vm,
                onSaved = { nav.popBackStack() },
                onCancel = { nav.popBackStack() })
        }
        composable(
            "${NavRoutes.EDIT}/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) {
            val id = it.arguments?.getString("id") ?: ""
            EditScreen(id, vm, onSaved = { nav.popBackStack() }, onCancel = { nav.popBackStack() })
        }
    }
}