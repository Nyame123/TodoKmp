package com.example.todo.storage

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VaultPreferences(private val dataStore: DataStore<Preferences>) {

    companion object {
        val KEY_USER_NAME = stringPreferencesKey("user_name")
        val KEY_DEFAULT_CURRENCY = stringPreferencesKey("default_currency")
        val KEY_BIOMETRIC_ENABLED = booleanPreferencesKey("biometric_enabled")
    }

    val userNameFlow: Flow<String> = dataStore.data.map { preferences ->
        preferences[KEY_USER_NAME] ?: "Guest User"
    }

    val defaultCurrencyFlow: Flow<String> = dataStore.data.map { preferences ->
        preferences[KEY_DEFAULT_CURRENCY] ?: "USD"
    }

    val isBiometricEnabledFlow: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[KEY_BIOMETRIC_ENABLED] ?: false
    }

    suspend fun updateUserName(name: String) {
        dataStore.edit { preferences ->
            preferences[KEY_USER_NAME] = name
        }
    }

    suspend fun updateDefaultCurrency(currency: String) {
        dataStore.edit { preferences ->
            preferences[KEY_DEFAULT_CURRENCY] = currency
        }
    }

    suspend fun setBiometricEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[KEY_BIOMETRIC_ENABLED] = enabled
        }
    }
}
