package com.example.jetpack_compose.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun StatelessTextField(

    text: String,
    onTextChanged:(String) -> Unit
){
    Column(modifier = Modifier.padding(all = 100.dp)) {
        TextField(
            value = text,
            onValueChange =onTextChanged,
            label = {Text(text="Enter Text")}
        )
        Text(text="You Typed: $text")
    }


}