package com.acuenta.fidelizacion.data

import android.content.Context
import com.acuenta.fidelizacion.data.datastore.DataStoreManager
import com.acuenta.fidelizacion.data.repository.AuthRepository
import com.acuenta.fidelizacion.data.repository.ProgressRepository
import com.acuenta.fidelizacion.data.repository.QuizRepository
import com.acuenta.fidelizacion.data.repository.PaymentsRepository

class AppContainer(context: Context) {
    val dataStoreManager = DataStoreManager(context)
    val authRepository = AuthRepository(dataStoreManager)
    val progressRepository = ProgressRepository(dataStoreManager)
    val quizRepository = QuizRepository(context)
    val paymentsRepository = PaymentsRepository()
}
