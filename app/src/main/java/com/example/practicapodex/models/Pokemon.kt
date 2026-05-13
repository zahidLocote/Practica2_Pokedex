package com.example.practicapodex.models

data class Pokemon(
    val id: Int,
    val nombre: String,
    val tipo1: String,
    val tipo2: String,
    val hp: Int,
    val ataque: Int,
    val defensa: Int,
    val ataqueEspecial: Int,
    val defensaEspecial: Int,
    val velocidad: Int,
    val generacion: Int,
    val legendario: Boolean
)