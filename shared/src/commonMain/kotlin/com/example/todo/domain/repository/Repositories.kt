package com.example.todo.domain.repository

import com.example.todo.hardware.BiometricResult
import com.example.todo.model.Expense
import com.example.todo.model.ReceiptPayload
import kotlinx.coroutines.flow.Flow

interface ExchangeRateRepository {
    suspend fun getExchangeRates(baseCurrency: String = "USD"): Result<Map<String, Double>>
}

interface ReceiptRepository {
    suspend fun uploadReceipt(payload: ReceiptPayload): Result<Boolean>
}

interface VaultRepository {
    val userNameFlow: Flow<String>
    val defaultCurrencyFlow: Flow<String>
    val isBiometricEnabledFlow: Flow<Boolean>
    suspend fun saveSecret(key: String, value: String)
    suspend fun getSecret(key: String): String?
    suspend fun deleteSecret(key: String)
}

interface HardwareRepository {
    suspend fun authenticateBiometrics(title: String, subtitle: String): BiometricResult
    suspend fun capturePhoto(): String?
}

interface ExpenseRepository {
    suspend fun getExpenses(): List<Expense>
    suspend fun addExpense(expense: Expense): List<Expense>
}
