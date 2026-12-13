package com.example.todo.network

import com.example.todo.model.ExchangeRateResponse
import com.example.todo.model.ReceiptPayload
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ExchangeRateApi(private val httpClient: HttpClient) {
    suspend fun fetchLatestRates(baseCurrency: String = "USD"): Result<ExchangeRateResponse> {
        return runCatching {
            httpClient.get("https://open.er-api.com/v6/latest/$baseCurrency").body()
        }
    }
}

class ReceiptApi(private val httpClient: HttpClient) {
    suspend fun postReceipt(payload: ReceiptPayload): Result<Boolean> {
        return runCatching {
            httpClient.post("https://httpbin.org/post") {
                contentType(ContentType.Application.Json)
                setBody(payload)
            }
            true
        }
    }
}
