package ru.familybudget.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ru.familybudget.app.navigation.AppNavHost
import ru.familybudget.app.ui.theme.FamilyBudgetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FamilyBudgetTheme {
                AppNavHost()
            }
        }
    }
}
