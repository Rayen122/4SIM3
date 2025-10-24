package com.example.firstproject.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

/**
 * ------------------------------------------------------------
 * OTPValidationScreen
 * ------------------------------------------------------------
 *Objectif :
 *    - itha il code s7i7 yit3ada il ResetPassword
 *    -y3tik il champ il bich it7ot fih il code imt3 email wa il sms
 * ------------------------------------------------------------
 */

@Composable
fun OTPValidationScreen(
    navController: NavController,
    expectedCode: String // (code min page forgotPasswordScreen)
) {
    val scaffoldState = rememberScaffoldState()
    val coroutineScope = rememberCoroutineScope()

    //États:
    var d1 by remember { mutableStateOf("") }
    var d2 by remember { mutableStateOf("") }
    var d3 by remember { mutableStateOf("") }
    var d4 by remember { mutableStateOf("") }

    // yit3ada min champ il champs exemple 1-2-3-4
    val focus1 = remember { FocusRequester() }
    val focus2 = remember { FocusRequester() }
    val focus3 = remember { FocusRequester() }
    val focus4 = remember { FocusRequester() }

    Scaffold(scaffoldState = scaffoldState) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Titre:
            Text(
                text = "Vérification du code",
                style = MaterialTheme.typography.h6
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Entrez le code OTP reçu (email ou SMS)",
                style = MaterialTheme.typography.body2
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Champs OTP (4 TextFields côte à côte)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OTPDigitField(d1, { d1 = it; if (it.isNotEmpty()) focus2.requestFocus() }, focus1)
                OTPDigitField(d2, { d2 = it; if (it.isNotEmpty()) focus3.requestFocus() }, focus2)
                OTPDigitField(d3, { d3 = it; if (it.isNotEmpty()) focus4.requestFocus() }, focus3)
                OTPDigitField(d4, { d4 = it }, focus4)
            }

            Spacer(modifier = Modifier.height(25.dp))

            //  Bouton de validation :
            Button(
                onClick = {
                    val enteredCode = d1 + d2 + d3 + d4
                    if (enteredCode == expectedCode) {
                        //Code correct → aller à ResetPassword
                        navController.navigate("resetPassword") {
                            popUpTo("otp/{code}") { inclusive = true }
                        }
                    } else {
                        //Code incorrect → Snackbar d’erreur
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar("Code incorrect")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Valider le code")
            }

            Spacer(modifier = Modifier.height(12.dp))

            //Bouton renvoyer:
            TextButton(onClick = {
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar("Nouveau code envoyé (simulation)")
                }
            }) {
                Text("Renvoyer le code")
            }
        }
    }
}

/**
 * Composable OTPDigitField
 * ------------------------------------------------------------
 * Crée un champ unique pour un chiffre du code OTP
 * - `value` : valeur saisie
 * - `onValueChange` : l'action il tsir kol modification
 * - `focusRequester` : gère le focus automatiquement
 * ------------------------------------------------------------
 */

@Composable
fun OTPDigitField(
    value: String,
    onValueChange: (String) -> Unit,
    focusRequester: FocusRequester
) {
    OutlinedTextField(
        value = value,
        onValueChange = {
            if (it.length <= 1) onValueChange(it) // ya5o caracthere we7d
        },
        modifier = Modifier
            .width(60.dp)
            .height(60.dp)
            .focusRequester(focusRequester)
            .background(Color.Transparent),
        singleLine = true,
        textStyle = MaterialTheme.typography.h5,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        )
    )
}
