package com.example.todo.di

import com.example.todo.hardware.BiometricAuthenticator
import org.koin.core.module.Module
import org.koin.dsl.module

actual val PlatformModule: Module = module{
    single { BiometricAuthenticator() }
}