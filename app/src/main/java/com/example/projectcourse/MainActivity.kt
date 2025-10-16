package com.example.projectcourse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projectcourse.ui.theme.ProjectCourseTheme
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyComponent()
        }
    }
}

//Componente reutilizable en el cual se le esta aplicando un layout
@Composable
fun MyComponent() {
    Row(modifier = Modifier.padding(8.dp)) {
        MyImage()
        MyTexts()
    }
}

//Componente reutilizable para poder agrupar textos a manera de columnas
@Composable
fun MyTexts() {
    Column(modifier = Modifier.padding(8.dp)) {
        MyText("Hola Jetpack Compose")
        Spacer(modifier = Modifier.height(8.dp))
        MyText("Preparado?")
    }
}

//Componente reutilizable con imagen definida
@Composable
fun MyImage() {
    Image(
        painterResource(R.drawable.ic_launcher_foreground),
        "Mi imagen de prueba",
        modifier = Modifier.background(
            Color.Gray
        )
    )
}

//Componente reutilizable de tipo Text
@Composable
fun MyText(text: String) {
    Text(text)
}


@Preview
@Composable
fun PreviewContent() {
    MyComponent()
}