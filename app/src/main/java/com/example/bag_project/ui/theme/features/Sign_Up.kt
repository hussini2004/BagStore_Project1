package com.example.bag_project.ui.theme.features

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lint.kotlin.metadata.Visibility
import androidx.navigation.NavHostController
import com.example.bag_project.R
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton


@Composable
fun SignUp(navController: NavHostController ) {

    Box(modifier = Modifier.fillMaxHeight(0.4f)
        .fillMaxWidth()
        .background(Color.Blue))

    Column(
        modifier = Modifier.fillMaxWidth().fillMaxHeight(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Pic()




        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Sign Up",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Magenta
                )
                MyTextField(lab = "Your Full name", icon = Icons.Default.Person)
                MyTextField(lab = "Email", icon = Icons.Default.Email)
                MyTextField(lab = "Password", icon = Icons.Default.Lock)
                MyTextField(lab = "Confirm Password", icon = Icons.Default.Lock)
                ButtonRegister()

                Row(modifier = Modifier.padding(top = 15.dp)) {
                    Text(text = "Already have an account?")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Log in", color = Color.Blue, modifier = Modifier.clickable {

                        navController.navigate("signIn") {
                            popUpTo("Intro") { }
                        }

                    })
                }
            }
        }
    }
}


@Composable
fun MyTextField(
     lab : String,
     icon: ImageVector


){
    var text by remember { mutableStateOf("") }
    var passwordVisibility by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = text
        , onValueChange = {text = it}
        , label = {Text(text = lab)}
        , leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null

            )
        },
        singleLine = true,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.padding(top = 10.dp),
//        visualTransformation = if (passwordVisibility)
//            Icons.Default.Visibility
//         else
//            Icons.Default.VisibilityOff
    )
}

@Composable
fun ButtonRegister(){
    Button(onClick = {},
        modifier = Modifier.padding(top = 15.dp),
        shape = RoundedCornerShape(10.dp))
    {Text(text = "Register Account") }
}

@Composable
fun Pic(){
    Surface (modifier = Modifier.size(64.dp),
        shape = RoundedCornerShape(50.dp)){

        Icon(
            painter = painterResource(id = R.drawable.bag_signup),
            contentDescription = null
        )

    }
}




