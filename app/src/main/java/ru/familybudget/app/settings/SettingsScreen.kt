package ru.familybudget.app.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.familybudget.app.ui.components.PremiumCard
import ru.familybudget.app.ui.theme.AppColors

@Composable
fun SettingsScreen() {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Настройки",
            style = MaterialTheme.typography.headlineMedium,
            color = AppColors.OnBackground,
        )
        Text(
            text = "Здесь появятся аккаунт, Supabase и уведомления",
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )
        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Синхронизация", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Подключение к облаку и семейному доступу будет доступно в следующей версии.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.OnSurfaceMuted,
                )
            }
        }
        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Внешний вид", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Светлая тема активна по умолчанию.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.OnSurfaceMuted,
                )
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}
