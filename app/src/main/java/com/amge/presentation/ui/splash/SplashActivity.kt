package com.amge.presentation.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.amge.data.local.database.AppDatabase
import com.amge.data.repository.EstoqueRepositoryImpl
import com.amge.presentation.ui.estoque.EstoqueActivity
import com.amge.presentation.ui.login.LoginActivity
import com.amge.security.SessionManager

/**
 * Activity de SplashScreen (tela inicial).
 * Verifica se o usuário já está autenticado e redireciona para a tela apropriada.
 * Padrão de navegação: SplashActivity -> Login ou Estoque
 */
class SplashActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicializa o SessionManager
        val sessionManager = SessionManager(this)
        
        // Verifica se o usuário está logado
        val isLoggedIn = sessionManager.estaLogado()
        
        // Pausa de 2 segundos para efeito de splash
        Thread {
            Thread.sleep(2000)
            
            if (isLoggedIn && sessionManager.possuiTokenValido()) {
                // Usuário já está autenticado, vai para Estoque
                startActivity(Intent(this, EstoqueActivity::class.java))
            } else {
                // Usuário não autenticado, vai para Login
                startActivity(Intent(this, LoginActivity::class.java))
            }
            
            finish()
        }.start()
    }
}
