package com.amge.presentation.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.amge.presentation.ui.estoque.EstoqueActivity
import com.amge.presentation.viewmodel.LoginViewModel
import com.amge.presentation.viewmodel.LoginState
import com.amge.security.SessionManager
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * Activity para tela de login.
 * Implementa autenticação com validação de email e senha.
 */
class LoginActivity : AppCompatActivity() {
    
    private lateinit var viewModel: LoginViewModel
    
    private lateinit var emailInput: TextInputEditText
    private lateinit var emailInputLayout: TextInputLayout
    private lateinit var senhaInput: TextInputEditText
    private lateinit var senhaInputLayout: TextInputLayout
    private lateinit var btnLogin: MaterialButton
    private lateinit var progressBar: CircularProgressIndicator
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        // Inicializa o ViewModel
        val sessionManager = SessionManager(this)
        viewModel = ViewModelProvider(this, LoginViewModelFactory(sessionManager))
            .get(LoginViewModel::class.java)
        
        // Inicializa os views
        inicializarViews()
        
        // Observa mudanças no estado de login
        observarEstadoLogin()
        
        // Observa erros de validação
        observarErrosValidacao()
        
        // Action do botão de login
        btnLogin.setOnClickListener {
            realizarLogin()
        }
    }
    
    private fun inicializarViews() {
        emailInputLayout = findViewById(R.id.email_input_layout)
        emailInput = findViewById(R.id.email_input)
        senhaInputLayout = findViewById(R.id.senha_input_layout)
        senhaInput = findViewById(R.id.senha_input)
        btnLogin = findViewById(R.id.btn_login)
        progressBar = findViewById(R.id.progress_bar)
    }
    
    private fun observarEstadoLogin() {
        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Idle -> {
                    progressBar.visibility = View.GONE
                    btnLogin.isEnabled = true
                }
                is LoginState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    btnLogin.isEnabled = false
                }
                is LoginState.Sucesso -> {
                    progressBar.visibility = View.GONE
                    Toast.makeText(
                        this,
                        "Login realizado com sucesso!",
                        Toast.LENGTH_SHORT
                    ).show()
                    
                    // Navega para a tela de estoque
                    startActivity(Intent(this, EstoqueActivity::class.java))
                    finish()
                }
                is LoginState.Erro -> {
                    progressBar.visibility = View.GONE
                    btnLogin.isEnabled = true
                    Toast.makeText(this, state.mensagem, Toast.LENGTH_LONG).show()
                    viewModel.resetarEstado()
                }
            }
        }
    }
    
    private fun observarErrosValidacao() {
        viewModel.validationError.observe(this) { erro ->
            if (erro != null) {
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun realizarLogin() {
        val email = emailInput.text.toString()
        val senha = senhaInput.text.toString()
        
        viewModel.login(email, senha)
    }
    
    /**
     * Factory para criar instância do LoginViewModel.
     */
    private class LoginViewModelFactory(private val sessionManager: SessionManager) :
        ViewModelProvider.Factory {
        
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return LoginViewModel(sessionManager) as T
        }
    }
}
