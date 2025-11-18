package com.example.bag_project.ui.theme.features

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Nav(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Intro" ) {

        composable("Intro") {
            IntroScreen(navController)

        }
        composable ("signIn"){
            SignIn(navController)

        }
        composable ("signUp"){
            SignUp(navController)

        }
    }
}