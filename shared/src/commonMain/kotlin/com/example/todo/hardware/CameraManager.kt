package com.example.todo.hardware

expect class CameraManager {
    suspend fun captureReceiptPhoto(): String?
}
