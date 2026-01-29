package com.example.appventa.model

import androidx.compose.runtime.mutableStateListOf
import com.example.appventa.data.AppDatabase
import com.example.appventa.data.RetrofitInstance
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AppState(private val db: AppDatabase) {
    val usuarios = mutableStateListOf<Usuario>()
    val productos = mutableStateListOf<Producto>()

    var usuarioActual: Usuario? = null

    var productoEditando: Producto? = null

    // Simula lo que hacía con notasPorUsuario
    val carritoPorUsuario = mutableMapOf<String, MutableList<Producto>>()
    val historialPorUsuario = mutableMapOf<String, MutableList<Producto>>()

    private val scope = CoroutineScope(Dispatchers.IO)
    val librosApi = mutableStateListOf<Producto>()
    // Cargar datos iniciales (igual a la profe)
    fun cargarDatos() {
        scope.launch {

            usuarios.clear()
            usuarios.addAll(db.usuarioDao().getAll())

            val dbProductos = db.productoDao().getAll()

            if (dbProductos.isEmpty()) {
                db.productoDao().insert(Producto(nombre="El Principito", precio=10000, stock=5))
                db.productoDao().insert(Producto(nombre="Cien Años de Soledad", precio=15000, stock=0))
                db.productoDao().insert(Producto(nombre="Don Quijote de la Mancha", precio=12000, stock=3))
                db.productoDao().insert(Producto(nombre="La Sombra del Viento", precio=9000, stock=2))
                db.productoDao().insert(Producto(nombre="1984", precio=11000, stock=0))
            }

            productos.clear()
            productos.addAll(db.productoDao().getAll())
        }
    }

    // ---------- USUARIOS ----------

    fun registrarUsuario(
        email: String,
        password: String,
        nombre: String,
        rol: String
    ): Boolean {

        if (usuarios.any { it.email == email }) return false

        val nuevo = Usuario(
            email = email,
            password = password,
            rol = rol,
            nombre = nombre
        )

        usuarios.add(nuevo)

        scope.launch {
            db.usuarioDao().insert(nuevo)
        }

        return true
    }


    fun login(email: String, password: String): Boolean {
        val user = usuarios.find { it.email == email && it.password == password }
        usuarioActual = user
        return user != null
    }

    fun logout() {
        usuarioActual = null
    }

    // ---------- PRODUCTOS (ADMIN CRUD) ----------

    fun agregarProducto(nombre: String, precio: Int, stock: Int) {
        val producto = Producto(nombre = nombre, precio = precio, stock = stock)

        scope.launch {
            db.productoDao().insert(producto)
            cargarDatos()
        }
    }

    fun eliminarProducto(producto: Producto) {
        scope.launch {
            db.productoDao().delete(producto)
            cargarDatos()
        }
    }
    fun seleccionarProductoParaEditar(producto: Producto) {
        productoEditando = producto
    }

    fun actualizarProducto(nombre: String, precio: Int, stock: Int) {
        val prod = productoEditando ?: return

        val actualizado = prod.copy(
            nombre = nombre,
            precio = precio,
            stock = stock
        )

        scope.launch {
            db.productoDao().update(actualizado)
            cargarDatos()
        }

        productoEditando = null
    }
    // ---------- CARRITO (CLIENTE) ----------

    fun agregarAlCarrito(producto: Producto) {
        val email = usuarioActual?.email ?: return
        historialPorUsuario.getOrPut(email) { mutableListOf() }.add(producto)
    }

    fun obtenerCarrito(): List<Producto> {
        val email = usuarioActual?.email ?: return emptyList()
        return carritoPorUsuario[email] ?: emptyList()
    }

    fun quitarDelCarrito(index: Int) {
        val email = usuarioActual?.email ?: return
        carritoPorUsuario[email]?.removeAt(index)
    }

    fun confirmarPedido() {
        val email = usuarioActual?.email ?: return
        val carrito = carritoPorUsuario[email] ?: return

        historialPorUsuario.getOrPut(email) { mutableListOf() }.addAll(carrito)
        carrito.clear()
    }

    fun obtenerHistorial(): List<Producto> {
        val email = usuarioActual?.email ?: return emptyList()
        return historialPorUsuario[email] ?: emptyList()
    }
    fun eliminarDelHistorial(producto: Producto) {
        val email = usuarioActual?.email ?: return
        historialPorUsuario[email]?.remove(producto)
    }
    fun actualizarProducto(producto: Producto) {
        scope.launch {
            db.productoDao().update(producto)
            cargarDatos()
        }
    }
    fun obtenerUsuarioPorEmail(email: String): Usuario? {
        return usuarios.find { it.email == email }
    }
    fun restaurarSesion(email: String, onSesionRestaurada: (Usuario?) -> Unit) {
        scope.launch {
            val user = db.usuarioDao().getAll().find { it.email == email }
            usuarioActual = user
            onSesionRestaurada(user)
        }
    }
    fun cargarUsuarioPorEmail(email: String, onResult: (Usuario?) -> Unit) {
        scope.launch {
            val user = db.usuarioDao().getAll().find { it.email == email }
            usuarioActual = user
            onResult(user)
        }
    }
    fun cargarUsuarioSesion(email: String, onLoaded: (Usuario?) -> Unit) {
        scope.launch {
            val usuario = db.usuarioDao().getAll().find { it.email == email }
            usuarioActual = usuario
            onLoaded(usuario)
        }
    }
    fun cargarLibrosDesdeApi() {
        scope.launch {
            try {
                val response = RetrofitInstance.api.buscarLibros("harry potter")

                librosApi.clear()
                librosApi.addAll(
                    response.docs.take(10).mapIndexed { index, libro ->
                        Producto(
                            id = index,
                            nombre = libro.title ?: "Libro sin título",
                            precio = (8000..15000).random(),
                            stock = 5
                        )
                    }
                )
            } catch (e: Exception) {
                // error silencioso
            }
        }
    }


}