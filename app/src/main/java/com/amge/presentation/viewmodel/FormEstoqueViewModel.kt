package com.amge.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amge.domain.model.ItemEstoque
import com.amge.domain.usecase.SalvarItemUseCase
import kotlinx.coroutines.launch

/**
 * ViewModel para o formulário de adicionar/editar item de estoque.
 */
class FormEstoqueViewModel(
    private val salvarItemUseCase: SalvarItemUseCase
) : ViewModel() {
    
    private val _estadoSalvamento = MutableLiveData<EstadoSalvamento>(EstadoSalvamento.Idle)
    val estadoSalvamento: LiveData<EstadoSalvamento> = _estadoSalvamento
    
    private val _errosValidacao = MutableLiveData<Map<String, String>>(emptyMap())
    val errosValidacao: LiveData<Map<String, String>> = _errosValidacao
    
    /**
     * Salva um item de estoque.
     */
    fun salvarItem(nome: String, codigo: String, quantidade: String, precoUnitario: String) {
        val erros = validarCampos(nome, codigo, quantidade, precoUnitario)
        
        if (erros.isNotEmpty()) {
            _errosValidacao.value = erros
            return
        }
        
        _errosValidacao.value = emptyMap()
        _estadoSalvamento.value = EstadoSalvamento.Salvando
        
        viewModelScope.launch {
            try {
                val item = ItemEstoque(
                    nome = nome.trim(),
                    codigo = codigo.trim(),
                    quantidade = quantidade.toInt(),
                    precoUnitario = precoUnitario.toDouble()
                )
                
                salvarItemUseCase(item)
                _estadoSalvamento.value = EstadoSalvamento.Sucesso
            } catch (e: IllegalArgumentException) {
                _estadoSalvamento.value = EstadoSalvamento.Erro(e.message ?: "Dados inválidos")
            } catch (e: Exception) {
                _estadoSalvamento.value = EstadoSalvamento.Erro(e.message ?: "Erro ao salvar item")
            }
        }
    }
    
    /**
     * Valida os campos do formulário.
     */
    private fun validarCampos(
        nome: String,
        codigo: String,
        quantidade: String,
        precoUnitario: String
    ): Map<String, String> {
        val erros = mutableMapOf<String, String>()
        
        if (nome.isBlank()) {
            erros["nome"] = "Nome é obrigatório"
        }
        if (codigo.isBlank()) {
            erros["codigo"] = "Código é obrigatório"
        }
        if (quantidade.isBlank()) {
            erros["quantidade"] = "Quantidade é obrigatória"
        } else {
            try {
                val qtd = quantidade.toInt()
                if (qtd <= 0) {
                    erros["quantidade"] = "Quantidade deve ser maior que 0"
                }
            } catch (e: NumberFormatException) {
                erros["quantidade"] = "Quantidade deve ser um número válido"
            }
        }
        if (precoUnitario.isBlank()) {
            erros["precoUnitario"] = "Preço é obrigatório"
        } else {
            try {
                val preco = precoUnitario.toDouble()
                if (preco <= 0.0) {
                    erros["precoUnitario"] = "Preço deve ser maior que 0"
                }
            } catch (e: NumberFormatException) {
                erros["precoUnitario"] = "Preço deve ser um valor decimal válido"
            }
        }
        
        return erros
    }
    
    /**
     * Reseta o estado de salvamento.
     */
    fun resetarEstado() {
        _estadoSalvamento.value = EstadoSalvamento.Idle
        _errosValidacao.value = emptyMap()
    }
}

/**
 * Estados possíveis do salvamento de item.
 */
sealed class EstadoSalvamento {
    object Idle : EstadoSalvamento()
    object Salvando : EstadoSalvamento()
    object Sucesso : EstadoSalvamento()
    data class Erro(val mensagem: String) : EstadoSalvamento()
}
