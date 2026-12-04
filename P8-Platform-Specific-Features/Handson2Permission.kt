package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

// Hands-on 2: Permission Check (Platform-Aware)

@Composable
fun Handson2Screen() {
    // Disimpan di state supaya bisa dicek ulang setelah izin diubah lewat Pengaturan
    var diizinkan by remember { mutableStateOf(hasCameraPermission()) }
    var pesanSimulasi by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Hands-on 2: Permission Check")
        Text("Status izin kamera: ${if (diizinkan) "DIBERIKAN" else "BELUM DIBERIKAN"}")
        Text(
            if (diizinkan)
                "Kamera boleh dipakai. Di desktop dan iOS ini selalu true karena actual-nya hanya stub."
            else
                "Kamera belum boleh dipakai. Aplikasi tetap berjalan, fitur foto saja yang dinonaktifkan. " +
                        "Aktifkan lewat Pengaturan > Aplikasi > Izin, lalu tekan Cek ulang."
        )

        OutlinedButton(onClick = { diizinkan = hasCameraPermission() }) {
            Text("Cek ulang")
        }

        Button(onClick = {
            // Sengaja hanya simulasi, tidak memanggil ActivityResultContracts
            pesanSimulasi = if (diizinkan)
                "Izin sudah ada, tidak perlu meminta lagi."
            else
                "Di aplikasi asli, di sini dialog izin kamera akan muncul."
        }) {
            Text("Simulasikan Minta Izin")
        }
        pesanSimulasi?.let { Text(it) }
    }
}