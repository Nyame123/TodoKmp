package com.example.todo.model

import kotlinx.serialization.Serializable

@Serializable
data class Expense(
    val id: String,
    val title: String,
    val amount: Double,
    val currency: String = "USD",
    val category: String,
    val timestamp: Long,
    val receiptUrl: String? = null
)

@Serializable
data class ReceiptPayload(
    val receiptId: String,
    val merchantName: String,
    val totalAmount: Double,
    val dateCaptured: String,
    val imageBase64: String? = null
)

@Serializable
data class ExchangeRateResponse(
    val base: String,
    val rates: Map<String, Double>
)

@Serializable
data class UserProfile(
    val userId: String,
    val name: String,
    val email: String,
    val avatarUrl: String? = null,
    val isBiometricEnabled: Boolean = false
)
