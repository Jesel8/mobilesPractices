package com.codetrainer.scores_unidad3.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.codetrainer.scores_unidad3.ui.screens.add.AddStudentScreen
import com.codetrainer.scores_unidad3.ui.screens.dashboard.DashboardScreen
import com.codetrainer.scores_unidad3.ui.screens.edit.EditStudentScreen
import com.codetrainer.scores_unidad3.viewmodel.StudentViewModel
import com.codetrainer.scores_unidad3.viewmodel.ThemeViewModel
import com.example.scores_unidad3.ui.screens.calculations.GroupAverageScreen
import com.example.scores_unidad3.ui.screens.calculations.LowestScoreScreen
import com.example.scores_unidad3.ui.screens.calculations.TopThreeScreen

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object AddStudent : Screen("add_student")
    object EditStudent : Screen("edit_student/{studentId}") {
        fun createRoute(studentId: Int) = "edit_student/$studentId"
    }
    object GroupAverage : Screen("group_average")
    object LowestScore : Screen("lowest_score")
    object TopThree : Screen("top_three")
}

@Composable
fun AppNavigation(
    studentViewModel: StudentViewModel,
    themeViewModel: ThemeViewModel
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    navController = navController,
                    studentViewModel = studentViewModel,
                    themeViewModel = themeViewModel
                )
            }

            composable(Screen.AddStudent.route) {
                AddStudentScreen(
                    navController = navController,
                    studentViewModel = studentViewModel
                )
            }

            composable(
                route = Screen.EditStudent.route,
                arguments = listOf(navArgument("studentId") { type = NavType.IntType })
            ) { backStackEntry ->
                val studentId = backStackEntry.arguments?.getInt("studentId") ?: 0
                EditStudentScreen(
                    navController = navController,
                    studentViewModel = studentViewModel,
                    studentId = studentId
                )
            }

            composable(Screen.GroupAverage.route) {
                GroupAverageScreen(
                    navController = navController,
                    studentViewModel = studentViewModel
                )
            }

            composable(Screen.LowestScore.route) {
                LowestScoreScreen(
                    navController = navController,
                    studentViewModel = studentViewModel
                )
            }

            composable(Screen.TopThree.route) {
                TopThreeScreen(
                    navController = navController,
                    studentViewModel = studentViewModel
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val items = listOf(
        BottomNavItem.Management,
        BottomNavItem.Calculations
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}