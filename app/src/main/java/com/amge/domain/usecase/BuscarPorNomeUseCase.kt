package com.amge.domain.usecase

import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para buscar itens de estoque por nome.
 */
class BuscarPorNomeUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa a busca por nome.
     * @param nome O nome ou parte do nome a buscar
     * @return Flow com lista de itens encontrados
     */
    operator fun invoke(nome: String) = repository.buscarPorNome(nome)
}
