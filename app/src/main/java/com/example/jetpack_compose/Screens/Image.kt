package com.example.jetpack_compose.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.jetpack_compose.R


@Composable
fun displayImage(){

//    load image form drawable resource
    Image(painter =  painterResource(id = R.drawable.coin) ,
        modifier = Modifier.padding(20.dp),
        contentDescription ="It is a Coin Logo " )

}