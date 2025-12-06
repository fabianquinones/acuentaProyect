package com.acuenta.fidelizacion.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Quiz : Screen("quiz/{level}") {
        fun create(level: Int) = "quiz/$level"
    }
    object QuizCompleted : Screen("quiz_completed")
    object UpcomingPayments : Screen("upcoming_payments")
    object PurchaseHistory : Screen("purchase_history")
}

enum class BottomTab(val tabRoute: String, val label: String, val icon: ImageVector) {
    Home("tab_home", "Home", Icons.Default.Home),
    Route("tab_route", "Mi Ruta", Icons.Default.Map),
    Stamps("tab_stamps", "Mis Estampas", Icons.Default.Star),
    Profile("tab_profile", "Perfil", Icons.Default.Person)
}
