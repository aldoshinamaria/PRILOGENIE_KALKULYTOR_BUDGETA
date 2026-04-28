package ru.familybudget.app.repository

import kotlinx.coroutines.flow.StateFlow
import ru.familybudget.app.data.LocalBudgetStore
import ru.familybudget.app.model.BudgetSnapshot

/**
 * Контракт репозитория; реализация заменится на Supabase.
 */
interface BudgetRepository {
    val budget: StateFlow<BudgetSnapshot>

    fun currentMonthKey(): String
}

class FakeBudgetRepository(
    private val store: LocalBudgetStore = LocalBudgetStore(),
) : BudgetRepository {
    override val budget: StateFlow<BudgetSnapshot> = store.snapshot

    override fun currentMonthKey(): String = store.currentMonthKey()

    fun store(): LocalBudgetStore = store
}
