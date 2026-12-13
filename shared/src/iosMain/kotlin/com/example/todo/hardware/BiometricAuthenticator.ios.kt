package com.example.todo.hardware

import kotlinx.coroutines.suspendCancellableCoroutine
import platform.LocalAuthentication.LAContext
import platform.LocalAuthentication.LAPolicyDeviceOwnerAuthentication
import kotlin.coroutines.resume

actual class BiometricAuthenticator {

    actual suspend fun authenticate(title: String, subtitle: String): BiometricResult {
        val context = LAContext()

        return suspendCancellableCoroutine { continuation ->
            val reason = "$title: $subtitle"
            context.evaluatePolicy(
                LAPolicyDeviceOwnerAuthentication,
                localizedReason = reason
            ) { success, error ->
                if (success) {
                    if (continuation.isActive) {
                        continuation.resume(BiometricResult.Success)
                    }
                } else {
                    val errorMsg = error?.localizedDescription ?: "Authentication failed"
                    if (continuation.isActive) {
                        continuation.resume(BiometricResult.Error(errorMsg))
                    }
                }
            }
        }
    }
}
