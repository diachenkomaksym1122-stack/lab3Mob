package com.example.lab1_2diach

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun HomeScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "subscreen1"
    ) {
        composable("subscreen1") { HomeSubScreen1(navController) }
        composable("subscreen2") { HomeSubScreen2(navController) }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeSubScreen1(navController: NavHostController) {
    var labelText by rememberSaveable { mutableStateOf("Welcome to Home!") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Home - Screen 1") }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(text = labelText)
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { labelText = "Home button clicked!" }) {
                Text("Click me")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { navController.navigate("subscreen2") }) {
                Text("Go to second subscreen")
            }
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeSubScreen2(navController: NavHostController) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Home - Screen 2") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(30.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("This is Subscreen 2 with custom layout")
            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }
        }
    }
}
