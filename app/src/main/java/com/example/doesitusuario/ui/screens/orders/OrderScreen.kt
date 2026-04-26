package com.example.doesitusuario.ui.screens.orders

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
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
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

// Model para os Profissionais encontrados
data class Profissional(val nome: String, val nota: String, val servicos: String, val tags: String)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun OrderScreen(onBack: () -> Unit) {
    val primaryBlue = Color(0xFF2979FF)
    val lightBlueBg = Color(0xFFE3EDFF)
    val surfaceGrey = Color(0xFFF9F9F9)

    // --- LÓGICA DE DATAS DINÂMICAS ---
    val hoje = LocalDate.now()
    val fimDoProximoMes = hoje.plusMonths(1).withDayOfMonth(hoje.plusMonths(1).lengthOfMonth())

    val listaDatas = remember {
        val datas = mutableListOf<LocalDate>()
        var dataAtual = hoje
        while (!dataAtual.isAfter(fimDoProximoMes)) {
            datas.add(dataAtual)
            dataAtual = dataAtual.plusDays(1)
        }
        datas
    }

    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM", Locale("pt", "BR"))
    val fullDateFormatter = DateTimeFormatter.ofPattern("dd MMM, yyyy", Locale("pt", "BR"))

    // --- ESTADOS DO FORMULÁRIO ---
    var showSuccess by remember { mutableStateOf(false) } // NOVO ESTADO
    var servicoSelecionado by remember { mutableStateOf("Reparos") }
    val preferenciasSelecionadas = remember { mutableStateListOf<String>() }
    var tipoAgendamento by remember { mutableStateOf("Agora") }
    var dataObjetoSelecionada by remember { mutableStateOf(hoje) }
    var dataTextoSelecionada by remember { mutableStateOf(hoje.format(fullDateFormatter)) }
    var horarioSelecionado by remember { mutableStateOf("Selecione") }
    var enderecoSelecionado by remember { mutableStateOf("Casa • Rua Laura Alves, 44") }
    var pagamentoSelecionado by remember { mutableStateOf("Cartão de Crédito • Mastercard 8832") }

    // --- ESTADOS DE EXPANSÃO (UI) ---
    var expData by remember { mutableStateOf(false) }
    var expHora by remember { mutableStateOf(false) }
    var expEndereco by remember { mutableStateOf(false) }
    var expPagamento by remember { mutableStateOf(false) }

    // --- ESTADO DO BOTTOM SHEET ---
    val sheetState = rememberModalBottomSheetState()
    var showSheet by remember { mutableStateOf(false) }
    var profissionalSelecionadoNome by remember { mutableStateOf("") }

    val profissionaisMock = listOf(
        Profissional("Carlos Silva", "4.9", "128", "Reparos, Elétrica"),
        Profissional("Roberto Almeida", "4.7", "84", "Reparos Gerais"),
        Profissional("Ana Clara Souza", "4.8", "210", "Montagem, Pintura")
    )

    // --- LÓGICA DE HORÁRIOS DINÂMICOS ---
    val listaHorarios = remember(dataObjetoSelecionada) {
        val horarios = mutableListOf<String>()
        val horaAtual = LocalTime.now().hour
        val horaInicio = if (dataObjetoSelecionada == hoje) {
            val proximaHora = horaAtual + 1
            if (proximaHora < 6) 6 else if (proximaHora > 22) 23 else proximaHora
        } else 6
        for (h in horaInicio..22) { horarios.add(String.format("%02d:00", h)) }
        horarios
    }

