package com.amge.presentation.ui.estoque

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.amge.databinding.ItemEstoqueListaBinding
import com.amge.domain.model.ItemEstoque

/**
 * Adapter para RecyclerView de itens de estoque.
 * Usa ViewBinding e DiffUtil para performance otimizada.
 */
class ItemEstoqueAdapter(
    private val onDeleteClick: (ItemEstoque) -> Unit
) : ListAdapter<ItemEstoque, ItemEstoqueAdapter.ItemViewHolder>(ItemEstoqueDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemEstoqueListaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(getItem(position), onDeleteClick)
    }
    
    /**
     * ViewHolder para cada item de estoque.
     */
    class ItemViewHolder(private val binding: ItemEstoqueListaBinding) :
        RecyclerView.ViewHolder(binding.root) {
        
        fun bind(item: ItemEstoque, onDeleteClick: (ItemEstoque) -> Unit) {
            binding.apply {
                nomeTv.text = item.nome
                codigoTv.text = "Código: ${item.codigo}"
                quantidadeTv.text = "Quantidade: ${item.quantidade}"
                precoTv.text = String.format("Preço: R$ %.2f", item.precoUnitario)
                totalTv.text = String.format("Total: R$ %.2f", item.calcularTotal())
                
                btnDelete.setOnClickListener {
                    onDeleteClick(item)
                }
                
                root.setOnClickListener {
                    // TODO: Abrir editor de item
                }
            }
        }
    }
    
    /**
     * Callback do DiffUtil para otimizar atualizações na lista.
     */
    private class ItemEstoqueDiffCallback : DiffUtil.ItemCallback<ItemEstoque>() {
        override fun areItemsTheSame(oldItem: ItemEstoque, newItem: ItemEstoque): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: ItemEstoque, newItem: ItemEstoque): Boolean {
            return oldItem == newItem
        }
    }
}
