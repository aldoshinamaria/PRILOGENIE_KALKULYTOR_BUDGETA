package ru.familybudget.app.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlin.math.abs
import ru.familybudget.app.core.MoneyFormat
import ru.familybudget.app.model.BudgetSnapshot
import ru.familybudget.app.ui.components.PremiumCard
import ru.familybudget.app.ui.theme.AppColors
import ru.familybudget.app.viewmodel.BudgetViewModel

@Composable
fun DashboardScreen(
    viewModel: BudgetViewModel,
    onOpenIncome: () -> Unit,
    onOpenRequiredPayments: () -> Unit,
    onOpenAdditional: () -> Unit,
    onOpenSummary: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val snap by viewModel.snapshot.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            BalanceHero(snapshot = snap)
        }
        item {
            IncomeExpenseRow(snapshot = snap)
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onOpenIncome,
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
                    Text("Добавить доход")
                }
                OutlinedButton(
                    onClick = onOpenRequiredPayments,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Добавить платёж", color = AppColors.Primary)
                }
                OutlinedButton(
                    onClick = onOpenRequiredPayments,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Отметить оплачено", color = AppColors.Primary)
                }
                OutlinedButton(
                    onClick = onOpenAdditional,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Дополнительные расходы", color = AppColors.OnSurfaceMuted)
                }
                OutlinedButton(
                    onClick = onOpenSummary,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Сводка и итоги", color = AppColors.Accent)
                }
            }
        }
        item { Spacer(Modifier.height(32.dp)) }
    }
}

@Composable
private fun BalanceHero(snapshot: BudgetSnapshot) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Остаток на месяц",
                style = MaterialTheme.typography.titleMedium,
                color = AppColors.OnSurfaceMuted,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text =
                    (if (snapshot.balance < 0) "−" else "") +
                        MoneyFormat.formatRubles(abs(snapshot.balance)),
                style = MaterialTheme.typography.displayLarge,
                color = if (snapshot.isHealthy) AppColors.Success else AppColors.Warning,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(8.dp))
            val status =
                if (snapshot.isHealthy) {
                    "Бюджет в балансе"
                } else {
                    "Расходы превышают доход"
                }
            Text(text = status, style = MaterialTheme.typography.bodyMedium, color = AppColors.OnSurfaceMuted)
        }
    }
}

@Composable
private fun IncomeExpenseRow(snapshot: BudgetSnapshot) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PremiumCard(modifier = Modifier.weight(1f)) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                Text("Доходы", style = MaterialTheme.typography.labelLarge, color = AppColors.OnSurfaceMuted)
                Spacer(Modifier.height(8.dp))
                Text(
                    text = MoneyFormat.formatRubles(snapshot.totalIncome),
                    style = MaterialTheme.typography.headlineMedium,
                    color = AppColors.IncomeTint,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
        PremiumCard(modifier = Modifier.weight(1f)) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                Text("Расходы", style = MaterialTheme.typography.labelLarge, color = AppColors.OnSurfaceMuted)
                Spacer(Modifier.height(8.dp))
                Text(
                    text = MoneyFormat.formatRubles(snapshot.totalExpenses),
                    style = MaterialTheme.typography.headlineMedium,
                    color = AppColors.ExpenseTint,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}
