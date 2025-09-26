package com.example.jetpack_compose.Screens

//override fun onCreate(savedInstanceState: Bundle?) {
//    super.onCreate(savedInstanceState)
//    enableEdgeToEdge()
//    setContent {
//        MaterialAppTheme {
//            Column (
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(40.dp)
//            ){
//                val tabTitles= List(10){"Title ${it + 1}"}
//                var state by remember { mutableIntStateOf(0) }
//
//                ScrollableTabRow(
//                    selectedTabIndex = state,
//                    edgePadding = 16.dp
//                ) {
//                    tabTitles.forEachIndexed{ index, title ->
//
//                        Tab(
//                            selected = state == index,
//                            onClick = {state= index},
//                            text = { Text(title) },
//                            selectedContentColor = Color.Blue,
//                            unselectedContentColor = Color.DarkGray
//                        )
//                    }
//                }
//            }
//        }
//    }
//}