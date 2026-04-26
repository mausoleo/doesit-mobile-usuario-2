package com.example.doesitusuario.ui.screens.appointments

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*
import java.text.SimpleDateFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onBack: () -> Unit
) {
    val primaryBlue = Color(0xFF2979FF)

    // Gerar lista de meses usando Calendar (compatível com API 24)
    val months = remember {
        val list = mutableListOf<Calendar>()
        for (i in -12..12) {
            val cal = Calendar.getInstance()
            cal.add(Calendar.MONTH, i)
            list.add(cal)
        }
        list
    }

    val listState = rememberLazyListState(initialFirstVisibleItemIndex = 12)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Meus agendamentos", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("Role para ver seus agendamentos por mês", fontSize = 12.sp, color = Color.Gray)
                    }
                },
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
                    selected = false, // Nenhum selecionado
                    onClick = onNavigateToHome,
                    icon = { Icon(Icons.Default.Home, "Início") },
                    label = { Text("Início") }
                )
                NavigationBarItem(
                    selected = false, // Nenhum selecionado
                    onClick = onNavigateToHistory,
                    icon = { Icon(Icons.Default.List, "Pedidos") },
                    label = { Text("Pedidos") }
                )
                NavigationBarItem(
                    selected = false, // Nenhum selecionado
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, "Perfil") },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFFBFBFB))
                .padding(horizontal = 16.dp)
        ) {
            itemsIndexed(months) { _, monthCal ->
                MonthCalendarItem(monthCal, primaryBlue)
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun MonthCalendarItem(calendar: Calendar, accentColor: Color) {
    val monthYearFormat = SimpleDateFormat("MMMM yyyy", Locale("pt", "BR"))
    val monthYearText = monthYearFormat.format(calendar.time).replaceFirstChar { it.uppercase() }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = monthYearText,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(modifier = Modifier.fillMaxWidth()) {
                listOf("D", "S", "T", "Q", "Q", "S", "S").forEach { day ->
                    Text(
                        text = day,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        color = Color.LightGray,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val tempCal = calendar.clone() as Calendar
            tempCal.set(Calendar.DAY_OF_MONTH, 1)

            val firstDayOfWeek = tempCal.get(Calendar.DAY_OF_WEEK) - 1
            val daysInMonth = tempCal.getActualMaximum(Calendar.DAY_OF_MONTH)

            val totalCells = firstDayOfWeek + daysInMonth
            val rows = (totalCells + 6) / 7

            for (row in 0 until rows) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    for (column in 0 until 7) {
                        val cellIndex = row * 7 + column
                        val dayValue = cellIndex - firstDayOfWeek + 1

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            if (dayValue in 1..daysInMonth) {
                                DayCell(dayValue, hasActivityLegacy(dayValue), accentColor)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DayCell(day: Int, hasActivity: Boolean, accentColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = day.toString(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
        if (hasActivity) {
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .background(accentColor, CircleShape)
            )
        }
    }
}

fun hasActivityLegacy(day: Int): Boolean {
    val mockDays = listOf(1, 4, 9, 14, 19, 24, 6, 7, 12, 15, 20, 22, 27, 30, 3, 29)
    return mockDays.contains(day)
}