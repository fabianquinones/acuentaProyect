package com.acuenta.fidelizacion.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import com.acuenta.fidelizacion.AcuentaApplication
import com.acuenta.fidelizacion.data.repository.ProgressRepository
import com.acuenta.fidelizacion.ui.theme.Gold
import com.acuenta.fidelizacion.ui.theme.White

@Composable
fun StampsScreen() {
    val context = LocalContext.current
    val app = context.applicationContext as AcuentaApplication
    val vm: RouteViewModel = viewModel(
        factory = RouteViewModelFactory(app.appContainer.progressRepository)
    )
    val progress = vm.progressState.collectAsState()
    val stamps = ProgressRepository(app.appContainer.dataStoreManager).getStamps(progress.value)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Mis Estampas", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(16.dp))
        stamps.forEach { stamp ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = null,
                    tint = if (stamp.isUnlocked) Gold else androidx.compose.ui.graphics.Color.LightGray,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(stamp.name, fontWeight = FontWeight.Bold)
                    Text(stamp.description, fontSize = 12.sp)
                }
            }
        }
    }
}
