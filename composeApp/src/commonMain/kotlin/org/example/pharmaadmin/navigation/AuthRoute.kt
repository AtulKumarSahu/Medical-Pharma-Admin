package org.example.pharmaadmin.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import org.example.pharmaadmin.presentation.screens.LoginSc
import org.example.pharmaadmin.presentation.screens.RegisterSc


@Composable
fun AuthNav(){
   
val navController = rememberNavController()

    NavHost(navController= navController, startDestination = AuthRoute.Login){
        composable<AuthRoute.Login>{
            LoginSc(navController = navController)
        }
        composable<AuthRoute.Register>{
            RegisterSc(navController = navController)

        }
    }

}

sealed interface AuthRoute {
    @Serializable
    data object Login : AuthRoute

    @Serializable
    data object Register : AuthRoute
}