package com.example.bag_project.ui.theme.features

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.bag_project.R

@Composable
fun IntroScreen(navController: NavHostController) {

        Box(modifier = Modifier.fillMaxSize()) {


                AnimatedIntroImage()


            Column (modifier = Modifier.fillMaxSize()

            , verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally){




                ButtonIntro(txt = "Login", color = Color.Red,navController, rout = "signIn")
                ButtonIntro(txt = "Sign Up", color = Color.White,navController, rout = "signUp")

                Spacer(modifier = Modifier.height(170.dp))



            }


        }


}

@Composable
fun ButtonIntro(txt : String,
                color: Color,
                navController: NavHostController,
                rout : String){

    Button(onClick = {
        navController.navigate(rout)

    },
       modifier = Modifier.fillMaxWidth(0.7f)
    , colors = ButtonDefaults.buttonColors(
        containerColor = color,
        contentColor = Color.Black
    )) {

        Text(text = txt)

    }
}




@Composable
fun AnimatedIntroImage() {

    val infiniteTransition = rememberInfiniteTransition()

    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(5000),
            repeatMode = RepeatMode.Reverse
        )
    )

    Image(
        painter = painterResource(id = R.drawable.img),
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale
            ),
        contentScale = ContentScale.Crop
    )
}


