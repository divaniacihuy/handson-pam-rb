package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.vibrate

// Hands-on 1: expect/actual Lanjutan — Getar Perangkat

@Composable
fun Handson1Screen() {
    var jumlahTekan by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")
        Button(onClick = {
            vibrate() // satu panggilan di commonMain, isinya beda per platform
            jumlahTekan++
        }) {
            Text("Getar!")
        }
        Text("Tombol ditekan: $jumlahTekan kali")
        Text(
            "Android dan iOS bergetar sungguhan. Desktop tidak punya motor getar, " +
                    "jadi actual-nya hanya mencetak log ke console. Sebagian emulator Android " +
                    "juga tidak mensimulasikan getar."
        )
    }
}