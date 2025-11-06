package com.example.botones_app.presentation.Views

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.botones_app.presentation.Components.CustomFloatingActionButton
import com.example.botones_app.presentation.Components.CustomIconButton
import com.example.botones_app.presentation.Components.NormalButton
import com.example.botones_app.presentation.NavManager.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("App de botones") })
    }, floatingActionButton = {
        CustomFloatingActionButton()
    }) {
        Content(it, navController)
    }
}

@Composable
fun Content(innerPaddingValues: PaddingValues, navController: NavController) {

    // 2. Crea una variable de "estado" que Compose pueda "recordar"
    var textoCambiante by remember { mutableStateOf("Presiona el botón 2") }

    Column(
        modifier = Modifier.padding(innerPaddingValues)
    ) {
        NormalButton(
            title = "Click", onClick = {
                navController.navigate(Routes.Details.route)
            })

        // 3. En el onClick, cambia el valor de la variable de estado
        NormalButton(
            title = "Click 2",
            onClick = {
                textoCambiante = "¡Me presionaste!"
            }
        )

        NormalButton(
            title = "Click 3", onClick = {
                println("Hola, aca estare imprimiendo algo en caso de hacer click en el boton")
            })
        //CustomOutlineButton()
        CustomIconButton()

        // 4. Muestra el texto. Se actualizará automáticamente cuando la variable cambie
        Text(text = textoCambiante)
    }
}