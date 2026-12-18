package com.jose.tvcontrole

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Etapa 1: conexão simulada. Na etapa 2 isso vira a conexão real com a TV.
object TvConnection {
    var ligada by mutableStateOf(false)
    var volume by mutableIntStateOf(20)
    var entrada by mutableIntStateOf(1)
    var status by mutableStateOf("Pronto")

    fun enviar(tecla: String) {
        if (tecla == "POWER") {
            ligada = !ligada
            status = if (ligada) "TV ligada" else "TV desligada"
            return
        }
        if (!ligada) {
            status = "Ligue a TV primeiro"
            return
        }
        when (tecla) {
            "VOLUME_UP" -> volume = minOf(volume + 1, 100)
            "VOLUME_DOWN" -> volume = maxOf(volume - 1, 0)
            "TV_INPUT" -> entrada = entrada % 3 + 1
        }
        status = "Enviado: $tecla"
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { ControleScreen() }
        }
    }
}

@Composable
fun ControleScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("TCL sala", fontSize = 18.sp)
            Text(if (TvConnection.ligada) "Ligada" else "Desligada")
        }
        Text(TvConnection.status, fontSize = 13.sp)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BotaoGrande("Ligar / desligar", Modifier.weight(1f)) { TvConnection.enviar("POWER") }
            BotaoGrande("Trocar HDMI", Modifier.weight(1f)) { TvConnection.enviar("TV_INPUT") }
        }

        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Volume: ${TvConnection.volume}")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BotaoGrande("-", Modifier.weight(1f)) { TvConnection.enviar("VOLUME_DOWN") }
                BotaoGrande("+", Modifier.weight(1f)) { TvConnection.enviar("VOLUME_UP") }
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BotaoGrande("YouTube", Modifier.weight(1f)) { TvConnection.enviar("YOUTUBE") }
            BotaoGrande("Netflix", Modifier.weight(1f)) { TvConnection.enviar("NETFLIX") }
        }
    }
}

@Composable
fun BotaoGrande(texto: String, modifier: Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier.height(72.dp)) {
        Text(texto)
    }
}
