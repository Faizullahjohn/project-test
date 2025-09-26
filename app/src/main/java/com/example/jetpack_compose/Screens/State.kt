package com.example.jetpack_compose.Screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun Counter(){

    var count = remember{ mutableStateOf(0)}

    Column(modifier = Modifier.padding(all = 100.dp)) {

        Text("The Counter: ${count.value}")

        Button(onClick = {
            count.value++
            Log.v("TAGY", "Counter Value: ${count.value}  ")
        }) {
            Text(text = "Increase Counter")
        }
    }
}

