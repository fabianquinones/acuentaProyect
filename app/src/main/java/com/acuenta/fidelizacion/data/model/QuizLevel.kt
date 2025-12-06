package com.acuenta.fidelizacion.data.model

import kotlinx.serialization.Serializable

@Serializable
data class QuizLevel(
    val level: Int,
    val title: String,
    val questions: List<QuizQuestion>
)
