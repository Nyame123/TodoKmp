package com.example.todo.hardware

actual class CameraManager {
    actual suspend fun captureReceiptPhoto(): String? {
        // Returns mock or captured photo path
        return "file:///documents/receipt_sample.jpg"
    }
}
