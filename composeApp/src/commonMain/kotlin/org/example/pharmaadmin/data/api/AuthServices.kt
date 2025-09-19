package org.example.pharmaadmin.data.api

import io.ktor.client.statement.HttpResponse
import org.example.pharmaadmin.data.modal.ApiRes
import org.example.pharmaadmin.data.modal.RegReq
import org.example.pharmaadmin.data.modal.User
import org.example.pharmaadmin.res.Response


interface AuthServices {
    suspend fun login(email: String, password: String): Response<ApiRes<String>>

    suspend fun register(req: RegReq): Response<ApiRes<User>>

    suspend fun getProfiles(): Response<ApiRes<User>>

}