package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1.data.CalculatorState
import com.example.lab1.logic.*
import com.example.lab1.ui.theme.Lab1Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorUI()
                }
            }
        }
    }
}

@Composable
fun CalculatorUI() {
    val state = remember { CalculatorState() }
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(state.display) {
        coroutineScope.launch {
            scrollState.scrollTo(scrollState.maxValue)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = state.operation,
            fontSize = 24.sp,
            color = Color.Gray,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            textAlign = TextAlign.End
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .horizontalScroll(scrollState),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = state.display,
                fontSize = 48.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.wrapContentWidth(Alignment.End),
                textAlign = TextAlign.End,
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // First row of buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            CalculatorButton(text = "C", modifier = Modifier.weight(1f)) { onClearClick(state) }
            CalculatorButton(text = "/", modifier = Modifier.weight(1f)) { onOperationClick(state, "/") }
            CalculatorButton(text = "*", modifier = Modifier.weight(1f)) { onOperationClick(state, "*") }
            CalculatorButton(text = "DEL", modifier = Modifier.weight(1f)) {
                if (state.display.length > 1 && state.display != "Error") {
                    state.display = state.display.dropLast(1)
                } else {
                    state.display = "0"
                }
            }
        }
        // Second row of buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            CalculatorButton(text = "7", modifier = Modifier.weight(1f)) { onNumberClick(state, 7) }
            CalculatorButton(text = "8", modifier = Modifier.weight(1f)) { onNumberClick(state, 8) }
            CalculatorButton(text = "9", modifier = Modifier.weight(1f)) { onNumberClick(state, 9) }
            CalculatorButton(text = "-", modifier = Modifier.weight(1f)) { onOperationClick(state, "-") }
        }
        // Third row of buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            CalculatorButton(text = "4", modifier = Modifier.weight(1f)) { onNumberClick(state, 4) }
            CalculatorButton(text = "5", modifier = Modifier.weight(1f)) { onNumberClick(state, 5) }
            CalculatorButton(text = "6", modifier = Modifier.weight(1f)) { onNumberClick(state, 6) }
            CalculatorButton(text = "+", modifier = Modifier.weight(1f)) { onOperationClick(state, "+") }
        }
        // Fourth row of buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            CalculatorButton(text = "1", modifier = Modifier.weight(1f)) { onNumberClick(state, 1) }
            CalculatorButton(text = "2", modifier = Modifier.weight(1f)) { onNumberClick(state, 2) }
            CalculatorButton(text = "3", modifier = Modifier.weight(1f)) { onNumberClick(state, 3) }
            CalculatorButton(text = "=", modifier = Modifier.weight(1f)) { onEqualsClick(state) }
        }
        // Fifth row of buttons (0 and .)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            CalculatorButton(text = "0", modifier = Modifier.weight(1f)) { onNumberClick(state, 0) }
            CalculatorButton(text = ".", modifier = Modifier.weight(1f)) {
                if (!state.display.contains(".")) {
                    state.display += "."
                }
            }
            Spacer(modifier = Modifier.weight(2f)) // This spacer fills the remaining space
        }
    }
}

// Separate composable for the calculator buttons
@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(4.dp)
            .aspectRatio(1f),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(text = text, fontSize = 28.sp)
    }
}


@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    Lab1Theme {
        CalculatorUI()
    }
}