package com.example.projectcourse.data

import android.R

class StudentRepository {
    private val _students = mutableListOf(
        //Declaracion inicial en una lista inmutable de todos nuestros alumnos
        Student(
            "",
            "Ana Lopez",
            "Excelente en matematicas",
            "https://picsum.photos/seed/ana/300/300"
        ),
        Student(
            "",
            "Jesel Moreno",
            "Persona procrastinadora",
            "https://picsum.photos/seed/bruno/300/300"
        ),
        Student(
            "",
            " Paola Rojas",
            "Estudiante de administracion",
            "https://picsum.photos/seed/carla/300/300"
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
        _students.removeAll { _students.removeAll { it.id == id } }
    }
}