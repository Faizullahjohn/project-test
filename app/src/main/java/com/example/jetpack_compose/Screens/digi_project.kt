package com.example.jetpack_compose.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack_compose.R
import com.example.jetpack_compose.ui.theme.MagentaMain
import com.example.jetpack_compose.ui.theme.MainBlue
import com.example.jetpack_compose.ui.theme.MainGray
import com.example.jetpack_compose.ui.theme.MainYello

@Preview(
    showBackground = true,
//        showSystemUi = true,
    widthDp = 420,
    heightDp = 1200,
//        device = Devices.PIXEL_6A

)
@Composable
private fun SetUI() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxSize()
            .background(Color.White)


    ) {
        Spacer(Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .padding(horizontal = 12.dp)
                .background(Color.Red)
        )

        Spacer(Modifier.height(40.dp))


        Image(
            painter = painterResource(R.drawable.iphone),
            contentDescription = "iPhone",
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(Modifier.height(30.dp))

        Text(
            "گوشی موبایل آیفون نسخه پرایم ",
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp),
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                "دیدگاه کاربران ",
                modifier = Modifier
                    .padding(end = 4.dp),
                fontSize = 14.sp,
                color = MainBlue

            )

            Text(
                "40 ",
                modifier = Modifier
                    .padding(end = 12.dp),
                fontSize = 14.sp,
                color = MainBlue
            )

            Box(
                Modifier
                    .size(5.dp)
                    .background(Color.Gray, shape = CircleShape)

            )
            Text(
                " (13) ",
                modifier = Modifier
                    .padding(start = 12.dp),
                fontSize = 14.sp,
                color = Color.Gray
            )

            Text(
                " 4.2 ",
                modifier = Modifier
                    .padding(end = 3.dp),
                fontSize = 14.sp,
            )

            Icon(
                Icons.Default.Star,
                contentDescription = "",
                tint = MainYello,
                modifier = Modifier
                    .padding(end = 12.dp)
                    .size(16.dp)
            )
        }

        Spacer(Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .background(MainGray)
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = "ویژگی های محصول",
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End
        )
        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                "آمریکا",
                fontSize = 14.sp,
                modifier = Modifier
                    .padding(end = 4.dp),


                )
            Text(
                " :",
                fontSize = 14.sp,
                modifier = Modifier
                    .padding(end = 4.dp),
                color = Color.Gray

            )

            Text(
                "کشور تولید کنند",
                fontSize = 14.sp,
                modifier = Modifier
                    .padding(end = 4.dp),
                color = Color.Gray
            )
            Box(
                Modifier
                    .padding(end = 16.dp, start = 4.dp)
                    .size(7.dp)
                    .background(Color.Gray, shape = CircleShape)
            )

        }

        Spacer(Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .padding(horizontal = 14.dp)
                .fillMaxWidth()
                .height(2.dp)
                .background(MainGray)
        )

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow),
                contentDescription = "",
                tint = Color.Gray,
                modifier = Modifier
                    .size(26.dp)
            )

            Text(
                "مشخصات فنی",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 8.dp),
                textAlign = TextAlign.End

            )

        }
        Spacer(Modifier.height(15.dp))
        Box(
            modifier = Modifier
                .padding(horizontal = 14.dp)
                .fillMaxWidth()
                .height(2.dp)
                .background(MainGray)

        )
        Spacer(Modifier.height(15.dp))

        Row(
            modifier = Modifier
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow),
                contentDescription = "",
                tint = Color.Gray,
                modifier = Modifier
                    .size(26.dp)
            )

            Text(
                "معرفی محصول",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 8.dp),
                textAlign = TextAlign.End

            )

        }

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MainGray)
                .padding(10.dp)
                .horizontalScroll(rememberScrollState(), reverseScrolling = true),


            ) {
            for (item in 17 downTo 11) {
                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = "",
                            tint = Color.Gray,
                            modifier = Modifier
                                .size(26.dp)
                        )

                        Text(
                            "آیفون پرایم $item",
                            fontSize = 15.sp,
                            modifier = Modifier
                                .padding(8.dp),
                            fontWeight = FontWeight.Bold
                        )


                    }



                }
                Spacer(Modifier.width(10.dp))

            }

        }
        Spacer(Modifier.height(20.dp))
        Row (
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ){
            Row (
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    "نظر",
                    fontSize = 14.sp,
                    modifier = Modifier
                        .padding(end = 4.dp, start = 10.dp),
                    color = MainBlue
                )

                Text(
                    "40",
                    fontSize = 14.sp,
                    modifier = Modifier
                        .padding(end = 16.dp),
                    color = MainBlue
                )
                Text(
                    "دیدگاه کاربران",
                    fontSize = 18.sp,
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .fillMaxWidth(),
                    textAlign = TextAlign.End,
                    fontWeight = FontWeight.Bold
                )
            }


        }
        Spacer(Modifier.height(20.dp))

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState(), reverseScrolling = true),
            verticalAlignment = Alignment.CenterVertically
        ){
            for (item in 1..8){
                Spacer(Modifier.width(8.dp))

                Card (
                    modifier = Modifier
                        .width(280.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(8.dp)
                ){
                    Spacer(Modifier.height(30.dp))

                    Row (
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End
                    ){
                        Text(
                            "خریدار نیست",
                            fontSize = 14.sp,
                            color = Color.Gray,
                            modifier = Modifier
                                .padding(end = 16.dp)
                        )
                        Icon(
                            Icons.Outlined.Person,
                            "",
                            modifier = Modifier
                                .padding(end = 10.dp),
                            tint = Color.Gray
                        )
                    }
                    Spacer(Modifier.height(20.dp))

                    Text(
                        "به نظر من این اپلیکیشن خیلی عالی محصول را نشان می دهد",
                        fontSize = 14.sp,
                        modifier = Modifier
                            .padding(end = 20.dp, start = 10.dp, top = 10.dp),
                        textAlign = TextAlign.End,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(40.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End

                    ){
                        Text(
                            "فیض الله حسینی",
                            fontSize = 14.sp,
                            color = Color.Gray,
                        )
                        Box(
                            Modifier
                                .padding(horizontal = 12.dp)
                                .size(5.dp)
                                .background(Color.Gray, shape = CircleShape)
                        )
                        Text(
                            "یک دقیقه قبل",
                            fontSize = 14.sp,
                            color = Color.Gray,
                            modifier = Modifier
                                .padding(end = 20.dp)
                        )
                    }
                    Spacer(Modifier.height(15.dp))
                }

                Spacer(Modifier.width(8.dp))
            }
        }
        Spacer(Modifier.height(20.dp))

        Card(
            Modifier
                .fillMaxWidth(),
            shape = RectangleShape,
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(10.dp)
        ){
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row (
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            "12 ,000",
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(end = 6.dp),
                            color = Color.Gray
                        )

                        Text(
                            " 60% ",
                            fontSize = 12.sp,
                            modifier = Modifier
                                .background(MagentaMain, shape = CircleShape)
                                .padding( 4.dp),
                            color = Color.White
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Row (
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            "افغانی",
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(end = 6.dp),
                        )

                        Text(
                            "4,000",
                            fontSize = 14.sp,

                            )
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ){
                    Button(
                        onClick =   {},
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MagentaMain
                        )
                    ) {
                        Text(
                            "افزودن به سبد حرید",
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    }
                }

            }
        }
    }
}