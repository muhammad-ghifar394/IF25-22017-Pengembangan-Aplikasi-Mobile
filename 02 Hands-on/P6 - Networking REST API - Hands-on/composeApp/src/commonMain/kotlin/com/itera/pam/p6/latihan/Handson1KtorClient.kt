package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Endpoint REST API
private const val USERS_URL =
    "https://jsonplaceholder.typicode.com/users"

// Model untuk menerima JSON
@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

// Membuat HTTP Client
val client: HttpClient = HttpClient {

    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = true
            }
        )
    }

    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }

    expectSuccess = true
}

// Mengambil data user dari server
suspend fun fetchUsers(): List<RemoteUser> {

    return client
        .get(USERS_URL)
        .body<List<RemoteUser>>()
}

@Composable
fun Handson1Screen() {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Hands-on 1: Ktor Client Dasar")
        Text("Endpoint: $USERS_URL")
        Text("Fungsi fetchUsers() sudah disiapkan untuk mengambil data REST API.")
    }
}