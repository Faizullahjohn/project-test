package com.example.jetpack_compose.Screens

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
//                var state by remember { mutableStateOf(100.dp) }
//                var isRead by remember { mutableStateOf(false) }
//                var state2 by remember { mutableStateOf(false) }
//
//                val stateTransition = rememberInfiniteTransition()
//                val size3 by stateTransition.animateColor(
//                    initialValue = Color.Red,
//                    targetValue = Color.Green,
//                    animationSpec = infiniteRepeatable(
//                        animation = tween(durationMillis = 1000),
//                        repeatMode = RepeatMode.Reverse
//                    )
//                )
//
//
//                val size2 by animateDpAsState(
//                    targetValue = if(state2) 100.dp else 50.dp,
//                    animationSpec = keyframes {
//                        durationMillis = 5000
//                        50.dp at 500
//                        100.dp at 1000
//                        50.dp at 1500
//                        100.dp at 2000
//                        50.dp at 2500
//                        100.dp at 3000
//                        50.dp at 3500
//                        100.dp at 4000
//                    }
//
//                )
//
//                val size by animateDpAsState(
//                    targetValue = state,
//                    animationSpec = tween(
//                        durationMillis = 4000,  // 6000msec = 6sec
//                        delayMillis = 1000
//                    )
//                )
//
//                val color by animateColorAsState(
//                    targetValue = if (isRead) Color.Red else Color.Green,
//                    animationSpec = tween(
//                        durationMillis = 5000
//                    )
//                )
//                Column(
//                    Modifier
//                        .fillMaxSize(),
//                    verticalArrangement = Arrangement.Center,
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Box(
//                        Modifier
//                            .size(100.dp)
//                            .background(size3)
//                            .clickable { state2 =!state2}
//                    )
//                    Row {
//                        IconButton({
//                            if (state > 100.dp) state -= 100.dp
//
//                        }) {
//                            Icon(Icons.AutoMirrored.Default.ArrowBack, null)
//                        }
//                        IconButton({
//                            if (state < 400.dp) state += 100.dp
//
//                        }) {
//                            Icon(Icons.AutoMirrored.Default.ArrowForward, null)
//                        }
//
//                    }
//                }
//
//            } // lesson 245
//
//        }
//    }
//}