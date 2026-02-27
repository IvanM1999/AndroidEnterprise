package com.amge.domain.usecase

import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para calcular o valor total do estoque.
 */
class CalcularTotalEstoqueUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa o cálculo do total do estoque.
     * @return O valor total em estoque
     */
    suspend operator fun invoke(): Double {
        return repository.obterTotalEstoque()
    }
}
