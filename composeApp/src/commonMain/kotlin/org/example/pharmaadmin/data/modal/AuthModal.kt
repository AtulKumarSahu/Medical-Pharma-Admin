package org.example.pharmaadmin.data.modal

import kotlinx.serialization.Serializable

@Serializable
data class RegReq(
    val address: String,
    val email: String,
    val name: String,
    val password: String,
    val role : String,
    val phone: String,
    val pincode: String
)

@Serializable
data class User(
    val __v: Int,
    val _id: String,
    val address: String,
    val block: Boolean,
    val date_of_account_creation: String,
    val email: String,
    val is_approved: Boolean,
    val level: Int,
    val name: String,
    val phone: String,
    val pincode: String,
    val status: String
)


@Serializable
data class LoginReq(
    val email: String,
    val password: String
)