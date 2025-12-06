package com.acuenta.fidelizacion.data.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val name: String,
    val phone: String,
    val email: String,
    val password: String
)
