package com.example.todo.viewModel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Wallet
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.domain.usecase.AddExpenseUseCase
import com.example.todo.domain.usecase.AuthenticateUserUseCase
import com.example.todo.domain.usecase.GetExchangeRatesUseCase
import com.example.todo.domain.usecase.GetExpensesUseCase
import com.example.todo.domain.usecase.ScanAndUploadReceiptUseCase
import com.example.todo.hardware.BiometricResult
import com.example.todo.ui.MainScreenTabs
import com.example.todo.ui.dashboard.VaultPayState
import com.example.todo.ui.dashboard.VaultPayUiEvent
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VaultPayViewModel(
    private val getExchangeRatesUseCase: GetExchangeRatesUseCase,
    private val scanAndUploadReceiptUseCase: ScanAndUploadReceiptUseCase,
    private val authenticateUserUseCase: AuthenticateUserUseCase,
    private val getExpensesUseCase: GetExpensesUseCase,
    private val addExpenseUseCase: AddExpenseUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        VaultPayState(
            navBottomItems = listOf(
                Triple("Dashboard", Icons.Default.Wallet, MainScreenTabs.DASHBOARD),
                Triple("Scanner", Icons.Default.CameraAlt, MainScreenTabs.SCANNER),
                Triple("Vault", Icons.Default.Security, MainScreenTabs.VAULT)
            )
        )
    )
    val uiState: StateFlow<VaultPayState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<VaultPayUiEvent>()
    val uiEvent: SharedFlow<VaultPayUiEvent> = _uiEvent.asSharedFlow()

    fun loadExpenseAndExchangeRate() {
        loadExpenses()
        loadExchangeRates()
    }

    fun loadExpenses() {
        viewModelScope.launch {
            val list = getExpensesUseCase.invoke()
            _uiState.update { it.copy(expenses = list) }
        }
    }

    fun authenticateUser(
        title: String = "VaultPay Security",
        subtitle: String = "Authenticate to access Vault"
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = authenticateUserUseCase.invoke(title, subtitle)
            when (result) {
                is BiometricResult.Success -> {
                    _uiState.update { it.copy(isLoading = false, isAuthenticated = true) }
                    _uiEvent.emit(VaultPayUiEvent.ShowToast("Authenticated Successfully"))
                }

                is BiometricResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, errorMessage = result.message) }
                    _uiEvent.emit(VaultPayUiEvent.ShowToast("Auth Failed: ${result.message}"))
                }
            }
        }
    }

    fun loadExchangeRates() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val ratesResult = getExchangeRatesUseCase?.invoke("USD")
            ratesResult?.onSuccess { rates ->
                _uiState.update { it.copy(isLoading = false, exchangeRates = rates) }
            }?.onFailure {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        exchangeRates = mapOf("EUR" to 0.92, "GBP" to 0.78, "JPY" to 155.4)
                    )
                }
            } ?: run {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        exchangeRates = mapOf("EUR" to 0.92, "GBP" to 0.78, "JPY" to 155.4)
                    )
                }
            }
        }
    }

    fun captureAndPostReceipt() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val (photoPath, updatedExpenses) = scanAndUploadReceiptUseCase.invoke()

            _uiState.update { current ->
                current.copy(
                    isLoading = false,
                    scannedReceiptUrl = photoPath,
                    expenses = updatedExpenses
                )
            }
            _uiEvent.emit(VaultPayUiEvent.ShowToast("Receipt Scanned & Uploaded!"))
        }
    }

    fun addExpense(title: String, amount: Double, category: String) {
        viewModelScope.launch {
            val updated = addExpenseUseCase.invoke(title, amount, category)
            _uiState.update { it.copy(expenses = updated) }
        }
    }
}
