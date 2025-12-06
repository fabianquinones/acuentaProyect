package com.acuenta.fidelizacion.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Stamp(
    val id: Int,
    val name: String,
    val description: String,
    val isUnlocked: Boolean
)
