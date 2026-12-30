/**
 * ====================================================================================
 * 🚀 COMPLETE BEGINNER TO EXPERT ROADMAP & MASTER STUDY GUIDE
 * ====================================================================================
 *
 * 📌 SECTION 1: 12-WEEK STRUCTURED ROADMAP FOR EXPERIENCED DEVELOPERS
 * ====================================================================================
 *
 * 📍 PHASE 1: KOTLIN FUNCTIONAL MASTERY & IDIOMATIC SYNTAX (Weeks 1–2 | ~5–7 hrs/wk)
 *    --------------------------------------------------------------------------------
 *    - Goal: Transition from legacy Java/Kotlin to idiomatic, functional Kotlin.
 *    - Topics: Lambdas, Higher-Order Functions, Collection APIs (`.find`, `.filter`, `.map`),
 *              Null Safety (`String?`, `?.`, `?:`), Extension Functions, Scope Functions (`let`, `run`, `apply`),
 *              Property Delegates (`by`).
 *    - Daily Action: 15–20 mins on Kotlin Koans.
 *    - Practice: [Project 1] Pure Kotlin Console App searching & filtering data models.
 *    - Direct Links:
 *        • Kotlin Koans: https://play.kotlinlang.org/koans
 *        • Kotlin Playground: https://play.kotlinlang.org
 *        • Exercism Kotlin Track: https://exercism.org/tracks/kotlin
 *
 * 📍 PHASE 2: JETPACK COMPOSE UI & STATE MANAGEMENT (Weeks 3–5 | ~8–10 hrs/wk)
 *    --------------------------------------------------------------------------------
 *    - Goal: Master Declarative Layouts, State Hoisting, and Unidirectional Data Flow (UDF).
 *    - Topics:
 *        • Layouts: `Column`, `Row`, `Box`, `Scaffold`, `LazyColumn`, `LazyVerticalGrid` (`GridCells.Adaptive`).
 *        • Insets: Scaffold `innerPadding` consumption.
 *        • State: `remember`, `mutableStateOf`, `by` delegate, state hoisting, callbacks `(T) -> Unit`.
 *    - Practice:
 *        • [Project 2] Counter & Text Reverser App.
 *        • [Project 3] Live Filter Grid / List with dynamic searching (`.filter`).
 *    - Direct Links:
 *        • Android Basics with Compose Course: https://developer.android.com/courses/android-basics-compose/course
 *        • State in Compose Codelab: https://developer.android.com/codelabs/jetpack-compose-state
 *        • Philipp Lackner Channel: https://www.youtube.com/@PhilippLackner
 *        • Android Developers Official: https://www.youtube.com/@AndroidDevelopers
 *        • Stevdza-San Channel: https://www.youtube.com/@StevdzaSan
 *
 * 📍 PHASE 3: MODERN ARCHITECTURE & DATA LAYER (Weeks 6–8 | ~10 hrs/wk)
 *    --------------------------------------------------------------------------------
 *    - Goal: Build production-ready app architecture (MVVM/MVI, Flow, DI, Persistence).
 *    - Topics:
 *        • ViewModel & StateFlow: `collectAsStateWithLifecycle()`.
 *        • Kotlin Coroutines & Flow: Dispatchers (`IO`, `Main`), Flow operators (`map`, `stateIn`).
 *        • Dependency Injection: Hilt or Koin (`koin-androidx-compose`).
 *        • Data Layer: Room Database, Ktor / Retrofit, DataStore Preferences.
 *        • Navigation: Jetpack Navigation Compose / Navigation 3.
 *    - Practice: Build a real-world News/Movie/Weather app consuming a REST API with offline caching.
 *    - Direct Link:
 *        • Official Architecture Guide: https://developer.android.com/topic/architecture
 *
 * 📍 PHASE 4: EXPERT & SENIOR LEVEL ENGINEERING (Weeks 9–12+ | Ongoing)
 *    --------------------------------------------------------------------------------
 *    - Goal: Senior Mastery — Performance Optimization, Profiling, Modularization, & Testing.
 *    - Topics:
 *        • Compose Performance: Minimizing recompositions, `derivedStateOf`, `@Stable`/`@Immutable`, Baseline Profiles.
 *        • Profiling: Android Studio Profilers (CPU, Memory, System Trace / Perfetto).
 *        • Multi-Module Architecture: Feature modules, Core Data/Network modules.
 *        • Automated Testing: Unit tests (JUnit 5, Turbine for Flows), Compose UI tests, Screenshot testing.
 *    - Practice & Code Study:
 *        • Study Google's Official Production App: https://github.com/android/nowinandroid
 *        • Read Compose Source Code directly in Android Studio (`Cmd + Click` / `Ctrl + Click`).
 *
 * ====================================================================================
 * 📌 SECTION 2: JETPACK COMPOSE & MATERIAL 3 CORE CONCEPTS REVIEWED
 * ====================================================================================
 *
 * 1. MATERIAL DESIGN 3 COLOR ROLES:
 *    - `on<Role>` naming convention: Text/icon color placed on top of corresponding background.
 *    - Primary Palette: `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`.
 *    - Secondary Palette: `secondary`, `onSecondary`, `secondaryContainer`, `onSecondaryContainer`.
 *    - Tertiary Palette: `tertiary`, `onTertiary`, `tertiaryContainer`, `onTertiaryContainer`.
 *    - Surface & Neutral: `background`, `onBackground`, `surface`, `onSurface`, `surfaceVariant`, `onSurfaceVariant`.
 *    - Utility: `error`, `onError`, `errorContainer`, `onErrorContainer`, `outline`, `scrim`.
 *
 * 2. UNIDIRECTIONAL DATA FLOW (UDF) & STATE HOISTING:
 *    - State flows DOWN from parent to child (`guess`, `guessedState`).
 *    - Events flow UP from child to parent via callbacks (`onGuessChange: (String) -> Unit`, `checkGuess: () -> Unit`).
 *    - `@Composable` functions CANNOT be called inside event handlers (`onClick = { }`).
 *
 * 3. KOTLIN COLLECTION SEARCH LOGIC:
 *    - `states.find { it.contains(guess.trim(), ignoreCase = true) }`:
 *      Iterates list, returns first matching element or `null`. Checks string containment ignoring case.
 *
 * 4. INSETS & ADAPTIVE GRIDS:
 *    - `Scaffold(innerPadding)`: Consuming `innerPadding` on root container prevents TopAppBar/status bar clipping.
 *    - `LazyVerticalGrid`: Using `GridCells.Adaptive(minSize = 120.dp)` calculates column count dynamically
 *      based on available screen width (Width / 120dp).
 *    - `Modifier.weight(1f)`: Required to bound scrollable containers inside `Column` layouts.
 *
 * ====================================================================================
 * 📌 SECTION 3: ALL DIRECT LINKS SUMMARY
 * ====================================================================================
 * • Android Basics Course: https://developer.android.com/courses/android-basics-compose/course
 * • State in Compose Codelab: https://developer.android.com/codelabs/jetpack-compose-state
 * • Kotlin Koans: https://play.kotlinlang.org/koans
 * • Kotlin Playground: https://play.kotlinlang.org
 * • Exercism Kotlin Track: https://exercism.org/tracks/kotlin
 * • Codewars: https://www.codewars.com
 * • LeetCode: https://leetcode.com
 * • Philipp Lackner YouTube: https://www.youtube.com/@PhilippLackner
 * • Android Developers YouTube: https://www.youtube.com/@AndroidDevelopers
 * • Stevdza-San YouTube: https://www.youtube.com/@StevdzaSan
 * • freeCodeCamp YouTube: https://www.youtube.com/@freecodecamp
 * • Android Developer Roadmap: https://roadmap.sh/android
 * • Compose Academy: https://compose.academy
 * • ProAndroidDev: https://proandroiddev.com
 * • NowInAndroid GitHub Repo: https://github.com/android/nowinandroid
 * • Official Architecture Guide: https://developer.android.com/topic/architecture
 * ====================================================================================
 */

package com.example.sample
