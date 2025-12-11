package com.example.examenu3.data.repository

import com.example.examenu3.data.local.FavoriteDao
import com.example.examenu3.data.local.FavoriteEntity
import kotlinx.coroutines.flow.Flow

class FavoriteRepository(private val dao: FavoriteDao) {

    val allFavorites: Flow<List<FavoriteEntity>> = dao.getAllFavorites()

    suspend fun addFavorite(url: String) {
        dao.insertFavorite(FavoriteEntity(imageUrl = url))
    }

    suspend fun removeFavorite(url: String) {
        dao.deleteFavorite(FavoriteEntity(imageUrl = url))
    }
}