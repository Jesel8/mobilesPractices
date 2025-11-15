package com.codetrainer.scores_unidad3.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.codetrainer.scores_unidad3.data.local.entity.Student
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(student: Student)

    @Update
    suspend fun update(student: Student)

    @Delete
    suspend fun delete(student: Student)

    @Query("SELECT * FROM students ORDER BY lastName ASC")
    fun getAllStudents(): Flow<List<Student>>

    @Query("SELECT * FROM students WHERE id = :studentId")
    suspend fun getStudentById(studentId: Int): Student?

    @Query("SELECT AVG(score) FROM students WHERE `group` = :group")
    suspend fun getAverageScoreByGroup(group: String): Float?

    @Query("SELECT * FROM students ORDER BY score ASC LIMIT 1")
    suspend fun getStudentWithLowestScore(): Student?

    @Query("SELECT * FROM students WHERE grade = :grade ORDER BY score DESC LIMIT 3")
    suspend fun getTopThreeStudentsByGrade(grade: Int): List<Student>

    @Query("SELECT DISTINCT `group` FROM students ORDER BY `group` ASC")
    fun getAllGroups(): Flow<List<String>>

    @Query("SELECT DISTINCT grade FROM students ORDER BY grade ASC")
    fun getAllGrades(): Flow<List<Int>>
}
