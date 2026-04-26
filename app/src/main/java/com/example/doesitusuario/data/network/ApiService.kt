package com.example.doesitusuario.data.network

import com.example.doesitusuario.data.model.UserRegisterProfileDTO
import com.example.doesitusuario.data.model.UserLoginProfileDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("usuarios/registrar")
    suspend fun registrarUsuario(
        @Body usuario: UserRegisterProfileDTO
    ): Response<UserLoginProfileDTO>

    @POST("usuarios/login")
    suspend fun loginUsuario(
        @Body usuario: UserLoginProfileDTO
    ): Response<UserLoginProfileDTO>
}