package com.amge.domain.usecase

import com.amge.domain.model.ItemEstoque
import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para obter todos os itens de estoque.
 */
class ObterTodosItensUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa a obtenção de todos os itens.
     * @return Flow com lista de itens
     */
    operator fun invoke() = repository.obterTodosItens()
}
