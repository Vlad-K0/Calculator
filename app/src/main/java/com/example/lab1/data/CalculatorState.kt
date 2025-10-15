package com.example.lab1.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class CalculatorState {
    var display by mutableStateOf("0")
    var currentNumber by mutableStateOf(0.0)
    var previousNumber by mutableStateOf(0.0)
    var operation by mutableStateOf("")
    var shouldClearDisplay by mutableStateOf(true)
}