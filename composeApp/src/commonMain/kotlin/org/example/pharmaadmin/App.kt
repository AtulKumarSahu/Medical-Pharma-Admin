package org.example.pharmaadmin

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import org.example.pharmaadmin.navigation.AuthNav

@Composable
fun App() {
    MaterialTheme {
        AuthNav()
    }
}