package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.acuenta.fidelizacion.AcuentaApplication
import com.acuenta.fidelizacion.ui.components.BottomBar
import com.acuenta.fidelizacion.ui.navigation.BottomTab
import com.acuenta.fidelizacion.ui.theme.RedAcuenta
import com.acuenta.fidelizacion.ui.theme.White

@Composable
fun HomeRoot(
    onOpenQuiz: (Int) -> Unit,
    onOpenUpcomingPayments: () -> Unit,
    onOpenPurchaseHistory: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(BottomTab.Home) }

    Scaffold(
        bottomBar = {
            BottomBar(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (selectedTab) {
                BottomTab.Home -> HomeScreen(
                    onRouteClick = { selectedTab = BottomTab.Route },
                    onStampsClick = { selectedTab = BottomTab.Stamps },
                    onProfileClick = { selectedTab = BottomTab.Profile },
                    onPaymentsClick = onOpenUpcomingPayments
                )
                BottomTab.Route -> RouteScreen(onStartLevel3 = { onOpenQuiz(3) })
                BottomTab.Stamps -> StampsScreen()
                BottomTab.Profile -> ProfileScreen(
                    onOpenUpcoming = onOpenUpcomingPayments,
                    onOpenHistory = onOpenPurchaseHistory
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    onRouteClick: () -> Unit,
    onStampsClick: () -> Unit,
    onPaymentsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val profileVm: ProfileViewModel = viewModel(
        factory = ProfileViewModelFactory(
            app.appContainer.authRepository,
            app.appContainer.paymentsRepository,
            app.appContainer.progressRepository
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Hola, ${profileVm.user?.name ?: "Esteban"}!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .height(8.dp)
                        .fillMaxWidth()
                        .background(RedAcuenta)
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                HomeBigButton("Mi Ruta", Icons.Default.Map, onRouteClick, Modifier.weight(1f))
                HomeBigButton("Mis Estampas", Icons.Default.Star, onStampsClick, Modifier.weight(1f))
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                HomeBigButton("Premios", Icons.Default.CardGiftcard, onStampsClick, Modifier.weight(1f))
                HomeBigButton("Mis Cuotas Venti", Icons.Default.CalendarMonth, onPaymentsClick, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun HomeBigButton(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = title, tint = RedAcuenta, modifier = Modifier.size(32.dp))
            Spacer(Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold)
        }
    }
}
