package ru.familybudget.app.family

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.familybudget.app.ui.components.PremiumCard
import ru.familybudget.app.ui.theme.AppColors

@Composable
fun CreateFamilyScreen(
    onCompleted: () -> Unit,
) {
    val name = remember { mutableStateOf("Наша семья") }
    val fakeCode = "K·7‑M‑9P‑2"

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
    ) {
        Text(
            text = "Новая семья",
            style = MaterialTheme.typography.headlineLarge,
            color = AppColors.OnBackground,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Название видно только вам и участникам",
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = name.value,
            onValueChange = { name.value = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Название семьи") },
            singleLine = true,
        )
        Spacer(Modifier.height(20.dp))
        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
            ) {
                Text(
                    text = "Пригласительный код",
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.OnSurfaceMuted,
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = fakeCode,
                    style = MaterialTheme.typography.displayLarge,
                    color = AppColors.Primary,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Поделитесь кодом — позже здесь будет настоящий код после Supabase.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.OnSurfaceMuted,
                )
            }
        }
        Spacer(Modifier.height(28.dp))
        Button(
            onClick = onCompleted,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(52.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor = AppColors.Primary,
                    contentColor = AppColors.OnPrimary,
                ),
        ) {
            Text("Перейти к бюджету")
        }
    }
}
