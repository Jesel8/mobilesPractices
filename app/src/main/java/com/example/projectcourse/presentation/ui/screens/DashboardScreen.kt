package com.example.practica4a.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projectcourse.data.Student
import com.example.projectcourse.presentation.ui.StudentViewModel
import org.jetbrains.annotations.Async
import coil.compose.AsyncImage


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    vm: StudentViewModel, onAdd: () -> Unit, onOpenDetails: (String) -> Unit
) {
    val students = vm.students.collectAsState().value

    Scaffold(topBar = { TopAppBar(title = { Text("Dashboard") }) }, floatingActionButton = {
        FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, null) }
    }) { inner ->
        if (students.isEmpty()) {
            Box(
                Modifier
                    .padding(inner)
                    .fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                Text("No hay estudiantes. Por favor agrega el primero")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(inner)
                    .fillMaxSize(),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(students, key = { it.id }) { s ->
                    StudentCard(s) { onOpenDetails(s.id) }
                }
            }
        }
    }
}

@Composable
fun StudentCard(student: Student, onClick: () -> Unit) {
    ElevatedCard(
        Modifier
            .fillMaxWidth()
            .clickable { onClick() }) {
        Row(
            Modifier
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = student.imageUrl,
                contentDescription = student.name,
                modifier = Modifier.size(72.dp)
            )
        }
    }
}