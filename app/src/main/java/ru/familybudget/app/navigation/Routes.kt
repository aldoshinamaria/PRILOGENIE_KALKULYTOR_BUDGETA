package ru.familybudget.app.navigation

object AppRoutes {
    const val Splash = "splash"
    const val Login = "login"
    const val Register = "register"
    const val FamilyChoice = "family_choice"
    const val CreateFamily = "create_family"
    const val JoinFamily = "join_family"
    const val Dashboard = "dashboard"
    const val Income = "income"
    const val RequiredPayments = "required_payments"
    const val AdditionalExpenses = "additional_expenses"
    const val Summary = "summary"
    const val Settings = "settings"
}

val MainTabRoutes =
    setOf(
        AppRoutes.Dashboard,
        AppRoutes.Income,
        AppRoutes.RequiredPayments,
        AppRoutes.AdditionalExpenses,
        AppRoutes.Settings,
    )
