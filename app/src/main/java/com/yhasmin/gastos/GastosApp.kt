package com.yhasmin.gastos

import android.app.Application
import com.yhasmin.gastos.data.AppDatabase
import com.yhasmin.gastos.data.ExpenseRepository
import com.yhasmin.gastos.data.RoomExpenseRepository

/**
 * Criada uma vez quando o app abre. Guarda o repositório para todas as telas usarem.
 * É a "injeção de dependência manual": sem Hilt/Koin, para ficar simples.
 */
class GastosApp : Application() {
    val repository: ExpenseRepository by lazy {
        RoomExpenseRepository(AppDatabase.create(this).expenseDao())
    }
}
