package com.yhasmin.gastos.data

/**
 * Categorias fixas de gasto. [color] é a cor usada na barra da tela de lista (formato 0xAARRGGBB).
 */
enum class Category(val label: String, val color: Long) {
    ALIMENTACAO("Alimentação", 0xFFEF6C00),
    TRANSPORTE("Transporte", 0xFF1565C0),
    MORADIA("Moradia", 0xFF6A1B9A),
    LAZER("Lazer", 0xFFD81B60),
    SAUDE("Saúde", 0xFF2E7D32),
    EDUCACAO("Educação", 0xFF00838F),
    OUTROS("Outros", 0xFF616161),
}
