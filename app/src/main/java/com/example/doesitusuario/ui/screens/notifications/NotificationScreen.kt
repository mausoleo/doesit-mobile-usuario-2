package com.example.doesitusuario.ui.screens.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Modelo para as notificações
data class NotificationModel(
    val titulo: String,
    val descricao: String,
    val horario: String,
    val corIcone: Color,
    val lida: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onBack: () -> Unit
) {
    // Lista simulada (Mock) baseada no seu design
    val notificacoes = listOf(
        NotificationModel(
            "Pagamento recusado",
            "O pagamento do pedido #1234 não foi processado. Verifique seu cartão.",
            "14:30",
            Color.Red,
            lida = false
        ),
        NotificationModel(
            "Pedido confirmado",
            "O profissional Marcos aceitou seu pedido de reparo elétrico.",
            "09:15",
            Color(0xFF00C853), // Verde
            lida = false
        ),
        NotificationModel(
            "Desconto especial para você!",
            "Use o cupom CLEAN10 e ganhe 10% de desconto no próximo serviço.",
            "Ontem",
            Color(0xFF2979FF), // Azul
            lida = true
        ),
        NotificationModel(
            "Pedido cancelado",
            "Sua solicitação de limpeza foi cancelada pelo prestador.",
            "10 Out",
            Color(0xFFD1E2FB), // Azul bem clarinho
            lida = true
        ),
        NotificationModel(
            "Atualização dos termos",
            "Nossos termos de uso foram atualizados. Toque para ler.",
            "05 Out",
            Color(0xFFD1E2FB),
            lida = true
        )
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Notificações", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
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
                .background(Color.White)
        ) {
            items(notificacoes) { notificacao ->
                NotificationItem(notificacao)
                Divider(color = Color(0xFFF1F1F1), thickness = 1.dp)
            }
        }
    }
}

@Composable
fun NotificationItem(notificacao: NotificationModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Círculo Colorido à Esquerda
        Box(
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
                .background(notificacao.corIcone)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Conteúdo de Texto
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = notificacao.titulo,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )

                // Ponto azul se não estiver lida
                if (!notificacao.lida) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF2979FF))
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = notificacao.descricao,
                fontSize = 14.sp,
                color = Color.Gray,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = notificacao.horario,
                fontSize = 12.sp,
                color = Color.LightGray
            )
        }
    }
}