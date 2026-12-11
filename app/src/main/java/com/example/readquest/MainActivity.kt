package com.example.readquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    setContent {
        ReadQuestApp()
    }
}

}

@Composable
fun ReadQuestApp() {

// Dados do aventureiro
val xpAtual = 35
val xpNecessario = 100

// Dados da missão diária
val minutosLidos = 20
val metaDiaria = 60

// Cálculo dos progressos
val progressoXP =
    (xpAtual / xpNecessario.toFloat()).coerceIn(0f, 1f)

val progressoDiario =
    (minutosLidos / metaDiaria.toFloat()).coerceIn(0f, 1f)

MaterialTheme {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF241810)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Cabeçalho
            Text(
                text = "READQUEST",
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFFD6A84B)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "A jornada do conhecimento",
                color = Color(0xFFE8D5B5)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Painel do aventureiro
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF493323)
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "⚔️ AVENTUREIRO",
                        color = Color(0xFFD6A84B),
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Nível 1",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "$xpAtual / $xpNecessario XP",
                        color = Color(0xFFE8D5B5)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progressoXP },
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFD6A84B),
                        trackColor = Color(0xFF241810)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Painel da missão diária
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF493323)
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "📜 MISSÃO DIÁRIA",
                        color = Color(0xFFD6A84B),
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "$minutosLidos / $metaDiaria minutos",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progressoDiario },
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFD6A84B),
                        trackColor = Color(0xFF241810)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Continue sua jornada, aventureiro!",
                        color = Color(0xFFE8D5B5)
                    )
                }
            }
        }
    }
}

}