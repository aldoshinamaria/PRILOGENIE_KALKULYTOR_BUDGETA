package ru.familybudget.app.family

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.familybudget.app.ui.theme.AppColors

@Composable
fun FamilyChoiceScreen(
    onCreateFamily: () -> Unit,
    onJoinFamily: () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(24.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Семья",
            style = MaterialTheme.typography.headlineLarge,
            color = AppColors.OnBackground,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Создайте новую семью или вступите по приглашению",
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )
        Spacer(Modifier.height(32.dp))
        Button(
            onClick = onCreateFamily,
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
            Text("Создать семью")
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = onJoinFamily,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(52.dp),
            colors =
                ButtonDefaults.outlinedButtonColors(contentColor = AppColors.Primary),
        ) {
            Text("Присоединиться по коду")
        }
    }
}
