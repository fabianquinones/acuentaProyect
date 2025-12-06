package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.Image
import com.acuenta.fidelizacion.R
import com.acuenta.fidelizacion.ui.components.PrimaryButton
import com.acuenta.fidelizacion.ui.components.TextFieldRounded
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import androidx.compose.ui.platform.LocalContext

@Composable
fun RegisterScreen(
    onRegistered: () -> Unit
) {
    val context = LocalContext.current
    val app = context.applicationContext as com.acuenta.fidelizacion.AcuentaApplication
    val vm: RegisterViewModel = viewModel(
        factory = RegisterViewModelFactory(app.appContainer.authRepository)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RedAcuenta),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .heightIn(min = 460.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.logo_acuenta),
                    contentDescription = null,
                    modifier = Modifier
                        .height(80.dp)
                        .padding(top = 8.dp)
                )
                Spacer(Modifier.height(16.dp))
                Text("Registro", fontSize = 22.sp, fontWeight = FontWeight.Bold)

                Spacer(Modifier.height(16.dp))
                TextFieldRounded(
                    value = vm.name,
                    onValueChange = { vm.name = it },
                    placeholder = "Nombres y apellido",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                Spacer(Modifier.height(8.dp))
                TextFieldRounded(
                    value = vm.phone,
                    onValueChange = { vm.phone = it },
                    placeholder = "Número de teléfono",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                Spacer(Modifier.height(8.dp))
                TextFieldRounded(
                    value = vm.email,
                    onValueChange = { vm.email = it },
                    placeholder = "Email",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                Spacer(Modifier.height(8.dp))
                TextFieldRounded(
                    value = vm.password,
                    onValueChange = { vm.password = it },
                    placeholder = "Contraseña",
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                Spacer(Modifier.height(8.dp))
                TextFieldRounded(
                    value = vm.confirmPassword,
                    onValueChange = { vm.confirmPassword = it },
                    placeholder = "Repetir contraseña",
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
                )
                vm.errorMessage?.let {
                    Spacer(Modifier.height(8.dp))
                    Text(it, color = androidx.compose.ui.graphics.Color.Red, fontSize = 12.sp)
                }
                Spacer(Modifier.height(16.dp))
                PrimaryButton(text = "Enviar") {
                    vm.onRegisterClick(onRegistered)
                }
            }
        }
    }
}
