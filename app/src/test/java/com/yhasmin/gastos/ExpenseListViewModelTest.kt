package com.yhasmin.gastos

import com.yhasmin.gastos.data.Category
import com.yhasmin.gastos.data.Expense
import com.yhasmin.gastos.ui.list.ExpenseListViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate
import java.time.YearMonth

@OptIn(ExperimentalCoroutinesApi::class)
class ExpenseListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val december = YearMonth.of(2026, 12)
    private val lunch = Expense(1, "Almoço", 3000, Category.ALIMENTACAO, LocalDate.of(2026, 12, 5))
    private val rent = Expense(2, "Aluguel", 100000, Category.MORADIA, LocalDate.of(2026, 12, 1))
    private val november = Expense(3, "Cinema", 4000, Category.LAZER, LocalDate.of(2026, 11, 20))

    @Test
    fun `mostra so os gastos do mes com o total`() = runTest {
        val vm = ExpenseListViewModel(FakeExpenseRepository(listOf(lunch, rent, november)), december)
        // stateIn(WhileSubscribed) só trabalha enquanto alguém observa: simulamos a tela.
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect {} }

        val state = vm.uiState.value
        assertEquals(listOf(lunch, rent), state.expenses) // mais recente primeiro
        assertEquals(103000L, state.summary.totalCents)
        assertEquals(Category.MORADIA, state.summary.byCategory.first().category)
    }

    @Test
    fun `setas trocam o mes`() = runTest {
        val vm = ExpenseListViewModel(FakeExpenseRepository(listOf(lunch, rent, november)), december)
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect {} }

        vm.previousMonth()
        assertEquals(YearMonth.of(2026, 11), vm.uiState.value.month)
        assertEquals(listOf(november), vm.uiState.value.expenses)

        vm.nextMonth()
        vm.nextMonth()
        assertEquals(YearMonth.of(2027, 1), vm.uiState.value.month)
        assertTrue(vm.uiState.value.expenses.isEmpty())
    }

    @Test
    fun `apagar atualiza a lista e o total`() = runTest {
        val vm = ExpenseListViewModel(FakeExpenseRepository(listOf(lunch, rent)), december)
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect {} }

        vm.delete(rent)

        assertEquals(listOf(lunch), vm.uiState.value.expenses)
        assertEquals(3000L, vm.uiState.value.summary.totalCents)
    }
}
