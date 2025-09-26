package com.example.jetpack_compose.Screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun Practice1(){

    Column (modifier = Modifier
        .padding(all = 30.dp)
        .border(4.dp, Color.Red)
        .padding(20.dp)
        .border(2.dp,Color.Blue)
        .padding(12.dp)

    ){

        Text(
            text="Hello Faizullah",
            color = Color.Green,
            fontSize = 30.sp,
            modifier = Modifier.padding(start = 50.dp),
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.SansSerif,
            textDecoration = TextDecoration.combine(
                listOf(
                    TextDecoration.LineThrough,
                    TextDecoration.Underline
                )
            )
        )

        Text(
            text = "welcome here",
            textDecoration = TextDecoration.Underline
        )
    }

}