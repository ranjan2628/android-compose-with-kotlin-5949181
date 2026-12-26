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
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
 * 4. THE 5 GOLDEN RULES OF JETPACK COMPOSE FOR XML DEVELOPERS
 * ------------------------------------------------------------------------------------
 *
 * RULE 1: Say "Bye-bye" to ConstraintLayout as your default!
 *   In XML, nested layouts caused multi-pass measurement penalties, making ConstraintLayout mandatory.
 *   In Compose, the layout engine is single-pass and handles nested Rows and Columns
 *   with zero performance penalty! Use Row, Column, and Box first.
 *
 * RULE 2: Modifier Order Matters!
 *   Modifiers execute sequentially in order of invocation:
 *   - Modifier.padding(16.dp).background(Color.Red) -> Padding is OUTSIDE (Margin effect).
 *   - Modifier.background(Color.Red).padding(16.dp) -> Padding is INSIDE (Padding effect).
 *
 * RULE 3: Always consume Scaffold inner padding!
 *   Scaffold content lambdas provide `innerPadding: PaddingValues`.
 *   Always pass `Modifier.padding(innerPadding)` to your root layout to prevent your UI
 *   from drawing underneath system status bars, navigation bars, or notch cutouts.
 *
 * RULE 4: Spacers require layout sizing modifiers, NOT padding!
 *   Use `Spacer(modifier = Modifier.height(16.dp))` or `width(16.dp)`.
 *   `Spacer(modifier = Modifier.padding(16.dp))` leaves intrinsic dimensions as 0.dp!
 *
 * RULE 5: Never hardcode Colors or Font Sizes!
 *   Avoid `Color(0xFF...)` or static `colorResource(R.color.md_theme_secondary)`.
 *   Always reference `MaterialTheme.colorScheme.secondary`, `onSurface`, `primary`, etc.
 *   This ensures your UI automatically adapts to Dark Mode and dynamic system themes!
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
                        style = MaterialTheme.typography.headlineMedium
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
