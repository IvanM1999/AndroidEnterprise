package com.amge.domain.usecase

import com.amge.domain.model.ItemEstoque
import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para salvar um item de estoque (inserir ou atualizar).
 * Encapsula a lógica de negócio de persistência.
 */
class SalvarItemUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa o salvamento do item.
     * @param item O item a ser salvo
     * @return O ID do item salvo
     * @throws IllegalArgumentException se o item não for válido
     */
    suspend operator fun invoke(item: ItemEstoque): Long {
        require(item.ehValido()) { "Item inválido: nome, código, quantidade e preço são obrigatórios e devem ser válidos" }
        
        return if (item.id == 0L) {
            // Novo item, fazer insert
            repository.inserirItem(item)
        } else {
            // Item existente, fazer update
            repository.atualizarItem(item)
            item.id
        }
    }
}
