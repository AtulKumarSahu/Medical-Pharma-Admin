package org.example.pharmaadmin.res

import kotlinx.serialization.Serializable

@Serializable
data class Response<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null,
    val error: String? = null,
    val statusCode: Int? = null
)

