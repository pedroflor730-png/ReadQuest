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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.readquest.data.UserPreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton

class MainActivity : ComponentActivity() {

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    setContent {
        ReadQuestApp()
    }
}

}
data class LevelProgress(
    val nivel: Int,
    val xpNoNivel: Int,
    val xpNecessario: Int
)

fun calcularNivel(xpTotal: Int): LevelProgress {

    var nivel = 1
    var xpRestante = xpTotal
    var requisito = 100

    while (xpRestante >= requisito) {

        xpRestante -= requisito
        nivel++

        requisito = requisito * 3 / 2
    }

    return LevelProgress(
        nivel = nivel,
        xpNoNivel = xpRestante,
        xpNecessario = requisito
    )
}

@Composable
fun ReadQuestApp() {

// Conexão com o armazenamento
val context = LocalContext.current

val preferencias = remember {
    UserPreferences(context.applicationContext)
}

val scope = rememberCoroutineScope()

// Recuperando dados salvos
val xpAtual by preferencias.xp.collectAsState(initial = 35)

val metaDiaria by preferencias.dailyGoal.collectAsState(initial = 60)

var mostrarDialogoMeta by remember {
    mutableStateOf(false)
}

var novaMetaTexto by remember {
    mutableStateOf(metaDiaria.toString())
  
  if (mostrarDialogoMeta) {

    AlertDialog(
        onDismissRequest = {
            mostrarDialogoMeta = false
        },
        title = {
            Text("Alterar meta diária")
        },
        text = {
            OutlinedTextField(
                value = novaMetaTexto,
                onValueChange = {
                    novaMetaTexto = it
                },
                label = {
                    Text("Minutos de leitura")
                },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val novaMeta = novaMetaTexto.toIntOrNull()

                    if (novaMeta != null && novaMeta > 0) {
                        scope.launch {
                            preferencias.saveDailyGoal(novaMeta)
                        }

                        mostrarDialogoMeta = false
                    }
                }
            ) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    mostrarDialogoMeta = false
                }
            ) {
                Text("Cancelar")
            }
        }
    )
  }
}

val minutosLidos by preferencias.dailyMinutes.collectAsState(
    initial = 0
)

// Dados do aventureiro
val progressoNivel = calcularNivel(xpAtual)

val xpNecessario = progressoNivel.xpNecessario

// Cronômetro
var segundosSessao by remember {
    mutableIntStateOf(0)
}

var segundosRestantes by remember {
    mutableIntStateOf(0)
}

var emLeitura by remember {
    mutableStateOf(false)
}

// Cálculos
val progressoXP =
    (progressoNivel.xpNoNivel / xpNecessario.toFloat())
        .coerceIn(0f, 1f)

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
                        text = "Nível ${progressoNivel.nivel}",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${progressoNivel.xpNoNivel} / $xpNecessario XP",
                        color = Color(0xFFE8D5B5)
                    )
                    Text(
                        text = "XP total: $xpAtual",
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

                    TextButton(
                            onClick = {
                            novaMetaTexto = metaDiaria.toString()
                            mostrarDialogoMeta = true
                    }
) {
    Text("Alterar meta")
}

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

                    // Finalizar sessão e salvar dados
                    Button(
                        onClick = {

                            val tempoTotal =
                                segundosSessao + segundosRestantes

                            val xpGanho = tempoTotal / 60

                            val novoXp = xpAtual + xpGanho

                            scope.launch {

                                preferencias.saveXp(novoXp)

                                preferencias.addDailyMinutes(xpGanho)
                            }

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