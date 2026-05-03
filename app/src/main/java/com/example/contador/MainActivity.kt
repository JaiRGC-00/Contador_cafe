package com.example.contador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                ContadorScreen()
            }
        }
    }
}

@Composable
fun ContadorScreen() {
    var contador by remember { mutableStateOf(0) }

    ContadorUI(
        contador = contador,
        onIncrementar = { contador++ },
        onReiniciar = { contador = 0 }
    )
}

@Composable
fun ContadorUI(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Tazas de café: $contador",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(onClick = onIncrementar) {
                Text("Añadir taza ☕ (+1)")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(onClick = onReiniciar) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (contador > 10) {
            Text(
                text = "¡Demasiada cafeína estas demente parker!",
                color = Color.Red
            )
        }
    }
}