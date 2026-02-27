package com.amge.domain.usecase

import com.amge.domain.model.ItemEstoque
import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para deletar um item de estoque.
 */
class DeletarItemUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa a deleção do item.
     * @param item O item a ser deletado
     */
    suspend operator fun invoke(item: ItemEstoque) {
        repository.deletarItem(item)
    }
}
