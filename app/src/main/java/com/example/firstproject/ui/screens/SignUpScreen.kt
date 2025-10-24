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
 *SignUpScreen
 * ------------------------------------------------------------
 *Objectif :
 *-bich t3ml signup mile5r
 */

@Composable
fun SignUpScreen(
    navController: NavController,
    vm: AuthViewModel
) {
    val scaffoldState = rememberScaffoldState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(scaffoldState = scaffoldState) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //Titre:
            Text(
                text = "Créer un compte",
                style = MaterialTheme.typography.h6
            )

            Spacer(modifier = Modifier.height(16.dp))

            //Champ Email:
            OutlinedTextField(
                value = vm.email,
                onValueChange = { vm.onEmailChange(it) },
                label = { Text("Email") },
                isError = vm.emailError != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            vm.emailError?.let {
                Text(it, color = Color.Red, style = MaterialTheme.typography.caption)
            }

            Spacer(modifier = Modifier.height(10.dp))

            //Champ Password :
            OutlinedTextField(
                value = vm.password,
                onValueChange = { vm.onPasswordChange(it) },
                label = { Text("Mot de passe") },
                visualTransformation = PasswordVisualTransformation(),
                isError = vm.passwordError != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            vm.passwordError?.let {
                Text(it, color = Color.Red, style = MaterialTheme.typography.caption)
            }

            Spacer(modifier = Modifier.height(10.dp))

            //Champ Confirm Password:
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

            //Bouton Submit:
            Button(
                onClick = {
                    if (vm.isSignUpValid()) {
                        //ithe jawo behi isir réinstallation ou yarj3 lil login
                        vm.resetAll()
                        navController.navigate("login") {
                            popUpTo("signup") { inclusive = true } // matrj3ch
                        }
                    } else {
                        //message d’erreur
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Vérifiez vos champs")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Privacy Policy
            TextButton(
                onClick = {
                    coroutineScope.launch {
                        scaffoldState.snackbarHostState.showSnackbar("Privacy Policy : Coming soon")
                    }
                }
            ) {
                Text("Privacy Policy")
            }
        }
    }
}
