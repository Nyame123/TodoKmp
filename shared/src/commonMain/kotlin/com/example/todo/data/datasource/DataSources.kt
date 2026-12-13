package com.example.todo.data.datasource

import com.example.todo.hardware.BiometricAuthenticator
import com.example.todo.hardware.BiometricResult
import com.example.todo.hardware.CameraManager
import com.example.todo.security.SecureVault
import com.example.todo.storage.VaultPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

interface LocalDataSource {
    val userNameFlow: Flow<String>
    val defaultCurrencyFlow: Flow<String>
    val isBiometricEnabledFlow: Flow<Boolean>
    fun saveSecret(key: String, value: String)
    fun getSecret(key: String): String?
    fun deleteSecret(key: String)
}

class LocalDataSourceImpl(
    private val preferences: VaultPreferences?,
    private val secureVault: SecureVault?
) : LocalDataSource {
    override val userNameFlow: Flow<String> = preferences?.userNameFlow ?: emptyFlow()
    override val defaultCurrencyFlow: Flow<String> = preferences?.defaultCurrencyFlow ?: emptyFlow()
    override val isBiometricEnabledFlow: Flow<Boolean> =
        preferences?.isBiometricEnabledFlow ?: emptyFlow()

    override fun saveSecret(key: String, value: String) {
        secureVault?.saveSecret(key, value)
    }

    override fun getSecret(key: String): String? {
        return secureVault?.getSecret(key)
    }

    override fun deleteSecret(key: String) {
        secureVault?.deleteSecret(key)
    }
}

interface HardwareDataSource {
    suspend fun authenticate(title: String, subtitle: String): BiometricResult
    suspend fun capturePhoto(): String?
}

class HardwareDataSourceImpl(
    private val biometricAuthenticator: BiometricAuthenticator?,
    private val cameraManager: CameraManager?
) : HardwareDataSource {
    override suspend fun authenticate(title: String, subtitle: String): BiometricResult =
        biometricAuthenticator?.authenticate(title, subtitle) ?: BiometricResult.Error("Authentication Failed")

    override suspend fun capturePhoto(): String? =
        cameraManager?.captureReceiptPhoto()
}
