package com.acuenta.fidelizacion.ui.navigation

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController
import com.acuenta.fidelizacion.ui.screens.*

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AcuentaNavGraph(
    navController: NavHostController = rememberAnimatedNavController()
) {
    AnimatedNavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(
            Screen.Login.route,
            enterTransition = { slideInVertically(animationSpec = tween(400)) { it } },
            exitTransition = { slideOutVertically(animationSpec = tween(400)) { -it } }
        ) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(
            Screen.Register.route,
            enterTransition = { slideInVertically(animationSpec = tween(400)) { it } },
            exitTransition = { slideOutVertically(animationSpec = tween(400)) { it } }
        ) {
            RegisterScreen(
                onRegistered = {
                    navController.navigate(Screen.Splash.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinish = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeRoot(
                onOpenQuiz = { level ->
                    navController.navigate(Screen.Quiz.create(level))
                },
                onOpenUpcomingPayments = {
                    navController.navigate(Screen.UpcomingPayments.route)
                },
                onOpenPurchaseHistory = {
                    navController.navigate(Screen.PurchaseHistory.route)
                }
            )
        }

        composable(Screen.Quiz.route) { backStack ->
            val level = backStack.arguments?.getString("level")?.toIntOrNull() ?: 3
            QuizScreen(
                level = level,
                onQuizCompleted = {
                    navController.navigate(Screen.QuizCompleted.route) {
                        // dejamos Home en el back stack
                        popUpTo(Screen.Home.route) { inclusive = false }
                    }
                }
            )
        }

        composable(Screen.QuizCompleted.route) {
            QuizCompletedScreen(
                onContinue = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                    }
                }
            )
        }

        composable(Screen.UpcomingPayments.route) {
            UpcomingPaymentsScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.PurchaseHistory.route) {
            PurchaseHistoryScreen(onBack = { navController.popBackStack() })
        }
    }
}
