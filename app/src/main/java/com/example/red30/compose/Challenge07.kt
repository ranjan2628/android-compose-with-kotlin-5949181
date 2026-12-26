package com.example.red30.compose

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.red30.R

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Challange07(){

    /**
     *Thinking about Modifier as a toolkit for building scalable, maintainable UIs in larger applications, here are the key property categories you should focus on:
     *
     * Layout & Sizing: padding, size, width, height, fillMaxSize, fillMaxWidth, and Spacer. These control how elements occupy space.
     * Alignment & Positioning: verticalAlignment (within Rows), horizontalAlignment, and layoutWeight. These handle how children sit relative to parents.
     * Appearance & Styling: background, color, border, and elevation. These define the visual look.
     * Interaction & Behavior: clickable, onLongClick, pointerInput, and semantics. These add functionality.
     * Composition: then, composed, and replace. These allow chaining or transforming modifiers.
     *
     *
     * Image background-> painter = painterResource(R.drawable)
     * Text Color ->  color = colorResource(R.color) and style,stringResource
     * Spaces -> Used for margin
     */
    Scaffold { //CardView
        Column(Modifier.fillMaxSize().
            fillMaxWidth().
            padding(8.dp,16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                /**Image and Text*/
                Image(
                    painter = painterResource(R.mipmap.ic_launcher_foreground),
                    contentDescription = "logo",
                    Modifier.width(90.dp)
                )
                Text(text= stringResource(R.string.tagline),
                    Modifier.fillMaxWidth(),
                    color = colorResource(R.color.md_theme_secondary),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineLarge
                )
            }
            Spacer(Modifier.height(16.dp))

            Text(text= stringResource(R.string.about_header_label),
                Modifier.fillMaxWidth(),
                color = Color.Black,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(Modifier.height(16.dp))
            Text(text= stringResource(R.string.about_content),
                style = MaterialTheme.typography.bodyLarge)

        }
    }
}

//Write Preview
@Preview(showBackground = true)
@Composable
fun showUI(){
    Challange07()
}