    // 1. BOTTOM SHEET
    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState,
            containerColor = Color.White
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Profissionais Disponíveis", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("Selecione um profissional para continuar", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.weight(1f, fill = false)) {
                    items(profissionaisMock) { pro ->
                        ProfissionalItem(pro, profissionalSelecionadoNome == pro.nome) {
                            profissionalSelecionadoNome = pro.nome
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        showSheet = false
                        showSuccess = true // DISPARA A CONFIRMAÇÃO
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = primaryBlue),
                    enabled = profissionalSelecionadoNome.isNotEmpty()
                ) {
                    Text("Confirmar Agendamento", fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    // BOX PAI PARA GARANTIR SOBREPOSIÇÃO
    Box(modifier = Modifier.fillMaxSize()) {

        // 2. CONTEÚDO PRINCIPAL (SCAFFOLD)
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Solicitar Serviço", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                    navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Voltar") } },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
                )
            },
            bottomBar = {
                Box(modifier = Modifier.background(Color.White).padding(24.dp)) {
                    Button(
                        onClick = { showSheet = true },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = primaryBlue)
                    ) {
                        Text("Buscar Profissional", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(innerPadding).background(Color.White).padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // ITENS DA TELA (Serviços, Preferências, etc...)
                item {
                    SectionHeader("QUAL O SERVIÇO?")
                    val servicos = listOf(
                        "Reparos" to Color(0xFF2979FF), "Elétrica" to Color(0xFF4CAF50),
                        "Hidráulica" to Color(0xFF03A9F4), "Pintura" to Color(0xFFFF9800),
                        "Montagem" to Color(0xFF9C27B0), "Limpeza" to Color(0xFFE91E63)
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(servicos) { (nome, cor) ->
                            ServiceCard(nome, servicoSelecionado == nome, cor) { servicoSelecionado = nome }
                        }
                    }
                }

                item {
                    SectionHeader("PREFERÊNCIAS")
                    FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        val prefs = listOf("4.5+ Estrelas", "Verificado", "Antigo na Plataforma", "Novo na Plataforma")
                        prefs.forEach { pref ->
                            FilterChip(
                                selected = preferenciasSelecionadas.contains(pref),
                                onClick = { if (preferenciasSelecionadas.contains(pref)) preferenciasSelecionadas.remove(pref) else preferenciasSelecionadas.add(pref) },
                                label = { Text(pref) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = lightBlueBg, selectedLabelColor = primaryBlue, containerColor = surfaceGrey),
                                border = null, shape = RoundedCornerShape(12.dp)
                            )
                        }
                    }
                }

                item {
                    SectionHeader("PARA QUANDO?")
                    Row(modifier = Modifier.fillMaxWidth().height(50.dp).clip(RoundedCornerShape(12.dp)).background(surfaceGrey)) {
                        TabButton("Agora", tipoAgendamento == "Agora", Modifier.weight(1f)) { tipoAgendamento = "Agora" }
                        TabButton("Agendar", tipoAgendamento == "Agendar", Modifier.weight(1f)) { tipoAgendamento = "Agendar" }
                    }

                    AnimatedVisibility(visible = tipoAgendamento == "Agendar") {
                        Column(modifier = Modifier.padding(top = 16.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Box(modifier = Modifier.weight(1.5f).height(50.dp).clip(RoundedCornerShape(12.dp)).background(surfaceGrey).clickable { expData = !expData; expHora = false }, contentAlignment = Alignment.Center) {
                                    Text(dataTextoSelecionada, fontWeight = if(expData) FontWeight.Bold else FontWeight.Normal)
                                }
                                Box(modifier = Modifier.weight(1f).height(50.dp).clip(RoundedCornerShape(12.dp)).background(surfaceGrey).clickable { expHora = !expHora; expData = false }, contentAlignment = Alignment.Center) {
                                    Text(horarioSelecionado, fontWeight = if(expHora) FontWeight.Bold else FontWeight.Normal)
                                }
                            }

                            AnimatedVisibility(visible = expData) {
                                Card(modifier = Modifier.padding(top = 8.dp), colors = CardDefaults.cardColors(containerColor = surfaceGrey)) {
                                    LazyRow(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(listaDatas) { data ->
                                            OutlinedCard(
                                                onClick = { dataObjetoSelecionada = data; dataTextoSelecionada = data.format(fullDateFormatter); expData = false; horarioSelecionado = "Selecione" },
                                                colors = CardDefaults.outlinedCardColors(containerColor = if(dataObjetoSelecionada == data) primaryBlue else Color.Transparent)
                                            ) {
                                                Text(data.format(dateFormatter), modifier = Modifier.padding(12.dp), color = if(dataObjetoSelecionada == data) Color.White else Color.Black)
                                            }
                                        }
                                    }
                                }
                            }

                            AnimatedVisibility(visible = expHora) {
                                Card(modifier = Modifier.padding(top = 8.dp), colors = CardDefaults.cardColors(containerColor = surfaceGrey)) {
                                    LazyRow(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(listaHorarios) { h ->
                                            OutlinedCard(onClick = { horarioSelecionado = h; expHora = false }) { Text(h, Modifier.padding(12.dp)) }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    SectionHeader("ONDE SERÁ REALIZADO?")
                    AddressPaymentCard(enderecoSelecionado.split(" • ")[0], enderecoSelecionado.split(" • ")[1], expEndereco) { expEndereco = !expEndereco; expPagamento = false }
                    AnimatedVisibility(expEndereco) {
                        Column(modifier = Modifier.padding(top = 8.dp).background(surfaceGrey, RoundedCornerShape(12.dp))) {
                            listOf("Casa • Rua Laura Alves, 44", "Trabalho • Av. Paulista, 1500").forEach { end ->
                                Text(end, modifier = Modifier.fillMaxWidth().clickable { enderecoSelecionado = end; expEndereco = false }.padding(16.dp))
                            }
                        }
                    }
                }

                item {
                    SectionHeader("FORMA DE PAGAMENTO")
                    AddressPaymentCard(pagamentoSelecionado.split(" • ")[0], pagamentoSelecionado.split(" • ")[1], expPagamento) { expPagamento = !expPagamento; expEndereco = false }
                    AnimatedVisibility(expPagamento) {
                        Column(modifier = Modifier.padding(top = 8.dp).background(surfaceGrey, RoundedCornerShape(12.dp))) {
                            listOf("Cartão de Crédito • Mastercard 8832", "Dinheiro • Pagar no local").forEach { met ->
                                Text(met, modifier = Modifier.fillMaxWidth().clickable { pagamentoSelecionado = met; expPagamento = false }.padding(16.dp))
                            }
                        }
                    }
                }
            }
        }

        // 3. SOBREPOSIÇÃO DE SUCESSO (Z-INDEX SUPERIOR)
        if (showSuccess) {
            LaunchedEffect(Unit) {
                delay(2000)
                onBack()
            }

            Box(
                modifier = Modifier.fillMaxSize().background(Color.White).clickable(enabled = false) {},
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(modifier = Modifier.size(90.dp), shape = CircleShape, color = lightBlueBg) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = primaryBlue, modifier = Modifier.padding(20.dp))
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Agendamento Confirmado!", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Sua solicitação foi enviada.", color = Color.Gray, fontSize = 14.sp)
                }
            }
        }
    }
}

// --- COMPONENTES AUXILIARES ---

@Composable
fun SectionHeader(title: String) {
    Text(title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
}

@Composable
fun ServiceCard(nome: String, isSelected: Boolean, iconColor: Color, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(90.dp).height(115.dp).clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) Color(0xFF2979FF) else Color(0xFFF9F9F9))
            .clickable { onClick() }.padding(12.dp)
    ) {
        Box(modifier = Modifier.size(50.dp).clip(CircleShape).background(if (isSelected) Color.White.copy(alpha = 0.2f) else Color(0xFFD1E2FB)), contentAlignment = Alignment.Center) {
            Box(modifier = Modifier.size(24.dp).clip(CircleShape).background(if(isSelected) Color.White else iconColor))
        }
        Spacer(modifier = Modifier.weight(1f))
        Text(nome, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (isSelected) Color.White else Color.Black)
    }
}

