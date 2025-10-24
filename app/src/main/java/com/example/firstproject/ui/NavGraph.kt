package com.example.firstproject.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firstproject.viewmodel.AuthViewModel
import com.example.firstproject.ui.screens.SplashScreen
import com.example.firstproject.ui.screens.LoginScreen
import com.example.firstproject.ui.screens.SignUpScreen
import com.example.firstproject.ui.screens.ForgotPasswordScreen
import com.example.firstproject.ui.screens.OTPValidationScreen
import com.example.firstproject.ui.screens.ResetPasswordScreen
import com.example.firstproject.ui.screens.HomeScreen


/**
 * ------------------------------------------------------------
 * 🧭 NavGraph
 * ------------------------------------------------------------
 * howwa il fet9 il nat9:
 *    - Splash → Login → SignUp → ForgotPassword → OTP → ResetPassword → Home
 * ------------------------------------------------------------
 */

@Composable
fun GamerApp(onToggleTheme: () -> Unit, darkMode: Boolean) {
    // Création du contrôleur de navigation:
    val navController = rememberNavController()

    //Initialisation du ViewModel partagé:
    val viewModel: AuthViewModel = viewModel()

    // Définition du graphe de navigation:
    NavHost(
        navController = navController,
        startDestination = "splash" // awal 7aja titaficha
    ) {
        //Écran 1 : SplashScreen
        // --------------------------------------------------------
        composable("splash") {
            SplashScreen(navController)
        }

        composable("login") {
            LoginScreen(navController, viewModel)
        }

        composable("signup") {
            SignUpScreen(navController, viewModel)
        }


        //Écran 3 : SignUpScreen
        // --------------------------------------------------------
        composable("signup") {
            SignUpScreen(navController, viewModel)
        }

        //Écran 4 : ForgotPasswordScreen
        // --------------------------------------------------------
        composable("forgotPassword") {
            ForgotPasswordScreen(navController, viewModel)
        }

        //Écran 5 : OTPValidationScreen
        // --------------------------------------------------------
        composable("otp/{code}") { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""
            OTPValidationScreen(navController, expectedCode = code)
        }

        //Écran 6 : ResetPasswordScreen
        // --------------------------------------------------------
        composable("resetPassword") {
            ResetPasswordScreen(navController, viewModel)
        }

        // Écran 7 : HomeScreen (écran final)
        // --------------------------------------------------------
        composable("home") {
            HomeScreen(navController = navController,darkMode,onToggleTheme)
        }
    }
}
