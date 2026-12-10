package com.yhasmin.gastos

import androidx.lifecycle.SavedStateHandle
import com.yhasmin.gastos.data.Category
import com.yhasmin.gastos.data.Expense
import com.yhasmin.gastos.ui.form.ExpenseFormViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate

class ExpenseFormViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val date = LocalDate.of(2026, 12, 10)

    @Test
    fun `nao salva e mostra erros quando os campos estao invalidos`() {
        val repo = FakeExpenseRepository()
        val vm = ExpenseFormViewModel(repo, SavedStateHandle())

        vm.onAmountChange("0")
        vm.save()

        val state = vm.uiState.value
        assertEquals("Informe a descrição", state.descriptionError)
        assertEquals("Informe um valor maior que zero", state.amountError)
        assertFalse(state.saved)
        assertTrue(repo.expenses.value.isEmpty())
    }

    @Test
    fun `salva gasto novo com valor em centavos`() {
        val repo = FakeExpenseRepository()
        val vm = ExpenseFormViewModel(repo, SavedStateHandle())

        vm.onDescriptionChange("  Almoço  ")
        vm.onAmountChange("32,90")
        vm.onCategoryChange(Category.ALIMENTACAO)
        vm.onDateChange(date)
        vm.save()

        assertTrue(vm.uiState.value.saved)
        val saved = repo.expenses.value.single()
        assertEquals("Almoço", saved.description)
        assertEquals(3290L, saved.amountCents)
        assertEquals(date, saved.date)
    }

    @Test
    fun `carrega gasto existente e atualiza sem criar outro`() {
        val existing = Expense(7, "Ônibus", 450, Category.TRANSPORTE, date)
        val repo = FakeExpenseRepository(listOf(existing))
        val vm = ExpenseFormViewModel(repo, SavedStateHandle(mapOf("expenseId" to 7L)))

        assertTrue(vm.uiState.value.isEditing)
        assertEquals("Ônibus", vm.uiState.value.description)
        assertEquals("4,50", vm.uiState.value.amountText)

        vm.onAmountChange("5,00")
        vm.save()

        assertEquals(listOf(existing.copy(amountCents = 500)), repo.expenses.value)
    }
}
