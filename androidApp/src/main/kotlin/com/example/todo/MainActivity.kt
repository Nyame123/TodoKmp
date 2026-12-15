package com.example.todo

import android.net.Uri
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.FragmentActivity
import com.example.todo.hardware.ActivityHolder
import com.example.todo.hardware.CameraManagerBridge
import kotlin.coroutines.resume

class MainActivity : FragmentActivity() {

    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        val continuation = CameraManagerBridge.pendingContinuation
        val file = CameraManagerBridge.currentPhotoFile
        CameraManagerBridge.pendingContinuation = null
        CameraManagerBridge.currentPhotoFile = null

        if (continuation?.isActive == true) {
            if (success && file != null && file.exists() && file.length() > 0) {
                continuation.resume("file://${file.absolutePath}")
            } else {
                continuation.resume(null)
            }
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        val continuation = CameraManagerBridge.pendingPermissionContinuation
        CameraManagerBridge.pendingPermissionContinuation = null
        if (continuation?.isActive == true) {
            continuation.resume(isGranted)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()

        super.onCreate(savedInstanceState)
        ActivityHolder.currentActivity = this
        CameraManagerBridge.takePictureLauncher = takePictureLauncher
        CameraManagerBridge.requestPermissionLauncher = requestPermissionLauncher

        setContent {
            App()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (CameraManagerBridge.takePictureLauncher == takePictureLauncher) {
            CameraManagerBridge.takePictureLauncher = null
        }
        if (CameraManagerBridge.requestPermissionLauncher == requestPermissionLauncher) {
            CameraManagerBridge.requestPermissionLauncher = null
        }
        if (ActivityHolder.currentActivity == this) {
            ActivityHolder.currentActivity = null
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}