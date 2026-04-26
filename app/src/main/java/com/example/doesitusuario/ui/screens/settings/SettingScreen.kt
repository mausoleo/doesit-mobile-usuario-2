package com.example.doesitusuario.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onLogout: () -> Unit,
    onBack: () -> Unit
) {
    // Estados para os switches de notificação
    var pushEnabled by remember { mutableStateOf(true) }
    var emailEnabled by remember { mutableStateOf(true) }
    var smsEnabled by remember { mutableStateOf(false) }
    var whatsappEnabled by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Configurações", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFFBFBFB))
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToHome,
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Início") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToHistory,
                    icon = { Icon(Icons.Default.List, null) },
                    label = { Text("Pedidos") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFFBFBFB)),
            contentPadding = PaddingValues(24.dp)
        ) {
            // SEÇÃO: DÚVIDAS
            item { SettingSectionTitle("DÚVIDAS") }
            item {
                SettingGroupCard {
                    SettingItem("Central de Ajuda") { /* Ação */ }
                    Divider(color = Color(0xFFF1F1F1))
                    SettingItem("Ligar na Central de Atendimento") { /* Ação */ }
                }
            }

            // SEÇÃO: TERMOS E POLÍTICA
            item { SettingSectionTitle("TERMOS E POLÍTICA") }
            item {
                SettingGroupCard {
                    SettingItem("Política de privacidade") { /* Ação */ }
                    Divider(color = Color(0xFFF1F1F1))
                    SettingItem("Termos de uso") { /* Ação */ }
                }
            }

            // SEÇÃO: NOTIFICAÇÕES
            item { SettingSectionTitle("NOTIFICAÇÕES") }
            item {
                SettingGroupCard {
                    SettingSwitchItem("Notificação Push", pushEnabled) { pushEnabled = it }
                    Divider(color = Color(0xFFF1F1F1))
                    SettingSwitchItem("Email", emailEnabled) { emailEnabled = it }
                    Divider(color = Color(0xFFF1F1F1))
                    SettingSwitchItem("SMS", smsEnabled) { smsEnabled = it }
                    Divider(color = Color(0xFFF1F1F1))
                    SettingSwitchItem("WhatsApp", whatsappEnabled) { whatsappEnabled = it }
                }
            }

            // SEÇÃO: MEUS DADOS
            item { SettingSectionTitle("MEUS DADOS") }
            item {
                SettingGroupCard {
                    SettingItem("Alterar senha de acesso") { /* Ação */ }
                    Divider(color = Color(0xFFF1F1F1))

                    // NOVO BOTÃO: SAIR DA CONTA
                    SettingItem("Sair da conta", textColor = Color.Gray) {
                        onLogout()
                    }

                    Divider(color = Color(0xFFF1F1F1))
                    SettingItem("Excluir Conta DoesIt", textColor = Color.Red) { /* Ação */ }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun SettingSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = Color.LightGray,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}

@Composable
fun SettingGroupCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(0.5.dp)
    ) {
        Column(content = content)
    }
}

@Composable
fun SettingItem(text: String, textColor: Color = Color.Black, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Text(text = text, color = textColor, fontSize = 15.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun SettingSwitchItem(text: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF2979FF)
            )
        )
    }
}