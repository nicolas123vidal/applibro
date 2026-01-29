package com.example.appventa.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey val email: String,
    val password: String,
    val rol: String, // CLIENTE o ADMIN
    val nombre: String,
)