package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class PermintaanLogin(
    val email: String,
    val password: String
)

@Serializable
data class PermintaanDaftar(
    val username: String,
    val email: String,
    val password: String
)

@Serializable
data class DataUser(
    val id: String = "",
    val username: String = ""
)

@Serializable
data class ResponsLogin(
    val message: String? = null,
    val token: String? = null,
    val user: DataUser? = null
)

@Serializable
data class ResponsDaftar(
    val message: String? = null,
    val data: DataUser? = null
)
