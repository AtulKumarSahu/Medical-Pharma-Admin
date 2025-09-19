package org.example.pharmaadmin.data.repository

import io.ktor.client.call.body
import io.ktor.http.isSuccess
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import org.example.pharmaadmin.data.api.AuthServices
import org.example.pharmaadmin.data.modal.ApiRes
import org.example.pharmaadmin.data.modal.RegReq
import org.example.pharmaadmin.data.modal.User
import org.example.pharmaadmin.state.AppState

class AuthRepository(
    private val services: AuthServices
) {
    fun login(email: String, password: String): Flow<AppState<ApiRes<String>>> {
        return flow {
            emit(AppState.Loading)

            try {
                val response = services.login(email, password)
                if (response.success) {
                    emit(AppState.Success(response.data!!))
                } else {
                    emit(AppState.Error(response.message))
                }

            } catch (e: Exception) {
                emit(AppState.Error("Unknown error"))
            }
        }
    }


    fun register(req: RegReq): Flow<AppState<ApiRes<User>>> {
        return flow {
            emit(AppState.Loading)
            try {
                val response = services.register(req)
                if (response.success) {
                    emit(AppState.Success(response.data!!))
                } else {
                    emit(AppState.Error(response.message))
                }
            } catch (e: Exception) {

            }
        }
    }
}
