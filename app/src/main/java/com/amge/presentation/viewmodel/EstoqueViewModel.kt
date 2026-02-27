package com.amge.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amge.domain.model.ItemEstoque
import com.amge.domain.usecase.BuscarPorCodigoUseCase
import com.amge.domain.usecase.BuscarPorNomeUseCase
import com.amge.domain.usecase.CalcularTotalEstoqueUseCase
import com.amge.domain.usecase.DeletarItemUseCase
import com.amge.domain.usecase.ObterQuantidadeItensUseCase
import com.amge.domain.usecase.ObterTodosItensUseCase
import com.amge.domain.usecase.SalvarItemUseCase
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

/**
 * ViewModel para a tela de listagem de estoque.
 * Gerencia a lógica de apresentação dos itens e operações de estoque.
 */
class EstoqueViewModel(
    private val obterTodosItensUseCase: ObterTodosItensUseCase,
    private val buscarPorNomeUseCase: BuscarPorNomeUseCase,
    private val buscarPorCodigoUseCase: BuscarPorCodigoUseCase,
    private val calcularTotalEstoqueUseCase: CalcularTotalEstoqueUseCase,
    private val salvarItemUseCase: SalvarItemUseCase,
    private val deletarItemUseCase: DeletarItemUseCase,
    private val obterQuantidadeItensUseCase: ObterQuantidadeItensUseCase
) : ViewModel() {
    
    private val _itens = MutableLiveData<List<ItemEstoque>>(emptyList())
    val itens: LiveData<List<ItemEstoque>> = _itens
    
    private val _totalEstoque = MutableLiveData<Double>(0.0)
    val totalEstoque: LiveData<Double> = _totalEstoque
    
    private val _quantidadeItens = MutableLiveData<Int>(0)
    val quantidadeItens: LiveData<Int> = _quantidadeItens
    
    private val _estadoOperacao = MutableLiveData<EstadoOperacao>(EstadoOperacao.Idle)
    val estadoOperacao: LiveData<EstadoOperacao> = _estadoOperacao
    
    private val _termoBusca = MutableLiveData<String>("")
    
    init {
        carregarItens()
    }
    
    /**
     * Carrega todos os itens de estoque.
     */
    fun carregarItens() {
        _estadoOperacao.value = EstadoOperacao.Carregando
        
        viewModelScope.launch {
            try {
                obterTodosItensUseCase().catch { e ->
                    _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro desconhecido")
                }.collect { itens ->
                    _itens.value = itens
                    _estadoOperacao.value = EstadoOperacao.Sucesso
                    atualizarTotais(itens)
                }
            } catch (e: Exception) {
                _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro ao carregar itens")
            }
        }
    }
    
    /**
     * Busca por nome do item.
     */
    fun buscarPorNome(nome: String) {
        _termoBusca.value = nome
        
        if (nome.isBlank()) {
            carregarItens()
            return
        }
        
        _estadoOperacao.value = EstadoOperacao.Carregando
        
        viewModelScope.launch {
            try {
                buscarPorNomeUseCase(nome).catch { e ->
                    _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro na busca")
                }.collect { itens ->
                    _itens.value = itens
                    _estadoOperacao.value = EstadoOperacao.Sucesso
                    atualizarTotais(itens)
                }
            } catch (e: Exception) {
                _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro ao buscar itens")
            }
        }
    }
    
    /**
     * Busca por código do item.
     */
    fun buscarPorCodigo(codigo: String) {
        _termoBusca.value = codigo
        
        if (codigo.isBlank()) {
            carregarItens()
            return
        }
        
        _estadoOperacao.value = EstadoOperacao.Carregando
        
        viewModelScope.launch {
            try {
                buscarPorCodigoUseCase(codigo).catch { e ->
                    _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro na busca")
                }.collect { itens ->
                    _itens.value = itens
                    _estadoOperacao.value = EstadoOperacao.Sucesso
                    atualizarTotais(itens)
                }
            } catch (e: Exception) {
                _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro ao buscar itens")
            }
        }
    }
    
    /**
     * Deleta um item do estoque.
     */
    fun deletarItem(item: ItemEstoque) {
        viewModelScope.launch {
            try {
                _estadoOperacao.value = EstadoOperacao.Carregando
                deletarItemUseCase(item)
                carregarItens() // Recarrega a lista
            } catch (e: Exception) {
                _estadoOperacao.value = EstadoOperacao.Erro(e.message ?: "Erro ao deletar item")
            }
        }
    }
    
    /**
     * Atualiza os totais de estoque (valor total e quantidade).
     */
    private fun atualizarTotais(itens: List<ItemEstoque>) {
        viewModelScope.launch {
            try {
                val total = calcularTotalEstoqueUseCase()
                val quantidade = obterQuantidadeItensUseCase()
                _totalEstoque.value = total
                _quantidadeItens.value = quantidade
            } catch (e: Exception) {
                // Log silencioso de erro nos cálculos
            }
        }
    }
    
    /**
     * Cancela a busca e carrega todos os itens novamente.
     */
    fun cancelarBusca() {
        _termoBusca.value = ""
        carregarItens()
    }
}

/**
 * Estados possíveis das operações de estoque.
 */
sealed class EstadoOperacao {
    object Idle : EstadoOperacao()
    object Carregando : EstadoOperacao()
    object Sucesso : EstadoOperacao()
    data class Erro(val mensagem: String) : EstadoOperacao()
}
