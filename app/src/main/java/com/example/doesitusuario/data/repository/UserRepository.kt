package com.example.doesitusuario.data.repository

import com.example.doesitusuario.data.model.UserLoginProfileDTO
import com.example.doesitusuario.data.model.UserRegisterProfileDTO
import com.example.doesitusuario.data.network.RetrofitClient
import retrofit2.Response

class UserRepository {
    private val apiService = RetrofitClient.apiService

    suspend fun login(loginData: UserLoginProfileDTO): Response<UserLoginProfileDTO> {
        return apiService.loginUsuario(loginData)
    }

    suspend fun registrar(registerData: UserRegisterProfileDTO): Response<UserLoginProfileDTO> {
        return apiService.registrarUsuario(registerData)
    }
}