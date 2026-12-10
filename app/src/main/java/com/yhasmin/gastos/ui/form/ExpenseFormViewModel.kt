package com.yhasmin.gastos.ui.form

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yhasmin.gastos.data.Category
import com.yhasmin.gastos.data.Expense
import com.yhasmin.gastos.data.ExpenseRepository
import com.yhasmin.gastos.domain.Money
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

/** Estado do formulário. Os erros são null quando o campo está ok. */
data class FormUiState(
    val description: String = "",
    val amountText: String = "",
    val category: Category = Category.ALIMENTACAO,
    val date: LocalDate = LocalDate.now(),
    val descriptionError: String? = null,
    val amountError: String? = null,
    val isEditing: Boolean = false,
    val saved: Boolean = false, // vira true depois de salvar: a tela então volta para a lista
)

class ExpenseFormViewModel(
    private val repository: ExpenseRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    // -1 (ou ausente) = gasto novo. Outro número = editar o gasto com esse id.
    private val expenseId: Long = savedStateHandle.get<Long>("expenseId") ?: -1L

    private val _uiState = MutableStateFlow(FormUiState(isEditing = expenseId > 0))
    val uiState: StateFlow<FormUiState> = _uiState.asStateFlow()

    init {
        if (expenseId > 0) {
            viewModelScope.launch {
                repository.get(expenseId)?.let { expense ->
                    _uiState.update {
                        it.copy(
                            description = expense.description,
                            amountText = Money.toInputText(expense.amountCents),
                            category = expense.category,
                            date = expense.date,
                        )
                    }
                }
            }
        }
    }

    // Cada campo alterado apaga o erro daquele campo.
    fun onDescriptionChange(value: String) =
        _uiState.update { it.copy(description = value, descriptionError = null) }

    fun onAmountChange(value: String) =
        _uiState.update { it.copy(amountText = value, amountError = null) }

    fun onCategoryChange(value: Category) = _uiState.update { it.copy(category = value) }

    fun onDateChange(value: LocalDate) = _uiState.update { it.copy(date = value) }

    fun save() {
        val state = _uiState.value
        val description = state.description.trim()
        val cents = Money.parseToCents(state.amountText)

        // 1) Valida. Se tiver erro, mostra e para aqui.
        val descriptionError = if (description.isEmpty()) "Informe a descrição" else null
        val amountError = if (cents == null) "Informe um valor maior que zero" else null
        if (descriptionError != null || amountError != null) {
            _uiState.update { it.copy(descriptionError = descriptionError, amountError = amountError) }
            return
        }

        // 2) Salva. Com id 0 o Room cria um gasto novo; com o id existente, atualiza.
        val expense = Expense(
            id = if (expenseId > 0) expenseId else 0,
            description = description,
            amountCents = cents!!,
            category = state.category,
            date = state.date,
        )
        viewModelScope.launch {
            repository.save(expense)
            _uiState.update { it.copy(saved = true) }
        }
    }
}
