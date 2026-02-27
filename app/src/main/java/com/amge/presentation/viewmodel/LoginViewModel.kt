package com.amge.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amge.security.SessionManager
import kotlinx.coroutines.launch

/**
 * ViewModel para a tela de Login.
 * Encapsula toda a lógica de autenticação e validação.
 */
class LoginViewModel(private val sessionManager: SessionManager) : ViewModel() {
    
    private val _loginState = MutableLiveData<LoginState>(LoginState.Idle)
    val loginState: LiveData<LoginState> = _loginState
    
    private val _validationError = MutableLiveData<String?>()
    val validationError: LiveData<String?> = _validationError
    
    /**
     * Realiza login com email e senha.
     * Simula retorno JWT e salva na SessionManager.
     */
    fun login(email: String, senha: String) {
        // Validação
        val erro = validarEntrada(email, senha)
        if (erro != null) {
            _validationError.value = erro
            return
        }
        _validationError.value = null
        
        _loginState.value = LoginState.Loading
        
        viewModelScope.launch {
            try {
                // Simulação: Em produção, chamaria a API
                // val response = authApiService.login(LoginRequest(email, senha))
                
                // Para fins de demonstração, gera um JWT fictício
                val simulatedToken = gerarTokenJWT(email)
                
                // Aguarda 1.5 segundos para simular latência de rede
                kotlinx.coroutines.delay(1500)
                
                // Salva o token e marca como logado
                sessionManager.salvarToken(simulatedToken)
                sessionManager.marcarComoLogado(email)
                
                _loginState.value = LoginState.Sucesso
            } catch (e: Exception) {
                _loginState.value = LoginState.Erro(e.message ?: "Erro desconhecido")
            }
        }
    }
    
    /**
     * Valida email e senha.
     */
    private fun validarEntrada(email: String, senha: String): String? {
        return when {
            email.isBlank() -> "Email não pode ser vazio"
            !email.contains("@") -> "Email inválido"
            senha.isBlank() -> "Senha não pode ser vazia"
            senha.length < 6 -> "Senha deve ter no mínimo 6 caracteres"
            else -> null
        }
    }
    
    /**
     * Gera um token JWT fictício para simulação.
     * Em produção, seria fornecido pelo backend.
     */
    private fun gerarTokenJWT(email: String): String {
        val header = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"
        val payload = java.util.Base64.getEncoder().encodeToString(
            """{"email":"$email","iat":${System.currentTimeMillis() / 1000}}""".toByteArray()
        )
        val signature = "SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c"
        return "$header.$payload.$signature"
    }
    
    /**
     * Reseta o estado de login.
     */
    fun resetarEstado() {
        _loginState.value = LoginState.Idle
        _validationError.value = null
    }
}

/**
 * Estados possíveis da tela de login.
 */
sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Sucesso : LoginState()
    data class Erro(val mensagem: String) : LoginState()
}
