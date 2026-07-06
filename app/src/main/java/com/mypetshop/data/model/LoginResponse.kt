package com.mypetshop.data.model


data class LoginResponse(
    val status: Boolean,
    val message: String,
    val data: UserData?
)

data class UserData(
    val id_user: String,
    val username: String,
    val role: String
)
