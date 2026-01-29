package com.example.appventa.views

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.appventa.model.AppState



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilView(navController: NavHostController, appState: AppState) {

    val context = LocalContext.current

    // 📌 Preferencias
    val prefsSesion = context.getSharedPreferences("sesion", Context.MODE_PRIVATE)
    val prefsFoto = context.getSharedPreferences("perfil", Context.MODE_PRIVATE)

    // 👤 Usuario en memoria
    var usuario by remember { mutableStateOf(appState.usuarioActual) }

    // 🔄 Recuperar usuario si la app se cerró
    LaunchedEffect(Unit) {
        if (usuario == null) {
            val emailGuardado = prefsSesion.getString("email_usuario", null)
            if (emailGuardado != null) {
                val user = appState.obtenerUsuarioPorEmail(emailGuardado)
                if (user != null) {
                    appState.usuarioActual = user
                    usuario = user
                }
            }
        }
    }

    // 🖼️ Imagen de perfil guardada
    var imagenPerfil by remember(usuario) {
        mutableStateOf(
            usuario?.email?.let { email ->
                prefsFoto.getString("foto_$email", null)?.let { Uri.parse(it) }
            }
        )
    }

    // 📷 Selector de imagen con permiso persistente
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null && usuario != null) {

            // 🔐 Permiso permanente
            context.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )

            imagenPerfil = uri

            // 💾 Guardar URI
            prefsFoto.edit()
                .putString("foto_${usuario!!.email}", uri.toString())
                .apply()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Mi Perfil") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // 🟢 FOTO DE PERFIL
            if (imagenPerfil != null) {
                AsyncImage(
                    model = imagenPerfil,
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .clickable { launcher.launch(arrayOf("image/*")) },
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "Foto por defecto",
                    modifier = Modifier
                        .size(120.dp)
                        .clickable { launcher.launch(arrayOf("image/*")) }
                )
            }

            // 🧑 DATOS USUARIO
            Text("Nombre:", style = MaterialTheme.typography.titleMedium)
            Text(
                text = usuario?.nombre ?: "Sin nombre",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(Modifier.height(8.dp))

            Text("Email:", style = MaterialTheme.typography.titleMedium)
            Text(
                text = usuario?.email ?: "Sin usuario",
                style = MaterialTheme.typography.bodyLarge
            )

            Button(
                onClick = { navController.navigate("cliente") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Volver al menú")
            }
        }
    }
}

