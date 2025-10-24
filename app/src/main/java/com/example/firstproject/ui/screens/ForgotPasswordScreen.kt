package com.example.firstproject.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.firstproject.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

/**
 *ForgotPasswordScreen:
 * ------------------------------------------------------------
 *Objectif :
 *   tnjm T3ml resinstallé lil mot de passe ya bil email  wa ila bar sms
 *       par email (1234)
 *       par SMS (6789)
 *    - tnavigui lil OTPValidationScrenn

 * ------------------------------------------------------------
 */

@Composable
fun ForgotPasswordScreen(
    navController: NavController,
    vm: AuthViewModel
) {
    // Scaffold pour structure et Snackbar(page imt3na)

    val scaffoldState = rememberScaffoldState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(scaffoldState = scaffoldState) {
        //Colonne principale centrée verticalement
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // titre :
            Text(
                text = "Mot de passe oublié",
                style = MaterialTheme.typography.h6
            )

            Spacer(modifier = Modifier.height(20.dp))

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

            Spacer(modifier = Modifier.height(20.dp))

            //Bouton Submit:
            Button(
                onClick = {
                    if (vm.emailError == null && vm.email.isNotBlank()) {
                        // ✅ Email valide → on envoie le code "1234" par email
                        navController.navigate("otp/1234")
                    } else {
                        //Email invalide → y'affichi fil Snackbar d’erreur
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Email invalide")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bouton Send SMS:
            Button(
                onClick = {
                    if (vm.emailError == null && vm.email.isNotBlank()) {
                        // Email valide → on envoie le code "6789" par SMS
                        navController.navigate("otp/6789")
                    } else {
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Veuillez entrer un email valide avant d’envoyer un SMS")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color.Gray)
            ) {
                Text("Send SMS")
            }
        }
    }
}

