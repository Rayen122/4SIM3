package com.example.firstproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.firstproject.ui.GamerApp
import com.example.firstproject.ui.theme.FirstprojectTheme
//min8iro maysir weloo:
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            //thème (false = clair, true = sombre)
            var darkMode by remember { mutableStateOf(false) }
            FirstprojectTheme(darkTheme = darkMode) {
                GamerApp(
                    darkMode = darkMode,
                    onToggleTheme = { darkMode = !darkMode }
                )
            }
        }
    }
}
