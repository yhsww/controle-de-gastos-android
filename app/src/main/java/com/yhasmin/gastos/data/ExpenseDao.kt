package com.yhasmin.gastos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

/** Consultas ao banco. O Room gera a implementação em tempo de compilação. */
@Dao
interface ExpenseDao {

    /** Devolve um Flow: sempre que a tabela muda, uma nova lista é emitida. */
    @Query("SELECT * FROM expenses WHERE date BETWEEN :start AND :end ORDER BY date DESC, id DESC")
    fun observeBetween(start: LocalDate, end: LocalDate): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getById(id: Long): Expense?

    /** Insere se o id for 0 (novo) ou atualiza se já existir. */
    @Upsert
    suspend fun upsert(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)
}
