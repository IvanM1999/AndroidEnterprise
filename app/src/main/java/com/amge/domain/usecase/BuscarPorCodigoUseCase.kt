package com.amge.domain.usecase

import com.amge.domain.repository.EstoqueRepository

/**
 * Use Case para buscar itens de estoque por código.
 */
class BuscarPorCodigoUseCase(private val repository: EstoqueRepository) {
    
    /**
     * Executa a busca por código.
     * @param codigo O código ou parte do código a buscar
     * @return Flow com lista de itens encontrados
     */
    operator fun invoke(codigo: String) = repository.buscarPorCodigo(codigo)
}
