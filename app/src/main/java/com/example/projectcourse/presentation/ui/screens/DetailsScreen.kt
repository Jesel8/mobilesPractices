package com.example.projectcourse.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.projectcourse.presentation.ui.StudentViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    id: String,
    vm: StudentViewModel,
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    onDeleteDone: () -> Unit
) {
    val student = vm.getByID(id)


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Details") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Atras") } })
        }
    ) { inner ->
        if (student == null) {
            Column(
                Modifier
                    .padding(inner)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                Text("Estudiante no encontrado.")
                Spacer(Modifier.height(8.dp))
                Button(onClick = onBack) { Text("Volver") }
            }
        } else {
            Column(
                Modifier
                    .padding(inner)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                AsyncImage(
                    model = student.imageUrl,
                    student.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )
                Spacer(Modifier.height(16.dp))
                Text(student.name, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text(student.description)
                Spacer(Modifier.height(16.dp))
                Text("ID ${student.id}")
                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = { onEdit(student.id) }) { Text("Editar") }
                    OutlinedButton(onClick = { vm.delete(student.id); onDeleteDone() }) { Text("Eliminar") }
                }

            }
        }

    }

}