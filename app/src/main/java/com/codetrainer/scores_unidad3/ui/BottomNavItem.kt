package com.codetrainer.scores_unidad3.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.People
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Management : BottomNavItem("dashboard", "Gestión", Icons.Filled.People)
    object Calculations : BottomNavItem("group_average", "Cálculos", Icons.Filled.Calculate)
}