@Composable
fun TabButton(label: String, isSelected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(modifier = modifier.fillMaxHeight().padding(4.dp).clip(RoundedCornerShape(8.dp)).background(if (isSelected) Color.White else Color.Transparent).clickable { onClick() }, contentAlignment = Alignment.Center) {
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = if (isSelected) Color.Black else Color.Gray)
    }
}

@Composable
fun AddressPaymentCard(title: String, subtitle: String, isExpanded: Boolean, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable { onClick() }, colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)), shape = RoundedCornerShape(16.dp), border = if(isExpanded) androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF2979FF)) else null) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFD1E2FB)))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(subtitle, color = Color.Gray, fontSize = 13.sp)
            }
            Icon(imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null, tint = if(isExpanded) Color(0xFF2979FF) else Color.LightGray)
        }
    }
}

@Composable
fun ProfissionalItem(pro: Profissional, isSelected: Boolean, onSelect: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable { onSelect() }, colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFFE3EDFF) else Color.Transparent), shape = RoundedCornerShape(16.dp)) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(60.dp).clip(CircleShape).background(Color.LightGray))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(pro.nome, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("${pro.nota} • ${pro.servicos} serviços", color = Color.Gray, fontSize = 14.sp)
                Text(pro.tags, color = Color(0xFF2979FF), fontSize = 13.sp)
            }
            RadioButton(selected = isSelected, onClick = onSelect, colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF2979FF)))
        }
    }
}