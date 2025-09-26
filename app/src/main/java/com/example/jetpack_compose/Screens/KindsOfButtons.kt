package com.example.jetpack_compose.Screens

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

// FilledButton
@Composable
fun FilledButton(onClick: () -> Unit){
    Button(onClick={onClick()}){
        Text(text = "what is ")
    }
}


// ElevatedButton
@Composable
fun ElevatedButtonExample(onClick:()-> Unit){

    ElevatedButton(onClick= {onClick() }
        , elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)


    ){
        Text("Elevated Button")

    }
}

// FilledTonalButton
@Composable
fun FilledTonal(onClick:()-> Unit){

    FilledTonalButton(onClick= {onClick()}) {
        Text("Filled Tonal Button")
    }


}

// OutlineButton
@Composable
fun OutlineButtonExample(onClick:()-> Unit){

    OutlinedButton(onClick= {onClick()}) {
        Text("Filled Tonal Button")
    }


}

// TextButton
@Composable
fun TextButtonExample(onClick:()-> Unit){

    TextButton(onClick= {onClick()}) {
        Text("Filled Tonal Button")
    }


}