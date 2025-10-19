package com.example.projectcourse.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projectcourse.presentation.ui.StudentViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddScreen(vm: StudentViewModel, onSaved: () -> Unit, onCancel: () -> Unit) {
    StudentFormScreen("Agregar estudiante", "", "", "", onCancel) { n, d, img ->
        vm.add(n, d, img.ifBlank { "https://picsum.photos/seed/new/300/300" })
        onSaved()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(id: String, vm: StudentViewModel, onSaved: () -> Unit, onCancel: () -> Unit) {
    val s = vm.getByID(id)
    if (s == null) {
        Scaffold(topBar = { TopAppBar(title = { Text("Editar") }) }) { inner ->
            Column(
                Modifier
                    .padding(inner)
                    .padding(16.dp)
            ) {
                Text("Estudiante no encontrado.");
                Spacer(Modifier.height(8.dp))
                Button(onClick = onCancel) { Text("Volver") }

            }
        }
    } else {
        StudentFormScreen(
            "Editar estudiante",
            s.name,
            s.description,
            s.imageUrl,
            onCancel
        ) { n, d, img -> vm.update(s.id, n, d, img); onSaved() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StudentFormScreen(
    title: String,
    initialName: String,
    initialDesc: String,
    initialImage: String,
    onCancel: () -> Unit,
    onSubmit: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var desc by remember { mutableStateOf(initialDesc) }
    var image by remember { mutableStateOf(initialImage) }
    var error by remember { mutableStateOf<String?>(null) }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text(title) },
            navigationIcon = { TextButton(onClick = onCancel) { Text("Cancelar") } })
    }) { inner ->
        Column(
            Modifier
                .padding(inner)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = desc,
                onValueChange = { desc = it },
                label = { Text("Descripción") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = image,
                onValueChange = { image = it },
                label = { Text("URL de imagen (opcional)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (error != null) Text(error!!, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                if (name.isBlank() || desc.isBlank()) error =
                    "Nombre y descripción son obligatorios."
                else {
                    error = null; onSubmit(name, desc, image)
                }
            }, modifier = Modifier.fillMaxWidth()) { Text("Guardar") }
        }
    }
}