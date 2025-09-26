package com.example.jetpack_compose.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack_compose.R
import com.example.jetpack_compose.model.Products

@Composable
fun SampleItem(products: Products) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White)
    ) {
        Column(
            Modifier.weight(0.8f)

        ) {
            Text(
                text = products.name,
                fontSize = 14.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(top = 10.dp, start = 10.dp),
                style = TextStyle(textDirection = TextDirection.Rtl)
            )
            Spacer(Modifier.height(30.dp))

            Text(
                text = products.price,
                fontSize = 14.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(start = 10.dp)
            )
        }
        Box(
            modifier = Modifier
                .size(130.dp)
                .padding(10.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFEBEBEB)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(products.pic),
                "",
                modifier = Modifier
                    .size(90.dp)

            )
        }

    }


}

@Composable
fun SampleItemRow() {

    Column(
        Modifier
            .width(100.dp)
            .padding(8.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.apple),
            "",
            modifier = Modifier.size(80.dp)
        )
        Text(
            text = "سیب",
            fontSize = 12.sp,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 6.dp)
        )

    }

}