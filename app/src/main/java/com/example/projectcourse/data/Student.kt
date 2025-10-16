package com.example.projectcourse.data

import kotlinx.coroutines.internal.OpDescriptor
import java.util.UUID

data class Student(
    val id : String = UUID.randomUUID().toString(),
    val name : String,
    val description : String,
    val imageUrl : String
)
