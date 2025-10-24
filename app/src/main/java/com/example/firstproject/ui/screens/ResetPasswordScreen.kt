package com.example.firstproject.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.firstproject.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

/**
 * ResetPasswordScreen
 * ------------------------------------------------------------
 *Objectif :
 *    t7Ot mot de passe ou y3ml comparaison
 * ------------------------------------------------------------
 */

@Composable
fun ResetPasswordScreen(
    navController: NavController,
    vm: AuthViewModel
) {
    val scaffoldState = rememberScaffoldState()
    val coroutineScope = rememberCoroutineScope()


    Scaffold(scaffoldState = scaffoldState) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //Titre:
            Text(
                text = "Réinitialiser le mot de passe",
                style = MaterialTheme.typography.h6
            )

            Spacer(modifier = Modifier.height(20.dp))

            //Champ nouveau motde passe:
            OutlinedTextField(
                value = vm.password,
                onValueChange = { vm.onPasswordChange(it) },
                label = { Text("Nouveau mot de passe") },
                visualTransformation = PasswordVisualTransformation(),
                isError = vm.passwordError != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            vm.passwordError?.let {
                Text(it, color = Color.Red, style = MaterialTheme.typography.caption)
            }

            Spacer(modifier = Modifier.height(10.dp))

            //Champ Confirmation:
            OutlinedTextField(
                value = vm.confirmPassword,
                onValueChange = { vm.onConfirmPasswordChange(it) },
                label = { Text("Confirmer le mot de passe") },
                visualTransformation = PasswordVisualTransformation(),
                isError = vm.confirmPasswordError != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            vm.confirmPasswordError?.let {
                Text(it, color = Color.Red, style = MaterialTheme.typography.caption)
            }

            Spacer(modifier = Modifier.height(20.dp))

            //Bouton de validation:
            Button(
                onClick = {
                    if (vm.isSignUpValid()) {
                        // Réinitialisation réussi yarj3 lil login
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Mot de passe réinitialisé avec succès !")
                        }
                        vm.resetAll()
                        navController.navigate("login") {
                            popUpTo("resetPassword") { inclusive = true }
                        }
                    } else {
                        // Erreur de validation:
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Veuillez vérifier les champs")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirmer")
            }
        }
    }
}

