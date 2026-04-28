package ru.familybudget.app.required_payments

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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.familybudget.app.core.MoneyFormat
import ru.familybudget.app.model.RequiredGroup
import ru.familybudget.app.model.RequiredPaymentLine
import ru.familybudget.app.ui.components.PremiumCard
import ru.familybudget.app.ui.theme.AppColors
import ru.familybudget.app.viewmodel.BudgetViewModel

@Composable
fun RequiredPaymentsScreen(viewModel: BudgetViewModel) {
    val snap by viewModel.snapshot.collectAsStateWithLifecycle()
    val monthKey = viewModel.currentMonthKey()

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Обязательные платежи",
            style = MaterialTheme.typography.headlineMedium,
            color = AppColors.OnBackground,
        )
        Text(
            text = "Ипотека, коммуналка и кредиты с датой и отметкой оплаты",
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.OnSurfaceMuted,
        )

        PaymentSection(
            title = "Ипотека",
            items = snap.requiredPayments.filter { it.group == RequiredGroup.Mortgage },
            monthKey = monthKey,
            viewModel = viewModel,
            all = snap.requiredPayments,
        ) {
            viewModel.addRequired(RequiredGroup.Mortgage)
        }

        PaymentSection(
            title = "Коммунальные платежи",
            items = snap.requiredPayments.filter { it.group == RequiredGroup.Utilities },
            monthKey = monthKey,
            viewModel = viewModel,
            all = snap.requiredPayments,
        ) {
            viewModel.addRequired(RequiredGroup.Utilities)
        }

        PaymentSection(
            title = "Кредиты",
            items = snap.requiredPayments.filter { it.group == RequiredGroup.Credits },
            monthKey = monthKey,
            viewModel = viewModel,
            all = snap.requiredPayments,
        ) {
            viewModel.addRequired(RequiredGroup.Credits)
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun PaymentSection(
    title: String,
    items: List<RequiredPaymentLine>,
    monthKey: String,
    viewModel: BudgetViewModel,
    all: List<RequiredPaymentLine>,
    onAdd: () -> Unit,
) {
    Text(text = title, style = MaterialTheme.typography.titleMedium, color = AppColors.OnBackground)
    items.forEach { line ->
        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(
                    value = line.title,
                    onValueChange = { t ->
                        viewModel.replaceRequired(all.map { if (it.id == line.id) it.copy(title = t) else it })
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Название платежа") },
                    singleLine = true,
                )
                OutlinedTextField(
                    value = MoneyFormat.amountToEditString(line.amount),
                    onValueChange = { raw ->
                        val v = MoneyFormat.parseAmount(raw)
                        viewModel.replaceRequired(all.map { if (it.id == line.id) it.copy(amount = v) else it })
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Сумма, ₽") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )
                OutlinedTextField(
                    value = line.dueDay.toString(),
                    onValueChange = { d ->
                        val day = sanitizeDueDay(d)
                        viewModel.replaceRequired(all.map { if (it.id == line.id) it.copy(dueDay = day) else it })
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Оплатить до числа") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )
                val paid = line.paidForMonthKey == monthKey
                Button(
                    onClick = { viewModel.togglePaid(line.id) },
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor = if (paid) AppColors.Success else AppColors.Accent,
                            contentColor = AppColors.OnPrimary,
                        ),
                ) {
                    Text(if (paid) "Оплачено ✓" else "Отметить оплачено")
                }
            }
        }
    }
    OutlinedButton(
        onClick = onAdd,
        modifier =
            Modifier
                .fillMaxWidth()
                .height(46.dp),
        shape = RoundedCornerShape(14.dp),
    ) {
        Text("Добавить платёж — $title", color = AppColors.Primary)
    }
}

private fun sanitizeDueDay(raw: String): Int {
    val digits = raw.filter { it.isDigit() }.take(2)
    val n = digits.toIntOrNull() ?: 1
    return n.coerceIn(1, 31)
}
