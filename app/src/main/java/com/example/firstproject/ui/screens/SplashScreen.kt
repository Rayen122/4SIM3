package com.example.firstproject.ui.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.firstproject.R
import kotlinx.coroutines.delay

/*

 * SplashScreen
 * Objectif :
 *    - t'affichi il logo ou titi7l il login
 *    //zidna fil gradle.kts
 *    //implementation("androidx.navigation:navigation-compose:2.7.7")
 *
 * ------------------------------------------------------------
 */

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(Unit) {
        delay(2000) // pause de 2s

        // Navigation lil login:
        navController.navigate("login") {
            popUpTo("splash") { inclusive = true }
        }
    }

    // logo fil west
    Box(
        modifier = Modifier
            .fillMaxSize(), // ye5o ecran kmla
        contentAlignment = Alignment.Center // centre l'image imt3na
    ) {
        Image(
            painter = painterResource(id = R.drawable.black), //black ism il logo imt3i
            contentDescription = "Logo Gamer",
            modifier = Modifier.size(200.dp) // taille du logo
        )
    }



}

