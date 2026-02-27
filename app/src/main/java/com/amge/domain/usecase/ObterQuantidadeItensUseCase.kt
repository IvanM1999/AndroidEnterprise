package com.amge.domain.usecase

import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para obter a quantidade total de itens em estoque.
 */
class ObterQuantidadeItensUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa a obtenção da quantidade de itens.
     * @return O número de itens armazenados
     */
    suspend operator fun invoke(): Int {
        return repository.obterQuantidadeItens()
    }
}
