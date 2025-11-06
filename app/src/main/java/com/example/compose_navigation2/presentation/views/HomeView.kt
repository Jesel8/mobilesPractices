package com.example.compose_navigation2.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.compose_navigation2.data.Student

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController) {

    //Lista de estudiantes ahora es el equipo original de Mighty Morphin!
    val powerRangers = listOf(
        Student(
            id = 1L,
            name = "Jason Lee Scott (Rojo)",
            description = "Líder del Equipo - Pilota el T-Rex Zord"
        ),
        Student(
            id = 2L,
            name = "Billy Cranston (Azul)",
            description = "El Cerebro - Pilota el Triceratops Zord"
        ),
        Student(
            id = 3L,
            name = "Zack Taylor (Negro)",
            description = "El Carisma - Pilota el Mastodon Zord"
        ),
        Student(
            id = 4L,
            name = "Trini Kwan (Amarillo)",
            description = "La Ágil - Pilota el Saber-Tooth Tiger Zord"
        ),
        Student(
            id = 5L,
            name = "Kimberly Hart (Rosa)",
            description = "La Arquera - Pilota el Pterodactyl Zord"
        ),
        Student(
            id = 6L,
            name = "Tommy Oliver (Verde)",
            description = "El Legendario - Pilota el Dragonzord"
        )
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Centro de Mando") // Título actualizado
                }
            )
        }
    ) {
        Content(it, powerRangers, navController)
    }
}

@Composable
fun Content(paddingValues: PaddingValues, students: List<Student>, navController: NavController) {
    LazyColumn(
        // Añadimos un padding vertical general a la lista
        contentPadding = PaddingValues(vertical = 10.dp),
        modifier = Modifier
            .padding(paddingValues)
            .padding(horizontal = 10.dp)
    ) {
        // Usamos nuestro nuevo Composable "RangerCard"
        items(students) { student ->
            RangerCard(
                student = student,
                onClick = {
                    // Navegamos usando el ID para que sea más robusto que el nombre
                    navController.navigate("Details/${student.id}")
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

// Creamos un componente reutilizable para cada miembro del equipo. Esto es mucho más limpio que poner
// toda la lógica dentro de "items".
@Composable
fun RangerCard(
    student: Student,
    onClick: () -> Unit
) {
    // Obtenemos los colores dinámicamente
    val backgroundColor = getRangerColor(student.name)
    val textColor = getTextColor(backgroundColor)

    Column(
        modifier = Modifier
            .fillMaxWidth() // Ocupa todo el ancho
            .height(100.dp) // Una altura fija para uniformidad
            .clip(RoundedCornerShape(18.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(16.dp), // Padding *dentro* de la tarjeta
        verticalArrangement = Arrangement.Center // Centra el contenido verticalmente
    ) {
        Text(
            text = student.name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = student.description,
            fontSize = 14.sp,
            color = textColor,
            lineHeight = 16.sp // Espacio de línea para mejor lectura
        )
    }
}

//FUNCIONES HELPER PARA ESTILO DINÁMICO ---
private fun getRangerColor(name: String): Color {
    return when {
        name.contains("Rojo", true) -> Color(0xFFD32F2F) // Rojo Fuerte
        name.contains("Azul", true) -> Color(0xFF1976D2) // Azul Fuerte
        name.contains("Negro", true) -> Color(0xFF212121) // Casi Negro
        name.contains("Amarillo", true) -> Color(0xFFFBC02D) // Amarillo (Saber-Tooth)
        name.contains("Rosa", true) -> Color(0xFFE91E63) // Rosa Fuerte
        name.contains("Verde", true) -> Color(0xFF388E3C) // Verde Fuerte
        else -> Color.Gray // Color por defecto
    }
}

/**
 * Elige Blanco o Negro para el texto para asegurar
 * que siempre sea legible contra el color de fondo.
 */
private fun getTextColor(backgroundColor: Color): Color {
    // Fórmula simple para determinar si un color es "oscuro" o "claro"
    val darkness =
        1 - (0.299 * backgroundColor.red + 0.587 * backgroundColor.green + 0.114 * backgroundColor.blue)
    return if (darkness < 0.5) Color.Black else Color.White
}