package com.example.firstproject.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.firstproject.R

/**
 *HomeScreen:
 * ------------------------------------------------------------
 *Objectif :
 *    - y'affiche logo Gamer ou  message de bienvenue
 *    - button log out traj3ik lil login
 * ------------------------------------------------------------
 */

@Composable
fun HomeScreen(
    navController: NavController,
    darkMode: Boolean,
    onToggleTheme: () -> Unit
) {

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Logo:
            Image(
                painter = painterResource(id = R.drawable.logo_gamer),
                contentDescription = "Logo Gamer",
                modifier = Modifier.size(150.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // message bienvenue:
            Text(
                text = "Bienvenue dans Gamer App ",
                style = MaterialTheme.typography.h5.copy(fontSize = 22.sp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Prêt à jouer ?",
                style = MaterialTheme.typography.body1
            )

            Spacer(modifier = Modifier.height(40.dp))

            // 🔘 Bouton pour changer le mode (Dark / Light)
            Button(
                onClick = { onToggleTheme() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (darkMode) "☀️ Passer au mode clair" else "🌙 Activer le mode sombre"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // button logout:
            Button(
                onClick = {
                    // Retour vers LoginScreen
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Logout")
            }
        }
    }
}
