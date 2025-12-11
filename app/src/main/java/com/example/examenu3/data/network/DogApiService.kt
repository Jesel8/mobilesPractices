package com.example.examenu3.data.network

import retrofit2.http.GET

interface DogApiService {
    // Obtenemos 50 imágenes aleatorias de razas
    @GET("breeds/image/random/50")
    suspend fun getDogs(): DogResponse
}