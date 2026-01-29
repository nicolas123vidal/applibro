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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestionCatalogoView(
    navController: NavHostController,
    appState: AppState
) {

    // 🔹 lista compartida
    val productos = appState.librosApi

    // 🔹 cargar libros una sola vez
    LaunchedEffect(Unit) {
        if (productos.isEmpty()) {
            appState.cargarLibrosDesdeApi()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Gestionar Catalogo") }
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
                Text("Cargando catalogo...")
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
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
                                    producto.nombre,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text("Precio: ${producto.precio}")
                                Text("Stock: ${producto.stock}")

                                Spacer(Modifier.height(8.dp))

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {

                                    Button(
                                        onClick = {
                                            appState.productoEditando = producto
                                            navController.navigate("editar_producto")
                                        }
                                    ) {
                                        Text("Editar")
                                    }

                                    Button(
                                        onClick = {
                                            productos.remove(producto)
                                        },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.error
                                        )
                                    ) {
                                        Text("Eliminar")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    navController.navigate("admin")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver al menu admin")
            }
        }
    }
}
