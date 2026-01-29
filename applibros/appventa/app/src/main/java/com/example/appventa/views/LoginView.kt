package com.example.appventa.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.appventa.model.AppState
import android.content.Context
import androidx.compose.runtime.LaunchedEffect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginView(appState: AppState, navController: NavHostController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    val context = navController.context
    val prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)

    LaunchedEffect(Unit) {
        val emailGuardado = prefs.getString("email_usuario", null)

        if (emailGuardado != null) {
            appState.cargarUsuarioPorEmail(emailGuardado) { usuario ->
                if (usuario != null) {
                    if (usuario.rol == "ADMIN") {
                        navController.navigate("admin") {
                            popUpTo("login") { inclusive = true }
                        }
                    } else {
                        navController.navigate("cliente") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            }
        }
    }
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Login") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Usuario")},
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp)) //Para dibujar espacios entre un control y otro
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña")},
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            //verifico si hay error
            if (error.isNotEmpty()){
                Text(error, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
            }
            Button(
                onClick = {
                    if (email.isBlank() || password.isBlank()) {
                        error = "no deje campos vacios"

                    } else if (appState.login(email, password)) {  // login correcto
                        error = ""

                        val context = navController.context
                        val prefs = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)
                        prefs.edit()
                            .putString("email_usuario", email)
                            .apply()

                        if (email == "admin" && password == "123456789") {
                            navController.navigate("admin") {
                                popUpTo("login") { inclusive = true }
                            }
                        } else {
                            navController.navigate("cliente") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    } else {  // login INCORRECTO
                        error = "Usuario y/o Contraseña Incorrectos"

                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ingresar")
            }
            TextButton(
                onClick = {
                    navController.navigate("registro")
                }
            ) {
                Text(
                    text = "desea crear una cuenta?",
                    style = MaterialTheme.typography.bodySmall
                )
            }

        }

    }
}