package com.example.todo.hardware

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.AVFoundation.AVAuthorizationStatusAuthorized
import platform.AVFoundation.AVAuthorizationStatusNotDetermined
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVMediaTypeVideo
import platform.AVFoundation.authorizationStatusForMediaType
import platform.AVFoundation.requestAccessForMediaType
import platform.Foundation.NSCachesDirectory
import platform.Foundation.NSURL
import platform.Foundation.NSUUID
import platform.Foundation.NSSearchPathForDirectoriesInDomains
import platform.Foundation.NSUserDomainMask
import platform.Foundation.writeToURL
import platform.UIKit.UIApplication
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene
import platform.UIKit.UIViewController
import platform.darwin.NSObject
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import kotlin.coroutines.resume

@OptIn(ExperimentalForeignApi::class)
actual class CameraManager {
    actual suspend fun captureReceiptPhoto(): String? {
        return suspendCancellableCoroutine { continuation ->
            dispatch_async(dispatch_get_main_queue()) {
                val topVc = getTopViewController() ?: run {
                    if (continuation.isActive) continuation.resume(null)
                    return@dispatch_async
                }

                fun presentPicker(sourceType: UIImagePickerControllerSourceType) {
                    val picker = UIImagePickerController().apply {
                        this.sourceType = sourceType
                        allowsEditing = false
                    }

                    val delegate = object : NSObject(), UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {
                        override fun imagePickerController(
                            picker: UIImagePickerController,
                            didFinishPickingMediaWithInfo: Map<Any?, *>
                        ) {
                            val image = (didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage)
                            picker.dismissViewControllerAnimated(true) {
                                CameraDelegateHolder.activeDelegate = null
                            }

                            if (image != null) {
                                val data = UIImageJPEGRepresentation(image, 0.9)
                                val cachesDir = NSSearchPathForDirectoriesInDomains(NSCachesDirectory, NSUserDomainMask, true).firstOrNull() as? String
                                if (data != null && cachesDir != null) {
                                    val fileName = "receipt_${NSUUID().UUIDString()}.jpg"
                                    val filePath = "$cachesDir/$fileName"
                                    val fileUrl = NSURL.fileURLWithPath(filePath)
                                    if (data.writeToURL(fileUrl, true)) {
                                        if (continuation.isActive) continuation.resume("file://$filePath")
                                        return
                                    }
                                }
                            }
                            if (continuation.isActive) continuation.resume(null)
                        }

                        override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
                            picker.dismissViewControllerAnimated(true) {
                                CameraDelegateHolder.activeDelegate = null
                            }
                            if (continuation.isActive) continuation.resume(null)
                        }
                    }

                    picker.delegate = delegate
                    CameraDelegateHolder.activeDelegate = delegate

                    try {
                        topVc.presentViewController(picker, animated = true, completion = null)
                    } catch (_: Throwable) {
                        CameraDelegateHolder.activeDelegate = null
                        if (continuation.isActive) continuation.resume(null)
                    }

                    continuation.invokeOnCancellation {
                        dispatch_async(dispatch_get_main_queue()) {
                            picker.dismissViewControllerAnimated(true, null)
                            CameraDelegateHolder.activeDelegate = null
                        }
                    }
                }

                val hasCamera = UIImagePickerController.isSourceTypeAvailable(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera)
                if (hasCamera) {
                    val status = AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)
                    when (status) {
                        AVAuthorizationStatusAuthorized -> {
                            presentPicker(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera)
                        }
                        AVAuthorizationStatusNotDetermined -> {
                            AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { granted ->
                                dispatch_async(dispatch_get_main_queue()) {
                                    if (granted) {
                                        presentPicker(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera)
                                    } else if (UIImagePickerController.isSourceTypeAvailable(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)) {
                                        presentPicker(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)
                                    } else {
                                        if (continuation.isActive) continuation.resume(null)
                                    }
                                }
                            }
                        }
                        else -> {
                            if (UIImagePickerController.isSourceTypeAvailable(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)) {
                                presentPicker(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)
                            } else {
                                if (continuation.isActive) continuation.resume(null)
                            }
                        }
                    }
                } else if (UIImagePickerController.isSourceTypeAvailable(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)) {
                    presentPicker(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)
                } else {
                    if (continuation.isActive) continuation.resume(null)
                }
            }
        }
    }

    private fun getTopViewController(): UIViewController? {
        var rootVc: UIViewController? = null
        val scenes = UIApplication.sharedApplication.connectedScenes
        for (scene in scenes) {
            if (scene is UIWindowScene) {
                for (window in scene.windows) {
                    val uiWindow = window as? UIWindow
                    if (uiWindow?.isKeyWindow() == true) {
                        rootVc = uiWindow.rootViewController
                        break
                    }
                }
            }
        }
        if (rootVc == null) {
            rootVc = UIApplication.sharedApplication.keyWindow?.rootViewController
        }

        var top = rootVc
        while (top?.presentedViewController != null) {
            top = top.presentedViewController
        }
        return top
    }
}

object CameraDelegateHolder {
    var activeDelegate: Any? = null
}
