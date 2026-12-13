package com.example.todo.data.datasource.exchange

import com.example.todo.model.ReceiptPayload
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

interface ReceiptDataSource {
    suspend fun postReceipt(payload: ReceiptPayload): Result<Boolean>
}

class RemoteReceiptDataSource(private val httpClient: HttpClient): ReceiptDataSource {
    override suspend fun postReceipt(payload: ReceiptPayload): Result<Boolean> {
        return runCatching {
            httpClient.post("https://httpbin.org/post") {
                contentType(ContentType.Application.Json)
                setBody(payload)
            }
            true
        }
    }
}