package com.example.readquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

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
    var xpAtual by remember { mutableIntStateOf(35) }
    val xpNecessario = 100

    // Missão diária
    var minutosLidos by remember { mutableIntStateOf(20) }
    val metaDiaria = 60

    // Cronômetro
    var segundosSessao by remember {
        mutableIntStateOf(0)
    }

    // Segundos restantes de sessões anteriores
    var segundosRestantes by remember {
        mutableIntStateOf(0)
    }

    var emLeitura by remember {
        mutableStateOf(false)
    }

    // Cálculos
    val progressoXP =
        (xpAtual / xpNecessario.toFloat()).coerceIn(0f, 1f)

    val progressoDiario =
        (minutosLidos / metaDiaria.toFloat()).coerceIn(0f, 1f)

    val minutosCronometro = segundosSessao / 60
    val segundosCronometro = segundosSessao % 60

    // Funcionamento do cronômetro
    LaunchedEffect(emLeitura) {

        while (emLeitura) {
            delay(1000)
            segundosSessao++
        }
    }

    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF241810)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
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

                // Missão diária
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
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Cronômetro
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF493323)
                    )
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),

                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "⏳ SESSÃO DE LEITURA",
                            color = Color(0xFFD6A84B),
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "%02d:%02d".format(
                                minutosCronometro,
                                segundosCronometro
                            ),
                            color = Color.White,
                            style = MaterialTheme.typography.displayMedium
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Iniciar ou pausar
                        Button(
                            onClick = {
                                emLeitura = !emLeitura
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFD6A84B),
                                contentColor = Color(0xFF241810)
                            )
                        ) {

                            Text(
                                text = if (emLeitura) {
                                    "Pausar leitura"
                                } else {
                                    "Iniciar leitura"
                                }
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Finalizar sessão e receber XP
                        Button(
                            onClick = {

                                val tempoTotal =
                                    segundosSessao + segundosRestantes

                                val xpGanho = tempoTotal / 60

                                xpAtual += xpGanho
                                minutosLidos += xpGanho

                                segundosRestantes = tempoTotal % 60

                                segundosSessao = 0
                                emLeitura = false
                            },
                            enabled = segundosSessao > 0,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF79502E),
                                contentColor = Color.White
                            )
                        ) {

                            Text("Finalizar sessão")
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "XP acumulado nesta sessão: ${
                                (segundosSessao + segundosRestantes) / 60
                            }",
                            color = Color(0xFFE8D5B5)
                        )
                    }
                }
            }
        }
    }
}