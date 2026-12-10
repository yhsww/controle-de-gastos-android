package com.yhasmin.gastos

import com.yhasmin.gastos.data.Category
import com.yhasmin.gastos.data.Expense
import com.yhasmin.gastos.domain.CategoryTotal
import com.yhasmin.gastos.domain.summarize
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class MonthSummaryTest {

    private fun expense(cents: Long, category: Category) =
        Expense(description = "x", amountCents = cents, category = category, date = LocalDate.of(2026, 12, 1))

    @Test
    fun `soma o total e agrupa por categoria do maior para o menor`() {
        val summary = summarize(
            listOf(
                expense(1000, Category.LAZER),
                expense(5000, Category.MORADIA),
                expense(2500, Category.LAZER),
            ),
        )

        assertEquals(8500L, summary.totalCents)
        assertEquals(
            listOf(CategoryTotal(Category.MORADIA, 5000), CategoryTotal(Category.LAZER, 3500)),
            summary.byCategory,
        )
    }

    @Test
    fun `lista vazia da total zero e nenhuma categoria`() {
        val summary = summarize(emptyList())
        assertEquals(0L, summary.totalCents)
        assertTrue(summary.byCategory.isEmpty())
    }
}
