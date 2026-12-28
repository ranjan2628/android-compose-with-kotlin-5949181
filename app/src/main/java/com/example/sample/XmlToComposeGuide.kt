package com.example.sample

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.red30.R

/**
 * ====================================================================================
 *                XML TO JETPACK COMPOSE: THE COMPLETE TRANSITION GUIDE
 * ====================================================================================
 *
 * KEY MENTAL SHIFT:
 * - XML (Imperative): You inflate layout XML, get View instances via findViewById/Binding,
 *   and mutate their properties (e.g. textView.text = "Hello").
 * - Compose (Declarative): You describe what the UI should look like for a given state.
 *   When state changes, Compose re-executes ("recomposes") your functions automatically.
 *
 * ------------------------------------------------------------------------------------
 * 1. DIRECT LAYOUT MAPPINGS
 * ------------------------------------------------------------------------------------
 *  XML View Tag                       Jetpack Compose Equivalent
 *  --------------------------------  -------------------------------------------------
 *  <LinearLayout orientation="vertical">   Column { ... }
 *  <LinearLayout orientation="horizontal"> Row { ... }
 *  <FrameLayout>                      Box { ... }
 *  <RelativeLayout> / <ConstraintLayout>  Row / Column (Primary) or Box / ConstraintLayout
 *  <ScrollView>                       Column(Modifier.verticalScroll(rememberScrollState()))
 *  <RecyclerView>                     LazyColumn { items(...) { ... } }
 *  <CardView>                         ElevatedCard { ... } or Card { ... }
 *  <TextView>                         Text(text = "...")
 *  <ImageView>                        Image(painter = painterResource(...), contentDescription = ...)
 *  <View android:layout_height="16dp"> Spacer(modifier = Modifier.height(16.dp))
 *
 * ------------------------------------------------------------------------------------
 * 2. ATTRIBUTE MAPPINGS (XML Attributes -> Compose Modifiers)
 * ------------------------------------------------------------------------------------
 *  XML Attribute                      Compose Modifier Equivalent
 *  --------------------------------  -------------------------------------------------
 *  android:layout_width="match_parent"  Modifier.fillMaxWidth()
 *  android:layout_height="match_parent" Modifier.fillMaxHeight() / fillMaxSize()
 *  android:layout_width="wrap_content"  (Default behavior in Compose, omit sizing modifier)
 *  android:layout_weight="1"            Modifier.weight(1f) (used in RowScope / ColumnScope)
 *  android:padding="16dp"               Modifier.padding(16.dp)
 *  android:layout_margin="16dp"         Modifier.padding(16.dp) (Outside element boundary)
 *  android:gravity="center"             verticalAlignment / horizontalArrangement on container
 *  android:background="@color/..."      Modifier.background(MaterialTheme.colorScheme.surface)
 *
 * ------------------------------------------------------------------------------------
 * 3. MANDATORY KEYWORDS & CONCEPTS CHEAT SHEET
 * ------------------------------------------------------------------------------------
 *
 *  CATEGORY          KEYWORD / CONCEPT       WHAT IT DOES & WHEN TO USE IT
 *  ---------------   ---------------------   --------------------------------------------------
 *  STATE             mutableStateOf(x)       Creates observable state. Changing x triggers recomposition.
 *  STATE             remember { ... }        Preserves state across recompositions (resets on rotation).
 *  STATE             rememberSaveable { .. } Preserves state across configuration changes (survives rotation).
 *  STATE HOISTING    State Hoisting          Pattern: Pass state down via value, pass events up via lambda.
 *  SIDE EFFECTS      LaunchedEffect(key)     Runs suspend function coroutines when key changes or enters composition.
 *  SIDE EFFECTS      DisposableEffect(key)   Runs cleanup logic (onDispose) when composable leaves UI tree.
 *  SIDE EFFECTS      derivedStateOf { ... }  Calculates derived state only when inputs change (prevents extra recompositions).
 *  PERFORMANCE       LazyColumn / LazyRow    Efficient list rendering (RecyclerView equivalent). Recycles off-screen items.
 *  PERFORMANCE       key(id) { ... }         Helps Compose identify items in lists during structural changes.
 *  THEMING           MaterialTheme.colorScheme Theme palette tokens (primary, secondary, surface, background).
 *  THEMING           MaterialTheme.typography  Dynamic typography scales (headlineLarge, titleMedium, bodyLarge).
 *  PREVIEWS          @Preview(showSystemUi)  Renders Android status & navigation bars in design view.
 *  PREVIEWS          @PreviewParameter       Injects sample data providers into composable previews.
 *
 * ------------------------------------------------------------------------------------
 * 4. THE 10 GOLDEN RULES OF JETPACK COMPOSE (BEGINNER TO EXPERT)
 * ------------------------------------------------------------------------------------
 *
 * RULE 1: Layout Selection — Prefer Row, Column & Box over ConstraintLayout!
 *   Compose single-pass layout engine makes nested Rows/Columns performant without multi-pass XML penalties.
 *   Use ConstraintLayout only for complex dynamic constraints.
 *
 * RULE 2: Modifier Sequential Ordering Matters!
 *   Modifiers execute top-to-bottom in order of invocation:
 *   - Modifier.padding(16.dp).background(Color.Red) -> Outer Margin effect.
 *   - Modifier.background(Color.Red).padding(16.dp) -> Inner Padding effect.
 *
 * RULE 3: Inset Safety — Always Consume Scaffold Padding!
 *   Scaffold provides `innerPadding: PaddingValues`. Pass `Modifier.padding(innerPadding)` to root layouts
 *   to guarantee status bar, navigation bar, and notch cutout safety.
 *
 * RULE 4: Sizing vs Spacing — Spacers Need Height/Width, Not Padding!
 *   Use `Spacer(modifier = Modifier.height(16.dp))` or `width(16.dp)`.
 *   Using `Spacer(modifier = Modifier.padding(16.dp))` leaves intrinsic size as 0.dp.
 *
 * RULE 5: Material Design System — Never Hardcode Colors, Fonts, or Shapes!
 *   Always reference `MaterialTheme.colorScheme.secondary`, `MaterialTheme.typography`, and `MaterialTheme.shapes`.
 *   This ensures automatic Dark Mode, light mode, and system accessibility compatibility.
 *
 * RULE 6: State Hoisting & Unidirectional Data Flow (UDF)!
 *   Pass state DOWN via values (`value: T`); pass events UP via lambdas (`onValueChange: (T) -> Unit`).
 *   Keep UI composables stateless for maximum testability and reusability.
 *
 * RULE 7: State Preservation — `remember` vs `rememberSaveable`!
 *   Use `remember` for transient state during recomposition.
 *   Use `rememberSaveable` for state that must survive screen rotations and process death.
 *
 * RULE 8: Efficient Lists — Always Use `LazyColumn`/`LazyRow` with `key()`!
 *   Never use `Column` + `verticalScroll()` for long dynamic lists. Use `LazyColumn` and provide stable
 *   item `key` parameters so Compose recycles items efficiently.
 *
 * RULE 9: Recomposition Performance — Defer Fast-Changing State Reads!
 *   Never read rapidly changing state (like scroll offset or animation timers) directly in composition.
 *   Defer reads to layout/draw phases using lambda modifiers (e.g. `Modifier.offset { IntOffset(x.value, 0) }`).
 *
 * RULE 10: Side Effect Safety — Never Mutate State Directly in Composable Bodies!
 *   Side effects (network calls, DB queries, state mutations) must never run bare inside a composable function body.
 *   Always encapsulate them inside `LaunchedEffect`, `DisposableEffect`, or ViewModel handlers.
 *
 * ------------------------------------------------------------------------------------
 * 5. THEMING & STYLING IN COMPOSE (VS XML) — KEY TAKEAWAYS
 * ------------------------------------------------------------------------------------
 * - M3 Theming with Kotlin: Unlike the traditional XML View system, Compose defines app themes using
 *   Kotlin classes for ColorScheme, Shapes, and Typography, allowing for declarative customization.
 * - Theme Builder Utility: You can use the Material Design Theme Builder to select key colors and fonts,
 *   which automatically generates the necessary Kotlin files (color, type, theme) for your project.
 * - Dynamic Application: The generated AppTheme composable checks for light/dark modes and dynamic
 *   coloring support, passing these settings to MaterialTheme to style your UI elements consistently throughout the app.

 * - Creating a Custom Theme: You can define a new composable function to handle specific color schemes,
 *   allowing you to apply a unique style (like a custom purple button) to a specific section of your layout instead of the default system theme.
 * - Using CompositionLocals: This tool lets you share data, like text styles, down the composition tree
 *   without passing parameters. It's ideal for applying specific styles (like cursive fonts or bold weights) to individual components without affecting the rest of the UI.
 * - Direct Color Definition: You can create color instances directly using hex values, though defining
 *   colors in your theme is recommended for better maintainability in larger applications.
 * ====================================================================================
 */

