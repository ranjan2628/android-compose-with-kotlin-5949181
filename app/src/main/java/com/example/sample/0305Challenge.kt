/**
 * ====================================================================================
 * JETPACK COMPOSE & KOTLIN STUDY GUIDE & PRACTICE ROADMAP
 * ====================================================================================
 *
 * 1. CORE COMPOSE ARCHITECTURE & PATTERNS DEMONSTRATED IN THIS FILE:
 *
 *    A. STATE MANAGEMENT & UNIDIRECTIONAL DATA FLOW (UDF):
 *       - State Flows Down: Parent (Challenge0305) holds mutable state and passes values down to children.
 *       - Events Flow Up: Child (EnterGuess) notifies parent via lambda callbacks (onGuessChange, checkGuess).
 *       - Key APIs: `remember`, `mutableStateOf`, `by` property delegate.
 *       - Callbacks: `onGuessChange: (String) -> Unit` (passes typed text up), `checkGuess: () -> Unit` (triggers check).
 *
 *    B. KOTLIN COLLECTION SEARCH LOGIC:
 *       - `states.find { it.contains(guess, ignoreCase = true) }`:
 *         - `.find { }` iterates through list and returns first matching element or `null`.
 *         - `it` represents each item in `states`.
 *         - `it.contains(guess, ignoreCase = true)` checks substring match ignoring case.
 *
 *    C. COMPOSABLE LAYOUTS & CONTAINERS:
 *       - `Scaffold` & `innerPadding`: Handles system bars/TopAppBar offsets so content isn't overlapped.
 *       - `LazyVerticalGrid`: Efficient scrollable grid container.
 *       - `GridCells.Adaptive(minSize = 120.dp)`: Dynamically calculates column count based on available width.
 *       - `Modifier.weight(1f)`: Bounds scrollable views inside Column containers.
 *
 * ====================================================================================
 * 2. KOTLIN PREREQUISITES ROADMAP (MASTER THESE BEFORE COMPOSE):
 *
 *    1. Lambdas & Higher-Order Functions:
 *       - Function types: `(String) -> Unit`, `() -> Unit`
 *       - Implicit `it` parameter & trailing lambda syntax `{ ... }`
 *    2. Collection Operations:
 *       - `.find { }`, `.filter { }`, `.map { }`, `.any { }`
 *    3. Null Safety & Nullable Types:
 *       - `String?`, safe call `?.`, Elvis operator `?:`
 *    4. Property Delegates:
 *       - `var state by remember { mutableStateOf(...) }`
 *
 * ====================================================================================
 * 3. ALL 100% FREE LEARNING WEBSITES & RESOURCES:
 *
 *    A. OFFICIAL GOOGLE & JETBRAINS PLATFORMS:
 *       - Android Basics with Compose Course:
 *         https://developer.android.com/courses/android-basics-compose/course
 *       - Kotlin Koans (Interactive Browser Practice):
 *         https://play.kotlinlang.org/koans
 *       - Kotlin Playground (Browser Compiler):
 *         https://play.kotlinlang.org
 *       - Android Codelabs (Guided Tutorials):
 *         https://developer.android.com/codelabs
 *       - State in Jetpack Compose Codelab:
 *         https://developer.android.com/codelabs/jetpack-compose-state
 *
 *    B. INTERACTIVE PRACTICE PLATFORMS:
 *       - Exercism Kotlin Track (Free Mentor Feedback):
 *         https://exercism.org/tracks/kotlin
 *       - Codewars (Kotlin Katas):
 *         https://www.codewars.com
 *       - LeetCode (Kotlin Problem Solving):
 *         https://leetcode.com
 *
 *    C. BEST FREE YOUTUBE CHANNELS:
 *       - Philipp Lackner: https://www.youtube.com/@PhilippLackner
 *       - Android Developers (Official): https://www.youtube.com/@AndroidDevelopers
 *       - Stevdza-San: https://www.youtube.com/@StevdzaSan
 *       - freeCodeCamp.org: https://www.youtube.com/@freecodecamp
 *
 *    D. ROADMAPS & REFERENCE CHEAT SHEETS:
 *       - Android Developer Roadmap: https://roadmap.sh/android
 *       - Compose Academy: https://compose.academy
 *       - ProAndroidDev: https://proandroiddev.com
 *
 * ====================================================================================
 * 4. PRACTICE MINI-PROJECTS:
 *
 *    - Project 1: Pure Kotlin Console App using .filter and .find on a List.
 *    - Project 2: Counter & Text Reverser in Compose (State Hoisting & Callbacks).
 *    - Project 3: Live Filter Grid / List in Compose (Search Bar + LazyVerticalGrid).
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
