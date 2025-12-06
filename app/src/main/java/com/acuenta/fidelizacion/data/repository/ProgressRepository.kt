package com.acuenta.fidelizacion.data.repository

import com.acuenta.fidelizacion.data.datastore.DataStoreManager
import com.acuenta.fidelizacion.data.model.RouteProgress
import com.acuenta.fidelizacion.data.model.Stamp
import kotlinx.coroutines.flow.Flow

class ProgressRepository(private val dataStore: DataStoreManager) {

    val progressFlow: Flow<RouteProgress> = dataStore.routeProgressFlow

    suspend fun markLevelCompleted(level: Int) {
        val current = dataStore.getRouteOnce()
        val updated = when (level) {
            1 -> current.copy(level1Completed = true)
            2 -> current.copy(level2Completed = true)
            3 -> current.copy(level3Completed = true)
            else -> current
        }
        dataStore.saveRouteProgress(updated)
    }

    fun getStamps(progress: RouteProgress): List<Stamp> =
        listOf(
            Stamp(1, "Presupuesto", "Nivel 1 completado", progress.level1Completed),
            Stamp(2, "Ahorro", "Nivel 2 completado", progress.level2Completed),
            Stamp(3, "Métodos de pago", "Nivel 3 completado", progress.level3Completed)
        )
}
