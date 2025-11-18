package com.example.bag_project.ui.theme.features

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.bag_project.R

@Composable
fun SignIn(navController: NavHostController = rememberNavController()) {


        Box(
            modifier = Modifier.fillMaxWidth()
                .fillMaxHeight(0.4f)
                .background(Color.Blue)
        )


        Column(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(0.8f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            Spacer(modifier = Modifier.height(15.dp))

            Pic2()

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
                        text = "Loge In",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Magenta
                    )
                    MyTextField(lab = "Email", icon = Icons.Default.Email)
                    MyTextField(lab = "Password", icon = Icons.Default.Lock)
                    ButtonRegister()

                    Row(modifier = Modifier.padding(top = 15.dp)) {
                        Text(text = "Don't have an account?")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Sign Up", color = Color.Blue, modifier = Modifier.clickable {
                            navController.navigate("signUP")
                        })
                    }
                }
            }
        }
    }

@Composable
fun MyTextFieldIn(
    lab : String,
    icon: ImageVector


){
    var text by remember { mutableStateOf("") }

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
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.padding(top = 10.dp)
    )
}

@Composable
fun ButtonRegisterIn(){
    Button(onClick = {},
        modifier = Modifier.padding(top = 15.dp),
        shape = RoundedCornerShape(10.dp))
    {Text(text = "Register Account") }
}

@Composable
fun Pic2(){
    Surface (modifier = Modifier.size(64.dp),
        shape = RoundedCornerShape(50.dp)){

        Icon(
            painter = painterResource(id = R.drawable.bag_signup),
            contentDescription = null,
            modifier = Modifier.size(48.dp)
        )

    }
}

@Composable
@Preview(showBackground = true)
fun P(){
    SignIn()
}




