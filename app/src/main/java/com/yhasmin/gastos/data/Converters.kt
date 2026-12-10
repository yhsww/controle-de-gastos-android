package com.yhasmin.gastos.data

import androidx.room.TypeConverter
import java.time.LocalDate

/** Ensina o Room a salvar tipos que o SQLite não conhece. */
class Converters {
    // LocalDate <-> número de dias desde 01/01/1970. Número ordena e compara fácil no SQL.
    @TypeConverter
    fun fromDate(date: LocalDate): Long = date.toEpochDay()

    @TypeConverter
    fun toDate(epochDay: Long): LocalDate = LocalDate.ofEpochDay(epochDay)

    // Category <-> texto ("LAZER"). Texto é mais seguro que a posição no enum.
    @TypeConverter
    fun fromCategory(category: Category): String = category.name

    @TypeConverter
    fun toCategory(name: String): Category = Category.valueOf(name)
}
