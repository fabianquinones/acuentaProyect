package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acuenta.fidelizacion.R
import com.acuenta.fidelizacion.ui.components.PrimaryButton
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import com.acuenta.fidelizacion.ui.theme.White
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 3 })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RedAcuenta),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        Text("Onboarding", color = White, fontSize = 20.sp)

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .padding(16.dp)
        ) { page ->
            OnboardingPage(page = page)
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(8.dp)
        ) {
            repeat(3) { index ->
                val selected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(if (selected) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (selected) White else Color.LightGray)
                )
            }
        }

        PrimaryButton(
            text = if (pagerState.currentPage == 2) "¡Comencemos!" else "Siguiente",
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(0.7f)
        ) {
            if (pagerState.currentPage == 2) {
                onFinish()
            } else {
                scope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun OnboardingPage(page: Int) {
    // Elegimos título, texto e imagen según la página
    val (title, text, imageRes) = when (page) {
        0 -> Triple(
            "Bienvenido a tu ruta financiera",
            "Aprende, avanza y gana premios reales mientras compras en Acuenta.",
            R.drawable.don_esteban_saludando
        )
        1 -> Triple(
            "Paga en cuotas con débito",
            "Con Venti puedes pagar semanal, quincenal o mensual.",
            R.drawable.don_esteban_con_calendario
        )
        else -> Triple(
            "Gana estampas y canjea premios",
            "Completa retos y niveles para avanzar.",
            R.drawable.don_estaban_con_regalo
        )
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(32.dp))

        // 🔴 CÍRCULO BLANCO CON LA IMAGEN ADENTRO
        Box(
            modifier = Modifier
                .size(220.dp)
                .clip(CircleShape)
                .background(White),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Don Esteban",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp) // margen interno para que no quede pegado al borde
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(title, color = White, fontSize = 20.sp)
        Spacer(Modifier.height(12.dp))
        Text(
            text,
            color = White,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
    }
}
