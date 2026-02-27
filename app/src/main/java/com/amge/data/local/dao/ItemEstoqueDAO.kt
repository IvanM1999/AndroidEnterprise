package com.amge.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.amge.data.local.entity.ItemEstoqueEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) para operações do ItemEstoque no banco de dados.
 * Define todos os métodos de acesso aos dados de estoque.
 */
@Dao
interface ItemEstoqueDAO {
    
    /**
     * Insere um novo item de estoque no banco.
     * @param item O item a ser inserido
     * @return O ID do item inserido
     */
    @Insert
    suspend fun inserirItem(item: ItemEstoqueEntity): Long
    
    /**
     * Atualiza um item existente no banco.
     * @param item O item a ser atualizado
     */
    @Update
    suspend fun atualizarItem(item: ItemEstoqueEntity)
    
    /**
     * Remove um item do banco.
     * @param item O item a ser removido
     */
    @Delete
    suspend fun deletarItem(item: ItemEstoqueEntity)
    
    /**
     * Obtém todas as itens de estoque.
     * Retorna um Flow para observar mudanças em tempo real.
     * @return Flow com lista de todos os itens
     */
    @Query("SELECT * FROM itens_estoque ORDER BY nome ASC")
    fun obterTodosItens(): Flow<List<ItemEstoqueEntity>>
    
    /**
     * Obtém um item específico pelo ID.
     * @param id O ID do item
     * @return O item encontrado ou null
     */
    @Query("SELECT * FROM itens_estoque WHERE id = :id")
    suspend fun obterItemPorId(id: Long): ItemEstoqueEntity?
    
    /**
     * Busca itens pelo nome (case-insensitive).
     * @param nome O nome ou parte do nome a buscar
     * @return Flow com lista de itens encontrados
     */
    @Query("SELECT * FROM itens_estoque WHERE LOWER(nome) LIKE LOWER('%' || :nome || '%') ORDER BY nome ASC")
    fun buscarPorNome(nome: String): Flow<List<ItemEstoqueEntity>>
    
    /**
     * Busca itens pelo código (case-insensitive).
     * @param codigo O código ou parte do código a buscar
     * @return Flow com lista de itens encontrados
     */
    @Query("SELECT * FROM itens_estoque WHERE LOWER(codigo) LIKE LOWER('%' || :codigo || '%') ORDER BY codigo ASC")
    fun buscarPorCodigo(codigo: String): Flow<List<ItemEstoqueEntity>>
    
    /**
     * Calcula o valor total em estoque.
     * @return O valor total do estoque (soma de quantidade * preço)
     */
    @Query("SELECT SUM(quantidade * precoUnitario) FROM itens_estoque")
    suspend fun obterTotalEstoque(): Double?
    
    /**
     * Retorna a quantidade total de itens no banco.
     * @return Número de itens armazenados
     */
    @Query("SELECT COUNT(*) FROM itens_estoque")
    suspend fun obterQuantidadeItens(): Int
    
    /**
     * Deleta todos os itens do banco.
     * Útil para testes ou reset completo.
     */
    @Query("DELETE FROM itens_estoque")
    suspend fun deletarTodos()
}
