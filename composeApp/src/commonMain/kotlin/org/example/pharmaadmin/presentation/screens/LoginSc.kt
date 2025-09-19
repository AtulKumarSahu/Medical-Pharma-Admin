package org.example.pharmaadmin.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.medicalpharma.presentation.components.Container
import com.example.pharmaadmin.presentation.components.CInput
import com.example.pharmaadmin.presentation.components.MultiColorText
import org.example.pharmaadmin.navigation.AuthRoute
import org.example.pharmaadmin.presentation.viewmodel.LoginViewModel
import org.example.pharmaadmin.state.AppState
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun LoginSc(navController: NavController){

    val viewModel: LoginViewModel = koinViewModel()
    val loginState by viewModel.loginState.collectAsState()
    
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column  (
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){
        CInput(username, onValueChange = { username = it }, label = "Username")
        Spacer(Modifier.height(12.dp))
        CInput(password, onValueChange = { password = it }, label = "Password", isPassword = true)
        Spacer(Modifier.height(16.dp))
        
        val isLoading = loginState is AppState.Loading
        val isEnabled = !isLoading && username.isNotBlank() && password.isNotBlank()
        
        Button(
            onClick = { viewModel.login(username, password) }, 
            enabled = isEnabled
        ) {
            Text(if (isLoading) "Loading..." else "Login")
        }


        Spacer(Modifier.height(16.dp))

        MultiColorText(text1 = "Don't have an account?", text2 = "Register", onClick = {navController.navigate(
            AuthRoute.Register)})
    }

}