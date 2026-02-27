package com.amge.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidade Room que representa um item de estoque no banco de dados local.
 * Mapeia diretamente para a tabela "itens_estoque" do Room.
 */
@Entity(tableName = "itens_estoque")
data class ItemEstoqueEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    val nome: String,
    
    val codigo: String,
    
    val quantidade: Int,
    
    val precoUnitario: Double
) {
    /**
     * Calcula o valor total do item (quantidade * preço unitário)
     * @return Total do item
     */
    fun calcularTotal(): Double = quantidade * precoUnitario
}
