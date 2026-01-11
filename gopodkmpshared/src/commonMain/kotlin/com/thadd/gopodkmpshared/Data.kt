package com.thadd.gopodkmpshared

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText

expect fun httpClient(config: HttpClientConfig<*>.() -> Unit = {}): HttpClient

class LabRepo() {
    private val client = httpClient()

    suspend fun fetch(): String {
        return client.get("https://jsonplaceholder.typicode.com/posts/1").bodyAsText()
    }
}