package ru.familybudget.app.additional_expenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.familybudget.app.core.MoneyFormat
import ru.familybudget.app.ui.components.PremiumCard
import ru.familybudget.app.ui.theme.AppColors
import ru.familybudget.app.viewmodel.BudgetViewModel

@Composable
fun AdditionalExpensesScreen(viewModel: BudgetViewModel) {
    val snap by viewModel.snapshot.collectAsStateWithLifecycle()

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Дополнительные расходы",
            style = MaterialTheme.typography.headlineMedium,
            color = AppColors.OnBackground,
        )
        Text(
            text = "Произвольные категории: продукты, отдых и другое",
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )
        Spacer(Modifier.height(4.dp))

        snap.additionalExpenses.forEach { line ->
            PremiumCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedTextField(
                        value = line.title,
                        onValueChange = { t ->
                            viewModel.replaceAdditional(
                                snap.additionalExpenses.map {
                                    if (it.id == line.id) it.copy(title = t) else it
                                },
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Категория") },
                        singleLine = true,
                    )
                    OutlinedTextField(
                        value = MoneyFormat.amountToEditString(line.amount),
                        onValueChange = { raw ->
                            val v = MoneyFormat.parseAmount(raw)
                            viewModel.replaceAdditional(
                                snap.additionalExpenses.map {
                                    if (it.id == line.id) it.copy(amount = v) else it
                                },
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Сумма, ₽") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    )
                }
            }
        }

        Button(
            onClick = { viewModel.addAdditionalExpense() },
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(50.dp),
            shape = RoundedCornerShape(14.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor = AppColors.Primary,
                    contentColor = AppColors.OnPrimary,
                ),
        ) {
            Text("Добавить категорию расходов")
        }

        Spacer(Modifier.height(24.dp))
    }
}
