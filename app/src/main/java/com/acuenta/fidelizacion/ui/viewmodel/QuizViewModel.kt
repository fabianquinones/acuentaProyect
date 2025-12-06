package com.acuenta.fidelizacion.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acuenta.fidelizacion.data.model.QuizLevel
import com.acuenta.fidelizacion.data.model.QuizQuestion
import com.acuenta.fidelizacion.data.repository.ProgressRepository
import com.acuenta.fidelizacion.data.repository.QuizRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class QuizViewModel(
    private val quizRepository: QuizRepository,
    private val progressRepository: ProgressRepository
) : ViewModel() {

    var currentQuestionIndex by mutableStateOf(0)
    var currentQuestion by mutableStateOf<QuizQuestion?>(null)
    var selectedIndex by mutableStateOf<Int?>(null)
    var errorMessage by mutableStateOf<String?>(null)

    private lateinit var levelData: QuizLevel

    fun loadLevel(level: Int) {
        levelData = quizRepository.getLevel(level)
        currentQuestionIndex = 0
        currentQuestion = levelData.questions[currentQuestionIndex]
        selectedIndex = null
        errorMessage = null
    }

    fun onOptionSelected(index: Int) {
        selectedIndex = index
    }

    fun onNextQuestion(level: Int, onFinished: () -> Unit) {
        val question = currentQuestion ?: return
        if (selectedIndex == null) {
            errorMessage = "Selecciona una opción"
            return
        }
        if (selectedIndex != question.correctIndex) {
            // reinicia el nivel
            currentQuestionIndex = 0
            currentQuestion = levelData.questions[0]
            selectedIndex = null
            errorMessage = "Respuesta incorrecta, intenta nuevamente"
            return
        }
        if (currentQuestionIndex == levelData.questions.lastIndex) {
            viewModelScope.launch {
                progressRepository.markLevelCompleted(level)
                onFinished()
            }
        } else {
            currentQuestionIndex++
            currentQuestion = levelData.questions[currentQuestionIndex]
            selectedIndex = null
            errorMessage = null
        }
    }
}
