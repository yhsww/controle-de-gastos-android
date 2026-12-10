package com.yhasmin.gastos.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yhasmin.gastos.data.Expense
import com.yhasmin.gastos.data.ExpenseRepository
import com.yhasmin.gastos.domain.MonthSummary
import com.yhasmin.gastos.domain.summarize
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.YearMonth

/** Tudo que a tela de lista precisa desenhar. */
data class ListUiState(
    val month: YearMonth,
    val expenses: List<Expense> = emptyList(),
    val summary: MonthSummary = MonthSummary(),
)

class ExpenseListViewModel(
    private val repository: ExpenseRepository,
    initialMonth: YearMonth = YearMonth.now(),
) : ViewModel() {

    private val month = MutableStateFlow(initialMonth)

    /**
     * Quando o mês muda, flatMapLatest cancela a consulta antiga e começa a do novo mês.
     * Quando o banco muda, o Flow do Room emite de novo e o resumo é recalculado.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<ListUiState> = month
        .flatMapLatest { m ->
            repository.observeMonth(m).map { list -> ListUiState(m, list, summarize(list)) }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ListUiState(initialMonth),
        )

    fun previousMonth() = month.update { it.minusMonths(1) }

    fun nextMonth() = month.update { it.plusMonths(1) }

    fun delete(expense: Expense) {
        viewModelScope.launch { repository.delete(expense) }
    }
}
