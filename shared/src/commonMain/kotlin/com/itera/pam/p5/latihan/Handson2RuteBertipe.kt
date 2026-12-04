package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

// Tantangan Hands-on 2: versi rute BERTIPE.
// Rute tidak lagi ditulis sebagai teks, tetapi sebagai object/data class
// yang diberi anotasi @Serializable, sehingga tipe argumennya diperiksa
// compiler. Perlu plugin kotlinx-serialization (sudah aktif di build.gradle).
private data class Barang(val id: Int, val nama: String)

private val daftarBarang = listOf(
    Barang(1, "Buku Kotlin"),
    Barang(2, "Laptop"),
    Barang(3, "Headphone"),
)

@Serializable object RuteDaftarBarang
@Serializable data class RuteDetailBarang(val barangId: Int)

@Composable
fun Handson2RuteBertipeScreen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RuteDaftarBarang) {
        composable<RuteDaftarBarang> { DaftarBarang(navController) }
        composable<RuteDetailBarang> { entry ->
            val rute = entry.toRoute<RuteDetailBarang>()
            DetailBarang(navController, rute.barangId)
        }
    }
}

@Composable
private fun DaftarBarang(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Barang (rute bertipe)")
        daftarBarang.forEach { barang ->
            Button(onClick = { navController.navigate(RuteDetailBarang(barang.id)) }) {
                Text(barang.nama)
            }
        }
    }
}

@Composable
private fun DetailBarang(navController: NavHostController, barangId: Int) {
    val barang = daftarBarang.find { it.id == barangId }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Barang")
        Text("ID: $barangId")
        Text("Nama: ${barang?.nama ?: "(tidak ditemukan)"}")
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}