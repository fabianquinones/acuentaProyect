package com.acuenta.fidelizacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.acuenta.fidelizacion.ui.navigation.AcuentaNavGraph
import com.acuenta.fidelizacion.ui.theme.AcuentaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AcuentaTheme {
                AcuentaNavGraph()
            }
        }
    }
}
