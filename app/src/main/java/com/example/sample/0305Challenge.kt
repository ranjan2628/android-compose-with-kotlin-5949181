/**
 * ====================================================================================
 * JETPACK COMPOSE PRACTICE & LEARNING GUIDE
 * ====================================================================================
 *
 * CORE COMPOSE ARCHITECTURE & PATTERNS:
 *
 * 1. STATE MANAGEMENT & UNIDIRECTIONAL DATA FLOW (UDF)
 *    - State Hoisting: Keep state in parent composables and pass values down to children.
 *    - Event Handling: Pass lambda callbacks upward from child composables to handle user actions.
 *    - Key APIs: `remember`, `mutableStateOf`, `by` property delegate.
 *
 * 2. COMPOSABLE LAYOUTS & CONTAINERS
 *    - Slot Layouts: `Scaffold` and consuming `PaddingValues` (`innerPadding`).
 *    - Lazy Lists & Grids: `LazyColumn`, `LazyVerticalGrid`, `GridCells.Adaptive`.
 *    - Layout Modifiers: `Modifier.fillMaxSize()`, `Modifier.weight(1f)`, `Modifier.padding()`.
 *
 * 3. MATERIAL DESIGN 3 THEMING & STYLING
 *    - Color Scheme: `MaterialTheme.colorScheme` (Primary, Secondary, Surface, Tertiary, etc.).
 *    - Typography & Shapes: `MaterialTheme.typography`, `MaterialTheme.shapes`.
 *    - Material 3 Components: `Scaffold`, `TopAppBar`, `TextField`, `Button`, `Box`.
 *
 * 4. PREVIEWS & TOOLING
 *    - `@Preview`: Visualizing composables inside Android Studio preview pane.
 * ====================================================================================
 */
package com.example.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.red30.compose.ui.theme.Red30TechTheme

@Composable
fun Challenge0305(
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("What state are you in?") }
            )
        }
    ) { innerPadding ->
        val states: List<String> = remember {
            listOf(
                "Maryland",
                "Texas",
                "California",
                "Maine",
                "Utah",
                "Washington",
                "Ranjan"
            )
        }
        var guess by remember { mutableStateOf("") }
        var guessedState: String? by remember { mutableStateOf(null) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            EnterGuess(
                guess = guess,
                onGuessChange = { guess = it },
                checkGuess = {
                    if (guess.isNotBlank()) {
                        guessedState = states.find { it.contains(guess.trim(), ignoreCase = true) }
                        guess = ""
                    }
                },
            )
            Spacer(modifier = Modifier.height(24.dp))
            DisplayStates(
                modifier = Modifier.weight(1f),
                states = states,
                guessedState = guessedState
            )
        }
    }
}

@Composable
private fun EnterGuess(
    modifier: Modifier = Modifier,
    guess: String,
    onGuessChange: (String) -> Unit,
    checkGuess: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = guess,
            onValueChange = onGuessChange,
            enabled = true,
            placeholder = { Text("Enter a state") },
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = checkGuess
        ) {
            Text(
                text = "Make your guess",
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
private fun DisplayStates(
    modifier: Modifier = Modifier,
    states: List<String>,
    guessedState: String?
) {
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Adaptive(minSize = 120.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(states) { item ->
            val isSelected = guessedState == item
            val borderColor =
                if (isSelected) MaterialTheme.colorScheme.tertiary else Color.Transparent

            Box(
                modifier = Modifier
                    .height(120.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainer)
                    .border(
                        width = 4.dp,
                        color = borderColor
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isSelected) item else "",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Preview
@Composable
private fun Challenge0305Preview() {
    Red30TechTheme {
        Challenge0305()
    }
}
