package com.example.sample

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.red30.R

@Composable
fun DesignInCompose(){

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment=Alignment.CenterVertically ) {
            Image(painter = painterResource(R.mipmap.ic_launcher_foreground),
                contentDescription = "logo",
                modifier = Modifier
                    .padding(4.dp)
                    .size(90.dp),)
            Text(
                stringResource(R.string.tagline),
                color = Color(0xFF520012),
                fontSize = 16.sp,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center)
        }


       Spacer(Modifier.padding(16.dp))

        Text("Text2")

        Spacer(Modifier.padding(top = 16.dp))

        Text("Text3")

        Text("Text3")

    }


}


@Preview(showBackground = true)
@Composable
fun showDesignInCompose(){
    DesignInCompose()
}