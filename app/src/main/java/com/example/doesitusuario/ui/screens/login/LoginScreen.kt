package com.example.doesitusuario.ui.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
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
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToCadastro: () -> Unit
) {
    // Variáveis para guardar o que o usuário digita
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    val primaryBlue = Color(0xFF2979FF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        // 1. Logo Azul (Baseado na imagem)
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(primaryBlue, RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 2. Título e Subtítulo
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "DoesIt",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Seu marido de aluguel para qualquer situação.",
                fontSize = 16.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // 3. Seletor Entrar / Cadastrar
        Row(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Entrar",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                HorizontalDivider(
                    color = primaryBlue,
                    thickness = 2.dp,
                    modifier = Modifier.width(60.dp).padding(top = 4.dp)
                )
            }
            TextButton(
                onClick = { onGoToCadastro() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Cadastrar", color = Color.Gray, fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 4. Campos de E-mail e Senha (Estilo Cinza)
        LoginTextField(
            value = email,
            onValueChange = { email = it },
            label = "E-mail",
            placeholder = "exemplo@email.com"
        )

        Spacer(modifier = Modifier.height(16.dp))

        LoginTextField(
            value = senha,
            onValueChange = { senha = it },
            label = "Senha",
            placeholder = "********",
            isPassword = true
        )

        // 5. Esqueci minha senha
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
            TextButton(onClick = { /* Ação esqueci senha */ }) {
                Text("Esqueci minha senha", color = primaryBlue, fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 6. Botão Acessar Conta com Seta
        Button(
            onClick = { onLoginSuccess() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = primaryBlue),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Acessar conta", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


    }
}

@Composable
fun LoginTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    isPassword: Boolean = false
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.LightGray) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF7F7F7),
                unfocusedContainerColor = Color(0xFFF7F7F7),
                focusedBorderColor = Color(0xFF2979FF),
                unfocusedBorderColor = Color.Transparent
            )
        )
    }
}