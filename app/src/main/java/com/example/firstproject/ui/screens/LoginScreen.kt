package com.example.firstproject.ui.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.firstproject.R
import com.example.firstproject.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

/**
 * LoginScreen:
 * ------------------------------------------------------------
 * 👉 Objectif :
 *    -l'utlisateur iconnecty ou ynjm yimshi il 3 PAGE:
 *          SignUpScreen (Register Now)
 *         ForgotPasswordScreen (Forgot Password)
 *         Home (si login valide)
 *    - l'erreur yitafisha fil Snackbars
 *

 * ------------------------------------------------------------
 */

@Composable
fun LoginScreen(
    navController: NavController,
    vm: AuthViewModel // ViewModel(gère les champs et la validation)
) {
    val scaffoldState = rememberScaffoldState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(scaffoldState = scaffoldState) { padding ->

        //Layout principal:
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //Logo:
            Image(
                painter = painterResource(R.drawable.black),
                contentDescription = "Logo Gamer",
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            //Champ Email:
            OutlinedTextField(
                value = vm.email,
                onValueChange = { vm.onEmailChange(it) }, // met à jour
                label = { Text("Email") },
                isError = vm.emailError != null, //yktblk il erruer bil rouge
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Message d'erreur:
            vm.emailError?.let {
                Text(it, color = Color.Red, style = MaterialTheme.typography.caption)
            }

            Spacer(modifier = Modifier.height(12.dp))

            //Champ Password:
            OutlinedTextField(
                value = vm.password,
                onValueChange = { vm.onPasswordChange(it) },
                label = { Text("Mot de passe") },
                isError = vm.passwordError != null,
                visualTransformation = PasswordVisualTransformation(), // masque les caractères
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            vm.passwordError?.let {
                Text(it, color = Color.Red, style = MaterialTheme.typography.caption)
            }

            Spacer(modifier = Modifier.height(20.dp))

            //Bouton Login:
            Button(
                onClick = {
                    if (vm.isLoginValid()) {
                        //Navigation vers Home si valide
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true } // y5alih mayrj3ch lil login
                        }
                    } else {
                        //Affiche une Snackbar si invalides
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Email ou mot de passe invalide")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(8.dp))

            //Liens secondaires:
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Lien vers "Forgot Password":
                TextButton(onClick = { navController.navigate("forgotPassword") }) {
                    Text("Forgot Password")
                }

                // button facebook ou google
                Row {
                    TextButton(onClick = {
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Facebook : Coming soon")
                        }
                    }) {
                        Text("Facebook")
                    }

                    TextButton(onClick = {
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Google : Coming soon")
                        }
                    }) {
                        Text("Google")
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Register Now :
            TextButton(
                onClick = { navController.navigate("signup") },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Register Now")
            }
        }
    }
}

/**
 * ✅ Tests manuels à faire :
 * - Entrer un email invalide → message d’erreur instantané
 * - Entrer un mot de passe < 6 caractères → message d’erreur instantané
 * - Cliquer sur "Login" → Home si valide, Snackbar sinon
 * - Cliquer sur "Forgot Password" → ouvre ForgotPasswordScreen
 * - Cliquer sur "Register Now" → ouvre SignUpScreen
 * - Cliquer sur "Facebook"/"Google" → affiche Snackbar “Coming soon”
 *
 * 💡 Astuces :
 * - Tu peux ajouter un indicateur de chargement (loading) avec un `CircularProgressIndicator`
 * - Pour changer la couleur du bouton, utilise `colors = ButtonDefaults.buttonColors(...)`
 */

