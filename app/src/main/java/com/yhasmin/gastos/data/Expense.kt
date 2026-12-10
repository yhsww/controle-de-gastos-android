package com.yhasmin.gastos.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

/**
 * Um gasto. Também é a tabela "expenses" do banco (anotação @Entity do Room).
 *
 * O valor fica em centavos ([amountCents]) porque Double tem erro de arredondamento:
 * 0.1 + 0.2 != 0.3. Com Long, R$ 12,50 vira 1250 e a soma é sempre exata.
 */
@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val description: String,
    val amountCents: Long,
    val category: Category,
    val date: LocalDate,
)
