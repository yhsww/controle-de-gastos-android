package com.yhasmin.gastos.domain

import com.yhasmin.gastos.data.Category
import com.yhasmin.gastos.data.Expense

data class CategoryTotal(val category: Category, val totalCents: Long)

data class MonthSummary(
    val totalCents: Long = 0,
    val byCategory: List<CategoryTotal> = emptyList(),
)

/** Soma o mês e agrupa por categoria, da categoria que mais gastou para a que menos gastou. */
fun summarize(expenses: List<Expense>): MonthSummary {
    val byCategory = expenses
        .groupBy { it.category }
        .map { (category, items) -> CategoryTotal(category, items.sumOf { it.amountCents }) }
        .sortedByDescending { it.totalCents }

    return MonthSummary(
        totalCents = expenses.sumOf { it.amountCents },
        byCategory = byCategory,
    )
}
