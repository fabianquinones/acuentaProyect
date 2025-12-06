package com.acuenta.fidelizacion.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import com.acuenta.fidelizacion.ui.theme.White
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.acuenta.fidelizacion.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000)
        onFinished()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RedAcuenta),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.logo_acuenta),
                contentDescription = "Acuenta",
                modifier = Modifier
                    .fillMaxWidth(0.6f)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        Text(
            text = "Impulsado por DuocUC",
            color = White,
            fontSize = 14.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            fontWeight = FontWeight.Medium
        )
    }
}
