package com.example.appventa.views


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.appventa.model.AppState
import com.example.appventa.model.Producto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaProductoView(
    navController: NavHostController,
    appState: AppState,
    onAgregarAlCarrito: (Producto) -> Unit
) {

    // 🔹 lista compartida desde AppState
    val productos = appState.librosApi

    // 🔹 cargar desde API una sola vez
    LaunchedEffect(Unit) {
        if (productos.isEmpty()) {
            appState.cargarLibrosDesdeApi()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Libros disponibles") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            when {
                productos.isEmpty() -> {
                    Text("Cargando libros...")
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(productos) { producto ->
                            Card(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp)
                                ) {

                                    Text(
                                        producto.nombre,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Text("Precio: $${producto.precio}")
                                    Text("Stock: ${producto.stock}")

                                    Spacer(Modifier.height(8.dp))

                                    Button(
                                        onClick = {
                                            onAgregarAlCarrito(producto)
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Agregar al carrito")
                                    }

                                    Button(
                                        onClick = {
                                            navController.navigate("cliente")
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Volver al menu")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}