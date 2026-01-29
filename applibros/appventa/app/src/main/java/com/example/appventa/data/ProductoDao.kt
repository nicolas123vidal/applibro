package com.example.appventa.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.appventa.model.Producto

@Dao
interface ProductoDao {

    @Query("SELECT * FROM productos")
    suspend fun getAll(): List<Producto>

    @Insert
    suspend fun insert(producto: Producto)

    @Delete
    suspend fun delete(producto: Producto)

    @Update
    fun update(producto: Producto)   // ← ESTE FALTABA
}