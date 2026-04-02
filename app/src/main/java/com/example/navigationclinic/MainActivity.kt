package com.example.navigationclinic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationclinic.ui.theme.NavigationClinicTheme


class MainActivity : ComponentActivity() {
    @Suppress("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationClinicTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) {
                    NavHost(navController = navController, startDestination = "ScreenA"){
                        composable(route = "ScreenA",){
                            ScreenA(navController)
                        }
                        composable(route = "ScreenB",){
                            ScreenB(navController)
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun ScreenA(navController: NavController) {
    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text("Screen A")

        Button(onClick =
            { navController.navigate("ScreenB") }
        ) { Text("NAVIGATE TO SCREEN B")}
    }
}

@Composable
fun ScreenB(navController: NavController) {
    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text("Screen B")
        Button(onClick =
            { navController.popBackStack() }
        ) { Text("NAVIGATE BACK TO SCREEN A")}

//        Button(onClick =
//            { navController.navigate("ScreenA") }
//        ) { Text("NAVIGATE BACK TO SCREEN A")}
    }
}
