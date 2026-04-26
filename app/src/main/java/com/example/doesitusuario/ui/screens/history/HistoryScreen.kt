package com.example.doesitusuario.ui.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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

// Modelo para os pedidos
data class Pedido(
    val titulo: String,
    val profissional: String,
    val valor: String,
    val data: String,
    val status: String // "Agendado", "Concluído" ou "Cancelado"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onBack: () -> Unit
) {
    // Estado para o filtro selecionado
    var filtroSelecionado by remember { mutableStateOf("Todos") }
    val filtros = listOf("Todos", "Agendados", "Concluídos", "Cancelados")

    // Lista de exemplo (Mock)
    val todosPedidos = listOf(
        Pedido("Reparo Hidráulico", "Carlos Silva", "R$ 150,00", "15 Mar, 14:00", "Agendado"),
        Pedido("Pintura Sala", "Ana Pereira", "R$ 450,00", "02 Mar, 09:30", "Concluído"),
        Pedido("Troca de Chuveiro", "Roberto Mendes", "R$ 80,00", "20 Fev, 18:00", "Concluído"),
        Pedido("Limpeza de Sofá", "LimpaTudo Express", "R$ 200,00", "10 Fev, 10:00", "Cancelado")
    )

    // Lógica de filtragem reativa
    val pedidosFiltrados = remember(filtroSelecionado) {
        if (filtroSelecionado == "Todos") todosPedidos
        else todosPedidos.filter { it.status + "s" == filtroSelecionado || it.status == filtroSelecionado.dropLast(1) }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Histórico de pedidos", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFFBFBFB)),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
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
                    selected = true, // BOTÃO PEDIDOS SELECIONADO
                    onClick = { /* Já está aqui */ },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFFBFBFB))
        ) {
            // Barra de Filtros Horizontal
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filtros) { filtro ->
                    FilterChip(
                        selected = filtro == filtroSelecionado,
                        onClick = { filtroSelecionado = filtro },
                        label = { Text(filtro) },
                        shape = RoundedCornerShape(20.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color.Black,
                            selectedLabelColor = Color.White,
                            containerColor = Color(0xFFF1F1F1),
                            labelColor = Color.Gray
                        ),
                        border = null
                    )
                }
            }

            // Lista Vertical de Pedidos
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 24.dp,
                    end = 24.dp,
                    bottom = 24.dp
                ),                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(pedidosFiltrados) { pedido ->
                    PedidoItem(pedido)
                }
            }
        }
    }
}

@Composable
fun PedidoItem(pedido: Pedido) {
    val statusColor = when (pedido.status) {
        "Agendado" -> Color(0xFFFFCDD2) // Vermelho claro/Rosa
        "Concluído" -> Color(0xFF00C853) // Verde
        "Cancelado" -> Color.Red
        else -> Color.Gray
    }

    val statusTextColor = if (pedido.status == "Agendado") Color(0xFFEF5350) else Color.White

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Placeholder da imagem
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0xFFEEEEEE), RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(pedido.titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(pedido.profissional, color = Color.Gray, fontSize = 14.sp)
                }
                Text(pedido.valor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = Color(0xFFF1F1F1))
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(pedido.data, color = Color.Gray, fontSize = 14.sp)

                Surface(
                    color = statusColor,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = pedido.status.uppercase(),
                        color = statusTextColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}