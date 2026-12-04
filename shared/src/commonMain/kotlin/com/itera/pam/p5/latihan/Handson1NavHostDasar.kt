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

// Hands-on 1: NavHost & NavController dasar.
// Dua layar: "home" dan "detail". Dari Home pindah ke Detail lewat
// navigate(), dari Detail kembali lewat popBackStack().
@Composable
fun Handson1Screen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { LayarHome(navController) }
        composable("detail") { LayarDetailLatihan(navController) }
    }
}

@Composable
private fun LayarHome(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")
        Text("Contoh isi layar pertama.")
        Button(onClick = { navController.navigate("detail") }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun LayarDetailLatihan(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")
        Text("Di sini kita kembali ke Home lewat back stack.")
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}