package com.yhasmin.gastos

import com.yhasmin.gastos.data.Expense
import com.yhasmin.gastos.data.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import java.time.YearMonth

/** Repositório em memória para os testes: faz o papel do banco, sem Android. */
class FakeExpenseRepository(initial: List<Expense> = emptyList()) : ExpenseRepository {

    val expenses = MutableStateFlow(initial)
    private var nextId = (initial.maxOfOrNull { it.id } ?: 0) + 1

    override fun observeMonth(month: YearMonth): Flow<List<Expense>> =
        expenses.map { list ->
            list.filter { YearMonth.from(it.date) == month }
                .sortedWith(compareByDescending<Expense> { it.date }.thenByDescending { it.id })
        }

    override suspend fun get(id: Long): Expense? = expenses.value.find { it.id == id }

    override suspend fun save(expense: Expense) {
        expenses.update { list ->
            if (expense.id == 0L) list + expense.copy(id = nextId++)
            else list.map { if (it.id == expense.id) expense else it }
        }
    }

    override suspend fun delete(expense: Expense) {
        expenses.update { list -> list.filterNot { it.id == expense.id } }
    }
}
