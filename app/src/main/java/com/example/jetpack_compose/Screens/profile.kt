package com.example.jetpack_compose.Screens

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack_compose.R

class MainActivity : ComponentActivity() {
    private lateinit var profileValue: SharedPreferences

    private val stateName =  mutableStateOf("")
    private val stateNumber = mutableStateOf("")
    private val stateEmail =  mutableStateOf("")
    private val stateDate =  mutableStateOf("")
    private val stateType = mutableStateListOf(false, false)

    private val stateError1 = mutableStateOf(false)
    private val stateError2 = mutableStateOf(false)
    private val stateError3 = mutableStateOf(false)
    private val stateError4 = mutableStateOf(false)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        profileValue = getSharedPreferences("Profile", MODE_PRIVATE)

        stateName.value = profileValue.getString(Keys.NAME,"") ?: ""
        stateEmail.value = profileValue.getString(Keys.EMAIL,"")?: ""
        stateNumber.value = profileValue.getString(Keys.PHONE,"")?: ""
        stateDate.value = profileValue.getString(Keys.DATE,"")?: ""
        stateType[0] = profileValue.getBoolean(Keys.ONE,false)
        stateType[1] = profileValue.getBoolean(Keys.TWO,false)

        setContent {

            Greating()

        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Preview(
        showBackground = true,

        showSystemUi = true,
        device = Devices.PIXEL_6A

        /*widthDp = 420,
        heightDp = 1200,*/
    )
    @Composable
    fun Greating() {
        val text = remember {
            mutableStateOf("")
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFFFFF),
                            Color(0xFFFCF3EC),
                            Color(0xFFFCF3EC)
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            HeaderApp()
            SpacerHeight(30)

            FormApp()
            SpacerHeight(15)

            CustomButton()
//
        }
    }

    @Composable
    fun HeaderApp() {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFE32A0D),
                            Color(0xFFFD937F)
                        )
                    ),
                    shape = RoundedCornerShape(
                        bottomStart = 30.dp,
                        bottomEnd = 30.dp
                    )

                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                SpacerHeight(20)

                Text(
                    "پروفایل کاربری",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                SpacerHeight(20)

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.edit),
                        "",
                        tint = Color.White,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFFD937F),
                                        Color(0xFFFD937F)
                                    )
                                ),
                                shape = RoundedCornerShape(20.dp),
                            )
                            .padding(5.dp),
                    )
                    SpacerWidth(20)

                    Image(
                        painter = painterResource(R.drawable.profile),
                        "",
                        modifier = Modifier.size(90.dp),
                        contentScale = ContentScale.Crop
                    )
                    SpacerWidth(20)

                    Icon(
                        painter = painterResource(R.drawable.camera),
                        "",
                        tint = Color.White,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFFD937F),
                                        Color(0xFFFD937F)
                                    )
                                ),
                                shape = RoundedCornerShape(20.dp),
                            )
                            .padding(5.dp),
                    )
                }
            }

        }

    }

    @Composable
    fun SpacerHeight(height: Int) {
        Spacer(Modifier.height(height.dp))
    }

    @Composable
    fun SpacerWidth(width: Int) {
        Spacer(Modifier.width(width.dp))
    }

    @Composable
    fun FormApp(){

        Text(
            "نام و نام خانوادگی :",
            style = TextStyle(
                textDirection = TextDirection.Rtl
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp)
        )
        SpacerHeight(10)

        CustomTextField(stateName,stateError1,
            TextDirection.Rtl, placeholder = "نام ", KeyboardType.Text)

        SpacerHeight(25)
        Text(
            "شماره همراه :",
            style = TextStyle(
                textDirection = TextDirection.Rtl
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp)
        )
        SpacerHeight(10)
        CustomTextField(stateNumber,stateError4, placeholder = "93 ........... ", type = KeyboardType.Number)

        SpacerHeight(25)
        Text(
            "ایمل کاربر",
            style = TextStyle(
                textDirection = TextDirection.Rtl
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp)
        )
        SpacerHeight(10)
        CustomTextField(stateEmail,stateError2, placeholder = "example@gmail.com", type = KeyboardType.Email)

        SpacerHeight(25)
        Text(
            "تاریخ تولد :",
            style = TextStyle(
                textDirection = TextDirection.Rtl
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp)
        )
        SpacerHeight(10)
        CustomTextField(stateDate,stateError3, placeholder = "1404/6/25")

        SpacerHeight(25)
        Text(
            "جنسیت",
            style = TextStyle(
                textDirection = TextDirection.Rtl
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp)
        )
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ){

            Text(
                "مرد"
            )
            RadioButton(
                selected = stateType[0],
                onClick = {
                    stateType[0]=true
                    stateType[1]=false
                },
                modifier = Modifier
                    .scale(0.85f),
                colors = RadioButtonDefaults.colors(
                    selectedColor = Color(0xFFE02508)
                )
            )

            SpacerWidth(12)

            Text(
                "زن"
            )
            RadioButton(
                selected = stateType[1],
                onClick = {
                    stateType[0]=false
                    stateType[1]=true
                },
                modifier = Modifier
                    .scale(0.85f),
                colors = RadioButtonDefaults.colors(
                    selectedColor = Color(0xFFE02508)
                )
            )
        }



    }

    @Composable
    fun CustomTextField(
        state: MutableState<String>,
        stateError: MutableState<Boolean>,
        direction: TextDirection = TextDirection.Ltr,
        placeholder:String,
        type: KeyboardType = KeyboardType.Text
    ){
        TextField(
            value =state.value,
            onValueChange = {input ->
                if(type == KeyboardType.Number){
                    if (input.length<= 11){
                        state.value = input.filter { it.isDigit() }
                    }
                }
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(50.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,

                errorIndicatorColor = Color.White,
                errorContainerColor = Color.White,
                errorPlaceholderColor = Color.Red,
                disabledIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            textStyle = TextStyle(textDirection = direction),
            placeholder = {
                Text(
                    placeholder,
                    modifier = Modifier
                        .fillMaxWidth(),
                    fontSize = 12.sp,
                    style = TextStyle(textDirection = direction),
                    color = Color.LightGray
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = type
            ),
            isError = true
        )
    }

    @Composable
    fun CustomButton(){
        Button(
            {
                if(stateName.value.isEmpty()){
                    stateError1.value =true
                }else{stateError1.value = false
                    profileValue.edit().run {
                        putString(Keys.NAME,stateName.value)
                        putString(Keys.PHONE,stateNumber.value)
                        putString(Keys.EMAIL,stateEmail.value)
                        putString(Keys.DATE,stateDate.value)
                        putBoolean(Keys.ONE,stateType[0])
                        putBoolean(Keys.TWO,stateType[1])
                        apply()
                    }
                    Toast.makeText(
                        this@MainActivity,
                        "ذخیره شد",
                        Toast.LENGTH_SHORT).show()
                }
            },
            shape = RoundedCornerShape(11.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE02508)
            )
        ) {
            Text(
                "ثبت تغیرات"
            )
        }
    }
    object Keys{
        const val NAME = "name"
        const val PHONE = "phone"
        const val EMAIL = "email"
        const val DATE = "date"
        const val ONE = "one"
        const val TWO = "two"
    }


// درس 159 فصل 36
}