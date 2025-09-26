package com.example.jetpack_compose.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.example.jetpack_compose.ui.theme.Magenta100


@Composable
fun TextView(){

    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){

        Text(
            text = "Video provides a powerful way to help you prove your point. When you click Online Video, you can paste in the embed code for the video you want to add. You can also type a keyword to search online for the video that best fits your document.",
            fontFamily = FontFamily.Serif,
            fontSize = 30.sp,
            color = Magenta100,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Normal,

            lineHeight = 45.sp,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            letterSpacing = 3.sp,
            textDecoration= TextDecoration.LineThrough,

//            textAlign = TextAlign.Justify

        )
    }
}