package ru.familybudget.app.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.familybudget.app.model.AdditionalExpenseLine
import ru.familybudget.app.model.BudgetSnapshot
import ru.familybudget.app.model.IncomeKind
import ru.familybudget.app.model.IncomeLine
import ru.familybudget.app.model.RequiredGroup
import ru.familybudget.app.model.RequiredPaymentLine
import java.time.YearMonth
import java.time.format.DateTimeFormatter

/**
 * Локальное хранилище для UI (заглушка до подключения Supabase).
 */
class LocalBudgetStore {
    private val monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM")

    private val _snapshot = MutableStateFlow(BudgetSnapshot(seedIncomes(), seedRequired(), seedAdditional()))
    val snapshot: StateFlow<BudgetSnapshot> = _snapshot.asStateFlow()

    fun currentMonthKey(): String = YearMonth.now().format(monthFormatter)

    fun updateIncomes(lines: List<IncomeLine>) {
        _snapshot.update { it.copy(incomes = lines) }
    }

    fun updateRequired(lines: List<RequiredPaymentLine>) {
        _snapshot.update { it.copy(requiredPayments = lines) }
    }

    fun updateAdditional(lines: List<AdditionalExpenseLine>) {
        _snapshot.update { it.copy(additionalExpenses = lines) }
    }

    fun addIncome(kind: IncomeKind) {
        _snapshot.update { snap ->
            val label =
                when (kind) {
                    IncomeKind.Wife -> "Доход жены"
                    IncomeKind.Husband -> "Доход мужа"
                    IncomeKind.Other -> "Дополнительный доход"
                }
            val line = IncomeLine(label = label, amount = 0, kind = kind)
            snap.copy(incomes = snap.incomes + line)
        }
    }

    fun addRequired(group: RequiredGroup) {
        _snapshot.update { snap ->
            val line =
                RequiredPaymentLine(
                    title = "",
                    amount = 0,
                    dueDay = 10,
                    group = group,
                    paidForMonthKey = null,
                )
            snap.copy(requiredPayments = snap.requiredPayments + line)
        }
    }

    fun addAdditional() {
        _snapshot.update { snap ->
            snap.copy(additionalExpenses = snap.additionalExpenses + AdditionalExpenseLine(title = "", amount = 0))
        }
    }

    fun togglePaidForCurrentMonth(paymentId: String) {
        val key = currentMonthKey()
        _snapshot.update { snap ->
            val next =
                snap.requiredPayments.map { p ->
                    if (p.id != paymentId) return@map p
                    val paid = p.paidForMonthKey == key
                    p.copy(paidForMonthKey = if (paid) null else key)
                }
            snap.copy(requiredPayments = next)
        }
    }

    private fun seedIncomes() =
        listOf(
            IncomeLine(label = "Зарплата жены", amount = 80_000, kind = IncomeKind.Wife),
            IncomeLine(label = "Зарплата мужа", amount = 95_000, kind = IncomeKind.Husband),
            IncomeLine(label = "Подработка", amount = 15_000, kind = IncomeKind.Other),
        )

    private fun seedRequired() =
        listOf(
            RequiredPaymentLine(
                title = "Ипотека",
                amount = 44_500,
                dueDay = 15,
                group = RequiredGroup.Mortgage,
                paidForMonthKey = null,
            ),
            RequiredPaymentLine(
                title = "Коммунальные",
                amount = 12_400,
                dueDay = 10,
                group = RequiredGroup.Utilities,
                paidForMonthKey = null,
            ),
            RequiredPaymentLine(
                title = "Автокредит",
                amount = 18_000,
                dueDay = 5,
                group = RequiredGroup.Credits,
                paidForMonthKey = null,
            ),
        )

    private fun seedAdditional() =
        listOf(
            AdditionalExpenseLine(title = "Продукты", amount = 28_000),
            AdditionalExpenseLine(title = "Здоровье", amount = 6_500),
        )
}
