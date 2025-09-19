package org.example.pharmaadmin.data.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.example.pharmaadmin.data.api.ApiConfig.BASE_URL
import org.example.pharmaadmin.res.Response

object Client {



    fun createClient(): HttpClient {
        return HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
            install(Logging) {
                level = LogLevel.ALL
            }
        }
    }

   val client: HttpClient by lazy { createClient() }



}

class ApiClient{

    val client = Client.client
     companion object {
          suspend inline fun <reified R> safeApiCall(
             block: suspend () -> HttpResponse
         ): Response<R> {
             return try {
                 val response = block()

                 if (response.status.isSuccess()) {
                     Response(
                         success = true,
                         message = "Success",
                         data = response.body<R>(),
                         statusCode = response.status.value
                     )
                 } else {
                     Response(
                         success = false,
                         message = "Request failed",
                         error = response.bodyAsText(),
                         statusCode = response.status.value
                     )
                 }

             } catch (e: Exception) {
                 Response(
                     success = false,
                     message = "Exception occurred",
                     error = e.message ?: e.cause?.message,
                     statusCode = null
                 )
             }
         }
     }



    suspend inline fun <reified R> get(endpoint: String): Response<R> {
        return safeApiCall<R> {
            client.get("$BASE_URL/$endpoint")
        }
    }


    suspend inline fun <reified T, reified R> post(
        endpoint: String,
        requestBody: T
    ): Response<R> {
        return safeApiCall<R> {
            client.post("$BASE_URL/$endpoint") {
                contentType(ContentType.Application.Json)
                setBody(requestBody)
            }
        }
    }


    suspend inline fun <reified T, reified R> put(
        endpoint: String,
        requestBody: T
    ): Response<R> {
        return safeApiCall<R> {
            client.put("$BASE_URL/$endpoint") {
                contentType(ContentType.Application.Json)
                setBody(requestBody)
            }
        }
    }


    suspend inline fun <reified R> delete(endpoint: String): Response<R> {
        return safeApiCall<R> {
            client.delete("$BASE_URL/$endpoint")
        }
    }
}
