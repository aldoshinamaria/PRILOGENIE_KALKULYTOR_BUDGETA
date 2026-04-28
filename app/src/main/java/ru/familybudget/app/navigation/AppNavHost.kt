package ru.familybudget.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ru.familybudget.app.additional_expenses.AdditionalExpensesScreen
import ru.familybudget.app.auth.LoginScreen
import ru.familybudget.app.auth.RegisterScreen
import ru.familybudget.app.auth.SplashScreen
import ru.familybudget.app.dashboard.DashboardScreen
import ru.familybudget.app.family.CreateFamilyScreen
import ru.familybudget.app.family.FamilyChoiceScreen
import ru.familybudget.app.family.JoinFamilyScreen
import ru.familybudget.app.incomes.IncomeScreen
import ru.familybudget.app.required_payments.RequiredPaymentsScreen
import ru.familybudget.app.settings.SettingsScreen
import ru.familybudget.app.summary.SummaryScreen
import ru.familybudget.app.ui.theme.AppColors
import ru.familybudget.app.viewmodel.budgetViewModel

private data class TabDestination(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

private val tabDestinations =
    listOf(
        TabDestination(AppRoutes.Dashboard, "Главная", Icons.Outlined.Home),
        TabDestination(AppRoutes.Income, "Доходы", Icons.Outlined.AccountBalanceWallet),
        TabDestination(AppRoutes.RequiredPayments, "Платежи", Icons.Outlined.ReceiptLong),
        TabDestination(AppRoutes.AdditionalExpenses, "Доп.", Icons.Outlined.Category),
        TabDestination(AppRoutes.Settings, "Профиль", Icons.Outlined.Settings),
    )

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val budgetVm = budgetViewModel()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute != null && currentRoute in MainTabRoutes

    Scaffold(
        containerColor = AppColors.Background,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    tonalElevation = 0.dp,
                    containerColor = AppColors.Surface.copy(alpha = 0.94f),
                ) {
                    tabDestinations.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = { navigateToMainTab(navController, tab.route) },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) },
                            colors =
                                NavigationBarItemDefaults.colors(
                                    selectedIndicatorColor = AppColors.Accent.copy(alpha = 0.15f),
                                    selectedIconColor = AppColors.Primary,
                                    selectedTextColor = AppColors.Primary,
                                    indicatorColor = AppColors.Accent.copy(alpha = 0.15f),
                                ),
                            alwaysShowLabel = false,
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.Splash,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(AppRoutes.Splash) {
                SplashScreen(
                    onFinished = {
                        navController.navigate(AppRoutes.Login) {
                            popUpTo(AppRoutes.Splash) { inclusive = true }
                        }
                    },
                )
            }
            composable(AppRoutes.Login) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(AppRoutes.FamilyChoice) {
                            popUpTo(AppRoutes.Login) { inclusive = false }
                        }
                    },
                    onNavigateToRegister = { navController.navigate(AppRoutes.Register) },
                )
            }
            composable(AppRoutes.Register) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(AppRoutes.FamilyChoice) {
                            popUpTo(AppRoutes.Register) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.navigate(AppRoutes.Login) },
                )
            }
            composable(AppRoutes.FamilyChoice) {
                FamilyChoiceScreen(
                    onCreateFamily = { navController.navigate(AppRoutes.CreateFamily) },
                    onJoinFamily = { navController.navigate(AppRoutes.JoinFamily) },
                )
            }
            composable(AppRoutes.CreateFamily) {
                CreateFamilyScreen(
                    onCompleted = {
                        navController.navigate(AppRoutes.Dashboard) {
                            popUpTo(AppRoutes.Login) { inclusive = true }
                        }
                    },
                )
            }
            composable(AppRoutes.JoinFamily) {
                JoinFamilyScreen(
                    onCompleted = {
                        navController.navigate(AppRoutes.Dashboard) {
                            popUpTo(AppRoutes.Login) { inclusive = true }
                        }
                    },
                )
            }
            composable(AppRoutes.Dashboard) {
                DashboardScreen(
                    viewModel = budgetVm,
                    onOpenIncome = { navigateToMainTab(navController, AppRoutes.Income) },
                    onOpenRequiredPayments = { navigateToMainTab(navController, AppRoutes.RequiredPayments) },
                    onOpenAdditional = { navigateToMainTab(navController, AppRoutes.AdditionalExpenses) },
                    onOpenSummary = { navController.navigate(AppRoutes.Summary) },
                )
            }
            composable(AppRoutes.Income) {
                IncomeScreen(viewModel = budgetVm)
            }
            composable(AppRoutes.RequiredPayments) {
                RequiredPaymentsScreen(viewModel = budgetVm)
            }
            composable(AppRoutes.AdditionalExpenses) {
                AdditionalExpensesScreen(viewModel = budgetVm)
            }
            composable(AppRoutes.Summary) {
                SummaryScreen(
                    viewModel = budgetVm,
                    onBack = { navController.popBackStack() },
                )
            }
            composable(AppRoutes.Settings) {
                SettingsScreen()
            }
        }
    }
}

private fun navigateToMainTab(
    navController: NavHostController,
    route: String,
) {
    navController.navigate(route) {
        popUpTo(AppRoutes.Dashboard) {
            saveState = true
            inclusive = false
        }
        launchSingleTop = true
        restoreState = true
    }
}
