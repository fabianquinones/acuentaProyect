package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import com.acuenta.fidelizacion.AcuentaApplication
import com.acuenta.fidelizacion.ui.theme.White
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import androidx.compose.foundation.clickable


@Composable
fun ProfileScreen(
    onOpenUpcoming: () -> Unit,
    onOpenHistory: () -> Unit
) {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val vm: ProfileViewModel = viewModel(
        factory = ProfileViewModelFactory(
            app.appContainer.authRepository,
            app.appContainer.paymentsRepository,
            app.appContainer.progressRepository
        )
    )
    val user = vm.user

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Person, contentDescription = null, tint = RedAcuenta, modifier = Modifier.size(48.dp))
            Spacer(Modifier.width(8.dp))
            Column {
                Text(user?.name ?: "Esteban Pérez", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(user?.phone ?: "+56 9 1234 5678", fontSize = 14.sp)
                Text(user?.email ?: "esteban@email.com", fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Próximas cuotas", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Ver detalle", color = RedAcuenta, modifier = Modifier
                    .padding(4.dp)
                    .clickable { onOpenUpcoming() })
            }
        }
        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Historial de compras", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Ver detalle", color = RedAcuenta, modifier = Modifier
                    .padding(4.dp)
                    .clickable { onOpenHistory() })
            }
        }
    }
}

@Composable
fun UpcomingPaymentsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val vm: ProfileViewModel = viewModel(
        factory = ProfileViewModelFactory(
            app.appContainer.authRepository,
            app.appContainer.paymentsRepository,
            app.appContainer.progressRepository
        )
    )

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
                Text("Próximas cuotas", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(White)
                .padding(16.dp)
        ) {
            LazyColumn {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Fecha compra", fontWeight = FontWeight.Bold)
                        Text("Monto cuota", fontWeight = FontWeight.Bold)
                        Text("Fecha de pago", fontWeight = FontWeight.Bold)
                        Text("Estado", fontWeight = FontWeight.Bold)
                    }
                }
                items(vm.upcomingPayments) { p ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(p.datePurchase, fontSize = 12.sp)
                        Text(p.amount, fontSize = 12.sp)
                        Text(p.dateDue, fontSize = 12.sp)
                        Text(p.status, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun PurchaseHistoryScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val vm: ProfileViewModel = viewModel(
        factory = ProfileViewModelFactory(
            app.appContainer.authRepository,
            app.appContainer.paymentsRepository,
            app.appContainer.progressRepository
        )
    )

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
                Text("Historial de compras", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(White)
                .padding(16.dp)
        ) {
            LazyColumn {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Cant.", fontWeight = FontWeight.Bold)
                        Text("Cod.", fontWeight = FontWeight.Bold)
                        Text("Producto", fontWeight = FontWeight.Bold)
                        Text("Precio", fontWeight = FontWeight.Bold)
                    }
                }
                items(vm.purchaseHistory) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item.quantity.toString(), fontSize = 12.sp)
                        Text(item.code, fontSize = 12.sp)
                        Text(item.product, fontSize = 12.sp)
                        Text(item.price, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
