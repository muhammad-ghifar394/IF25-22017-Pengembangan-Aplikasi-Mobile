package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import com.itera.pam.p10.getGeminiApiKey

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType

import io.ktor.serialization.kotlinx.json.json

import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Request DTO

@Serializable
data class GeminiPart(
    val text: String = ""
)

@Serializable
data class GeminiContent(
    val parts: List<GeminiPart>
)

@Serializable
data class GeminiRequest(
    val contents: List<GeminiContent>
)

// Response DTO

@Serializable
data class GeminiCandidate(
    val content: GeminiContent? = null
)

@Serializable
data class GeminiResponse(
    val candidates: List<GeminiCandidate>? = null
)

// Real AI Repository

class RealAiRepository(
    private val client: HttpClient = HttpClient {

        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                }
            )
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 30_000
        }
    }
) : AiRepository {

    override suspend fun ask(prompt: String): Result<String> {

        return try {

            val apiKey = getGeminiApiKey().trim()

            if (apiKey.isBlank()) {
                throw IllegalStateException(
                    "API key belum ditemukan. Periksa local.properties."
                )
            }

            // 1. Membuat request body
            val requestBody = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        parts = listOf(
                            GeminiPart(text = prompt)
                        )
                    )
                )
            )

            // 2. Mengirim POST ke Gemini API
            val url =
                "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"

            val response = client.post(url) {

                header(
                    "x-goog-api-key",
                    apiKey
                )

                contentType(ContentType.Application.Json)

                setBody(requestBody)
            }

            // 3. Memeriksa HTTP status
            if (!response.status.isSuccess()) {

                val errorBody = response.bodyAsText()

                throw IllegalStateException(
                    "Gemini HTTP ${response.status.value}: $errorBody"
                )
            }

            // 4. Parsing response JSON
            val geminiResponse =
                response.body<GeminiResponse>()

            // 5. Mengambil teks jawaban
            val answer = geminiResponse
                .candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?.takeIf { it.isNotBlank() }
                ?: throw IllegalStateException(
                    "Tidak ada jawaban dari Gemini."
                )

            Result.success(answer)

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}

// UI Hands-on 1

@Composable
fun Handson1Screen() {

    var input by remember {
        mutableStateOf(
            "Apa itu Kotlin Multiplatform? Jawab singkat."
        )
    }

    var result by remember {
        mutableStateOf("(belum ada jawaban)")
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    val repository = remember {
        RealAiRepository()
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 1: Panggil Gemini API")

        OutlinedTextField(
            value = input,
            onValueChange = {
                input = it
            },
            label = {
                Text("Pertanyaan")
            }
        )

        Button(
            enabled = input.isNotBlank() && !isLoading,
            onClick = {

                scope.launch {

                    isLoading = true
                    result = "Menghubungi Gemini..."

                    result = repository.ask(input.trim()).fold(
                        onSuccess = { it },
                        onFailure = {
                            "Error: ${it.message}"
                        }
                    )

                    isLoading = false
                }
            }
        ) {
            Text("Tanya AI (Real)")
        }

        if (isLoading) {
            CircularProgressIndicator()
        }

        Text("Jawaban Gemini:")

        Text(result)
    }
}