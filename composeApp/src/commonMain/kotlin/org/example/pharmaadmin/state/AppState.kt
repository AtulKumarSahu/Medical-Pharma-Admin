package org.example.pharmaadmin.state

sealed class AppState <out T> {
    object Idle : AppState<Nothing>()
    object Loading : AppState<Nothing>()
    data class Success<T>(val data: T) : AppState<T>()
    data class Error(val message: String) : AppState<Nothing>()
}
