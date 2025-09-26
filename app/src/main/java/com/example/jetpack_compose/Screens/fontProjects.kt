package com.example.jetpack_compose.Screens

//class MainActivity : ComponentActivity() {
//
//
//    @OptIn(ExperimentalMaterial3Api::class)
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
////        enableEdgeToEdge()
//        setContent {
//            MaterialAppTheme {
//                FontProject()
//
//            }
//        }
//    }
//    @OptIn(ExperimentalMaterial3Api::class)
//    @Composable
//    fun FontProject(){
//
//        val sliderState1 by remember { mutableStateOf(SliderState(value = 12f, valueRange = 6f..90f)) }
//        var textState1 by remember { mutableStateOf("فیض الله") }
//        var fontFamily1 by remember { mutableStateOf(FontFamily(Font(R.font.nastaliq))) }
//        val changeFont: (font:Int)-> Unit = {
//            fontFamily1 = FontFamily(Font(it))
//        }
//
//        Box(
//            modifier = Modifier.fillMaxSize()
//        ){
//            Box(
//                modifier = Modifier.fillMaxSize(),
//                contentAlignment = Alignment.CenterStart
//            ){
//                Slider(
//                    state = sliderState1,
//                    modifier = Modifier
//                        .width(300.dp)
//                        .graphicsLayer (
//                            rotationZ = -90f,
//                            transformOrigin = TransformOrigin(0.2f,1f)
//                        )
//                )
//            }
//
//            Box(
//                modifier = Modifier
//                    .fillMaxSize(),
//                contentAlignment = Alignment.Center
//            ){
//                BasicTextField(
//                    value = textState1,
//                    onValueChange = {
//                        textState1 = it
//                    },
//                    textStyle = TextStyle(
//                        textAlign = TextAlign.Center,
//                        fontSize = sliderState1.value.sp,
//                        textDirection = TextDirection.Rtl,
//                        fontFamily = fontFamily1
//                    )
//                )
//
//            }
//
//            Box(modifier = Modifier.fillMaxSize(),
//                contentAlignment = Alignment.BottomCenter
//            ){
//                Row (
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(10.dp)
//                        .horizontalScroll(rememberScrollState())
//                ){
//                    Card(
//                        shape = RoundedCornerShape(8.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(8.dp),
//                        modifier = Modifier.padding(end = 10.dp)
//                    ) {
//                        Column(
//                            modifier = Modifier
//                                .padding(vertical = 8.dp, horizontal = 12.dp)
//                                .clickable {
//                                    changeFont(R.font.nastaliq)
//                                },
//                            horizontalAlignment = Alignment.CenterHorizontally
//
//                        ) {
//                            Image(
//                                painter = painterResource(R.drawable.nastaliq),
//                                "",
//                                modifier = Modifier.size(60.dp)
//                            )
//                            Spacer(Modifier.height(5.dp))
//
//                            Text("Nastaliq")
//                        }
//
//                    }
//
//                    Card(
//                        shape = RoundedCornerShape(8.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(8.dp),
//                        modifier = Modifier.padding(end = 10.dp)
//                    ) {
//                        Column(
//                            modifier = Modifier
//                                .padding(vertical = 8.dp, horizontal = 12.dp)
//                                .clickable {
//                                    changeFont(R.font.b_nazanin)
//                                },
//                            horizontalAlignment = Alignment.CenterHorizontally
//
//                        ) {
//                            Image(
//                                painter = painterResource(R.drawable.nastaliq),
//                                "",
//                                modifier = Modifier.size(60.dp)
//                            )
//                            Spacer(Modifier.height(5.dp))
//
//                            Text("B_nazanin")
//                        }
//
//                    }
//
//                    Card(
//                        shape = RoundedCornerShape(8.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(8.dp),
//                        modifier = Modifier.padding(end = 10.dp)
//                    ) {
//                        Column(
//                            modifier = Modifier
//                                .padding(vertical = 8.dp, horizontal = 12.dp)
//                                .clickable {
//                                    changeFont(R.font.nazanin)
//                                },
//                            horizontalAlignment = Alignment.CenterHorizontally
//
//                        ) {
//                            Image(
//                                painter = painterResource(R.drawable.nastaliq),
//                                "",
//                                modifier = Modifier.size(60.dp)
//                            )
//                            Spacer(Modifier.height(5.dp))
//
//                            Text("Nazanin")
//                        }
//
//                    }
//
//                    Card(
//                        shape = RoundedCornerShape(8.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(8.dp),
//                        modifier = Modifier.padding(end = 10.dp)
//                    ) {
//                        Column(
//                            modifier = Modifier
//                                .padding(vertical = 8.dp, horizontal = 12.dp)
//                                .clickable {
//                                    changeFont(R.font.nastaliq)
//                                },
//                            horizontalAlignment = Alignment.CenterHorizontally
//
//                        ) {
//                            Image(
//                                painter = painterResource(R.drawable.nastaliq),
//                                "",
//                                modifier = Modifier.size(60.dp)
//                            )
//                            Spacer(Modifier.height(5.dp))
//
//                            Text("Nastaliq")
//                        }
//
//                    }
//
//                    Card(
//                        shape = RoundedCornerShape(8.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(8.dp),
//                        modifier = Modifier.padding(end = 10.dp)
//                    ) {
//                        Column(
//                            modifier = Modifier
//                                .padding(vertical = 8.dp, horizontal = 12.dp)
//                                .clickable {
//                                    changeFont(R.font.b_nazanin)
//                                },
//                            horizontalAlignment = Alignment.CenterHorizontally
//
//                        ) {
//                            Image(
//                                painter = painterResource(R.drawable.nastaliq),
//                                "",
//                                modifier = Modifier.size(60.dp)
//                            )
//                            Spacer(Modifier.height(5.dp))
//
//                            Text("B_nazanin")
//                        }
//
//                    }
//
//                    Card(
//                        shape = RoundedCornerShape(8.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(8.dp),
//                        modifier = Modifier.padding(end = 10.dp)
//                    ) {
//                        Column(
//                            modifier = Modifier
//                                .padding(vertical = 8.dp, horizontal = 12.dp)
//                                .clickable {
//                                    changeFont(R.font.nazanin)
//                                },
//                            horizontalAlignment = Alignment.CenterHorizontally
//
//                        ) {
//                            Image(
//                                painter = painterResource(R.drawable.nastaliq),
//                                "",
//                                modifier = Modifier.size(60.dp)
//                            )
//                            Spacer(Modifier.height(5.dp))
//
//                            Text("Nazanin")
//                        }
//
//                    }
//
//                }
//
//            }
//
//        }
//
//    }
//}