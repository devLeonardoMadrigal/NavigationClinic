package com.example.navigationclinic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationclinic.ui.theme.NavigationClinicTheme
import org.w3c.dom.Text


class MainActivity : ComponentActivity() {
    @Suppress("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationClinicTheme {
                val navController = rememberNavController()
                var messageFromScreenB by remember { mutableStateOf("") }

                Scaffold(modifier = Modifier.fillMaxSize()) {
                    NavHost(navController = navController, startDestination = "ScreenA"){
                        composable(route = "ScreenA", ){
                            ScreenA(
                                navController = navController,
                                messageFromScreenB = messageFromScreenB,
                            )
                        }
                        composable(route = "ScreenB/{messageFromScreenA}",){ backStackEntry ->

                            val messageFromScreenA = backStackEntry.arguments?.getString("messageFromScreenA")

                            ScreenB(
                                navController = navController,
                                name = "Leo",
                                messageFromScreenB = messageFromScreenB,
                                onChangeMessageFromScreenB = { newText -> messageFromScreenB = newText },
                                messageFromScreenA = messageFromScreenA
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenA(navController: NavController, messageFromScreenB: String) {

    var messageFromScreenA by remember { mutableStateOf("") }


    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text("Screen A",fontWeight = FontWeight.Bold, fontSize = 32.sp)

        TextField(
            value = messageFromScreenA,
            onValueChange = {messageFromScreenA = it},
            label = { Text("Message from Screen A") }
        )


        Button(onClick =
            { navController.navigate("ScreenB/$messageFromScreenA") }
        ) { Text("NAVIGATE TO SCREEN B",)}

        Spacer(Modifier.size(24.dp))
        if(messageFromScreenB.isNotEmpty()){
            Text("Message from screen B:", fontWeight = FontWeight.Bold)
            Text(messageFromScreenB)
        }

    }
}

@Composable
fun ScreenB(navController: NavController, name: String,
            messageFromScreenB: String,
            onChangeMessageFromScreenB: (String) -> Unit,
            messageFromScreenA: String?
) {

    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {


        Text("Screen B - HELLO $name", fontWeight = FontWeight.Bold, fontSize = 32.sp)

        Text("Message from Screen A $messageFromScreenA", fontWeight = FontWeight.Bold, fontSize = 18.sp)

        TextField(
            value = messageFromScreenB,
            onValueChange = onChangeMessageFromScreenB,
            label = { Text("Message from Screen B") }
        )

        Button(onClick =
            { navController.popBackStack() }
        ) { Text("NAVIGATE BACK TO SCREEN A")}

//        Button(onClick =
//            { navController.navigate("ScreenA") }
//        ) { Text("NAVIGATE BACK TO SCREEN A")}
    }
}
