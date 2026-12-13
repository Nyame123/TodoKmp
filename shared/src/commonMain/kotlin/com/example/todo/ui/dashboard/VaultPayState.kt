package com.example.todo.ui.dashboard

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.todo.model.Expense
import com.example.todo.model.UserProfile
import com.example.todo.ui.MainScreenTabs

@Stable
data class VaultPayState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val userProfile: UserProfile = UserProfile(
        userId = "u101",
        name = "Alex Mercer",
        email = "alex.mercer@vaultpay.io",
        avatarUrl = "https://picsum.photos/200"
    ),
    val expenses: List<Expense> = emptyList(),
    val exchangeRates: Map<String, Double> = emptyMap(),
    val scannedReceiptUrl: String? = null,
    val errorMessage: String? = null,
    val navBottomItems: List<Triple<String, ImageVector, MainScreenTabs>>,
)
