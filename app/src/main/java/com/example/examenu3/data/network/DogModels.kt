package com.example.examenu3.data.network

import com.google.gson.annotations.SerializedName

data class DogResponse(
    @SerializedName("message") val images: List<String>,
    @SerializedName("status") val status: String
)