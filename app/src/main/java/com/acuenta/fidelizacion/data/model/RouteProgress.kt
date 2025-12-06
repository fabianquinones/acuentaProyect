package com.acuenta.fidelizacion.data.model

import kotlinx.serialization.Serializable

@Serializable
data class RouteProgress(
    val level1Completed: Boolean = true,
    val level2Completed: Boolean = true,
    val level3Completed: Boolean = false
)
