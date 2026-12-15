package com.example.todo.hardware

import android.content.pm.PackageManager
import android.net.Uri
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.suspendCancellableCoroutine
import java.io.File
import kotlin.coroutines.resume

actual class CameraManager {
    actual suspend fun captureReceiptPhoto(): String? {
        val activity = ActivityHolder.currentActivity ?: return null

        val hasPermission = ContextCompat.checkSelfPermission(
            activity,
            android.Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        if (!hasPermission) {
            val permissionLauncher = CameraManagerBridge.requestPermissionLauncher ?: return null
            val granted = suspendCancellableCoroutine<Boolean> { continuation ->
                CameraManagerBridge.pendingPermissionContinuation = continuation
                try {
                    permissionLauncher.launch(android.Manifest.permission.CAMERA)
                } catch (e: Exception) {
                    CameraManagerBridge.pendingPermissionContinuation = null
                    if (continuation.isActive) {
                        continuation.resume(false)
                    }
                }
            }
            if (!granted) {
                return null
            }
        }

        val photoFile = File(activity.cacheDir, "receipt_${System.currentTimeMillis()}.jpg")
        val authority = "${activity.packageName}.fileprovider"
        val photoUri = FileProvider.getUriForFile(activity, authority, photoFile)

        val launcher = CameraManagerBridge.takePictureLauncher ?: return null

        return suspendCancellableCoroutine { continuation ->
            CameraManagerBridge.pendingContinuation = continuation
            CameraManagerBridge.currentPhotoFile = photoFile
            try {
                launcher.launch(photoUri)
            } catch (e: Exception) {
                CameraManagerBridge.pendingContinuation = null
                CameraManagerBridge.currentPhotoFile = null
                if (continuation.isActive) {
                    continuation.resume(null)
                }
            }
        }
    }
}

object CameraManagerBridge {
    var takePictureLauncher: androidx.activity.result.ActivityResultLauncher<Uri>? = null
    var requestPermissionLauncher: androidx.activity.result.ActivityResultLauncher<String>? = null
    var pendingContinuation: CancellableContinuation<String?>? = null
    var pendingPermissionContinuation: CancellableContinuation<Boolean>? = null
    var currentPhotoFile: File? = null
}
