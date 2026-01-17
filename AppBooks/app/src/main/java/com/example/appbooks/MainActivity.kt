package com.example.appbooks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appbooks.data.Alumno
import com.example.appbooks.screens.HomeScreen
import com.example.appbooks.screens.LoginScreen
import com.example.appbooks.ui.theme.AppBooksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppBooksTheme {
                val navController = rememberNavController()
                var currentAlumno by remember { mutableStateOf<Alumno?>(null) }

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(onNavigateToHome = { alumno ->
                            currentAlumno = alumno
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        })
                    }
                    composable("home") {
                        currentAlumno?.let { alumno ->
                            HomeScreen(
                                alumno = alumno,
                                onLogout = {
                                    currentAlumno = null
                                    navController.navigate("login") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}