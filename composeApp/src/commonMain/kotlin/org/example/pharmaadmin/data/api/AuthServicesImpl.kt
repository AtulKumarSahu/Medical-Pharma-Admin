package org.example.pharmaadmin.data.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.client.statement.HttpResponse
import org.example.pharmaadmin.data.modal.ApiRes
import org.example.pharmaadmin.data.modal.LoginReq
import org.example.pharmaadmin.data.modal.RegReq
import org.example.pharmaadmin.data.modal.User
import org.example.pharmaadmin.res.Response

class AuthServicesImpl(
    private val client: ApiClient
) : AuthServices {

    override suspend fun login(email: String, password: String): Response<ApiRes<String>> {
        return client.post("auth/login", LoginReq(email, password))
    }

    override suspend fun register(req: RegReq): Response<ApiRes<User>> {
        return client.post("auth/register", req)
    }

    override suspend fun getProfiles(): Response< ApiRes<User>> {
        return client.get("")
    }
}



