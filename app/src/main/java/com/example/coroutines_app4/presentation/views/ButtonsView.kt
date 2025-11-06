package com.example.coroutines_app4.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.coroutines_app4.presentation.viewmodel.ButtonState
import com.example.coroutines_app4.presentation.viewmodel.CoroutinesViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ButtonsView(navController: NavController, viewModel: CoroutinesViewModel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Practica de Coroutines")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Volver" // Descripción para accesibilidad
                        )
                    }
                }
            )
        }
    ) {
        ContentButtons(it, viewModel)
    }
}

@Composable
fun ContentButtons(paddingValues: PaddingValues, viewModel: CoroutinesViewModel) {
    val state1 by viewModel.button1State
    val state2 by viewModel.button2State
    val state3 by viewModel.button3State

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .padding(16.dp), // Padding general
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp) // Espacio entre cada fila
    ) {

        // Llamamos a nuestro componente reutilizable 3 veces.
        ButtonRow(
            title = "Click 1",
            state = state1,
            onClick = { viewModel.callToApi() }
        )

        ButtonRow(
            title = "Click 2",
            state = state2,
            onClick = { viewModel.callToApi2() }
        )

        ButtonRow(
            title = "Click 3",
            state = state3,
            onClick = { viewModel.callToApi3() }
        )
    }
}


@Composable
private fun ButtonRow(
    title: String,
    state: ButtonState,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(title)
        }

        Row(
            modifier = Modifier.width(100.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            // Lógica para mostrar indicador O texto
            when {
                state.isLoading -> CircularProgressIndicator()
                state.result.isNotEmpty() -> Text(state.result)
            }
        }
    }
}