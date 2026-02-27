package com.amge.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/**
 * Gerenciador de sessão e autenticação.
 * Responsável pelo armazenamento seguro do token JWT com AES256.
 */
class SessionManager(context: Context) {
    
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()
    
    private val sharedPreferences = EncryptedSharedPreferences.create(
        context,
        ENCRYPTED_PREFERENCES_NAME,
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )
    
    companion object {
        private const val ENCRYPTED_PREFERENCES_NAME = "amge_encrypted_prefs"
        private const val KEY_JWT_TOKEN = "jwt_token"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }
    
    /**
     * Salva o token JWT de forma segura (AES256).
     */
    fun salvarToken(token: String) {
        sharedPreferences.edit().putString(KEY_JWT_TOKEN, token).apply()
    }
    
    /**
     * Recupera o token JWT armazenado.
     * @return O token ou null se não existir
     */
    fun obterToken(): String? {
        return sharedPreferences.getString(KEY_JWT_TOKEN, null)
    }
    
    /**
     * Remove o token JWT (logout).
     */
    fun limparToken() {
        sharedPreferences.edit()
            .remove(KEY_JWT_TOKEN)
            .remove(KEY_IS_LOGGED_IN)
            .remove(KEY_USER_EMAIL)
            .apply()
    }
    
    /**
     * Marca o usuário como logado.
     */
    fun marcarComoLogado(email: String) {
        sharedPreferences.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_USER_EMAIL, email)
            .apply()
    }
    
    /**
     * Verifica se o usuário está logado.
     */
    fun estaLogado(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    
    /**
     * Obtém o email do usuário logado.
     */
    fun obterEmailUsuario(): String? {
        return sharedPreferences.getString(KEY_USER_EMAIL, null)
    }
    
    /**
     * Verifica se possui um token válido armazenado.
     */
    fun possuiTokenValido(): Boolean {
        val token = obterToken()
        return !token.isNullOrBlank()
    }
}
