package com.yhasmin.gastos.data

import kotlinx.coroutines.flow.Flow
import java.time.YearMonth

/**
 * O que as telas podem fazer com os gastos. É uma interface para que os testes
 * usem um repositório falso, em memória, sem precisar de banco nem emulador.
 */
interface ExpenseRepository {
    fun observeMonth(month: YearMonth): Flow<List<Expense>>
    suspend fun get(id: Long): Expense?
    suspend fun save(expense: Expense)
    suspend fun delete(expense: Expense)
}

/** Implementação real, que usa o Room. */
class RoomExpenseRepository(private val dao: ExpenseDao) : ExpenseRepository {

    override fun observeMonth(month: YearMonth): Flow<List<Expense>> =
        dao.observeBetween(month.atDay(1), month.atEndOfMonth())

    override suspend fun get(id: Long): Expense? = dao.getById(id)

    override suspend fun save(expense: Expense) = dao.upsert(expense)

    override suspend fun delete(expense: Expense) = dao.delete(expense)
}
