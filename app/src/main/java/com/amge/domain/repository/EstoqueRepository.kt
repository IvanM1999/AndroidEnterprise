package com.amge.domain.repository

import com.amge.domain.model.ItemEstoque
import kotlinx.coroutines.flow.Flow

/**
 * Interface do repositório de estoque (contrato do Domain).
 * Define as abstrações de dados, independente de implementação.
 * Pode ser implementado com Room, API REST ou qualquer outro meio.
 */
interface EstoqueRepository {
    
    /**
     * Insere um novo item de estoque.
     */
    suspend fun inserirItem(item: ItemEstoque): Long
    
    /**
     * Atualiza um item existente.
     */
    suspend fun atualizarItem(item: ItemEstoque)
    
    /**
     * Remove um item de estoque.
     */
    suspend fun deletarItem(item: ItemEstoque)
    
    /**
     * Obtém todos os itens em fluxo reativo.
     */
    fun obterTodosItens(): Flow<List<ItemEstoque>>
    
    /**
     * Obtém um item específico pelo ID.
     */
    suspend fun obterItemPorId(id: Long): ItemEstoque?
    
    /**
     * Busca itens pelo nome.
     */
    fun buscarPorNome(nome: String): Flow<List<ItemEstoque>>
    
    /**
     * Busca itens pelo código.
     */
    fun buscarPorCodigo(codigo: String): Flow<List<ItemEstoque>>
    
    /**
     * Obtém o valor total do estoque.
     */
    suspend fun obterTotalEstoque(): Double
    
    /**
     * Obtém a quantidade de itens armazenados.
     */
    suspend fun obterQuantidadeItens(): Int
}
