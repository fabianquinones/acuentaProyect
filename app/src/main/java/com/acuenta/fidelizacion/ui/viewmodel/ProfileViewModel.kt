package com.acuenta.fidelizacion.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acuenta.fidelizacion.data.model.RouteProgress
import com.acuenta.fidelizacion.data.model.User
import com.acuenta.fidelizacion.data.repository.AuthRepository
import com.acuenta.fidelizacion.data.repository.PaymentsRepository
import com.acuenta.fidelizacion.data.repository.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class ProfileViewModel(
    private val authRepository: AuthRepository,
    private val paymentsRepository: PaymentsRepository,
    private val progressRepository: ProgressRepository
) : ViewModel() {

    var user by mutableStateOf<User?>(null)
        private set

    val upcomingPayments = paymentsRepository.getUpcomingPayments()
    val purchaseHistory = paymentsRepository.getPurchaseHistory()

    val progress = progressRepository.progressFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, RouteProgress())

    init {
        viewModelScope.launch {
            user = authRepository.getCurrentUser()
        }
    }
}
