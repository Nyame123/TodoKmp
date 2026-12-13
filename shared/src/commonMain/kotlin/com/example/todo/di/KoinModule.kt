package com.example.todo.di

import com.example.todo.data.datasource.HardwareDataSource
import com.example.todo.data.datasource.HardwareDataSourceImpl
import com.example.todo.data.datasource.LocalDataSource
import com.example.todo.data.datasource.LocalDataSourceImpl
import com.example.todo.data.datasource.exchange.ExchangeDataSource
import com.example.todo.data.datasource.exchange.ReceiptDataSource
import com.example.todo.data.datasource.exchange.RemoteExchangeDataSource
import com.example.todo.data.datasource.exchange.RemoteReceiptDataSource
import com.example.todo.data.repository.ExchangeRateRepositoryImpl
import com.example.todo.data.repository.ExpenseRepositoryImpl
import com.example.todo.data.repository.HardwareRepositoryImpl
import com.example.todo.data.repository.ReceiptRepositoryImpl
import com.example.todo.data.repository.VaultRepositoryImpl
import com.example.todo.domain.repository.ExchangeRateRepository
import com.example.todo.domain.repository.ExpenseRepository
import com.example.todo.domain.repository.HardwareRepository
import com.example.todo.domain.repository.ReceiptRepository
import com.example.todo.domain.repository.VaultRepository
import com.example.todo.domain.usecase.AddExpenseUseCase
import com.example.todo.domain.usecase.AuthenticateUserUseCase
import com.example.todo.domain.usecase.GetExchangeRatesUseCase
import com.example.todo.domain.usecase.GetExpensesUseCase
import com.example.todo.domain.usecase.ScanAndUploadReceiptUseCase
import com.example.todo.network.KtorClientFactory
import com.example.todo.viewModel.VaultPayViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val networkModule = module {
    single { KtorClientFactory.createHttpClient() }
}

val dataSourceModule = module {
    single<ExchangeDataSource> { RemoteExchangeDataSource(get()) }
    single<ReceiptDataSource> { RemoteReceiptDataSource(get()) }
    single<LocalDataSource> { LocalDataSourceImpl(getOrNull(), getOrNull()) }
    single<HardwareDataSource> { HardwareDataSourceImpl(getOrNull(), getOrNull()) }
}

val repositoryModule = module {
    single<ExchangeRateRepository> { ExchangeRateRepositoryImpl(get()) }
    single<ReceiptRepository> { ReceiptRepositoryImpl(get()) }
    single<VaultRepository> { VaultRepositoryImpl(get()) }
    single<HardwareRepository> { HardwareRepositoryImpl(get()) }
    single<ExpenseRepository> { ExpenseRepositoryImpl() }
}

val useCaseModule = module {
    factory { GetExchangeRatesUseCase(get()) }
    factory { ScanAndUploadReceiptUseCase(get(), get(), get()) }
    factory { AuthenticateUserUseCase(get()) }
    factory { GetExpensesUseCase(get()) }
    factory { AddExpenseUseCase(get()) }
}

val viewModelModule = module {
    viewModelOf(::VaultPayViewModel)
}

val appModule = module {
    includes(
        networkModule,
        dataSourceModule,
        repositoryModule,
        useCaseModule,
        viewModelModule,
        PlatformModule
    )
}

fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(appModule)
    }

// Called by iOS entry point
fun initKoinIos() = initKoin {}
