package com.example.sample

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MaterialTheme0202(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(
            24.dp, Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Wrap with Your Theme
        MaterialThemeEx {

            var checked = true
            var checkesSwith : MutableState<Boolean> = remember{mutableStateOf(true)}

            //Based on Data/state  changed - recomposition happened required mutableStateOf to observe and tell/remember like table
            // current and last value -only to specific ui
            Switch(
            checked = checkesSwith. value,
            onCheckedChange = { checkesSwith.value = !checkesSwith.value }
            )


            Switch(checked = true, onCheckedChange = {})

            Checkbox(checked = true, onCheckedChange = {})

            Slider(value = .6F, onValueChange = {})

            FloatingActionButton(onClick = { /*TODO*/ }) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null
                )
            }

            CircularProgressIndicator(
                modifier = Modifier.width(64.dp),
            )
            Text("This is my very Normal text")
            
            CompositionLocalProvider(
                LocalTextStyle provides LocalTextStyle.current.copy(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Cursive,
                    color = MaterialTheme.colorScheme.tertiary
                )
            ) {
                Text("This is my very special text")
                Text("This is also my very special text")
            }

            FilledTonalButton(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                onClick = { /*TODO*/ }
            ) {
                Text(
                    text = "Button",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
    }
}

private val DarkColorScheme = darkColorScheme(
    primary = Color.DarkGray,
    secondary = Color.Cyan,
    tertiary = Color.Magenta,
    primaryContainer = Color.DarkGray,
    onPrimaryContainer = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color.DarkGray,
    secondary = Color.Cyan,
    tertiary = Color.Magenta,
    primaryContainer = Color.DarkGray,
    onPrimaryContainer = Color.White
)

@Composable
fun MaterialThemeEx(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

@Composable
private fun MaterialTheme0202Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MaterialTheme0202Preview() {
    MaterialThemeEx {
        MaterialTheme0202()
    }
}

@Preview(name = "App Theme Light", showBackground = true)
@Preview(name = "App Theme Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SampleThemePreview() {
    AppTheme0202 {
        MaterialTheme0202()
    }
}
