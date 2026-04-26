package com.example.doesitusuario.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Imports baseados na sua estrutura de pastas real
import com.example.doesitusuario.ui.screens.login.LoginScreen
import com.example.doesitusuario.ui.screens.register.RegisterScreen
import com.example.doesitusuario.ui.screens.appointments.AppointmentScreen
import com.example.doesitusuario.ui.screens.payments.PaymentScreen
import com.example.doesitusuario.ui.screens.history.HistoryScreen
import com.example.doesitusuario.ui.screens.home.HomeScreen
import com.example.doesitusuario.ui.screens.addresses.AddressScreen
import com.example.doesitusuario.ui.screens.settings.SettingScreen
import com.example.doesitusuario.ui.screens.notifications.NotificationScreen
import com.example.doesitusuario.ui.screens.orders.OrderScreen
import com.example.doesitusuario.ui.screens.profiles.ProfileScreen


@Composable
fun SetupNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // Rota Login
        composable(route = "login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onGoToCadastro = { navController.navigate("register") }
            )
        }

        // Rota Registro
        composable(route = "register") {
            RegisterScreen(
                onBackToLogin = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo("register") { inclusive = true }
                    }
                }
            )
        }

        // Rota Home
        composable(route = "home") {
            HomeScreen(
                onNavigateToSettings = {
                    navController.navigate("settings")
                },
                onNavigateToNotifications = {
                    navController.navigate("notifications")
                },
                onNavigateToSolicitarServico = {
                    navController.navigate("orders")
                },
                onNavigateToAgendamentos = {
                    navController.navigate("appointments")
                },
                onNavigateToPagamentos = {
                    navController.navigate("payments")
                },
                onNavigateToHistory = {
                    navController.navigate("history")
                },
                onNavigateToEnderecos = {
                    navController.navigate("addresses")
                },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                }
            )
        }

        // Rota Meus Agendamentos (Calendário)
        composable(route = "appointments") {
            AppointmentScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToHistory = {
                    navController.navigate("history")
                },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Rota Pagamentos
        composable(route = "payments") {
            PaymentScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToHistory = {
                    navController.navigate("history")
                },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                },
                onNavigateToAddCard = { /* No futuro */ },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Rota Histórico (Pedidos)
        composable(route = "history") {
            HistoryScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Rota Endereços
        composable(route = "addresses") {
            AddressScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                },
                onNavigateToHistory = { navController.navigate("history") },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                },
                onNavigateToAddAddress = { /* Formulário no futuro */ },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Rota configurações
        composable(route = "settings") {
            SettingScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToHistory = {
                    navController.navigate("history")
                },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Rota notificações
        composable(route = "notifications") {
            NotificationScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToHistory = {
                    navController.navigate("history")
                },
                onNavigateToProfile = {
                    navController.navigate("profiles")
                },
                onBack = {
                        navController.popBackStack()
                    }
                )
        }

        // Rota de ordenar pedidos
        composable(route = "orders") {
            OrderScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Rota dos perfis
        composable(route = "profiles") {
            ProfileScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToHistory = {
                    navController.navigate("history")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}