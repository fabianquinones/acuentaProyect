package com.acuenta.fidelizacion.data.repository

import android.content.Context
import com.acuenta.fidelizacion.R
import com.acuenta.fidelizacion.data.model.QuizLevel
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

class QuizRepository(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }

    fun getLevel(level: Int): QuizLevel {
        val resId = when (level) {
            1 -> R.raw.quiz_level1
            2 -> R.raw.quiz_level2
            3 -> R.raw.quiz_level3
            else -> R.raw.quiz_level3
        }
        val input = context.resources.openRawResource(resId)
        val text = input.bufferedReader().use { it.readText() }
        return json.decodeFromString(text)
    }
}
