package com.example.doesitusuario

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import com.example.doesitusuario.data.model.UserLoginProfileDTO
import com.example.doesitusuario.data.repository.UserRepository
import com.example.doesitusuario.ui.navigation.SetupNavGraph
import com.example.doesitusuario.ui.theme.DoesItUsuarioTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = UserRepository()

        lifecycleScope.launch {
            try {
                val dadosTeste = UserLoginProfileDTO(email = "aiiin@email.com", senha = "123")

                val resposta = repository.login(dadosTeste)

                if (resposta.isSuccessful) {
                    Log.d("TESTE_API", "SUCESSO: Recebi do servidor: ${resposta.body()}")
                } else {
                    Log.e("TESTE_API", "ERRO DO SERVIDOR: Código ${resposta.code()}")
                }
            } catch (e: Exception) {
                Log.e("TESTE_API", "FALHA DE CONEXÃO: ${e.message}")
            }
        }

        setContent {
            DoesItUsuarioTheme {
                SetupNavGraph()
            }
        }
    }
}