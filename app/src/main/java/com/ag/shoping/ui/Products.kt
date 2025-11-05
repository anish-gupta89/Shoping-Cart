package com.ag.shoping.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ag.shoping.repository.ProductViewModel
import kotlin.collections.emptyList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsList() {

    val productViewModel: ProductViewModel = viewModel()
    val dataState by productViewModel.productListState.collectAsState()

    LaunchedEffect(Unit) {
        productViewModel.getProductList()
    }

    Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
        TopAppBar(
            title = { Text(text = "Product List") }
        )
    }, content = {

        when(dataState){
            null -> {
                println("Anishhhhhhhhh")
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    // Other UI elements
                    CircularProgressIndicator() // This will be drawn on top
                }
            }
            else -> {
                if (dataState!!.code == 0){
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        userScrollEnabled = true,
                        content = {
                            val list = dataState?.products ?: emptyList()
                            items(list) {
                                Column(Modifier.padding(start = 10.dp, bottom = 5.dp)) {
                                    Text(
                                        modifier = Modifier.padding(top = 2.dp),
                                        text = it.title,
                                        style = TextStyle(
                                            fontSize = 24.sp,
                                            fontWeight = Bold
                                        )
                                    )
                                    Text(
                                        modifier = Modifier.padding(top = 4.dp, bottom = 4.dp),
                                        text = it.description
                                    )
                                    Text(
                                        text = "Rs ${it.price}",
                                        Modifier.padding(top = 4.dp),
                                        style = TextStyle(
                                            fontSize = 20.sp,
                                            fontWeight = Bold
                                        )
                                    )
                                }
                                HorizontalDivider(
                                    Modifier
                                        .fillMaxWidth()
                                        .height(2.dp)
                                        .background(Color.Black)
                                )
                            }
                        },
                    )
                } else {
                    println("Some Issue Occurred")
                }
            }

        }



    })
}

@Preview(showBackground = true)
@Composable
fun GeneratingPreview(){
    ProductsList()
}