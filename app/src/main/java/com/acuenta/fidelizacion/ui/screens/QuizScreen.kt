package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.acuenta.fidelizacion.AcuentaApplication
import com.acuenta.fidelizacion.R
import com.acuenta.fidelizacion.ui.components.PrimaryButton
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import com.acuenta.fidelizacion.ui.theme.White

@Composable
fun QuizScreen(
    level: Int,
    onQuizCompleted: () -> Unit
) {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val vm: QuizViewModel = viewModel(
        factory = QuizViewModelFactory(app.appContainer.quizRepository, app.appContainer.progressRepository)
    )

    LaunchedEffect(level) {
        vm.loadLevel(level)
    }

    val question = vm.currentQuestion ?: return
    val selected = vm.selectedIndex
    val error = vm.errorMessage

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(16.dp)
    ) {
        Text(
            "Pregunta ${vm.currentQuestionIndex + 1}/3",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(16.dp))

        // 🔴 DON ESTEBAN EN CÍRCULO BLANCO
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF3F4F6)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.don_esteban_dinero),
                    contentDescription = "Don Esteban explicando",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            question.question,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))

        question.options.forEachIndexed { index, option ->
            val isSelected = selected == index
            Button(
                onClick = { vm.onOptionSelected(index) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) RedAcuenta else Color(0xFFF97373),
                    contentColor = White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(option)
            }
        }

        error?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = Color.Red, fontSize = 12.sp)
        }

        Spacer(Modifier.height(16.dp))
        PrimaryButton(
            text = "Siguiente",
            onClick = { vm.onNextQuestion(level, onQuizCompleted) }
        )
    }
}
