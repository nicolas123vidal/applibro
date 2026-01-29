package com.example.appventa.views

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteView(navController: NavHostController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Menu Cliente") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp) // espacio entre botones
        ) {

            Button(
                onClick = {
                    navController.navigate("lista_productos")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Gestionar Productos")
            }

            Button(
                onClick = {
                    navController.navigate("pedidos")  // ✅ navega a PedidosView
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text("Ver Pedidos")
            }
            Button(
                onClick = {
                    navController.navigate("perfil")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver perfil")
            }

            Button(
                onClick = {
                    val context = navController.context
                    val prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)

                    // 🔴 borrar sesion SOLO aqui
                    prefs.edit().remove("email_usuario").apply()

                    navController.navigate("login") {
                        popUpTo(0)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar sesión")
            }

        }
    }
}
