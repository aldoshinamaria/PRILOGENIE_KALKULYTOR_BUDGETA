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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.familybudget.app.ui.theme.AppColors

@Composable
fun JoinFamilyScreen(
    onCompleted: () -> Unit,
) {
    val code = remember { mutableStateOf("") }

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
    ) {
        Text(
            text = "Код приглашения",
            style = MaterialTheme.typography.headlineLarge,
            color = AppColors.OnBackground,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Введите код, который вам прислал владелец семьи",
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = code.value,
            onValueChange = { code.value = it.uppercase() },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Код приглашения") },
            singleLine = true,
            placeholder = { Text(text = "XXXX‑XXXX", textAlign = TextAlign.Center) },
        )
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
            Text("Вступить в семью")
        }
    }
}
