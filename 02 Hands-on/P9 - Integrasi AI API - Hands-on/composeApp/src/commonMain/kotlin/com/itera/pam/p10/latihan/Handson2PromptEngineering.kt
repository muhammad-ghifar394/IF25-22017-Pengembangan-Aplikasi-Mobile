package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Button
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

import com.itera.pam.p10.MockAiRepository

import kotlinx.coroutines.launch

// Hands-on 2: Prompt Engineering

fun buildPrompt(userInput: String): String {

    return buildString {

        // 1. Role
        appendLine(
            "Peran: Kamu membantu admin fasilitas kampus ITERA."
        )

        // 2. Context
        appendLine(
            "Konteks: Kamu membantu menganalisis laporan kerusakan fasilitas kampus."
        )

        appendLine(
            "Kategori laporan dapat berupa AC, Listrik, atau Bangunan."
        )

        appendLine(
            "Tingkat urgensi terdiri dari Rendah, Sedang, dan Tinggi."
        )

        // 3. Format
        appendLine(
            "Format: Jawab singkat dalam Bahasa Indonesia, maksimal dua kalimat."
        )

        // 4. Example
        appendLine(
            "Contoh: Lampu R305 GKU 2 kedip berulang."
        )

        appendLine(
            "Kategori: Listrik, Gedung: GKU 2, Urgensi: Sedang."
        )

        // Deskripsi pengguna
        append(
            "Deskripsi pelapor: $userInput"
        )
    }
}

private val mockRepository = MockAiRepository()

@Composable
fun Handson2Screen() {

    var input by remember {
        mutableStateOf("Apa itu Kotlin Multiplatform?")
    }

    var promptPreview by remember {
        mutableStateOf("")
    }

    var answer by remember {
        mutableStateOf("")
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 2: Prompt Engineering")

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
            onClick = {

                promptPreview = buildPrompt(input)

                scope.launch {

                    answer = mockRepository.ask(
                        promptPreview
                    ).getOrElse {
                        "Error: ${it.message}"
                    }
                }
            }
        ) {
            Text("Kirim dengan System Instruction")
        }

        Text("Prompt yang dikirim ke AI:")

        Text(
            promptPreview.ifBlank {
                "(belum dikirim)"
            }
        )

        Text("Jawaban AI (Mock):")

        Text(
            answer.ifBlank {
                "(belum ada jawaban)"
            }
        )
    }
}