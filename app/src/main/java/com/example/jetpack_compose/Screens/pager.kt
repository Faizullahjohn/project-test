package com.example.jetpack_compose.Screens

import com.example.jetpack_compose.R

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.jetpack_compose.ui.theme.MaterialAppTheme

//class MainActivity : ComponentActivity() {
//
//
//    @OptIn(ExperimentalMaterial3Api::class)
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            MaterialAppTheme {
//
//                val statePager = rememberPagerState { 3 }
//                val images = listOf(
//                    R.drawable.banner1,
//                    R.drawable.mobile,
//                    R.drawable.eight
//                )
//                Column {
//
//                    HorizontalPager(state = statePager) {index ->
//                        Box(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(350.dp)
//                                .padding(16.dp)
//                                .clip(RoundedCornerShape(5.dp)),
//                            contentAlignment = Alignment.Center
//                        ) {
//                            Image(
//                                painter = painterResource(images[index]),
//                                "",
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                contentScale = ContentScale.Crop
//                            )
//                        }
//                    }
//
//                    PagerIndicators(statePager.currentPage,statePager.pageCount)
//                }
//            }
//
//        }
//    }
//
//    @Composable
//    fun PagerIndicators(currentPage:Int, count:Int){
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.Center
//        ) {
//            repeat(count){index ->
//
//                val color = if (index == currentPage) Color.Green else Color.LightGray
//
//                Box(
//                    Modifier
//                        .padding(horizontal = 4.dp, vertical = 10.dp)
//                        .size(8.dp)
//                        .background(color, shape = CircleShape)
//                )
//
//
//            }
//        }
//
//    }
//
//}