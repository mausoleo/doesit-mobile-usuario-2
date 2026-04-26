package com.example.doesitusuario.data.model

import com.google.gson.annotations.SerializedName

data class UserRegisterProfileDTO(
    @SerializedName("id")
    val id: Int? = null, // ID gerado automáticamente pelo banco

    @SerializedName("nome_completo")
    val nome: String,

    @SerializedName("email_usuario")
    val email: String,

    @SerializedName("senha_usuario")
    val senha: String? = null,

    @SerializedName("telefone_contato")
    val celular: String,

    @SerializedName("cpf_usuario")
    val cpf: String,

    @SerializedName("data_nascimento")
    val dataNascimento: String,

    @SerializedName("genero")
    val genero: String
)