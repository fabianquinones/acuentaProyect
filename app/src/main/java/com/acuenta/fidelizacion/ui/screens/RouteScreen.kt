package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import com.acuenta.fidelizacion.AcuentaApplication
import com.acuenta.fidelizacion.R
import com.acuenta.fidelizacion.ui.components.PrimaryButton
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import com.acuenta.fidelizacion.ui.theme.White

@Composable
fun RouteScreen(
    onStartLevel3: () -> Unit
) {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val vm: RouteViewModel = viewModel(
        factory = RouteViewModelFactory(app.appContainer.progressRepository)
    )
    val progressState = vm.progressState.collectAsState()
    val progress = progressState.value

    // elegimos qué mapa mostrar según si el nivel 3 está completo o no
    val mapRes = if (progress.level3Completed) {
        R.drawable.ruta_final
    } else {
        R.drawable.ruta_inicio
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RedAcuenta),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        Text("Ruta financiera", color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🔴 MAPA DE LA RUTA COMO IMAGEN
                Image(
                    painter = painterResource(id = mapRes),
                    contentDescription = "Mapa ruta financiera",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                )

                Spacer(Modifier.height(16.dp))

                // Texto de niveles (como apoyo)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Nivel 1 - Presupuesto ${if (progress.level1Completed) "✓" else ""}",
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Nivel 2 - Ahorro ${if (progress.level2Completed) "✓" else ""}",
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Nivel 3 - Métodos de pago ${if (progress.level3Completed) "✓" else ""}",
                        fontSize = 14.sp
                    )
                }

                Spacer(Modifier.height(20.dp))

                // Botón principal
                if (!progress.level3Completed) {
                    PrimaryButton(text = "Continuar", onClick = onStartLevel3)
                } else {
                    PrimaryButton(text = "Canjear por un premio") {
                        // aquí más adelante podrías abrir una pantalla de premios
                    }
                }
            }
        }
    }
}
