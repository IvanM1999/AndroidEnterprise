package com.amge.network

import retrofit2.http.Body
import retrofit2.http.POST

/**
 * API Service para requisições de autenticação.
 * Preparada para futuro backend REST.
 */
interface AuthApiService {
    
    /**
     * Realiza login com email e senha.
     * @param loginRequest Requisição com email e senha
     * @return Response com token JWT
     */
    @POST("/api/auth/login")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): LoginResponse
}

/**
 * Modelo de requisição de login.
 */
data class LoginRequest(
    val email: String,
    val password: String
)
