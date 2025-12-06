package com.acuenta.fidelizacion.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AppPreferences(
    val onboardingShown: Boolean = false,
    val loggedUserId: String? = null
)
