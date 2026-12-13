package com.example.todo.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

actual class SecureVault(context: Context) {

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        "vaultpay_secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    actual fun saveSecret(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    actual fun getSecret(key: String): String? {
        return prefs.getString(key, null)
    }

    actual fun deleteSecret(key: String) {
        prefs.edit().remove(key).apply()
    }
}
