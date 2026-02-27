package com.amge.network

import okhttp3.Interceptor
import okhttp3.Response
import com.amge.security.SessionManager

/**
 * Interceptador JWT para Retrofit.
 * Adiciona automaticamente o token Bearer ao header Authorization de cada requisição.
 */
class JwtInterceptor(private val sessionManager: SessionManager) : Interceptor {
    
    companion object {
        private const val HEADER_AUTHORIZATION = "Authorization"
        private const val BEARER_PREFIX = "Bearer "
    }
    
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        
        // Obtém o token do SessionManager
        val token = sessionManager.obterToken()
        
        // Se não houver token, deixa a requisição como está
        if (token.isNullOrBlank()) {
            return chain.proceed(originalRequest)
        }
        
        // Adiciona o token ao header Authorization
        val requestComToken = originalRequest.newBuilder()
            .header(HEADER_AUTHORIZATION, BEARER_PREFIX + token)
            .build()
        
        return chain.proceed(requestComToken)
    }
}
