package ru.familybudget.app.model

import java.util.UUID

data class IncomeLine(
    val id: String = UUID.randomUUID().toString(),
    val label: String,
    val amount: Long,
    val kind: IncomeKind,
)

enum class IncomeKind {
    Wife,
    Husband,
    Other,
}

data class RequiredPaymentLine(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val amount: Long,
    val dueDay: Int,
    val group: RequiredGroup,
    val paidForMonthKey: String?,
)

enum class RequiredGroup {
    Mortgage,
    Utilities,
    Credits,
}

data class AdditionalExpenseLine(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val amount: Long,
)

data class FamilyPreview(
    val name: String,
    val inviteCode: String,
)

data class BudgetSnapshot(
    val incomes: List<IncomeLine>,
    val requiredPayments: List<RequiredPaymentLine>,
    val additionalExpenses: List<AdditionalExpenseLine>,
) {
    val totalIncome: Long
        get() = incomes.sumOf { it.amount }

    val totalRequired: Long
        get() = requiredPayments.sumOf { it.amount }

    val totalAdditional: Long
        get() = additionalExpenses.sumOf { it.amount }

    val totalExpenses: Long
        get() = totalRequired + totalAdditional

    val balance: Long
        get() = totalIncome - totalExpenses

    val isHealthy: Boolean
        get() = balance >= 0
}
