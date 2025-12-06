package com.acuenta.fidelizacion.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acuenta.fidelizacion.data.repository.AuthRepository
import com.acuenta.fidelizacion.data.model.User
import kotlinx.coroutines.launch
import java.util.UUID
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    var name by mutableStateOf("")
    var phone by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")
    var errorMessage by mutableStateOf<String?>(null)
    var isLoading by mutableStateOf(false)

    fun onRegisterClick(onSuccess: () -> Unit) {
        if (password != confirmPassword) {
            errorMessage = "Las contraseñas no coinciden"
            return
        }
        viewModelScope.launch {
            isLoading = true
            val user = User(
                id = UUID.randomUUID().toString(),
                name = name,
                phone = phone,
                email = email,
                password = password
            )
            val result = authRepository.registerUser(user)
            isLoading = false
            result.onSuccess { onSuccess() }
                .onFailure { errorMessage = it.message }
        }
    }
}
