package com.yatheesha.nammavastra

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import androidx.compose.material3.TopAppBar
import kotlinx.coroutines.delay
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun FirestoreScreen(navController: NavController) {

    val db = FirebaseFirestore.getInstance()

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    var searchText by remember {
        mutableStateOf("")
    }

    var productList by remember {
        mutableStateOf(listOf<Product>())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    val filteredList = productList.filter {

        it.name.contains(
            searchText,
            ignoreCase = true
        )
    }

    val recommendedProducts = productList.take(2)

    LaunchedEffect(Unit) {

        db.collection("products")
            .get()
            .addOnSuccessListener { result ->

                val tempList = mutableListOf<Product>()

                for (document in result) {

                    val product =
                        document.toObject(Product::class.java)

                    tempList.add(product)
                }

                val updatedList = tempList.mapIndexed { index, product ->

                    when (index) {

                        0 -> product.copy(imageRes = R.drawable.cotton_saree)

                        1 -> product.copy(imageRes = R.drawable.wedding_saree)

                        2 -> product.copy(imageRes = R.drawable.traditional_saree)

                        else -> product.copy(imageRes = R.drawable.silk_saree)
                    }
                }

                productList = updatedList
                isLoading = false
            }
    }

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet(

                modifier = Modifier.width(300.dp),

                drawerContainerColor = Color(0xFFFFF3E0)

            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF8B0000),
                                    Color(0xFFC2185B)
                                )
                            )
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(60.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "NammaVastra",
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Handloom Marketplace",
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                NavigationDrawerItem(

                    label = {

                        Text(
                            "🏠 Home",
                            fontSize = 18.sp
                        )
                    },

                    selected = false,

                    onClick = {
                        navController.navigate("firestore")
                    },

                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                NavigationDrawerItem(

                    label = {

                        Text(
                            "🛒 Cart",
                            fontSize = 18.sp
                        )
                    },

                    selected = false,

                    onClick = {
                        navController.navigate("cart")
                    },

                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                NavigationDrawerItem(

                    label = {

                        Text(
                            "❤️ Wishlist",
                            fontSize = 18.sp
                        )
                    },

                    selected = false,

                    onClick = {
                        navController.navigate("wishlist")
                    },

                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                NavigationDrawerItem(

                    label = {

                        Text(
                            "📦 Orders",
                            fontSize = 18.sp
                        )
                    },

                    selected = false,

                    onClick = {
                        navController.navigate("history")
                    },

                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                NavigationDrawerItem(

                    label = {

                        Text(
                            "👤 Profile",
                            fontSize = 18.sp
                        )
                    },

                    selected = false,

                    onClick = {
                        navController.navigate("profile")
                    },

                    modifier = Modifier.padding(horizontal = 12.dp)
                )
            }
        }

    ) {

        Scaffold(

            topBar = {

                CenterAlignedTopAppBar(

                    title = {

                        Text("NammaVastra")
                    },

                    navigationIcon = {

                        IconButton(

                            onClick = {

                                scope.launch {

                                    drawerState.open()
                                }
                            }

                        ) {

                            Icon(
                                Icons.Default.Menu,
                                contentDescription = null
                            )
                        }
                    }
                )
            },

            bottomBar = {

                NavigationBar {

                    NavigationBarItem(
                        selected = true,
                        onClick = {
                            navController.navigate("firestore")
                        },

                        icon = {
                            Icon(Icons.Default.Home, null)
                        },

                        label = {
                            Text("Home")
                        }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            navController.navigate("cart")
                        },

                        icon = {
                            Icon(Icons.Default.ShoppingCart, null)
                        },

                        label = {
                            Text("Cart")
                        }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            navController.navigate("wishlist")
                        },

                        icon = {
                            Icon(Icons.Default.Favorite, null)
                        },

                        label = {
                            Text("Wishlist")
                        }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            navController.navigate("profile")
                        },

                        icon = {
                            Icon(Icons.Default.Person, null)
                        },

                        label = {
                            Text("Profile")
                        }
                    )
                }
            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFFFF3E0),
                                Color(0xFFFCE4EC),
                                Color.White
                            )
                        )
                    )
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {

                val bannerImages = listOf(

                    R.drawable.banner1,
                    R.drawable.banner2,
                    R.drawable.banner3

                )

                var currentBanner by remember {

                    mutableStateOf(0)
                }

                LaunchedEffect(Unit) {

                    while (true) {

                        delay(3000)

                        currentBanner =

                            (currentBanner + 1) % bannerImages.size
                    }
                }

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),

                    shape = RoundedCornerShape(20.dp),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 12.dp
                    )

                ) {

                    Image(
                        painter = painterResource(
                            id = bannerImages[currentBanner]
                        ),

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    repeat(bannerImages.size) { index ->

                        Box(
                            modifier = Modifier
                                .padding(4.dp)
                                .size(

                                    if (currentBanner == index)
                                        12.dp
                                    else
                                        8.dp
                                )
                                .clip(CircleShape)
                                .background(

                                    if (currentBanner == index)
                                        Color(0xFF8B0000)
                                    else
                                        Color.LightGray
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Welcome Back 👋",
                    fontSize = 18.sp,
                    color = Color.Gray
                )


                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "NammaVastra",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF8B0000)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Empowering Weavers. Inspiring India.",
                    fontSize = 18.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))


                OutlinedTextField(

                    value = searchText,

                    onValueChange = {
                        searchText = it
                    },

                    label = {
                        Text("Search Sarees")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(20.dp),

                    keyboardOptions = KeyboardOptions.Default,

                    keyboardActions = KeyboardActions(

                        onDone = {

                        }
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                LazyRow(

                    horizontalArrangement = Arrangement.spacedBy(12.dp)

                ) {

                    item {

                        Card(

                            modifier = Modifier.clickable {

                                searchText = "Wedding"
                            },

                            shape = RoundedCornerShape(20.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFFCDD2)
                            )

                        ) {

                            Text(
                                text = "👰 Wedding",
                                modifier = Modifier.padding(
                                    horizontal = 20.dp,
                                    vertical = 12.dp
                                ),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    item {

                        Card(

                            modifier = Modifier.clickable {

                                searchText = "Cotton"
                            },

                            shape = RoundedCornerShape(20.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFFE0B2)
                            )

                        ) {

                            Text(
                                text = "🧵 Cotton",
                                modifier = Modifier.padding(
                                    horizontal = 20.dp,
                                    vertical = 12.dp
                                ),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    item {

                        Card(

                            modifier = Modifier.clickable {

                                searchText = "Silk"
                            },

                            shape = RoundedCornerShape(20.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFE1BEE7)
                            )

                        ) {

                            Text(
                                text = "💎 Silk",
                                modifier = Modifier.padding(
                                    horizontal = 20.dp,
                                    vertical = 12.dp
                                ),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    item {

                        Card(

                            modifier = Modifier.clickable {

                                searchText = "Traditional"
                            },

                            shape = RoundedCornerShape(20.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFC8E6C9)
                            )

                        ) {

                            Text(
                                text = "✨ Traditional",
                                modifier = Modifier.padding(
                                    horizontal = 20.dp,
                                    vertical = 12.dp
                                ),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Recommended For You 🤖",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(recommendedProducts) { product ->

                        Card(
                            modifier = Modifier
                                .width(220.dp)
                                .clickable {

                                    navController.navigate(
                                        "details/${product.name}/${product.price}/${product.imageRes}"
                                    )
                                },

                            shape = RoundedCornerShape(20.dp)
                        ) {

                            Column {

                                Image(
                                    painter = painterResource(id = product.imageRes),
                                    contentDescription = null,

                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp),

                                    contentScale = ContentScale.Crop
                                )

                                Column(
                                    modifier = Modifier.padding(12.dp)
                                ) {

                                    Text(
                                        text = product.name,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = product.price,
                                        color = Color(0xFF8B0000)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                if (isLoading) {

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator()
                    }

                } else {

                    LazyColumn(

                        verticalArrangement = Arrangement.spacedBy(24.dp)

                    ) {

                        item {

                            Text(
                                text = "👰 Wedding Collection",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF8B0000)
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {

                                items(filteredList.take(2)) { product ->

                                    ProductCard(product, navController)
                                }
                            }
                        }

                        item {

                            Text(
                                text = "🧵 Cotton Sarees",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF8B0000)
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {

                                items(filteredList.takeLast(2)) { product ->

                                    ProductCard(product, navController)
                                }
                            }
                        }

                        item {

                            Text(
                                text = "✨ Traditional Collection",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF8B0000)
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {

                                items(filteredList) { product ->

                                    ProductCard(product, navController)
                                }
                            }
                        }

                        item {

                            Text(
                                text = "💎 Silk Sarees",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF8B0000)
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {

                                items(filteredList.reversed()) { product ->

                                    ProductCard(product, navController)
                                }
                            }

                            Spacer(modifier = Modifier.height(40.dp))
                        }
                    }
                }
            }
        }
    }
}