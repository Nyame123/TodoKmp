package com.example.todo.domain.usecase

import com.example.todo.domain.repository.ExchangeRateRepository
import com.example.todo.domain.repository.ExpenseRepository
import com.example.todo.domain.repository.HardwareRepository
import com.example.todo.domain.repository.ReceiptRepository
import com.example.todo.hardware.BiometricResult
import com.example.todo.model.Expense
import com.example.todo.model.ReceiptPayload

class GetExchangeRatesUseCase(
    private val exchangeRateRepository: ExchangeRateRepository
) {
    suspend operator fun invoke(baseCurrency: String = "USD"): Result<Map<String, Double>> {
        return exchangeRateRepository.getExchangeRates(baseCurrency)
    }
}

class ScanAndUploadReceiptUseCase(
    private val receiptRepository: ReceiptRepository,
    private val hardwareRepository: HardwareRepository,
    private val expenseRepository: ExpenseRepository
) {
    suspend operator fun invoke(): Pair<String, List<Expense>> {
        val photoPath = hardwareRepository.capturePhoto() ?: "https://picsum.photos/300/200"

        val payload = ReceiptPayload(
            receiptId = "rcpt_${(1000..9999).random()}",
            merchantName = "Starbucks",
            totalAmount = 14.75,
            dateCaptured = "2026-10-08"
        )

        receiptRepository.uploadReceipt(payload)

        val newExpense = Expense(
            id = payload.receiptId,
            title = "Scanned: ${payload.merchantName}",
            amount = payload.totalAmount,
            currency = "USD",
            category = "Receipt",
            timestamp = 1700000000000L,
            receiptUrl = photoPath
        )

        val updatedExpenses = expenseRepository.addExpense(newExpense)
        return Pair(photoPath, updatedExpenses)
    }
}

class AuthenticateUserUseCase(
    private val hardwareRepository: HardwareRepository
) {
    suspend operator fun invoke(title: String, subtitle: String): BiometricResult {
        return hardwareRepository.authenticateBiometrics(title, subtitle)
    }
}

class GetExpensesUseCase(
    private val expenseRepository: ExpenseRepository
) {
    suspend operator fun invoke(): List<Expense> {
        return expenseRepository.getExpenses()
    }
}

class AddExpenseUseCase(
    private val expenseRepository: ExpenseRepository
) {
    suspend operator fun invoke(title: String, amount: Double, category: String): List<Expense> {
        val newExpense = Expense(
            id = "exp_${(1000..9999).random()}",
            title = title,
            amount = amount,
            currency = "USD",
            category = category,
            timestamp = 1700000000000L
        )
        return expenseRepository.addExpense(newExpense)
    }
}
