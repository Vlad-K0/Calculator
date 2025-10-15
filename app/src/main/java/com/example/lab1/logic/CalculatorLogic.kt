package com.example.lab1.logic

import com.example.lab1.data.CalculatorState

fun onNumberClick(state: CalculatorState, number: Int): CalculatorState {
    return state.apply {
        if (shouldClearDisplay) {
            display = number.toString()
            shouldClearDisplay = false
        } else {
            display += number.toString()
        }
    }
}

fun onOperationClick(state: CalculatorState, op: String): CalculatorState {
    return state.apply {
        previousNumber = display.toDouble()
        operation = op
        shouldClearDisplay = true
    }
}

fun onEqualsClick(state: CalculatorState): CalculatorState {
    return state.apply {
        // Проверяем, было ли введено второе число.
        // Если display равен предыдущему числу, значит, второе число не вводилось.
        if (display.toDoubleOrNull() == previousNumber) {
            // Просто сбрасываем состояние и возвращаем первое число.
            display = previousNumber.toString()
            operation = ""
            shouldClearDisplay = true
            return this
        }

        currentNumber = display.toDouble()

        val result = when (operation) {
            "+" -> previousNumber + currentNumber
            "-" -> previousNumber - currentNumber
            "*" -> previousNumber * currentNumber
            "/" -> if (currentNumber != 0.0) previousNumber / currentNumber else Double.NaN
            else -> currentNumber // Если операции не было, возвращаем текущее число
        }

        display = if (result.isNaN() || result.isInfinite()) "Error" else result.toString()
        shouldClearDisplay = true
        operation = ""
    }
}

fun onClearClick(state: CalculatorState): CalculatorState {
    return state.apply {
        display = "0"
        currentNumber = 0.0
        previousNumber = 0.0
        operation = ""
        shouldClearDisplay = true
    }
}