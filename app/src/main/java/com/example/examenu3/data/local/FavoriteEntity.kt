package com.example.examenu3.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val imageUrl: String // La URL es única, sirve como ID
)