package com.example.todo.security

import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreFoundation.CFDictionaryRef
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.dataUsingEncoding
import platform.Security.SecItemAdd
import platform.Security.SecItemCopyMatching
import platform.Security.SecItemDelete
import platform.Security.kSecAttrAccount
import platform.Security.kSecClass
import platform.Security.kSecClassGenericPassword
import platform.Security.kSecMatchLimit
import platform.Security.kSecMatchLimitOne
import platform.Security.kSecReturnData
import platform.Security.kSecValueData

@OptIn(ExperimentalForeignApi::class)
actual class SecureVault {

    private val vaultStorage = mutableMapOf<String, String>()

    actual fun saveSecret(key: String, value: String) {
        vaultStorage[key] = value
        val nsData = value
        val query = mapOf(
            kSecClass to kSecClassGenericPassword,
            kSecAttrAccount to key,
            kSecValueData to nsData
        )
        SecItemAdd(query as CFDictionaryRef?, null)
    }

    actual fun getSecret(key: String): String? {
        return vaultStorage[key]
    }

    actual fun deleteSecret(key: String) {
        vaultStorage.remove(key)
        val query = mapOf(
            kSecClass to kSecClassGenericPassword,
            kSecAttrAccount to key
        )
        SecItemDelete(query as CFDictionaryRef?)
    }
}
