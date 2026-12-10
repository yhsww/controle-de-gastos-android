package com.yhasmin.gastos.domain

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

/** Conversões de dinheiro. Valores sempre em centavos (Long). */
object Money {

    private val brazil = Locale.forLanguageTag("pt-BR")

    /**
     * Converte o texto digitado em centavos. Aceita "12,50", "12.50", "1.234,56" e "R$ 10".
     * Devolve null se o texto não for um número, tiver mais de 2 casas decimais ou for <= 0.
     */
    fun parseToCents(text: String): Long? {
        var clean = text.replace("R$", "").replace(" ", "").trim()
        if (clean.isEmpty()) return null

        // Formato brasileiro: ponto separa milhar e vírgula separa centavos.
        if (clean.contains(',')) {
            clean = clean.replace(".", "").replace(',', '.')
        }

        val value = clean.toBigDecimalOrNull() ?: return null
        if (value.scale() > 2 || value <= BigDecimal.ZERO) return null
        return value.movePointRight(2).longValueExact()
    }

    /** 1250 -> "R$ 12,50" */
    fun format(cents: Long): String {
        val formatter = NumberFormat.getCurrencyInstance(brazil)
        // O Java usa espaço não separável depois do "R$"; trocamos por espaço comum.
        return formatter.format(BigDecimal.valueOf(cents, 2)).replace(' ', ' ')
    }

    /** 1250 -> "12,50" (para preencher o campo ao editar um gasto) */
    fun toInputText(cents: Long): String =
        BigDecimal.valueOf(cents, 2).toPlainString().replace('.', ',')
}
