package com.example.projectcourse.data

// 1. Importa UUID
import java.util.UUID

class StudentRepository {
    private val _students = mutableListOf(
        //Declaracion inicial en una lista inmutable de todos nuestros alumnos
        Student(
            id = UUID.randomUUID().toString(), // <-- ID ÚNICO
            name = "Ana Lopez",
            description = "Excelente en matematicas",
            imageUrl = "https://picsum.photos/seed/ana/300/300"
        ),
        Student(
            id = UUID.randomUUID().toString(), // <-- ID ÚNICO
            name = "Jesel Moreno",
            description = "Persona procrastinadora",
            imageUrl = "https://picsum.photos/seed/bruno/300/300"
        ),
        Student(
            id = UUID.randomUUID().toString(), // <-- ID ÚNICO
            name = " Paola Rojas",
            description = "Estudiante de administracion",
            imageUrl = "https://picsum.photos/seed/carla/300/300"
        )
    )

    val students: List<Student> get() = _students

    fun getById(id: String) = _students.firstOrNull() { it.id == id }
    fun add(student: Student) {
        _students.add(0, student)
    }

    fun update(student: Student) {
        val i = _students.indexOfFirst { it.id == student.id }
        if (i >= 0) _students[i] = student
    }

    fun delete(id: String) {
        // 2. Corrige la función delete, tenías un removeAll anidado
        _students.removeAll { it.id == id }
    }
}