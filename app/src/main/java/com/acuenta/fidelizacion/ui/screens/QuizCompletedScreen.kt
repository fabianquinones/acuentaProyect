package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acuenta.fidelizacion.R
import com.acuenta.fidelizacion.ui.components.PrimaryButton
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import com.acuenta.fidelizacion.ui.theme.White

@Composable
fun QuizCompletedScreen(
    onContinue: () -> Unit
) {
    // premios de demo, puedes cambiar textos
    val rewards = listOf(
        "Descuento en aceite",
        "Pack de fideos",
        "Puntos extra",
        "Sorpresa Acuenta"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = "¡Felicitaciones!",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = RedAcuenta
        )

        Spacer(Modifier.height(8.dp))
        Text(
            text = "Completaste tu nivel y ganaste una estampa.",
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        // 🧓 Don Esteban celebrando
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.don_esteban_celebrando),
                contentDescription = "Don Esteban celebrando",
                modifier = Modifier
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(24.dp))
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Premios disponibles",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(Modifier.height(8.dp))

        // 🔴 FILA HORIZONTAL DE PREMIOS
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(rewards) { reward ->
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFFFF7ED))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // mini icono tipo regalo (texto por ahora)
                        Text("🎁", fontSize = 24.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = reward,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        PrimaryButton(
            text = "Volver a mi ruta",
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            onContinue()
        }
    }
}
