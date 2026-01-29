package com.example.appventa


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.appventa.data.AppDatabase
import com.example.appventa.model.AppState
import com.example.appventa.views.AdminView
import com.example.appventa.views.ClienteView
import com.example.appventa.views.EdicionView
import com.example.appventa.views.GestionCatalogoView
import com.example.appventa.views.InventarioView
import com.example.appventa.views.ListaProductoView

import com.example.appventa.views.LoginView
import com.example.appventa.views.PedidosView
import com.example.appventa.views.RegistroView
import com.example.appventa.views.PerfilView
import android.content.Context


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.getDatabase(this)
        val appState = AppState(db)

        val prefs = getSharedPreferences("sesion", Context.MODE_PRIVATE)
        val emailGuardado = prefs.getString("email_usuario", null)

        val startDestino = if (emailGuardado == null) {
            "login"
        } else if (emailGuardado == "admin") {
            "admin"
        } else {
            "cliente"
        }

        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = startDestino
            ) {
                composable("login") { LoginView(appState, navController) }
                composable("registro") { RegistroView(navController, appState) }
                composable("cliente") { ClienteView(navController) }
                composable("admin") { AdminView(navController) }

                composable("lista_productos") {
                    ListaProductoView(
                        navController = navController,
                        appState = appState,
                        onAgregarAlCarrito = { producto ->
                            appState.agregarAlCarrito(producto)
                        }
                    )
                }

                composable("pedidos") {
                    PedidosView(navController, appState)
                }

                composable("gestionar_catalogo") {
                    GestionCatalogoView(navController, appState)
                }

                composable("editar_producto") {
                    EdicionView(navController, appState)
                }

                composable("inventario") {
                    InventarioView(navController, appState)
                }

                composable("perfil") {
                    PerfilView(navController, appState)
                }
            }
        }
    }
}

