package com.acuenta.fidelizacion

import android.app.Application
import com.acuenta.fidelizacion.data.AppContainer

class AcuentaApplication : Application() {
    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}
