package com.example.firstproject.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import android.util.Patterns

/**
 * ------------------------------------------------------------
 * 🧠 AuthViewModel
 * ------------------------------------------------------------
 * 👉 Objectif :
 *    - Gérer l’état et la validation des champs Email / Password
 *    - Centraliser la logique métier liée à l’authentification
 * ------------------------------------------------------------
 */

class AuthViewModel : ViewModel() {

    // ------------------ États des champs ------------------
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")

    // ------------------ États des erreurs ------------------
    var emailError by mutableStateOf<String?>(null)
    var passwordError by mutableStateOf<String?>(null)
    var confirmPasswordError by mutableStateOf<String?>(null)

    // ------------------ Gestion des changements ------------------

    // Lorsqu’on modifie l’email
    fun onEmailChange(newValue: String) {
        email = newValue
        emailError = if (Patterns.EMAIL_ADDRESS.matcher(newValue).matches()) {
            null
        } else {
            "Email invalide"
        }
    }

    // Lorsqu’on modifie le mot de passe
    fun onPasswordChange(newValue: String) {
        password = newValue
        passwordError = if (newValue.length >= 6) {
            null
        } else {
            "Minimum 6 caractères"
        }
        // Si un mot de passe de confirmation existe, on revérifie aussi
        if (confirmPassword.isNotEmpty()) {
            confirmPasswordError = if (confirmPassword == newValue) null else "Les mots de passe ne correspondent pas"
        }
    }

    // Lorsqu’on modifie le mot de passe de confirmation
    fun onConfirmPasswordChange(newValue: String) {
        confirmPassword = newValue
        confirmPasswordError = if (password == newValue) null else "Les mots de passe ne correspondent pas"
    }

    // ------------------ Validation globale ------------------

    fun isLoginValid(): Boolean =
        emailError == null && passwordError == null && email.isNotBlank() && password.isNotBlank()

    fun isSignUpValid(): Boolean =
        isLoginValid() && confirmPasswordError == null && confirmPassword.isNotBlank()

    // ------------------ Réinitialisation ------------------

    fun resetAll() {
        email = ""
        password = ""
        confirmPassword = ""
        emailError = null
        passwordError = null
        confirmPasswordError = null
    }
}
