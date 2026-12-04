package com.itera.pam.p5

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.latihan.*

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Column(Modifier.fillMaxSize().padding(16.dp)) {
            when (screen) {
                Screen.Menu -> {
                    Text("Hands-on P5 - Navigasi", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(16.dp))
                    Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                        Button(
                            onClick = { screen = s },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                        ) { Text(s.label) }
                    }
                }
                Screen.Latihan1 -> Handson1Screen()
                Screen.Latihan2 -> Handson2Screen()
                Screen.Latihan3 -> Handson3Screen()
            }

            if (screen != Screen.Menu) {
                Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
            }
        }
    }
}

enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("Hands-on 1"),
    Latihan2("Hands-on 2"),
    Latihan3("Hands-on 3"),
}