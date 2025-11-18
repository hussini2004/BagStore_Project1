package com.example.bag_project.ui.theme.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import com.example.bag_project.ui.theme.features.IntroScreen
import com.example.bag_project.ui.theme.features.Nav
import com.example.bag_project.ui.theme.features.SignUp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Nav()

        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}