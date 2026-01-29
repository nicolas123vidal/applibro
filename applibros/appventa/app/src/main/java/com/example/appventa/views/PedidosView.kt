package com.example.appventa.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.appventa.model.AppState
import com.example.appventa.model.Producto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidosView(navController: NavHostController, appState: AppState) {

    val email = appState.usuarioActual?.email
    val pedidos: List<Producto> = appState.obtenerHistorial()  // obtiene todos los productos agregados

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Pedidos") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            if (pedidos.isEmpty()) {
                Text("No tienes pedidos realizados")
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(pedidos) { producto ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {
                            Text("Nombre: ${producto.nombre}")
                            Text("Precio: \$${producto.precio}")
                        }
                        Button(
                            onClick = { appState.eliminarDelHistorial(producto) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("cliente") },  // volver al menú
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver al menú")
            }

        }
    }
}