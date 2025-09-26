package com.example.jetpack_compose.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.jetpack_compose.R


@Composable
fun TravelDestinationCard(){


    Card (modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(16.dp)
    ){

        Box{
            Image(
                painter= painterResource(id = R.drawable.eight),
                contentDescription = "Eight Security",
                contentScale =ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(200.dp)

            )

            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Star",
                tint = Color.Red,
                modifier = Modifier.padding(20.dp)
                    .align(Alignment.TopEnd)
                    .size(35.dp)
            )
        }
        // Column Layout (For vertical Content)
        Column (modifier = Modifier.padding(16.dp)){

            Text(
                text = " Key Security",
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF6200EE)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text ="This is the security key to open the password " +
                        "and without this security key we can not open the password",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Row Layout: (for horizontal ratings & button)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()

            ){
                // Star Ratings
                Row{
                    repeat(5){
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Star",
                            tint = Color(0xFFFFD700),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Button(
                        onClick = {/* Handle the actions here */},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xaa6200EE)
                        )
                    ) {
                        Text("Add to Bucket List")
                    }
                }
            }

        }

    }


}