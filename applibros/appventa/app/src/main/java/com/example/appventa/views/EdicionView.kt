package com.example.appventa.views

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.appventa.model.AppState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appventa.model.Producto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EdicionView(navController: NavHostController, appState: AppState) {

    // 🔹 aqui va esto
    val producto = appState.productoEditando

    if (producto == null) {
        Text("No hay producto seleccionado")
        return
    }

    // 🔹 desde aqui empieza la UI normal
    var nombre by remember { mutableStateOf(producto.nombre) }
    var precio by remember { mutableStateOf(producto.precio.toString()) }
    var stock by remember { mutableStateOf(producto.stock.toString()) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Editar Producto") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = stock,
                onValueChange = { stock = it },
                label = { Text("Stock") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {

                    val index = appState.librosApi.indexOfFirst {
                        it.id == producto.id
                    }

                    if (index != -1) {
                        appState.librosApi[index] = Producto(
                            id = producto.id,
                            nombre = nombre,
                            precio = precio.toIntOrNull() ?: producto.precio,
                            stock = stock.toIntOrNull() ?: producto.stock
                        )
                    }

                    appState.productoEditando = null
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar cambios")
            }
        }
    }
}