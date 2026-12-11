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
        text = "35 / 100 XP",
        color = Color(0xFFE8D5B5)
    )

    Spacer(modifier = Modifier.height(8.dp))

    LinearProgressIndicator(
        progress = { 0.35f },
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFD6A84B),
        trackColor = Color(0xFF241810)
    )
}

        }

        }
    }
}

}