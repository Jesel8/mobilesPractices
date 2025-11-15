package com.codetrainer.scores_unidad3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.codetrainer.scores_unidad3.data.datastore.DataStoreDarkMode

class ThemeViewModelFactory(
    private val dataStoreDarkMode: DataStoreDarkMode
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ThemeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ThemeViewModel(dataStoreDarkMode) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}