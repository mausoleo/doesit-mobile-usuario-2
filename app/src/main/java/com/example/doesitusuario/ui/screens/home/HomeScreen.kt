package com.example.doesitusuario.ui.screens.home

import androidx.compose.foundation.background

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onNavigateToSettings: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSolicitarServico: () -> Unit,
    onNavigateToAgendamentos: () -> Unit,
    onNavigateToPagamentos: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToEnderecos: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    val primaryBlue = Color(0xFF2979FF)
    val lightBlueBg = Color(0xFFE3EDFF)

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Início") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToHistory, // CONECTADO À NAVEGAÇÃO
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
                .background(Color(0xFFFBFBFB))
        ) {
            // Header com saudação e perfil
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                        .background(primaryBlue)
                        .padding(start = 24.dp, end = 24.dp, top = 40.dp, bottom = 40.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(55.dp).clip(CircleShape).background(Color.Gray))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Boa tarde", color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
                            Text("Olá, Marcos", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Row {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White.copy(alpha = 0.2f),
                                onClick = onNavigateToNotifications
                            ) {
                                Icon(Icons.Default.Notifications, null, Modifier.padding(8.dp), tint = Color.White)
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White.copy(alpha = 0.2f),
                                onClick = onNavigateToSettings
                            ) {
                                Icon(Icons.Default.Settings, null, Modifier.padding(8.dp), tint = Color.White)
                            }
                        }
                    }
                }
            }

            // Card principal de solicitação
            item {
                Card(
                    modifier = Modifier.padding(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.Top) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Precisa de um marido de aluguel hoje?", fontWeight = FontWeight.Bold, fontSize = 18.sp, lineHeight = 24.sp)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Eletricistas, encanadores e faz-tudo prontos para ajudar.", color = Color.Gray, fontSize = 14.sp)
                            }
                            Surface(shape = CircleShape, color = lightBlueBg, modifier = Modifier.size(50.dp)) {
                                Icon(Icons.Default.Build, null, Modifier.padding(12.dp), tint = primaryBlue)
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = onNavigateToSolicitarServico,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = primaryBlue),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Solicitar serviço", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(Icons.Default.ArrowForward, null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            // Seção de Acesso Rápido
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Acesso rápido", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        QuickActionButton("Meus agendamentos", Icons.Default.DateRange, lightBlueBg, primaryBlue, Modifier.weight(1f), onNavigateToAgendamentos)
                        Spacer(modifier = Modifier.width(16.dp))

                        QuickActionButton(
                            label = "Pagamentos",
                            icon = Icons.Default.ShoppingCart,
                            bgColor = Color(0xFFE8F5E9),
                            iconColor = Color(0xFF4CAF50),
                            modifier = Modifier.weight(1f),
                            onClick = onNavigateToPagamentos
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        // CONECTADO À NAVEGAÇÃO DE HISTÓRICO
                        QuickActionButton(
                            label = "Histórico de pedidos",
                            icon = Icons.Default.List,
                            bgColor = Color(0xFFFFF3E0),
                            iconColor = Color(0xFFFF9800),
                            modifier = Modifier.weight(1f),
                            onClick = onNavigateToHistory
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        QuickActionButton(
                            label = "Meus endereços",
                            icon = Icons.Default.LocationOn,
                            bgColor = Color(0xFFF3E5F5),
                            iconColor = Color(0xFF9C27B0),
                            modifier = Modifier.weight(1f),
                            onClick = onNavigateToEnderecos
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
                Text("Atividades recentes", modifier = Modifier.padding(horizontal = 24.dp), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
            }

            item {
                RecentActivityItem("Reparo elétrico", "Hoje, 14:00 • Agendado", "R$ 150", Color.Green)
                RecentActivityItem("Instalação de TV", "12 Out • Concluído", "R$ 80", Color.Gray)
            }
        }
    }
}

@Composable
fun QuickActionButton(label: String, icon: ImageVector, bgColor: Color, iconColor: Color, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(140.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F7F7)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.Center) {
            Surface(shape = RoundedCornerShape(8.dp), color = bgColor, modifier = Modifier.size(36.dp)) {
                Icon(icon, null, Modifier.padding(8.dp), tint = iconColor)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(label, fontSize = 14.sp, fontWeight = FontWeight.Bold, lineHeight = 18.sp)
        }
    }
}

@Composable
fun RecentActivityItem(title: String, subtitle: String, price: String, statusColor: Color) {
    Card(
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp).fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(statusColor))
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
            }
            Text(price, fontWeight = FontWeight.Bold, color = Color(0xFF2979FF))
        }
    }
}