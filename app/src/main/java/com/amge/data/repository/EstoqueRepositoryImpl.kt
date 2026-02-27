package com.amge.data.repository

import com.amge.data.local.dao.ItemEstoqueDAO
import com.amge.data.local.entity.ItemEstoqueEntity
import com.amge.domain.model.ItemEstoque
import com.amge.domain.repository.EstoqueRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementação do repositório de estoque na camada de dados.
 * Fornece acesso a dados locais (Room) e futuramente remotos (API REST).
 * Implementa a interface EstoqueRepository do Domain.
 */
class EstoqueRepositoryImpl(
    private val itemEstoqueDAO: ItemEstoqueDAO
) : EstoqueRepository {
    
    /**
     * Insere um novo item de estoque.
     */
    override suspend fun inserirItem(item: ItemEstoque): Long {
        return itemEstoqueDAO.inserirItem(item.toEntity())
    }
    
    /**
     * Atualiza um item existente.
     */
    override suspend fun atualizarItem(item: ItemEstoque) {
        itemEstoqueDAO.atualizarItem(item.toEntity())
    }
    
    /**
     * Remove um item de estoque.
     */
    override suspend fun deletarItem(item: ItemEstoque) {
        itemEstoqueDAO.deletarItem(item.toEntity())
    }
    
    /**
     * Obtém todos os itens em fluxo reativo.
     */
    override fun obterTodosItens(): Flow<List<ItemEstoque>> {
        return itemEstoqueDAO.obterTodosItens()
            .map { entities -> entities.map { it.toDomain() } }
    }
    
    /**
     * Obtém um item específico pelo ID.
     */
    override suspend fun obterItemPorId(id: Long): ItemEstoque? {
        return itemEstoqueDAO.obterItemPorId(id)?.toDomain()
    }
    
    /**
     * Busca itens pelo nome.
     */
    override fun buscarPorNome(nome: String): Flow<List<ItemEstoque>> {
        return itemEstoqueDAO.buscarPorNome(nome)
            .map { entities -> entities.map { it.toDomain() } }
    }
    
    /**
     * Busca itens pelo código.
     */
    override fun buscarPorCodigo(codigo: String): Flow<List<ItemEstoque>> {
        return itemEstoqueDAO.buscarPorCodigo(codigo)
            .map { entities -> entities.map { it.toDomain() } }
    }
    
    /**
     * Obtém o valor total do estoque.
     */
    override suspend fun obterTotalEstoque(): Double {
        return itemEstoqueDAO.obterTotalEstoque() ?: 0.0
    }
    
    /**
     * Obtém a quantidade de itens armazenados.
     */
    override suspend fun obterQuantidadeItens(): Int {
        return itemEstoqueDAO.obterQuantidadeItens()
    }
    
    /**
     * Extensão para converter ItemEstoque (Domain) para ItemEstoqueEntity (Data).
     */
    private fun ItemEstoque.toEntity(): ItemEstoqueEntity {
        return ItemEstoqueEntity(
            id = this.id,
            nome = this.nome,
            codigo = this.codigo,
            quantidade = this.quantidade,
            precoUnitario = this.precoUnitario
        )
    }
    
    /**
     * Extensão para converter ItemEstoqueEntity (Data) para ItemEstoque (Domain).
     */
    private fun ItemEstoqueEntity.toDomain(): ItemEstoque {
        return ItemEstoque(
            id = this.id,
            nome = this.nome,
            codigo = this.codigo,
            quantidade = this.quantidade,
            precoUnitario = this.precoUnitario
        )
    }
}
