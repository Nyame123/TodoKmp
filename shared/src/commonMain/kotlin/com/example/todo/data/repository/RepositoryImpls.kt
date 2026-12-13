package com.example.todo.data.repository

import com.example.todo.data.datasource.HardwareDataSource
import com.example.todo.data.datasource.LocalDataSource
import com.example.todo.data.datasource.exchange.ExchangeDataSource
import com.example.todo.data.datasource.exchange.ReceiptDataSource
import com.example.todo.domain.repository.ExchangeRateRepository
import com.example.todo.domain.repository.ExpenseRepository
import com.example.todo.domain.repository.HardwareRepository
import com.example.todo.domain.repository.ReceiptRepository
import com.example.todo.domain.repository.VaultRepository
import com.example.todo.hardware.BiometricResult
import com.example.todo.model.Expense
import com.example.todo.model.ReceiptPayload
import kotlinx.coroutines.flow.Flow

class ExchangeRateRepositoryImpl(
    private val exchangeDataSource: ExchangeDataSource
) : ExchangeRateRepository {
    override suspend fun getExchangeRates(baseCurrency: String): Result<Map<String, Double>> {
        return exchangeDataSource.fetchRates(baseCurrency).map { response ->
            response.rates
        }
    }
}

class ReceiptRepositoryImpl(
    private val receiptDataSource: ReceiptDataSource
) : ReceiptRepository {
    override suspend fun uploadReceipt(payload: ReceiptPayload): Result<Boolean> {
        return receiptDataSource.postReceipt(payload)
    }
}

class VaultRepositoryImpl(
    private val localDataSource: LocalDataSource
) : VaultRepository {
    override val userNameFlow: Flow<String> = localDataSource.userNameFlow
    override val defaultCurrencyFlow: Flow<String> = localDataSource.defaultCurrencyFlow
    override val isBiometricEnabledFlow: Flow<Boolean> = localDataSource.isBiometricEnabledFlow

    override suspend fun saveSecret(key: String, value: String) {
        localDataSource.saveSecret(key, value)
    }

    override suspend fun getSecret(key: String): String? {
        return localDataSource.getSecret(key)
    }

    override suspend fun deleteSecret(key: String) {
        localDataSource.deleteSecret(key)
    }
}

class HardwareRepositoryImpl(
    private val hardwareDataSource: HardwareDataSource
) : HardwareRepository {
    override suspend fun authenticateBiometrics(title: String, subtitle: String): BiometricResult {
        return hardwareDataSource.authenticate(title, subtitle)
    }

    override suspend fun capturePhoto(): String? {
        return hardwareDataSource.capturePhoto()
    }
}

class ExpenseRepositoryImpl : ExpenseRepository {
    private val initialExpenses = mutableListOf(
        Expense("1", "Coffee & Pastry", 12.50, "USD", "Food", 1700000000000L),
        Expense("2", "Cloud Server Hosting", 85.00, "USD", "Tech", 1700003600000L),
        Expense("3", "Office Supplies", 45.99, "USD", "Business", 1700007200000L)
    )

    override suspend fun getExpenses(): List<Expense> = initialExpenses.toList()

    override suspend fun addExpense(expense: Expense): List<Expense> {
        initialExpenses.add(0, expense)
        return initialExpenses.toList()
    }
}
