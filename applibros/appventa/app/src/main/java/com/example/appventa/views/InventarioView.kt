package com.example.appventa.views

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.appventa.model.AppState
import com.example.appventa.model.Producto
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventarioView(navController: NavHostController, appState: AppState) {

    val productos = appState.productos

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Inventario") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            if (productos.isEmpty()) {
                Text("No hay productos en el inventario")
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(productos) { producto ->
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(
                                    text = "Nombre: ${producto.nombre}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text("Stock: ${producto.stock}")
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    navController.navigate("admin") {
                        popUpTo("inventario") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver al menu admin")
            }
        }
    }}
