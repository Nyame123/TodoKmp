package com.example.todo.di

import com.example.todo.hardware.BiometricAuthenticator
import com.example.todo.hardware.CameraManager
import org.koin.core.module.Module
import org.koin.dsl.module

actual val PlatformModule: Module = module{
    single { BiometricAuthenticator() }
    single { CameraManager() }
}