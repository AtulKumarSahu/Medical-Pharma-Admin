package org.example.pharmaadmin.data.modal

import kotlinx.serialization.Serializable


@Serializable
data class ApiRes<T>(
    val data: T,
    val message: String,
    val success: Boolean
)