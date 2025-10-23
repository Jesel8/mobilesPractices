package com.example.projectcourse.presentation.ui

import androidx.lifecycle.ViewModel
import com.example.projectcourse.data.Student
import com.example.projectcourse.data.StudentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class StudentViewModel(
    private val repo: StudentRepository = StudentRepository()
) : ViewModel() {
    private val _students = MutableStateFlow(repo.students)
    val students = _students.asStateFlow()

    fun getByID(id: String) = repo.getById(id)

    fun add(name: String, description: String, imageUrl: String) {
        repo.add(
            Student(
                id = UUID.randomUUID().toString(),
                name = name.trim(),
                description = description.trim(),
                imageUrl = imageUrl.trim()
            )
        )
        _students.value = repo.students
    }

    fun update(id: String, name: String, description: String, imageUrl: String) {
        repo.update(
            Student(
                id = id,
                name = name.trim(),
                description = description.trim(),
                imageUrl = imageUrl.trim()
            )
        )

    }

    fun delete(id: String) {
        repo.delete(id)
        _students.value = repo.students
    }
}