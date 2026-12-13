package com.example.todo.hardware

import android.content.Context

actual class CameraManager(private val context: Context) {
    actual suspend fun captureReceiptPhoto(): String? {
        // Returns mock or captured photo file path
        return "file://${context.cacheDir.absolutePath}/receipt_sample.jpg"
    }
}
