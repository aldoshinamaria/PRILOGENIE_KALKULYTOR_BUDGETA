package ru.familybudget.app.viewmodel

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.familybudget.app.model.AdditionalExpenseLine
import ru.familybudget.app.model.IncomeKind
import ru.familybudget.app.model.IncomeLine
import ru.familybudget.app.model.RequiredGroup
import ru.familybudget.app.model.RequiredPaymentLine
import ru.familybudget.app.repository.FakeBudgetRepository

class BudgetViewModel(
    private val repository: FakeBudgetRepository,
) : ViewModel() {
    private val store = repository.store()

    val snapshot = repository.budget

    fun currentMonthKey(): String = repository.currentMonthKey()

    fun replaceIncomes(lines: List<IncomeLine>) = store.updateIncomes(lines)

    fun replaceRequired(lines: List<RequiredPaymentLine>) = store.updateRequired(lines)

    fun replaceAdditional(lines: List<AdditionalExpenseLine>) = store.updateAdditional(lines)

    fun addIncome(kind: IncomeKind) = store.addIncome(kind)

    fun addRequired(group: RequiredGroup) = store.addRequired(group)

    fun addAdditionalExpense() = store.addAdditional()

    fun togglePaid(paymentId: String) = store.togglePaidForCurrentMonth(paymentId)

    companion object {
        val Factory: ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass != BudgetViewModel::class.java) {
                        throw IllegalArgumentException("Неизвестная ViewModel")
                    }
                    return BudgetViewModel(FakeBudgetRepository()) as T
                }
            }
    }
}

@Composable
fun budgetViewModel(): BudgetViewModel {
    val activity = LocalContext.current as ComponentActivity
    return viewModel(factory = BudgetViewModel.Factory, viewModelStoreOwner = activity)
}
