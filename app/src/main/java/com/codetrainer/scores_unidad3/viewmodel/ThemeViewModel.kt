package com.codetrainer.scores_unidad3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codetrainer.scores_unidad3.data.datastore.DataStoreDarkMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ThemeViewModel(private val dataStoreDarkMode: DataStoreDarkMode) : ViewModel() {

    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    init {
        loadDarkMode()
    }

    private fun loadDarkMode() {
        viewModelScope.launch {
            dataStoreDarkMode.getDarkMode.collect { darkMode ->
                _isDarkMode.value = darkMode
            }
        }
    }

    fun toggleDarkMode() {
        viewModelScope.launch {
            val newMode = !_isDarkMode.value
            dataStoreDarkMode.saveDarkMode(newMode)
            _isDarkMode.value = newMode
        }
    }
}