/**
 * Practical Example: Translating an XML CardView screen to Jetpack Compose.
 */
@Composable
fun XmlToComposeDemoScreen(modifier: Modifier = Modifier) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Equivalent to XML <CardView app:cardElevation="4dp" app:contentPadding="16dp">
            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // ImageView: android:layout_width="90dp" android:layout_height="90dp"
                    Image(
                        painter = painterResource(R.mipmap.ic_launcher_foreground),
                        contentDescription = stringResource(R.string.about_header_label),
                        modifier = Modifier.size(90.dp)
                    )

                    // TextView: android:layout_weight="1" android:gravity="center"
                    Text(
                        text = stringResource(R.string.tagline),
                        modifier = Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineMedium,
                    )
                }
            }

            // Replacing XML Margin Spacing between elements
            Spacer(modifier = Modifier.height(8.dp))

            // Body content text using MaterialTheme colors and typography
            Text(
                text = stringResource(R.string.about_content),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

/**
 * Preview in Light Mode & System UI overlay
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun XmlToComposeDemoScreenPreview() {
    MaterialTheme {
        XmlToComposeDemoScreen()
    }
}

// ====================================================================================
// PRACTICAL EXAMPLES FOR THEMING, COMPOSITION LOCALS & DIRECT COLORS
// ====================================================================================

/**
 * EXAMPLE 1: Creating a Custom Theme Composable
 * Defines a local sub-theme composable to override colors/styles for a specific UI section
 * (e.g. a custom purple button layout) without affecting the root application theme.
 */
@Composable
fun CustomPurpleTheme(content: @Composable () -> Unit) {
    val customColorScheme = MaterialTheme.colorScheme.copy(
        primary = Color(0xFF800080),       // Custom purple
        onPrimary = Color.White, //font color,
        onSecondary = Color.Black,
        onPrimaryContainer = Color.Black
    )
    MaterialTheme(
        colorScheme = customColorScheme,
        content = content
    )
}

/**
 * EXAMPLE 2: Using CompositionLocals
 * Demonstrates passing UI styling (like LocalTextStyle) implicitly down the composition tree
 * without passing explicit parameters to child composables.
 */
@Composable
fun CompositionLocalStyleDemo() {
    val boldCursiveTextStyle = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Bold,
        color = Color(0xFF6200EE)
    )

    // All composables inside this provider block automatically inherit the custom style
    CompositionLocalProvider(LocalTextStyle provides boldCursiveTextStyle) {
        Column {
            Text("This text inherits bold purple style implicitly via CompositionLocal!")
            Text("Child text elements also inherit it automatically.")
        }
    }
}

/**
 * EXAMPLE 3: Direct Color Definition vs Theme Token Usage
 * Direct hex instantiation is possible with Color(0xFFRRGGBB), though theme references
 * are preferred for app-wide maintainability and automatic dark mode support.
 */
@Composable
fun DirectColorDemo() {
    // Direct color instantiation using hex ARGB format (0xFF = 100% Alpha)
    val customTealColor = Color(0xFF008080)

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Direct color usage
        Text(text = "Direct Hex Color", color = customTealColor)

        // Recommended: Theme token color usage
        Text(text = "Theme Palette Color", color = MaterialTheme.colorScheme.primary)
    }
}

/**
 * Preview illustrating the custom theme, CompositionLocal styling, and direct colors.
 */
@Preview(showBackground = true)
@Composable
fun ThemingConceptsDemoPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Section 1: Custom Purple Sub-Theme
            CustomPurpleTheme {
                Button(onClick = { }) {
                    Text("Custom Purple Theme Button")
                }
            }

            // Section 2: CompositionLocal Implicit Styling
            CompositionLocalStyleDemo()

            // Section 3: Direct Hex Color vs Theme Token
            DirectColorDemo()
        }
    }
}
