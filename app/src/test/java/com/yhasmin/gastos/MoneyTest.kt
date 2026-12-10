package com.yhasmin.gastos

import com.yhasmin.gastos.domain.Money
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MoneyTest {

    @Test
    fun `aceita virgula e ponto como separador de centavos`() {
        assertEquals(1250L, Money.parseToCents("12,50"))
        assertEquals(1250L, Money.parseToCents("12.50"))
        assertEquals(1200L, Money.parseToCents("12"))
    }

    @Test
    fun `aceita milhar no formato brasileiro e prefixo R$`() {
        assertEquals(123456L, Money.parseToCents("1.234,56"))
        assertEquals(1000L, Money.parseToCents("R$ 10"))
    }

    @Test
    fun `rejeita vazio, texto, zero, negativo e mais de duas casas`() {
        assertNull(Money.parseToCents(""))
        assertNull(Money.parseToCents("abc"))
        assertNull(Money.parseToCents("0"))
        assertNull(Money.parseToCents("-5"))
        assertNull(Money.parseToCents("1,234"))
    }

    @Test
    fun `formata centavos em reais`() {
        assertEquals("R$ 12,50", Money.format(1250))
        assertEquals("R$ 1.234,56", Money.format(123456))
        assertEquals("R$ 0,00", Money.format(0))
    }

    @Test
    fun `converte centavos para o texto do campo`() {
        assertEquals("12,50", Money.toInputText(1250))
    }
}
