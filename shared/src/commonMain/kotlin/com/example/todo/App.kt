package com.example.todo

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.todo.di.PlatformModule
import com.example.todo.di.appModule
import com.example.todo.di.dataSourceModule
import com.example.todo.di.initKoin
import com.example.todo.di.networkModule
import com.example.todo.di.repositoryModule
import com.example.todo.di.useCaseModule
import com.example.todo.di.viewModelModule
import com.example.todo.ui.VaultPayMainScreen
import org.koin.compose.KoinApplication
import org.koin.core.KoinApplication
import org.koin.dsl.koinConfiguration

@Composable
@Preview
fun App() {
    initKoin()
    KoinApplication(
        configuration = koinConfiguration {
            modules(
                networkModule,
                dataSourceModule,
                repositoryModule,
                useCaseModule,
                viewModelModule,
                PlatformModule
            )
        }
    ) {
        MaterialTheme {
            VaultPayMainScreen()
        }
    }

}