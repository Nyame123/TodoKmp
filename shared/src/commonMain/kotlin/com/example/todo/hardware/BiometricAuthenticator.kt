package com.example.todo.hardware

sealed interface BiometricResult {
    data object Success : BiometricResult
    data class Error(val message: String) : BiometricResult
}

expect class BiometricAuthenticator {
    suspend fun authenticate(title: String, subtitle: String): BiometricResult
}
