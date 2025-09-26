package com.example.jetpack_compose.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun StatefulTextField(){

    var text by remember { mutableStateOf("") }


    Column(modifier = Modifier.padding(all = 100.dp)) {
        TextField(
            value = text,
            onValueChange = {
                newText ->text = newText
            },
            label = {Text(text="Name") }
        )

        Text(text="You Typed: $text")

    }

}