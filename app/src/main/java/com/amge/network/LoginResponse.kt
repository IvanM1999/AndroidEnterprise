package com.amge.network

import com.google.gson.annotations.SerializedName

/**
 * Modelo de resposta de login da API (preparado para futuro backend REST).
 */
data class LoginResponse(
    @SerializedName("token")
    val token: String,
    
    @SerializedName("user_id")
    val userId: Long,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("success")
    val success: Boolean = true
)
