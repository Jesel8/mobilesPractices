package com.example.botones_app.presentation.Components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun NormalButton(
    title: String,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick
    ) {
        Text(title)
    }
}

@Composable
fun CustomOutlineButton() {
    OutlinedButton(
        onClick = {},
    ) {
        Text("Outlined")
    }
}

@Composable
fun CustomIconButton() {
    IconButton(
        onClick = {}
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back"
        )
    }
}

@Composable
fun CustomFloatingActionButton() {
    FloatingActionButton(
        onClick = {}
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add"
        )
    }
}
