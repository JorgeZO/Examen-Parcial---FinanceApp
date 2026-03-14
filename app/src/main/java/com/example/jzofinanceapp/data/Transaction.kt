package com.example.jzofinanceapp.data

import androidx.compose.ui.graphics.vector.ImageVector

data class Transaction(
    val nombre: String,
    val categoria: String,
    val monto: Double,
    val hora: String,
    val icono: ImageVector
)
