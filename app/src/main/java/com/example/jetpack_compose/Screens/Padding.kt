package com.example.jetpack_compose.Screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp


@Composable
fun Padding1(){

    Column (modifier = Modifier
//        .padding(top =150.dp, start = 50.dp)
//        .padding(all = 100.dp)
        .padding(horizontal = 30.dp, vertical = 50.dp)
        .border(1.dp,Color.Red)
    ){

        Text(text="My name is Faizullah",
            color = Color.Blue,
            fontWeight = FontWeight.W900,
            textAlign = TextAlign.Center

            )
    }
}