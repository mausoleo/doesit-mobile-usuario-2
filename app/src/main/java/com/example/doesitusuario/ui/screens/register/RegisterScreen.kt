package com.example.doesitusuario.ui.screens.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(
    onBackToLogin: () -> Unit,
    onRegisterSuccess: () -> Unit
) {
    // Variáveis para armazenar o que o usuário digita
    var nome by remember { mutableStateOf("") }
    var cpf by remember { mutableStateOf("") }
    var dataNascimento by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var celular by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    val primaryBlue = Color(0xFF2979FF)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(modifier = Modifier.height(40.dp))

            // Logo e Título (Baseado na imagem 1)
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(primaryBlue, RoundedCornerShape(12.dp))
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("DoesIt", fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text(
                "Seu marido de aluguel para qualquer situação.",
                color = Color.Gray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Seletor Entrar / Cadastrar
            Row(modifier = Modifier.fillMaxWidth()) {
                TextButton(
                    onClick = { onBackToLogin() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Entrar", color = Color.Gray)
                }
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Cadastrar", color = Color.Black, fontWeight = FontWeight.Bold)
                    // No Material 3 moderno, usamos HorizontalDivider
                    HorizontalDivider(color = primaryBlue, thickness = 2.dp, modifier = Modifier.width(60.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Campos do Formulário
            CustomTextField(value = nome, onValueChange = { nome = it }, label = "Nome completo", placeholder = "Como está no seu documento")
            CustomTextField(value = cpf, onValueChange = { cpf = it }, label = "CPF", placeholder = "000.000.000-00")

            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f)) {
                    CustomTextField(value = dataNascimento, onValueChange = { dataNascimento = it }, label = "Data de nascimento", placeholder = "dd/mm/aaaa")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Box(modifier = Modifier.weight(1f)) {
                    CustomTextField(value = genero, onValueChange = { genero = it }, label = "Gênero", placeholder = "Selecione")
                }
            }

            CustomTextField(value = celular, onValueChange = { celular = it }, label = "Celular", placeholder = "(11) 90000-0000")
            CustomTextField(value = email, onValueChange = { email = it }, label = "E-mail", placeholder = "exemplo@email.com")
            CustomTextField(value = senha, onValueChange = { senha = it }, label = "Senha", placeholder = "Mínimo 8 caracteres", isPassword = true)

            Spacer(modifier = Modifier.height(24.dp))

            // Botão Criar Conta
            Button(
                onClick = { onRegisterSuccess() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryBlue),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Criar conta", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }


            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    isPassword: Boolean = false
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.padding(bottom = 4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.LightGray) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            // CORREÇÃO AQUI: OutlinedTextFieldDefaults.colors
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF7F7F7),
                unfocusedContainerColor = Color(0xFFF7F7F7),
                disabledContainerColor = Color(0xFFF7F7F7),
                focusedBorderColor = Color(0xFF2979FF),
                unfocusedBorderColor = Color.Transparent,
            )
        )
    }
}