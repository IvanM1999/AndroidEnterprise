package com.amge.domain.model

/**
 * Modelo de domínio que representa um item de estoque.
 * Encapsula a lógica de negócio relacionada a itens de estoque.
 * Totalmente independente da camada de dados.
 */
data class ItemEstoque(
    val id: Long = 0,
    val nome: String,
    val codigo: String,
    val quantidade: Int,
    val precoUnitario: Double
) {
    /**
     * Calcula o valor total do item.
     * @return quantidade * preço unitário
     */
    fun calcularTotal(): Double {
        return quantidade * precoUnitario
    }
    
    /**
     * Valida se o item possui dados válidos.
     * @return true se válido, false caso contrário
     */
    fun ehValido(): Boolean {
        return nome.isNotBlank() &&
                codigo.isNotBlank() &&
                quantidade > 0 &&
                precoUnitario > 0.0
    }
}
