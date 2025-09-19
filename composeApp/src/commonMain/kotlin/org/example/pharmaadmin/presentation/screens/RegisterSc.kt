package org.example.pharmaadmin.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.medicalpharma.presentation.components.Container
import com.example.pharmaadmin.presentation.components.CInput
import com.example.pharmaadmin.presentation.components.MultiColorText
import org.example.pharmaadmin.data.modal.RegReq
import org.example.pharmaadmin.presentation.components.CButton
import org.example.pharmaadmin.presentation.viewmodel.LoginViewModel
import org.example.pharmaadmin.state.AppState
import org.example.pharmaadmin.utills.showToast
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun RegisterSc(navController: NavController, viewModel: LoginViewModel = koinViewModel()) {

    val registerState by viewModel.registerState.collectAsState()
//    LaunchedEffect(registerState) {
//        if (registerState is AppState.Success) {
//            showToast("Registration successful")
//        }
//        if (registerState is AppState.Error) {
//            showToast((registerState as AppState.Error).message)
//        }
//        if (registerState is AppState.Loading) {
//            showToast("Loading...")
//        }
//    }




    val input = remember {
        mutableStateListOf(
            "Name" to "",
            "Email" to "",
            "Phone" to "",
            "Role" to "",
            "Address" to "",
            "Pincode" to "",
            "Password" to "",
            "Confirm Password" to ""
        )
    }

    val errors = remember {
        mutableStateMapOf<String, String>()
    }


    fun register(){
        errors.clear()
        input.forEach { (key, value) ->
            if (value.isEmpty()) {
                errors[key] = "$key is required"
            }
        }

        if (input[6].second != input[7].second) {
            errors["Confirm Password"] = "Passwords do not match"
        }

        if (errors.isEmpty()) {
            val req: RegReq = RegReq(
                name = input[0].second,
                email = input[1].second,
                phone = input[2].second,
                role = input[3].second,
                address = input[4].second,
                pincode = input[5].second,
                password = input[6].second
            )
                viewModel.register(req)
        }
    }

    Container(isScrollable = true) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Medical Admin")
            Spacer(Modifier.height(12.dp))

            input.forEach { (key, value) ->
                CInput(
                    value = value,
                    onValueChange = { newValue -> input[input.indexOf(key to value)] = key to newValue },
                    label = key,
                    error = errors[key] ?: "",
                    isPassword = key == "Password" || key == "Confirm Password"
                )
                Spacer(Modifier.height(8.dp))
            }

            Spacer(Modifier.height(12.dp))

            CButton(text= if (registerState is AppState.Loading) "Loading..." else "Register") { register() }

            Spacer(Modifier.height(12.dp))
            when (registerState) {
                is AppState.Success -> {
                    Text("Registration successful")
                }


                is AppState.Error -> {
                    Text("Registration failed: ${(registerState as AppState.Error).message}")
                }
                else -> {}
            }


            Spacer(Modifier.height(12.dp))
            MultiColorText(text1 = "Already have an account?", text2 = "Login", onClick = {
                navController.popBackStack()
            })


        }
    }
}
