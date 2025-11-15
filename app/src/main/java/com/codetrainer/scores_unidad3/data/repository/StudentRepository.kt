package com.codetrainer.scores_unidad3.data.repository

import com.codetrainer.scores_unidad3.data.local.dao.StudentDao
import com.codetrainer.scores_unidad3.data.local.entity.Student
import kotlinx.coroutines.flow.Flow

class StudentRepository(private val studentDao: StudentDao) {

    val allStudents: Flow<List<Student>> = studentDao.getAllStudents()

    val allGroups: Flow<List<String>> = studentDao.getAllGroups()

    val allGrades: Flow<List<Int>> = studentDao.getAllGrades()

    suspend fun insert(student: Student) {
        studentDao.insert(student)
    }

    suspend fun update(student: Student) {
        studentDao.update(student)
    }

    suspend fun delete(student: Student) {
        studentDao.delete(student)
    }

    suspend fun getStudentById(id: Int): Student? {
        return studentDao.getStudentById(id)
    }

    suspend fun getAverageScoreByGroup(group: String): Float? {
        return studentDao.getAverageScoreByGroup(group)
    }

    suspend fun getStudentWithLowestScore(): Student? {
        return studentDao.getStudentWithLowestScore()
    }

    suspend fun getTopThreeStudentsByGrade(grade: Int): List<Student> {
        return studentDao.getTopThreeStudentsByGrade(grade)
    }
}