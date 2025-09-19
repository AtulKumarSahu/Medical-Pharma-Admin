package org.example.pharmaadmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.pharmaadmin.data.repository.AuthRepository
import org.example.pharmaadmin.data.modal.ApiRes
import org.example.pharmaadmin.data.modal.RegReq
import org.example.pharmaadmin.data.modal.User
import org.example.pharmaadmin.state.AppState



class LoginViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<AppState<ApiRes<String>>>(AppState.Idle)
    val loginState: StateFlow<AppState<ApiRes<String>>> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow<AppState<ApiRes<User>>>(AppState.Idle)
    val registerState = _registerState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            repository.login(email, password).collect {
                delay(2000)
                _loginState.value = it
            }
        }
    }

    fun register(req: RegReq) {
        viewModelScope.launch {
            repository.register(req).collect {
                delay(2000)
                _registerState.value = it
            }


    }
    }


}


