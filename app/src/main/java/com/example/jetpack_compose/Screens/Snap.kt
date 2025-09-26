package com.example.jetpack_compose.Screens

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//
//            SnapUI()
//        }
//    }
//
//    @Preview(
//        showBackground = true,
//
//        /*showSystemUi = true,
//        device =Devices.PIXEL_6A*/
//
//        widthDp = 420,
//        heightDp = 1200,
//    )
//
//    @Composable
//    private fun SnapUI() {
//
//        Box {
//            Column (
//                Modifier
//                    .verticalScroll(rememberScrollState())
//
//            ){
//                SpacerHeight(40)
//
//                TopItems()
//                SpacerHeight(30)
//
//                BannerItem(R.drawable.banner1)
//                SpacerHeight(30)
//
//                FruitItem(R.drawable.apple, titleName = "سیب")
//                SpacerHeight(30)
//
//                BannerItem(R.drawable.banner1)
//                SpacerHeight(30)
//
//            }
//
//            Box (
//                Modifier
//                    .fillMaxSize()
//                    .padding(20.dp),
//                contentAlignment = Alignment.BottomCenter
//            ){
//                BottomItem()
//            }
//
//
//        }
//    }
//
//    @Composable
//    private fun SpacerHeight(height:Int){
//        Spacer(Modifier.height(height.dp))
//    }
//
//    @Composable
//    private fun SpacerWidth(width:Int){
//        Spacer(Modifier.width(width.dp))
//    }
//
//    @Composable
//    private fun TopItems(){
//        Row (
//            modifier = Modifier
//                .fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceEvenly
//        ){
//            Column(
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                CreatorItems(R.drawable.food, title = "غذا")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.ic_profile, title = "مشتری")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.wallet_24, title = "اسنپ پی")
//                SpacerHeight(20)
//            }
//
//            Column(
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                CreatorItems(R.drawable.taxi, title = "تاکسی")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.hotel, title = "هتل")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.comyoun, title = "کامیون")
//                SpacerHeight(20)
//            }
//
//            Column(
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                CreatorItems(R.drawable.grocery_store, title = "سبد خرید")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.bike, title = "اسنپ باکس")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.ic_phone, title = "تلفن")
//                SpacerHeight(20)
//            }
//
//            Column(
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                CreatorItems(R.drawable.food, title = "غذا")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.ic_profile, title = "مشتری")
//                SpacerHeight(20)
//                CreatorItems(R.drawable.wallet_24, title = "اسنپ پی")
//                SpacerHeight(20)
//            }
//
//
//
//
//        }
//    }
//
//    @Composable
//    private fun CreatorItems(imageID:Int, title:String){
//        Image(
//            painter = painterResource(imageID),
//            contentDescription = "",
//            modifier = Modifier
//                .size(45.dp)
//        )
//        Text(
//            title,
//            fontSize = 12.sp
//
//        )
//    }
//
//    @Composable
//    private fun BannerItem(ImageBanner:Int){
//        Surface (
//            modifier = Modifier
//                .padding(horizontal = 10.dp),
//            shape = RoundedCornerShape(10.dp)
//
//        ){
//            Image(
//                painter = painterResource(ImageBanner),
//                contentDescription = "",
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(250.dp),
//                contentScale = ContentScale.FillBounds
//
//
//
//
//            )
//        }
//    }
//
//    @Composable
//    private fun FruitItem(fruitImage:Int, titleName:String){
//        Row(
//            modifier = Modifier
//                .fillMaxSize()
//                .horizontalScroll( rememberScrollState(), reverseScrolling = true)
//        ) {
//            for (item in 1..10){
//                Card(
//                    modifier = Modifier
//                        .padding(2.dp),
//                    colors = CardDefaults.cardColors(
//                        containerColor = Color.White
//                    ),
//                    elevation = CardDefaults.cardElevation(4.dp)
//                ) {
//                    Surface(
//                        shape = RoundedCornerShape(10.dp),
//
//                        ) {
//
//
//                        Image(
//                            painter = painterResource(fruitImage),
//                            contentDescription = "",
//                            modifier = Modifier
//                                .size(100.dp)
//                        )
//                        Text(
//                            titleName,
//                            fontSize = 16.sp,
//                            modifier = Modifier
//                                .padding(top = 100.dp, start = 40.dp)
//
//                        )
//
//
//
//
//                    }
//                }
//                SpacerWidth(10)
//            }
//
//        }
//    }
//
//    @Composable
//    fun BottomItem(){
//        Card(
//            modifier = Modifier
//                .padding(2.dp)
//                .width(280.dp),
//            colors = CardDefaults.cardColors(
//                containerColor = Color.White
//            ),
//            elevation = CardDefaults.cardElevation(6.dp)
//        ) {
//            Row(
//                modifier = Modifier
//                    .padding(vertical = 12.dp)
//                    .fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceEvenly
//            ) {
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    CreatorItems(R.drawable.taxi, title = "تکسی")
//                }
//
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    CreatorItems(R.drawable.food, title = "غذا")
//                }
//
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    CreatorItems(R.drawable.hotel, title = "هوتل")
//                }
//
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    CreatorItems(R.drawable.wallet_24, title = "اسنپ پی")
//                }
//
//            }
//        }
//    }
//}