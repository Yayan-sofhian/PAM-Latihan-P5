package com.itera.pam.p5

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.latihan.Handson1Screen
import com.itera.pam.p5.latihan.Handson2RuteBertipeScreen
import com.itera.pam.p5.latihan.Handson2Screen
import com.itera.pam.p5.latihan.Handson3Screen

// Menu luar sederhana (berbasis state, bukan NavHost) hanya untuk memilih
// latihan mana yang dibuka. Di DALAM tiap latihan kita memakai Navigation
// Compose sungguhan (NavHost + NavController) — itulah topik P5.
private enum class Layar(val label: String) {
    Menu("Menu"),
    Satu("Latihan 1 - NavHost Dasar"),
    Dua("Latihan 2 - Passing Data (rute string)"),
    DuaTipe("Latihan 2b - Tantangan Rute Bertipe"),
    Tiga("Latihan 3 - Bottom Navigation"),
}

@Composable
fun App() {
    MaterialTheme {
        var layar by remember { mutableStateOf(Layar.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            // Column ini TIDAK scroll, supaya layar latihan (mis. Scaffold di
            // Handson 3) masih mendapat tinggi yang terbatas. Kalau ditaruh di
            // dalam Column yang scroll, tinggi jadi tak terbatas dan Compose
            // melempar IllegalStateException.
            Column(modifier = Modifier.fillMaxSize()) {
                if (layar != Layar.Menu) {
                    Button(
                        onClick = { layar = Layar.Menu },
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("< Kembali ke Menu")
                    }
                }

                when (layar) {
                    Layar.Menu -> Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        Text("Latihan P5 - Navigasi Antar Layar")
                        Text("Hands-on 1-3 + tantangan rute bertipe")
                        Layar.entries
                            .filter { it != Layar.Menu }
                            .forEach { pilihan ->
                                Button(onClick = { layar = pilihan }) {
                                    Text(pilihan.label)
                                }
                            }
                    }

                    Layar.Satu -> Handson1Screen()
                    Layar.Dua -> Handson2Screen()
                    Layar.DuaTipe -> Handson2RuteBertipeScreen()
                    Layar.Tiga -> Handson3Screen()
                }
            }
        }
    }
}