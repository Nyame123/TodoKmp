package com.example.todo.security

expect class SecureVault {
    fun saveSecret(key: String, value: String)
    fun getSecret(key: String): String?
    fun deleteSecret(key: String)
}
