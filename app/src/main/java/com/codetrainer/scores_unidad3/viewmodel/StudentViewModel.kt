package com.codetrainer.scores_unidad3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codetrainer.scores_unidad3.data.local.entity.Student
import com.codetrainer.scores_unidad3.data.repository.StudentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StudentViewModel(private val repository: StudentRepository) : ViewModel() {

    private val _allStudents = MutableStateFlow<List<Student>>(emptyList())
    val allStudents: StateFlow<List<Student>> = _allStudents.asStateFlow()

    private val _allGroups = MutableStateFlow<List<String>>(emptyList())
    val allGroups: StateFlow<List<String>> = _allGroups.asStateFlow()

    private val _allGrades = MutableStateFlow<List<Int>>(emptyList())
    val allGrades: StateFlow<List<Int>> = _allGrades.asStateFlow()

    init {
        // Cargar estudiantes
        viewModelScope.launch {
            repository.allStudents.collect { students ->
                _allStudents.value = students
            }
        }

        // Cargar grupos
        viewModelScope.launch {
            repository.allGroups.collect { groups ->
                _allGroups.value = groups
            }
        }

        // Cargar calificaciones
        viewModelScope.launch {
            repository.allGrades.collect { grades ->
                _allGrades.value = grades
            }
        }
    }

    // --- CAMPOS DE FORMULARIO ---

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _lastName = MutableStateFlow("")
    val lastName: StateFlow<String> = _lastName.asStateFlow()

    private val _grade = MutableStateFlow("")
    val grade: StateFlow<String> = _grade.asStateFlow()

    private val _group = MutableStateFlow("")
    val group: StateFlow<String> = _group.asStateFlow()

    private val _score = MutableStateFlow("")
    val score: StateFlow<String> = _score.asStateFlow()

    private val _averageScore = MutableStateFlow<Float?>(null)
    val averageScore: StateFlow<Float?> = _averageScore.asStateFlow()

    private val _lowestScoreStudent = MutableStateFlow<Student?>(null)
    val lowestScoreStudent: StateFlow<Student?> = _lowestScoreStudent.asStateFlow()

    private val _topThreeStudents = MutableStateFlow<List<Student>>(emptyList())
    val topThreeStudents: StateFlow<List<Student>> = _topThreeStudents.asStateFlow()

    // --- ACTUALIZADORES DE CAMPOS ---

    fun updateName(newName: String) {
        _name.value = newName
    }

    fun updateLastName(newLastName: String) {
        _lastName.value = newLastName
    }

    fun updateGrade(newGrade: String) {
        _grade.value = newGrade
    }

    fun updateGroup(newGroup: String) {
        _group.value = newGroup
    }

    fun updateScore(newScore: String) {
        _score.value = newScore
    }

    fun loadStudent(studentId: Int) {
        viewModelScope.launch {
            val student = repository.getStudentById(studentId)
            student?.let {
                _name.value = it.name
                _lastName.value = it.lastName
                _grade.value = it.grade.toString()
                _group.value = it.group
                _score.value = it.score.toString()
            }
        }
    }

    fun clearFields() {
        _name.value = ""
        _lastName.value = ""
        _grade.value = ""
        _group.value = ""
        _score.value = ""
    }

    fun insertStudent() {
        viewModelScope.launch {
            try {
                val student = Student(
                    name = _name.value,
                    lastName = _lastName.value,
                    grade = _grade.value.toIntOrNull() ?: 0,
                    group = _group.value,
                    score = _score.value.toFloatOrNull() ?: 0f
                )
                repository.insert(student)
                clearFields()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updateStudent(studentId: Int) {
        viewModelScope.launch {
            try {
                val student = Student(
                    id = studentId,
                    name = _name.value,
                    lastName = _lastName.value,
                    grade = _grade.value.toIntOrNull() ?: 0,
                    group = _group.value,
                    score = _score.value.toFloatOrNull() ?: 0f
                )
                repository.update(student)
                clearFields()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun deleteStudent(student: Student) {
        viewModelScope.launch {
            repository.delete(student)
        }
    }

    fun calculateAverageByGroup(group: String) {
        viewModelScope.launch {
            val average = repository.getAverageScoreByGroup(group)
            _averageScore.value = average
        }
    }

    fun findStudentWithLowestScore() {
        viewModelScope.launch {
            val student = repository.getStudentWithLowestScore()
            _lowestScoreStudent.value = student
        }
    }

    fun findTopThreeByGrade(grade: Int) {
        viewModelScope.launch {
            val students = repository.getTopThreeStudentsByGrade(grade)
            _topThreeStudents.value = students
        }
    }
}

