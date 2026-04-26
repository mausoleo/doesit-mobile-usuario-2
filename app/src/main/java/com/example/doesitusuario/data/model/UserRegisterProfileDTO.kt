package com.example.doesitusuario.data.model

import com.google.gson.annotations.SerializedName

data class UserLoginProfileDTO(
    @SerializedName("email")
    val email: String,

    @SerializedName("senha")
    val senha: String
)