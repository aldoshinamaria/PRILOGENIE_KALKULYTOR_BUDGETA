package ru.familybudget.app.summary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.familybudget.app.core.MoneyFormat
import ru.familybudget.app.ui.components.PremiumCard
import ru.familybudget.app.ui.theme.AppColors
import ru.familybudget.app.viewmodel.BudgetViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen(
    viewModel: BudgetViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val snap by viewModel.snapshot.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        containerColor = AppColors.Background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Итоги") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, contentDescription = "Назад")
                    }
                },
                colors =
                    TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = AppColors.Background.copy(alpha = 0.94f),
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Подробная сводка по данным калькулятора",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.OnSurfaceMuted,
            )

            PremiumCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    SummaryRow("Всего доходов", snap.totalIncome, AppColors.IncomeTint)
                    HorizontalDivider(color = AppColors.Outline)
                    SummaryRow("Обязательные расходы", snap.totalRequired, AppColors.ExpenseTint)
                    SummaryRow("Дополнительные расходы", snap.totalAdditional, AppColors.ExpenseTint)
                    HorizontalDivider(color = AppColors.Outline)
                    SummaryRow("Все расходы", snap.totalExpenses, AppColors.ExpenseTint)
                    Spacer(Modifier.height(4.dp))
                    SummaryRow(
                        label = "Остаток",
                        amount = snap.balance,
                        valueColor = if (snap.isHealthy) AppColors.Success else AppColors.Warning,
                        emphasize = true,
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SummaryRow(
    label: String,
    amount: Long,
    valueColor: Color,
    emphasize: Boolean = false,
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = MoneyFormat.formatRubles(amount),
            style =
                if (emphasize) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleLarge,
            color = valueColor,
            fontWeight = if (emphasize) FontWeight.Bold else FontWeight.SemiBold,
        )
    }
}
