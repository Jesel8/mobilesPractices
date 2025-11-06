package com.example.coroutines_app4.presentation.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//Crear una "data class" para agrupar el estado de CADA botón
data class ButtonState(
    val isLoading: Boolean = false,
    val result: String = ""
)

class CoroutinesViewModel : ViewModel() {

    // Usar esa data class para nuestros 3 botones
    private val _button1State = mutableStateOf(ButtonState())
    val button1State: State<ButtonState> = _button1State

    private val _button2State = mutableStateOf(ButtonState())
    val button2State: State<ButtonState> = _button2State

    private val _button3State = mutableStateOf(ButtonState())
    val button3State: State<ButtonState> = _button3State

    //Creamos una función genérica PRIVADA para la lógica repetida
    private suspend fun makeGenericCall(
        state: MutableState<ButtonState>, // El estado que vamos a modificar
        resultText: String // El texto que vamos a devolver
    ) {
        //Poner en "cargando"
        state.value = ButtonState(isLoading = true, result = "")

        //Hacer la llamada (simulada)
        val result = withContext(Dispatchers.IO) {
            delay(3000)
            resultText // Devolver el texto
        }

        //Mostrar el resultado
        state.value = ButtonState(isLoading = false, result = result)
    }

    //Nuestras funciones públicas ahora solo "lanzan" la corutina
    // y llaman a la función genérica. ¡Sin lógica repetida!
    fun callToApi() {
        viewModelScope.launch {
            makeGenericCall(_button1State, "Result 1")
        }
    }

    fun callToApi2() {
        viewModelScope.launch {
            makeGenericCall(_button2State, "Result 2")
        }
    }

    fun callToApi3() {
        viewModelScope.launch {
            makeGenericCall(_button3State, "Result 3")
        }
    }
}