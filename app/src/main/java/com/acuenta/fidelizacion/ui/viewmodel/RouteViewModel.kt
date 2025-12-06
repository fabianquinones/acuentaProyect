package com.acuenta.fidelizacion.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acuenta.fidelizacion.data.model.RouteProgress
import com.acuenta.fidelizacion.data.repository.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class RouteViewModel(
    private val progressRepository: ProgressRepository
) : ViewModel() {

    val progressState = progressRepository.progressFlow.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        RouteProgress()
    )

    fun canRedeem(): Boolean {
        val p = progressState.value
        return p.level1Completed && p.level2Completed && p.level3Completed
    }
}
