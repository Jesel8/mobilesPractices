package com.example.examenu3.data.repository

import com.example.examenu3.data.network.RetrofitInstance

class DogRepository {
    private val api = RetrofitInstance.api

    suspend fun getDogs(): List<String> {
        val response = api.getDogs()
        return if (response.status == "success") {
            response.images
        } else {
            emptyList()
        }
    }
}