package com.example.jetpack_compose.Screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ExpandableCard(){

    var state by remember { mutableStateOf(false) }
    val stateRotate by animateFloatAsState(
        targetValue = if(state) 180f else 0f
    )
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 50.dp)
            .animateContentSize (animationSpec = tween(600)),
        onClick = {state = !state}
    ) {
        Column {

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Gray)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text("Click here")

                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = null,

                    modifier = Modifier
                        .rotate(stateRotate)

                )
            }

            if(state)
                Text(
                    "Video provides a powerful way to help you prove your point. When you click Online Video, you can paste in the embed code for the video you want to add. You can also type a keyword to search online for the video that best fits your document.",
                    modifier = Modifier
                        .padding(10.dp)
                )
        }

    }


}