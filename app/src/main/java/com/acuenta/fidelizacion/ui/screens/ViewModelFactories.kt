package com.acuenta.fidelizacion.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.acuenta.fidelizacion.data.repository.AuthRepository
import com.acuenta.fidelizacion.data.repository.ProgressRepository
import com.acuenta.fidelizacion.data.repository.QuizRepository
import com.acuenta.fidelizacion.data.repository.PaymentsRepository

class LoginViewModelFactory(
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(authRepository) as T
    }
}

class RegisterViewModelFactory(
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return RegisterViewModel(authRepository) as T
    }
}

class RouteViewModelFactory(
    private val progressRepository: ProgressRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return RouteViewModel(progressRepository) as T
    }
}

class QuizViewModelFactory(
    private val quizRepository: QuizRepository,
    private val progressRepository: ProgressRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return QuizViewModel(quizRepository, progressRepository) as T
    }
}

class ProfileViewModelFactory(
    private val authRepository: AuthRepository,
    private val paymentsRepository: PaymentsRepository,
    private val progressRepository: ProgressRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ProfileViewModel(authRepository, paymentsRepository, progressRepository) as T
    }
}
