package com.example.todo.data.datasource.exchange

import com.example.todo.model.ExchangeRateResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

interface ExchangeDataSource {
    suspend fun fetchRates(baseCurrency: String): Result<ExchangeRateResponse>
}

class RemoteExchangeDataSource(private val httpClient: HttpClient): ExchangeDataSource {
    override suspend fun fetchRates(baseCurrency: String): Result<ExchangeRateResponse> {
        return runCatching {
            httpClient.get("https://open.er-api.com/v6/latest/$baseCurrency").body()
        }
    }
}