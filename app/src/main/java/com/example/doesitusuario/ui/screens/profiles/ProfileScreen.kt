package com.example.doesitusuario.ui.screens.profiles

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onBack: () -> Unit
) {
    val primaryBlue = Color(0xFF2979FF)
    val lightBlueBg = Color(0xFFE3EDFF)
    val disabledGrey = Color(0xFFF1F1F1)

    // VALORES ORIGINAIS (Para comparação)
    val nomeOriginal = "Marcos Silva"
    val emailOriginal = "marcos.silva@email.com"
    val celularOriginal = "(11) 98765-4321"

    // ESTADOS PARA CAMPOS EDITÁVEIS
    var nome by remember { mutableStateOf(nomeOriginal) }
    var email by remember { mutableStateOf(emailOriginal) }
    var celular by remember { mutableStateOf(celularOriginal) }

    // ESTADO DE SUCESSO E LÓGICA DE ATIVAÇÃO DO BOTÃO
    var showSuccess by remember { mutableStateOf(false) }
    val temAlteracao = nome != nomeOriginal || email != emailOriginal || celular != celularOriginal

    // DADOS INALTERÁVEIS
    val cpf = "***.456.789-**"
    val dataNascimento = "15/08/1990"

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Meu Perfil", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White),
                    navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Voltar") } }
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = false,
                        onClick = onNavigateToHome,
                        icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                        label = { Text("Inicio") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = onNavigateToHistory,
                        icon = { Icon(Icons.Default.List, null) },
                        label = { Text("Pedidos") }
                    )
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                        label = { Text("Perfil") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = primaryBlue,
                            selectedTextColor = primaryBlue,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(Color.White)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                // FOTO DE PERFIL
                Box(contentAlignment = Alignment.BottomEnd) {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(lightBlueBg)
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, null, modifier = Modifier.size(60.dp), tint = primaryBlue)
                    }
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(primaryBlue)
                            .border(2.dp, Color.White, CircleShape)
                            .clickable { /* Mudar foto */ },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.CameraAlt, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                ProfileSectionTitle("Informações Pessoais")
                ProfileTextField(label = "Nome completo", value = nome, onValueChange = { nome = it })
                ProfileTextField(label = "CPF (Inalterável)", value = cpf, enabled = false, containerColor = disabledGrey)
                ProfileTextField(label = "Data de Nascimento (Inalterável)", value = dataNascimento, enabled = false, containerColor = disabledGrey)

                Spacer(modifier = Modifier.height(24.dp))

                ProfileSectionTitle("Contato")
                ProfileTextField(label = "E-mail", value = email, onValueChange = { email = it })
                ProfileTextField(label = "Celular", value = celular, onValueChange = { celular = it })

                Spacer(modifier = Modifier.height(32.dp))

                // BOTÃO SALVAR (Só habilita se houver mudança)
                Button(
                    onClick = { showSuccess = true },
                    enabled = temAlteracao,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryBlue,
                        disabledContainerColor = Color.LightGray
                    )
                ) {
                    Text("Salvar Alterações", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        // OVERLAY DE SUCESSO (Igual a tela de confirmação de pedido)
        if (showSuccess) {
            LaunchedEffect(Unit) {
                delay(2000)
                onNavigateToHome()
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .clickable(enabled = false) { },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        modifier = Modifier.size(90.dp),
                        shape = CircleShape,
                        color = lightBlueBg
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = primaryBlue,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Perfil Atualizado!", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Suas alterações foram salvas.", color = Color.Gray, fontSize = 14.sp)
                }
            }
        }
    }
}

// AS FUNÇÕES ESSENCIAIS QUE ESTAVAM FALTANDO:

@Composable
fun ProfileSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    )
}

@Composable
fun ProfileTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit = {},
    enabled: Boolean = true,
    containerColor: Color = Color(0xFFF9F9F9)
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(text = label, fontSize = 13.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 6.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .border(
                    width = 1.dp,
                    color = if (enabled) Color(0xFFEEEEEE) else Color.Transparent,
                    shape = RoundedCornerShape(12.dp)
                ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = containerColor,
                unfocusedContainerColor = containerColor,
                disabledContainerColor = containerColor,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                disabledTextColor = Color.Gray
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )
    }
}