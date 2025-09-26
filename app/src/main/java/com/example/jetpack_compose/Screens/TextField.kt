package com.example.jetpack_compose.Screens

import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.TextFieldValue


//TextField
@Composable
fun MyTextField(){

    var text by remember {
        mutableStateOf(TextFieldValue())
    }

    TextField(
        value = text,
        onValueChange ={
            newValue -> text = newValue
        }
    )
}